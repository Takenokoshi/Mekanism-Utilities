package takenokoshi.mekut.common.tile.machine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.function.IntSupplier;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import mekanism.api.AutomationType;
import mekanism.api.IContentsListener;
import mekanism.api.RelativeSide;
import mekanism.api.chemical.BasicChemicalTank;
import mekanism.api.chemical.ChemicalStack;
import mekanism.api.chemical.IChemicalTank;
import mekanism.api.chemical.attribute.ChemicalAttributeValidator;
import mekanism.api.functions.ConstantPredicates;
import mekanism.api.recipes.cache.CachedRecipe;
import mekanism.api.recipes.cache.CachedRecipe.OperationTracker.RecipeError;
import mekanism.api.recipes.inputs.IInputHandler;
import mekanism.api.recipes.inputs.InputHelper;
import mekanism.api.recipes.outputs.IOutputHandler;
import mekanism.client.recipe_viewer.type.IRecipeViewerRecipeType;
import mekanism.common.capabilities.energy.MachineEnergyContainer;
import mekanism.common.capabilities.holder.chemical.ChemicalTankHelper;
import mekanism.common.capabilities.holder.chemical.IChemicalTankHolder;
import mekanism.common.capabilities.holder.energy.EnergyContainerHelper;
import mekanism.common.capabilities.holder.energy.IEnergyContainerHolder;
import mekanism.common.config.MekanismConfig;
import mekanism.common.inventory.container.MekanismContainer;
import mekanism.common.inventory.container.sync.SyncableDouble;
import mekanism.common.inventory.container.sync.SyncableLong;
import mekanism.common.lib.transmitter.TransmissionType;
import mekanism.common.recipe.IMekanismRecipeTypeProvider;
import mekanism.common.recipe.lookup.ISingleRecipeLookupHandler.ChemicalRecipeLookupHandler;
import mekanism.common.recipe.lookup.cache.InputRecipeCache.SingleChemical;
import mekanism.common.tile.component.TileComponentEjector;
import mekanism.common.tile.component.config.ConfigInfo;
import mekanism.common.tile.component.config.DataType;
import mekanism.common.tile.component.config.slot.ChemicalSlotInfo;
import mekanism.common.tile.prefab.TileEntityRecipeMachine;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import takenokoshi.mekal.common.RelativeOffset;
import takenokoshi.mekal.common.tile.interfaces.IBoundingSideConfig;
import takenokoshi.mekal.common.tile.interfaces.IHasGuiSizeOffset;
import takenokoshi.mekut.api.beam.BeamType;
import takenokoshi.mekut.api.beam.IBeamReceptor;
import takenokoshi.mekut.api.recipes.SpallationRecipe;
import takenokoshi.mekut.api.recipes.cache.SpallationCachedRecipe;
import takenokoshi.mekut.api.recipes.outputs.ListChemicalOutputHandler;
import takenokoshi.mekut.client.recipe_viewer.type.MekUtRVRecipeType;
import takenokoshi.mekut.common.BeamHandler;
import takenokoshi.mekut.common.recipe.MekUtRecipeType;

public class TileEntitySpallationMachine extends TileEntityRecipeMachine<SpallationRecipe>
        implements ChemicalRecipeLookupHandler<SpallationRecipe>, IBoundingSideConfig, IBeamReceptor,
        IHasGuiSizeOffset {

    public static final List<RecipeError> TRACKED_ERROR_TYPES = List.of(
            RecipeError.NOT_ENOUGH_ENERGY,
            RecipeError.NOT_ENOUGH_ENERGY_REDUCED_RATE,
            RecipeError.NOT_ENOUGH_INPUT,
            RecipeError.NOT_ENOUGH_OUTPUT_SPACE,
            RecipeError.INPUT_DOESNT_PRODUCE_OUTPUT);
    public static final IntSupplier BASE_LINE = () -> Integer.MAX_VALUE;
    public static final Map<RelativeSide, RelativeOffset> RELATIVE_OFFSETS = new EnumMap<>(RelativeSide.class);
    static {
        RELATIVE_OFFSETS.put(RelativeSide.FRONT, new RelativeOffset(1, 0, 1));
        RELATIVE_OFFSETS.put(RelativeSide.LEFT, new RelativeOffset(0, -1, 1));
        RELATIVE_OFFSETS.put(RelativeSide.RIGHT, new RelativeOffset(0, 1, 1));
        RELATIVE_OFFSETS.put(RelativeSide.BACK, new RelativeOffset(-1, 0, 1));
        RELATIVE_OFFSETS.put(RelativeSide.TOP, new RelativeOffset(0, 0, 2));
        RELATIVE_OFFSETS.put(RelativeSide.BOTTOM, new RelativeOffset(0, 0, 0));
    }

    private IChemicalTank inputTank;
    private List<IChemicalTank> outputTanks;
    private MachineEnergyContainer<?> energyContainer;

    private final IInputHandler<ChemicalStack> inputHandler;
    private final IOutputHandler<List<ChemicalStack>> outputHandler;

    private final double[] lastReceivedProton;
    private double usingProtonThisTick, firedNeutronThisTick;
    private RelativeSide neutronDir = RelativeSide.FRONT;

    private int operationPerTick;
    private long lastEnergyUsed;

    public TileEntitySpallationMachine(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        super(blockProvider, pos, state, TRACKED_ERROR_TYPES);
        ConfigInfo chemicalConfig = configComponent.getConfig(TransmissionType.CHEMICAL);
        chemicalConfig.addSlotInfo(DataType.INPUT, new ChemicalSlotInfo(true, false, inputTank));
        chemicalConfig.addSlotInfo(DataType.OUTPUT, new ChemicalSlotInfo(false, true, outputTanks));
        var tanks = new ArrayList<>(outputTanks);
        tanks.add(inputTank);
        chemicalConfig.addSlotInfo(DataType.INPUT_OUTPUT, new ChemicalSlotInfo(true, true, tanks));
        for (RelativeSide side : RelativeSide.values()) {
            chemicalConfig.setDataType(side != RelativeSide.RIGHT ? DataType.INPUT : DataType.OUTPUT, side);
        }
        chemicalConfig.setCanEject(true);
        chemicalConfig.setEjecting(true);
        configComponent.setupInputConfig(TransmissionType.ENERGY, energyContainer);
        ejectorComponent = new TileComponentEjector(this, () -> 65536L);
        ejectorComponent.setOutputData(configComponent, TransmissionType.CHEMICAL);
        ejectorComponent.setCanChemicalTankEject((type, tank) -> tank != inputTank);
        initializeBoundingConfig();
        inputHandler = InputHelper.getInputHandler(inputTank, RecipeError.NOT_ENOUGH_INPUT);
        outputHandler = new ListChemicalOutputHandler(outputTanks, RecipeError.NOT_ENOUGH_OUTPUT_SPACE);
        lastReceivedProton = new double[RelativeSide.values().length];
    }

    @Override
    protected IChemicalTankHolder getInitialChemicalTanks(IContentsListener listener,
            IContentsListener recipeCacheListener, IContentsListener recipeCacheUnpauseListener) {
        ChemicalTankHelper builder = ChemicalTankHelper.forSideWithConfig(this);
        builder.addTank(inputTank = BasicChemicalTank.createModern(640_000L,
                (stack, type) -> type != AutomationType.EXTERNAL,
                ConstantPredicates.alwaysTrueBi(),
                this::containsRecipe,
                ChemicalAttributeValidator.ALWAYS_ALLOW,
                recipeCacheListener));
        List<IChemicalTank> outputTanks = new ArrayList<>();
        for (int i = 0; i < 9; i++) {
            IChemicalTank tank = builder.addTank(BasicChemicalTank.output(640_000L, recipeCacheUnpauseListener));
            outputTanks.add(tank);
        }
        this.outputTanks = List.copyOf(outputTanks);
        return builder.build();
    }

    @NotNull
    @Override
    protected IEnergyContainerHolder getInitialEnergyContainers(IContentsListener listener,
            IContentsListener recipeCacheListener, IContentsListener recipeCacheUnpauseListener) {
        EnergyContainerHelper builder = EnergyContainerHelper.forSideWithConfig(this);
        builder.addContainer(energyContainer = MachineEnergyContainer.input(this, recipeCacheUnpauseListener));
        return builder.build();
    }

    @Override
    protected boolean onUpdateServer() {
        boolean sendUpdatePacket = super.onUpdateServer();
        usingProtonThisTick = 0.0D;
        for (int i = 0; i < lastReceivedProton.length; i++) {
            if (usingProtonThisTick < lastReceivedProton[i]) {
                usingProtonThisTick = lastReceivedProton[i];
                neutronDir = RelativeSide.fromDirections(getDirection(),
                        RelativeSide.BY_ID.apply(i).getDirection(getDirection()).getOpposite());
            }
        }
        lastEnergyUsed = recipeCacheLookupMonitor.updateAndProcess(energyContainer);
        Arrays.fill(lastReceivedProton, 0.0D);
        return sendUpdatePacket;
    }

    @Override
    public @NotNull IMekanismRecipeTypeProvider<?, SpallationRecipe, SingleChemical<SpallationRecipe>> getRecipeType() {
        return MekUtRecipeType.SPALLATION;
    }

    @Override
    public @NotNull CachedRecipe<SpallationRecipe> createNewCachedRecipe(@NotNull SpallationRecipe recipe,
            int cacheIndex) {
        return SpallationCachedRecipe
                .create(recipe, recheckAllRecipeErrors,
                        inputHandler, this::getUsingProtonThisTick, outputHandler, this::fireNeutron)
                .setErrorsChanged(this::onErrorsChanged)
                .setCanHolderFunction(this::canFunction)
                .setActive(this::setActive)
                .setEnergyRequirements(energyContainer::getEnergyPerTick, energyContainer)
                .setOnFinish(this::markForSave)
                .setBaselineMaxOperations(BASE_LINE);
    }

    public double getUsingProtonThisTick() {
        return usingProtonThisTick;
    }

    public double getFiredNeutronThisTick() {
        return firedNeutronThisTick;
    }

    private void fireNeutron(double toFire) {
        firedNeutronThisTick = toFire;
        BeamHandler.fire(this, BeamType.NEUTRON, neutronDir.getDirection(getDirection()), toFire,
                MekanismConfig.general.laserRange.getAsInt(), getRelativeOffset(neutronDir).toVec(getDirection()));
    }

    @Override
    public @Nullable SpallationRecipe getRecipe(int cacheIndex) {
        return findFirstRecipe(inputHandler);
    }

    @Override
    public RelativeOffset getRelativeOffset(RelativeSide side) {
        return RELATIVE_OFFSETS.get(side);
    }

    public IChemicalTank getInputTank() {
        return inputTank;
    }

    public List<IChemicalTank> getOutputTanks() {
        return outputTanks;
    }

    @Override
    public void receiveBeam(BeamType type, double power, Direction from) {
        if (type == BeamType.PROTON && from != null) {
            lastReceivedProton[RelativeSide.fromDirections(getDirection(), from).ordinal()] += power;
        }
    }

    public MachineEnergyContainer<?> getEnergyContainer() {
        return energyContainer;
    }

    public int getOperationPerTick() {
        return operationPerTick;
    }

    public long getEnergyUsed() {
        return lastEnergyUsed;
    }

    @Override
    public void addContainerTrackers(MekanismContainer container) {
        super.addContainerTrackers(container);
        container.track(SyncableLong.create(this::getEnergyUsed, v -> lastEnergyUsed = v));
        container.track(SyncableDouble.create(this::getUsingProtonThisTick, v -> usingProtonThisTick = v));
        container.track(SyncableDouble.create(this::getFiredNeutronThisTick, v -> firedNeutronThisTick = v));
    }

    @Override
    public IRecipeViewerRecipeType<SpallationRecipe> recipeViewerType() {
        return MekUtRVRecipeType.SPALLATION;
    }

    @Override
    public int getExtraWidth() {
        return 80;
    }

}
