package takenokoshi.mekut.common.tile.beam;

import java.util.EnumMap;
import java.util.Map;

import org.jetbrains.annotations.NotNull;

import mekanism.api.Action;
import mekanism.api.AutomationType;
import mekanism.api.IContentsListener;
import mekanism.api.RelativeSide;
import mekanism.api.Upgrade;
import mekanism.api.chemical.BasicChemicalTank;
import mekanism.api.chemical.ChemicalStack;
import mekanism.api.chemical.IChemicalTank;
import mekanism.api.energy.IEnergyContainer;
import mekanism.common.capabilities.energy.BasicEnergyContainer;
import mekanism.common.capabilities.holder.chemical.ChemicalTankHelper;
import mekanism.common.capabilities.holder.chemical.IChemicalTankHolder;
import mekanism.common.capabilities.holder.energy.EnergyContainerHelper;
import mekanism.common.capabilities.holder.energy.IEnergyContainerHolder;
import mekanism.common.config.MekanismConfig;
import mekanism.common.inventory.container.MekanismContainer;
import mekanism.common.inventory.container.sync.SyncableBoolean;
import mekanism.common.inventory.container.sync.SyncableLong;
import mekanism.common.lib.transmitter.TransmissionType;
import mekanism.common.registries.MekanismChemicals;
import mekanism.common.tier.InductionCellTier;
import mekanism.common.tile.component.TileComponentEjector;
import mekanism.common.tile.interfaces.IHasMode;
import mekanism.common.tile.prefab.TileEntityConfigurableMachine;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import takenokoshi.mekal.common.RelativeOffset;
import takenokoshi.mekal.common.tile.interfaces.IBoundingSideConfig;
import takenokoshi.mekal.common.util.MekALUpgradeUtils;
import takenokoshi.mekut.api.beam.BeamType;
import takenokoshi.mekut.common.BeamHandler;

public class TileEntityProtonAccelerator extends TileEntityConfigurableMachine
        implements IBoundingSideConfig, IHasMode {

    public static final Map<RelativeSide, RelativeOffset> RELATIVE_OFFSETS = new EnumMap<>(RelativeSide.class);
    static {
        RELATIVE_OFFSETS.put(RelativeSide.FRONT, new RelativeOffset(1, 0, 1));
        RELATIVE_OFFSETS.put(RelativeSide.LEFT, new RelativeOffset(0, -7, 1));
        RELATIVE_OFFSETS.put(RelativeSide.RIGHT, new RelativeOffset(0, 7, 1));
        RELATIVE_OFFSETS.put(RelativeSide.BACK, new RelativeOffset(-1, 0, 1));
        RELATIVE_OFFSETS.put(RelativeSide.TOP, new RelativeOffset(0, 0, 2));
        RELATIVE_OFFSETS.put(RelativeSide.BOTTOM, new RelativeOffset(0, 0, 0));
    }

    private IChemicalTank inputTank;

    private IEnergyContainer energyContainer;

    private long maxPower = 1;
    private long lastPower;
    private long lastEnergyUsed;

    private boolean isBeamDirLeft;

    public TileEntityProtonAccelerator(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        super(blockProvider, pos, state);
        configComponent.setupInputConfig(TransmissionType.CHEMICAL, inputTank);
        configComponent.setupInputConfig(TransmissionType.ENERGY, energyContainer);
        ejectorComponent = new TileComponentEjector(this)
                .setOutputData(configComponent, new TransmissionType[] {});
    }

    @Override
    public IChemicalTankHolder getInitialChemicalTanks(IContentsListener listener) {
        ChemicalTankHelper builder = ChemicalTankHelper.forSideWithConfig(this);
        builder.addTank(inputTank = BasicChemicalTank.createModern(100_000L,
                TileEntityProtonAccelerator::isHydrogen, listener));
        return builder.build();
    }

    private static boolean isHydrogen(ChemicalStack stack) {
        return MekanismChemicals.HYDROGEN.is(stack.getChemical());
    }

    @NotNull
    @Override
    protected IEnergyContainerHolder getInitialEnergyContainers(IContentsListener listener) {
        EnergyContainerHelper builder = EnergyContainerHelper.forSideWithConfig(this);
        builder.addContainer(
                energyContainer = BasicEnergyContainer.create(InductionCellTier.ULTIMATE.getMaxEnergy(), listener));
        return builder.build();
    }

    @Override
    public RelativeOffset getRelativeOffset(RelativeSide side) {
        return RELATIVE_OFFSETS.get(side);
    }

    public IChemicalTank getInputTank() {
        return inputTank;
    }

    public IEnergyContainer getEnergyContainer() {
        return energyContainer;
    }

    @Override
    protected boolean onUpdateServer() {
        boolean sendUpdatePacket = super.onUpdateServer();
        if (canFunction()) {
            long maxPowerThisTick = maxPower;
            long energyPerPower = MekanismConfig.general.spsEnergyPerInput.getAsLong();
            if (energyPerPower > 0) {
                maxPowerThisTick = Math.min(maxPowerThisTick, energyContainer.getEnergy() / energyPerPower);
            }
            maxPowerThisTick = Math.min(maxPowerThisTick, inputTank.getStored());

            if (maxPowerThisTick > 0) {
                lastEnergyUsed = maxPowerThisTick * energyPerPower;
                energyContainer.extract(lastEnergyUsed, Action.EXECUTE, AutomationType.INTERNAL);
                inputTank.shrinkStack(maxPowerThisTick, Action.EXECUTE);

                BeamHandler.fire(this, BeamType.PROTON,
                        isBeamDirLeft
                                ? RelativeSide.LEFT.getDirection(getDirection())
                                : RelativeSide.RIGHT.getDirection(getDirection()),
                        maxPowerThisTick,
                        MekanismConfig.general.laserRange.getAsInt(),
                        isBeamDirLeft
                                ? getRelativeOffset(RelativeSide.LEFT).toVec(getDirection())
                                : getRelativeOffset(RelativeSide.RIGHT).toVec(getDirection()));

                lastPower = maxPowerThisTick;
                setActive(true);
            } else {
                lastEnergyUsed = 0;
                lastPower = 0;
                setActive(false);
            }
        }
        return sendUpdatePacket;
    }

    @Override
    public void recalculateUpgrades(Upgrade upgrade) {
        super.recalculateUpgrades(upgrade);
        if (MekALUpgradeUtils.isSpeedModifier(upgrade)) {
            maxPower = MekALUpgradeUtils.calculateExpScaledProcesses(this);
        }
    }

    public long getEnergyUsed() {
        return lastEnergyUsed;
    }

    public long getLastPower() {
        return lastPower;
    }

    public boolean isBeamDirLeft() {
        return isBeamDirLeft;
    }

    @Override
    public void addContainerTrackers(MekanismContainer container) {
        super.addContainerTrackers(container);
        container.track(SyncableLong.create(this::getEnergyUsed, v -> lastEnergyUsed = v));
        container.track(SyncableLong.create(this::getLastPower, v -> lastPower = v));
        container.track(SyncableBoolean.create(this::isBeamDirLeft, v -> isBeamDirLeft = v));
    }

    @Override
    public void nextMode() {
        isBeamDirLeft = !isBeamDirLeft;
    }

    @Override
    public void previousMode() {
        isBeamDirLeft = !isBeamDirLeft;
    }

}
