package takenokoshi.mekal.common.tile.machine;

import java.util.List;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import mekanism.api.IContentsListener;
import mekanism.api.RelativeSide;
import mekanism.api.Upgrade;
import mekanism.api.chemical.BasicChemicalTank;
import mekanism.api.chemical.ChemicalStack;
import mekanism.api.chemical.IChemicalTank;
import mekanism.api.fluid.IExtendedFluidTank;
import mekanism.api.inventory.IInventorySlot;
import mekanism.api.recipes.cache.CachedRecipe;
import mekanism.api.recipes.cache.CachedRecipe.OperationTracker.RecipeError;
import mekanism.api.recipes.inputs.IInputHandler;
import mekanism.api.recipes.inputs.InputHelper;
import mekanism.api.recipes.outputs.IOutputHandler;
import mekanism.common.capabilities.energy.MachineEnergyContainer;
import mekanism.common.capabilities.fluid.BasicFluidTank;
import mekanism.common.capabilities.holder.chemical.ChemicalTankHelper;
import mekanism.common.capabilities.holder.chemical.IChemicalTankHolder;
import mekanism.common.capabilities.holder.energy.EnergyContainerHelper;
import mekanism.common.capabilities.holder.energy.IEnergyContainerHolder;
import mekanism.common.capabilities.holder.fluid.FluidTankHelper;
import mekanism.common.capabilities.holder.fluid.IFluidTankHolder;
import mekanism.common.capabilities.holder.slot.IInventorySlotHolder;
import mekanism.common.capabilities.holder.slot.InventorySlotHelper;
import mekanism.common.inventory.container.MekanismContainer;
import mekanism.common.inventory.container.slot.ContainerSlotType;
import mekanism.common.inventory.container.slot.SlotOverlay;
import mekanism.common.inventory.container.sync.SyncableLong;
import mekanism.common.inventory.slot.EnergyInventorySlot;
import mekanism.common.inventory.slot.FluidInventorySlot;
import mekanism.common.inventory.slot.OutputInventorySlot;
import mekanism.common.inventory.slot.chemical.ChemicalInventorySlot;
import mekanism.common.lib.transmitter.TransmissionType;
import mekanism.common.recipe.lookup.IDoubleRecipeLookupHandler.FluidChemicalRecipeLookupHandler;
import mekanism.common.tile.component.TileComponentEjector;
import mekanism.common.tile.component.config.ConfigInfo;
import mekanism.common.tile.component.config.DataType;
import mekanism.common.tile.component.config.slot.ChemicalSlotInfo;
import mekanism.common.tile.component.config.slot.InventorySlotInfo;
import mekanism.common.tile.prefab.TileEntityRecipeMachine;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.fluids.FluidStack;
import takenokoshi.mekal.api.recipes.FluidChemicalToDoubleChemicalRecipe;
import takenokoshi.mekal.api.recipes.cache.MekALRecipeErrors;
import takenokoshi.mekal.api.recipes.cache.MekALTwoInputCachedRecipe;
import takenokoshi.mekal.api.recipes.outputs.DoubleChemicalRecipeOutput;
import takenokoshi.mekal.api.recipes.outputs.MekALOutputHelper;
import takenokoshi.mekal.common.util.MekALChemicalTankUtils;
import takenokoshi.mekal.common.util.MekALUpgradeUtils;

public abstract class TileEntityFluidChemicalToDoubleChemicalMachine
        extends TileEntityRecipeMachine<FluidChemicalToDoubleChemicalRecipe>
        implements FluidChemicalRecipeLookupHandler<FluidChemicalToDoubleChemicalRecipe> {

    protected static final List<RecipeError> TRACKED_ERROR_TYPES = List.of(
            RecipeError.NOT_ENOUGH_ENERGY,
            MekALRecipeErrors.NOT_ENOUGH_FLUID_INPUT,
            MekALRecipeErrors.NOT_ENOUGH_CHEMICAL_INPUT,
            MekALRecipeErrors.NOT_ENOUGH_MAIN_OUTPUT_SPACE,
            MekALRecipeErrors.NOT_ENOUGH_SECONDARY_OUTPUT_SPACE,
            RecipeError.INPUT_DOESNT_PRODUCE_OUTPUT);

    protected IExtendedFluidTank inputFluidTank;
    protected IChemicalTank inputChemicalTank, mainOutputTank, secondaryOutputTank;
    protected MachineEnergyContainer<?> energyContainer;
    protected FluidInventorySlot fluidSlot;
    protected OutputInventorySlot bucketSlot;
    protected ChemicalInventorySlot chemicalInputSlot, outputSlot, secondaryOutputSlot;
    protected EnergyInventorySlot energySlot;
    protected final IInputHandler<FluidStack> fluidInputHandler;
    protected final IInputHandler<ChemicalStack> chemicalInputHandler;
    protected final IOutputHandler<DoubleChemicalRecipeOutput> outputHandler;

    protected int operationsPerTick;
    protected long lastEnergyUsed;

    protected TileEntityFluidChemicalToDoubleChemicalMachine(
            Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        super(blockProvider, pos, state, TRACKED_ERROR_TYPES);
        configComponent.setupInputConfig(TransmissionType.FLUID, inputFluidTank);
        ConfigInfo chemicalConfig = configComponent.getConfig(TransmissionType.CHEMICAL);
        chemicalConfig.addSlotInfo(DataType.INPUT, new ChemicalSlotInfo(true, false, List.of(inputChemicalTank)));
        chemicalConfig.addSlotInfo(DataType.OUTPUT_1, new ChemicalSlotInfo(false, true, List.of(mainOutputTank)));
        chemicalConfig.addSlotInfo(DataType.OUTPUT_2, new ChemicalSlotInfo(false, true, List.of(secondaryOutputTank)));
        chemicalConfig.addSlotInfo(DataType.INPUT_OUTPUT,
                new ChemicalSlotInfo(true, true, List.of(inputChemicalTank, mainOutputTank, secondaryOutputTank)));
        for (RelativeSide side : RelativeSide.values()) {
            if (side == RelativeSide.RIGHT || side == RelativeSide.BOTTOM) {
                continue;
            }
            chemicalConfig.setDataType(DataType.INPUT, side);
        }
        chemicalConfig.setDataType(DataType.OUTPUT_1, RelativeSide.RIGHT);
        chemicalConfig.setDataType(DataType.OUTPUT_2, RelativeSide.BOTTOM);
        chemicalConfig.setCanEject(true);
        chemicalConfig.setEjecting(true);
        ConfigInfo itemConfig = configComponent.getConfig(TransmissionType.ITEM);
        itemConfig.addSlotInfo(DataType.INPUT_1, new InventorySlotInfo(true, true, List.of(fluidSlot, bucketSlot)));
        itemConfig.addSlotInfo(DataType.INPUT_2, new InventorySlotInfo(true, true, List.of(chemicalInputSlot)));
        itemConfig.addSlotInfo(DataType.OUTPUT_1, new InventorySlotInfo(true, true, List.of(outputSlot)));
        itemConfig.addSlotInfo(DataType.OUTPUT_2, new InventorySlotInfo(true, true, List.of(secondaryOutputSlot)));
        itemConfig.addSlotInfo(DataType.INPUT_OUTPUT, new InventorySlotInfo(true, true, List.of(new IInventorySlot[] {
                fluidSlot, bucketSlot, chemicalInputSlot, outputSlot, secondaryOutputSlot,
        })));
        itemConfig.addSlotInfo(DataType.ENERGY, new InventorySlotInfo(true, true, List.of(energySlot)));
        itemConfig.setDataType(DataType.INPUT_1, RelativeSide.FRONT);
        itemConfig.setDataType(DataType.INPUT_1, RelativeSide.LEFT);
        itemConfig.setDataType(DataType.INPUT_2, RelativeSide.TOP);
        itemConfig.setDataType(DataType.OUTPUT_1, RelativeSide.RIGHT);
        itemConfig.setDataType(DataType.OUTPUT_2, RelativeSide.BOTTOM);
        itemConfig.setDataType(DataType.ENERGY, RelativeSide.BACK);
        itemConfig.setCanEject(true);
        itemConfig.setEjecting(false);
        configComponent.setupInputConfig(TransmissionType.ENERGY, energyContainer);
        ejectorComponent = new TileComponentEjector(this, () -> Long.MAX_VALUE)
                .setOutputData(configComponent, TransmissionType.CHEMICAL, TransmissionType.ITEM)
                .setCanChemicalTankEject((type, tank) -> tank != inputChemicalTank);
        this.fluidInputHandler = InputHelper.getInputHandler(
                inputFluidTank, MekALRecipeErrors.NOT_ENOUGH_FLUID_INPUT);
        this.chemicalInputHandler = InputHelper.getInputHandler(
                inputChemicalTank, MekALRecipeErrors.NOT_ENOUGH_CHEMICAL_INPUT);
        this.outputHandler = MekALOutputHelper.getOutputHandler(
                mainOutputTank, MekALRecipeErrors.NOT_ENOUGH_MAIN_OUTPUT_SPACE,
                secondaryOutputTank, MekALRecipeErrors.NOT_ENOUGH_SECONDARY_OUTPUT_SPACE);
        operationsPerTick = getBaseOperationsPerTick();
    }

    @Override
    protected IChemicalTankHolder getInitialChemicalTanks(IContentsListener listener,
            IContentsListener recipeCacheListener, IContentsListener recipeCacheUnpauseListener) {
        ChemicalTankHelper builder = ChemicalTankHelper.forSideWithConfig(this);
        builder.addTank(inputChemicalTank = MekALChemicalTankUtils.createInputTank(
                isRadioactiveInputEnabled(),
                getInitialChemicalTankCapacity(),
                stack -> containsRecipeBA(inputFluidTank.getFluid(), stack),
                this::containsRecipeB,
                recipeCacheListener));
        builder.addTank(mainOutputTank = BasicChemicalTank.output(
                getInitialChemicalTankCapacity(),
                recipeCacheUnpauseListener));
        builder.addTank(secondaryOutputTank = BasicChemicalTank.output(
                getInitialChemicalTankCapacity(),
                recipeCacheUnpauseListener));
        return builder.build();
    }

    protected boolean isRadioactiveInputEnabled() {
        return true;
    }

    protected long getInitialChemicalTankCapacity() {
        return 10_000L;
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
    protected @Nullable IFluidTankHolder getInitialFluidTanks(IContentsListener listener,
            IContentsListener recipeCacheListener, IContentsListener recipeCacheUnpauseListener) {
        FluidTankHelper builder = FluidTankHelper.forSideWithConfig(this);
        builder.addTank(inputFluidTank = BasicFluidTank.input(
                getInitialFluidTankCapacity(),
                stack -> containsRecipeAB(stack, inputChemicalTank.getStack()),
                this::containsRecipeA,
                recipeCacheListener));
        return builder.build();
    }

    protected int getInitialFluidTankCapacity() {
        return 10_000;
    }

    @Override
    protected IInventorySlotHolder getInitialInventory(IContentsListener listener,
            IContentsListener recipeCacheListener, IContentsListener recipeCacheUnpauseListener) {
        InventorySlotHelper builder = InventorySlotHelper.forSideWithConfig(this);
        builder.addSlot(fluidSlot = FluidInventorySlot.fill(
                inputFluidTank,
                listener, 180, 71));
        builder.addSlot(bucketSlot = OutputInventorySlot.at(
                listener, 180, 102));
        builder.addSlot(chemicalInputSlot = ChemicalInventorySlot.fillOrConvert(
                inputChemicalTank, this::getLevel,
                listener, 49, 56));
        builder.addSlot(outputSlot = ChemicalInventorySlot.drain(
                mainOutputTank,
                listener, 152, 36));
        builder.addSlot(secondaryOutputSlot = ChemicalInventorySlot.drain(
                secondaryOutputTank,
                listener, 152, 56));
        builder.addSlot(energySlot = EnergyInventorySlot.fillOrConvert(
                energyContainer, this::getLevel,
                listener, 152, 14));

        chemicalInputSlot.setSlotOverlay(SlotOverlay.PLUS);
        outputSlot.setSlotOverlay(SlotOverlay.MINUS);
        secondaryOutputSlot.setSlotOverlay(SlotOverlay.MINUS);
        fluidSlot.setSlotType(ContainerSlotType.INPUT);
        return builder.build();
    }

    @Override
    protected boolean onUpdateServer() {
        boolean sendUpdatePacket = super.onUpdateServer();
        fluidSlot.fillTank(bucketSlot);
        chemicalInputSlot.fillTankOrConvert();
        outputSlot.drainTank();
        secondaryOutputSlot.drainTank();
        energySlot.fillContainerOrConvert();
        lastEnergyUsed = recipeCacheLookupMonitor.updateAndProcess(energyContainer);
        return sendUpdatePacket;
    }

    @Override
    public @NotNull CachedRecipe<FluidChemicalToDoubleChemicalRecipe> createNewCachedRecipe(
            @NotNull FluidChemicalToDoubleChemicalRecipe recipe, int arg1) {
        return MekALTwoInputCachedRecipe
                .fluidChemicalToDoubleChemical(recipe, recheckAllRecipeErrors, fluidInputHandler, chemicalInputHandler,
                        outputHandler)
                .setErrorsChanged(this::onErrorsChanged)
                .setCanHolderFunction(this::canFunction)
                .setActive(this::setActive)
                .setEnergyRequirements(energyContainer::getEnergyPerTick, energyContainer)
                .setOnFinish(this::markForSave)
                .setBaselineMaxOperations(this::getOperationsPerTick);
    }

    @Override
    public @Nullable FluidChemicalToDoubleChemicalRecipe getRecipe(int arg0) {
        return findFirstRecipe(fluidInputHandler, chemicalInputHandler);
    }

    public int getOperationsPerTick() {
        return operationsPerTick;
    }

    public MachineEnergyContainer<?> getEnergyContainer() {
        return energyContainer;
    }

    public long getEnergyUsed() {
        return lastEnergyUsed;
    }

    @Override
    public void recalculateUpgrades(Upgrade upgrade) {
        super.recalculateUpgrades(upgrade);
        if (MekALUpgradeUtils.isSpeedModifier(upgrade)) {
            operationsPerTick = MekALUpgradeUtils.calculateExpScaledProcesses(this, getBaseOperationsPerTick());
        }
    }

    public IExtendedFluidTank getInputFluidTank() {
        return inputFluidTank;
    }

    public IChemicalTank getInputChemicalTank() {
        return inputChemicalTank;
    }

    public IChemicalTank getMainOutputTank() {
        return mainOutputTank;
    }

    public IChemicalTank getSecondaryOutputTank() {
        return secondaryOutputTank;
    }

    protected int getBaseOperationsPerTick() {
        return 1;
    }

    @Override
    public void addContainerTrackers(MekanismContainer container) {
        super.addContainerTrackers(container);
        container.track(SyncableLong.create(this::getEnergyUsed, v -> lastEnergyUsed = v));
    }

}
