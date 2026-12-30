package takenokoshi.mekut.common.tile.machine;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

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
import mekanism.api.math.MathUtils;
import mekanism.api.recipes.cache.CachedRecipe;
import mekanism.api.recipes.cache.OneInputCachedRecipe;
import mekanism.api.recipes.cache.CachedRecipe.OperationTracker.RecipeError;
import mekanism.api.recipes.inputs.IInputHandler;
import mekanism.api.recipes.inputs.InputHelper;
import mekanism.api.recipes.outputs.IOutputHandler;
import mekanism.api.recipes.outputs.OutputHelper;
import mekanism.client.recipe_viewer.type.IRecipeViewerRecipeType;
import mekanism.common.capabilities.energy.MachineEnergyContainer;
import mekanism.common.capabilities.holder.chemical.ChemicalTankHelper;
import mekanism.common.capabilities.holder.chemical.IChemicalTankHolder;
import mekanism.common.capabilities.holder.energy.EnergyContainerHelper;
import mekanism.common.capabilities.holder.energy.IEnergyContainerHolder;
import mekanism.common.capabilities.holder.slot.IInventorySlotHolder;
import mekanism.common.capabilities.holder.slot.InventorySlotHelper;
import mekanism.common.inventory.container.MekanismContainer;
import mekanism.common.inventory.container.slot.ContainerSlotType;
import mekanism.common.inventory.container.slot.SlotOverlay;
import mekanism.common.inventory.container.sync.SyncableDouble;
import mekanism.common.inventory.container.sync.SyncableLong;
import mekanism.common.inventory.slot.EnergyInventorySlot;
import mekanism.common.inventory.slot.chemical.ChemicalInventorySlot;
import mekanism.common.lib.transmitter.TransmissionType;
import mekanism.common.recipe.IMekanismRecipeTypeProvider;
import mekanism.common.recipe.lookup.ISingleRecipeLookupHandler.ChemicalRecipeLookupHandler;
import mekanism.common.recipe.lookup.cache.InputRecipeCache.SingleChemical;
import mekanism.common.tile.component.TileComponentEjector;
import mekanism.common.tile.prefab.TileEntityRecipeMachine;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import takenokoshi.mekal.common.RelativeOffset;
import takenokoshi.mekal.common.tile.interfaces.IBoundingSideConfig;
import takenokoshi.mekut.api.beam.BeamType;
import takenokoshi.mekut.api.beam.IBeamReceptor;
import takenokoshi.mekut.api.recipes.NeutronIrradiationRecipe;
import takenokoshi.mekut.client.recipe_viewer.type.MekUtRVRecipeType;
import takenokoshi.mekut.common.recipe.MekUtRecipeType;

public class TileEntityNeutronIrradiator extends TileEntityRecipeMachine<NeutronIrradiationRecipe>
        implements ChemicalRecipeLookupHandler<NeutronIrradiationRecipe>, IBoundingSideConfig, IBeamReceptor {

    public static final List<RecipeError> TRACKED_ERROR_TYPES = List.of(
            RecipeError.NOT_ENOUGH_ENERGY,
            RecipeError.NOT_ENOUGH_ENERGY_REDUCED_RATE,
            RecipeError.NOT_ENOUGH_INPUT,
            RecipeError.NOT_ENOUGH_OUTPUT_SPACE,
            RecipeError.INPUT_DOESNT_PRODUCE_OUTPUT);
    public static final Map<RelativeSide, RelativeOffset> RELATIVE_OFFSETS = new EnumMap<>(RelativeSide.class);
    static {
        RELATIVE_OFFSETS.put(RelativeSide.FRONT, new RelativeOffset(1, 0, 1));
        RELATIVE_OFFSETS.put(RelativeSide.LEFT, new RelativeOffset(0, -1, 1));
        RELATIVE_OFFSETS.put(RelativeSide.RIGHT, new RelativeOffset(0, 1, 1));
        RELATIVE_OFFSETS.put(RelativeSide.BACK, new RelativeOffset(-1, 0, 1));
        RELATIVE_OFFSETS.put(RelativeSide.TOP, new RelativeOffset(0, 0, 2));
        RELATIVE_OFFSETS.put(RelativeSide.BOTTOM, new RelativeOffset(0, 0, 0));
    }

    private double recievedNeutron, usedNeutronThisTick;
    private long clientEnergyUsed = 0L;

    private IChemicalTank inputTank, outputTank;
    private MachineEnergyContainer<?> energyContainer;

    private ChemicalInventorySlot inputSlot, outputSlot;
    private EnergyInventorySlot energySlot;

    private final IInputHandler<ChemicalStack> inputHandler;
    private final IOutputHandler<ChemicalStack> outputHandler;

    public TileEntityNeutronIrradiator(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        super(blockProvider, pos, state, TRACKED_ERROR_TYPES);
        configComponent.setupItemIOConfig(inputSlot, outputSlot, energySlot);
        configComponent.setupIOConfig(TransmissionType.CHEMICAL, inputTank, outputTank, RelativeSide.FRONT, false,
                true);
        configComponent.setupInputConfig(TransmissionType.ENERGY, energyContainer);

        ejectorComponent = new TileComponentEjector(this, () -> 65536L);
        ejectorComponent.setOutputData(configComponent, TransmissionType.ITEM, TransmissionType.CHEMICAL)
                .setCanChemicalTankEject((type, tank) -> tank != inputTank);

        inputHandler = InputHelper.getInputHandler(inputTank, RecipeError.NOT_ENOUGH_INPUT);
        outputHandler = OutputHelper.getOutputHandler(outputTank, RecipeError.NOT_ENOUGH_OUTPUT_SPACE);
        initializeBoundingConfig();
    }

    @Override
    protected @Nullable IChemicalTankHolder getInitialChemicalTanks(IContentsListener listener,
            IContentsListener recipeCacheListener, IContentsListener recipeCacheUnpauseListener) {
        ChemicalTankHelper builder = ChemicalTankHelper.forSideWithConfig(this);
        builder.addTank(inputTank = BasicChemicalTank.createModern(640_000L,
                (stack, type) -> type != AutomationType.EXTERNAL,
                ConstantPredicates.alwaysTrueBi(),
                this::containsRecipe,
                ChemicalAttributeValidator.ALWAYS_ALLOW,
                recipeCacheListener));
        builder.addTank(outputTank = BasicChemicalTank.output(640_000L, recipeCacheListener));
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

    @NotNull
    @Override
    protected IInventorySlotHolder getInitialInventory(IContentsListener listener,
            IContentsListener recipeCacheListener, IContentsListener recipeCacheUnpauseListener) {
        InventorySlotHelper builder = InventorySlotHelper.forSideWithConfig(this);
        builder.addSlot(inputSlot = ChemicalInventorySlot.fill(inputTank, listener, 5, 56));
        builder.addSlot(outputSlot = ChemicalInventorySlot.drain(outputTank, listener, 155, 56));
        builder.addSlot(
                energySlot = EnergyInventorySlot.fillOrConvert(energyContainer, this::getLevel, listener, 155, 14));
        inputSlot.setSlotType(ContainerSlotType.INPUT);
        inputSlot.setSlotOverlay(SlotOverlay.MINUS);
        outputSlot.setSlotType(ContainerSlotType.OUTPUT);
        outputSlot.setSlotOverlay(SlotOverlay.PLUS);
        return builder.build();
    }

    @Override
    protected boolean onUpdateServer() {
        boolean sendUpdatePacket = super.onUpdateServer();
        energySlot.fillContainerOrConvert();
        inputSlot.fillTank();
        outputSlot.drainTank();
        clientEnergyUsed = recipeCacheLookupMonitor.updateAndProcess(energyContainer);
        usedNeutronThisTick = recievedNeutron;
        recievedNeutron = 0.0D;
        return sendUpdatePacket;
    }

    @Override
    public @NotNull IMekanismRecipeTypeProvider<?, NeutronIrradiationRecipe, SingleChemical<NeutronIrradiationRecipe>> getRecipeType() {
        return MekUtRecipeType.NEUTRON_IRRADIATION;
    }

    @Override
    public @NotNull CachedRecipe<NeutronIrradiationRecipe> createNewCachedRecipe(
            @NotNull NeutronIrradiationRecipe recipe,
            int arg1) {
        return OneInputCachedRecipe.chemicalToChemical(recipe, recheckAllRecipeErrors, inputHandler, outputHandler)
                .setErrorsChanged(this::onErrorsChanged)
                .setCanHolderFunction(this::canFunction)
                .setActive(this::setActive)
                .setEnergyRequirements(energyContainer::getEnergyPerTick, energyContainer)
                .setOnFinish(this::markForSave)
                .setBaselineMaxOperations(this::getOperationPerTick);
    }

    @Override
    public @Nullable NeutronIrradiationRecipe getRecipe(int arg0) {
        return findFirstRecipe(inputHandler);
    }

    @Override
    public RelativeOffset getRelativeOffset(RelativeSide side) {
        return RELATIVE_OFFSETS.get(side);
    }

    @Override
    public void receiveBeam(BeamType type, double power, Direction from) {
        if (type == BeamType.NEUTRON) {
            recievedNeutron += power;
        }
    }

    private int getOperationPerTick() {
        return MathUtils.clampToInt(recievedNeutron / 10.0D);
    }

    public long getEnergyUsed() {
        return clientEnergyUsed;
    }

    public IChemicalTank getInputTank() {
        return inputTank;
    }

    public IChemicalTank getOutputTank() {
        return outputTank;
    }

    public MachineEnergyContainer<?> getEnergyContainer() {
        return energyContainer;
    }

    public double getUsedNeutronThisTick() {
        return usedNeutronThisTick;
    }

    @Override
    public void addContainerTrackers(MekanismContainer container) {
        super.addContainerTrackers(container);
        container.track(SyncableLong.create(this::getEnergyUsed, value -> clientEnergyUsed = value));
        container.track(SyncableDouble.create(this::getUsedNeutronThisTick, v -> usedNeutronThisTick = v));
    }

    @Override
    public @Nullable IRecipeViewerRecipeType<NeutronIrradiationRecipe> recipeViewerType() {
        return MekUtRVRecipeType.NEUTRON_IRRADIATION;
    }

}
