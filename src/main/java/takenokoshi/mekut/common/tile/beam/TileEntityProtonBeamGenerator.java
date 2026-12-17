package takenokoshi.mekut.common.tile.beam;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import mekanism.api.Action;
import mekanism.api.AutomationType;
import mekanism.api.IContentsListener;
import mekanism.api.Upgrade;
import mekanism.api.chemical.BasicChemicalTank;
import mekanism.api.chemical.IChemicalTank;
import mekanism.common.capabilities.energy.MachineEnergyContainer;
import mekanism.common.capabilities.holder.chemical.ChemicalTankHelper;
import mekanism.common.capabilities.holder.chemical.IChemicalTankHolder;
import mekanism.common.capabilities.holder.energy.EnergyContainerHelper;
import mekanism.common.capabilities.holder.energy.IEnergyContainerHolder;
import mekanism.common.config.MekanismConfig;
import mekanism.common.inventory.container.MekanismContainer;
import mekanism.common.inventory.container.sync.SyncableLong;
import mekanism.common.lib.transmitter.TransmissionType;
import mekanism.common.registries.MekanismChemicals;
import mekanism.common.tile.component.TileComponentEjector;
import mekanism.common.tile.prefab.TileEntityConfigurableMachine;
import mekanism.common.util.MekanismUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.Vec3i;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import takenokoshi.mekal.common.util.MekALUpgradeUtils;
import takenokoshi.mekut.api.beam.BeamType;
import takenokoshi.mekut.common.BeamHandler;

public class TileEntityProtonBeamGenerator extends TileEntityConfigurableMachine {

    private IChemicalTank tank;
    private MachineEnergyContainer<?> energyContainer;

    private long lastEnergyUsage;

    private int maxPowor = 1;

    public TileEntityProtonBeamGenerator(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        super(blockProvider, pos, state);
        configComponent.setupInputConfig(TransmissionType.CHEMICAL, tank);
        configComponent.setupInputConfig(TransmissionType.ENERGY, energyContainer);
        ejectorComponent = new TileComponentEjector(this);
    }

    @Override
    public @Nullable IChemicalTankHolder getInitialChemicalTanks(IContentsListener listener) {
        ChemicalTankHelper builder = ChemicalTankHelper.forSideWithConfig(this);
        builder.addTank(tank = BasicChemicalTank.createModern(10_000L,
                stack -> MekanismChemicals.HYDROGEN.is(stack.getChemical()), listener));
        return builder.build();
    }

    @NotNull
    @Override
    protected IEnergyContainerHolder getInitialEnergyContainers(IContentsListener listener) {
        EnergyContainerHelper builder = EnergyContainerHelper.forSideWithConfig(this);
        builder.addContainer(energyContainer = MachineEnergyContainer.input(this, listener));
        return builder.build();
    }

    @Override
    public void recalculateUpgrades(Upgrade upgrade) {
        super.recalculateUpgrades(upgrade);
        if (MekALUpgradeUtils.isSpeedModifier(upgrade)) {
            maxPowor = MekanismUtils.getOperationsPerTick(this, 1, 1);
        }
    }

    public IChemicalTank getTank() {
        return tank;
    }

    public MachineEnergyContainer<?> getEnergyContainer() {
        return energyContainer;
    }

    public long getEnergyUsage() {
        return lastEnergyUsage;
    }

    @Override
    public void addContainerTrackers(MekanismContainer container) {
        super.addContainerTrackers(container);
        container.track(SyncableLong.create(this::getEnergyUsage, v -> lastEnergyUsage = v));
    }

    @Override
    protected boolean onUpdateServer() {
        boolean sendUpdatePacket = super.onUpdateServer();
        int maxPowerThisTick = (int) Math.min(maxPowor,
                Math.min(energyContainer.getEnergy() / energyContainer.getEnergyPerTick(), tank.getStored()));
        if (maxPowerThisTick == 0) {
            lastEnergyUsage = 0L;
            setActive(false);
        } else {
            tank.shrinkStack(maxPowerThisTick, Action.EXECUTE);
            lastEnergyUsage = maxPowerThisTick * energyContainer.getEnergyPerTick();
            energyContainer.extract(lastEnergyUsage, Action.EXECUTE, AutomationType.INTERNAL);
            BeamHandler.fire(this, BeamType.PROTON, getDirection(), maxPowerThisTick,
                    MekanismConfig.general.laserRange.get(), Vec3i.ZERO);
        }
        return sendUpdatePacket;
    }

}
