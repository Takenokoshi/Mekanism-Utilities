package takenokoshi.mekut.common.tile.machine;

import java.util.List;
import java.util.function.Predicate;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import mekanism.api.IContentsListener;
import mekanism.api.RelativeSide;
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
import mekanism.common.inventory.container.sync.SyncableLong;
import mekanism.common.inventory.slot.EnergyInventorySlot;
import mekanism.common.lib.transmitter.TransmissionType;
import mekanism.common.tile.component.TileComponentEjector;
import mekanism.common.tile.prefab.TileEntityProgressMachine;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.fluids.FluidStack;
import takenokoshi.mekal.api.recipes.cache.MekALRecipeErrors;
import takenokoshi.mekal.common.capabilities.energy.AdvancedUsageEnergyContainer;
import takenokoshi.mekal.common.tile.component.ConfigComponentUtils;
import takenokoshi.mekal.common.tile.interfaces.IHasGuiSizeOffset;
import takenokoshi.mekal.common.util.MekALChemicalTankUtils;
import takenokoshi.mekut.api.recipes.CompositeInputToUniversalOutputRecipe;
import takenokoshi.mekut.api.recipes.cache.CompositeInputCachedRecipe;
import takenokoshi.mekut.api.recipes.inputs.ListItemInputHandler;
import takenokoshi.mekut.api.recipes.outputs.UniversalOutput;
import takenokoshi.mekut.api.recipes.outputs.UniversalOutputHandler;
import takenokoshi.mekut.common.inventory.slot.ExpandedInputInventorySlot;
import takenokoshi.mekut.common.inventory.slot.ExpandedOutputInventorySlot;
import takenokoshi.mekut.common.recipe.lookup.CompositeInputRecipeLookupHandler;

public abstract class TileEntityCompositeInputToUniversalOutputMachine
        extends TileEntityProgressMachine<CompositeInputToUniversalOutputRecipe>
        implements CompositeInputRecipeLookupHandler<CompositeInputToUniversalOutputRecipe>, IHasGuiSizeOffset {

    public static final int BASE_TICKS_REQUIRED = 200;
    public static final List<RecipeError> TRACKED_ERROR_TYPES = List.of(
            RecipeError.NOT_ENOUGH_ENERGY,
            MekALRecipeErrors.NOT_ENOUGH_ITEM_INPUT,
            MekALRecipeErrors.NOT_ENOUGH_FLUID_INPUT,
            MekALRecipeErrors.NOT_ENOUGH_CHEMICAL_INPUT,
            RecipeError.NOT_ENOUGH_OUTPUT_SPACE);

    protected IInventorySlot[] inputSlots;
    protected IInventorySlot catalystSlot;
    protected IExtendedFluidTank inputFluidTank;
    protected IChemicalTank inputChemicalTank;
    protected IInventorySlot outputSlot;
    protected IExtendedFluidTank outputFluidTank;
    protected IChemicalTank outputChemicalTank;
    protected AdvancedUsageEnergyContainer<?> energyContainer;
    protected EnergyInventorySlot energySlot;

    protected ListItemInputHandler itemInputHandler;
    protected IInputHandler<ItemStack> catalystHandler;
    protected IInputHandler<FluidStack> fluidInputHandler;
    protected IInputHandler<ChemicalStack> chemicalInputHandler;
    protected IOutputHandler<UniversalOutput> outputHandler;

    protected long lastEnergyUsed;

    protected TileEntityCompositeInputToUniversalOutputMachine(Holder<Block> blockProvider, BlockPos pos,
            BlockState state, int baseTicksRequired) {
        super(blockProvider, pos, state, TRACKED_ERROR_TYPES, baseTicksRequired);
        ConfigComponentUtils.setupItemIOExtraConfig(
                configComponent, List.of(inputSlots), List.of(outputSlot),
                catalystSlot, energySlot, false);
        configComponent.setupIOConfig(TransmissionType.FLUID, inputFluidTank, outputFluidTank, RelativeSide.RIGHT);
        configComponent.setupIOConfig(TransmissionType.CHEMICAL, inputChemicalTank, outputChemicalTank,
                RelativeSide.RIGHT);
        configComponent.setupInputConfig(TransmissionType.ENERGY, energyContainer);
        ejectorComponent = new TileComponentEjector(this).setOutputData(configComponent, TransmissionType.ITEM,
                TransmissionType.FLUID, TransmissionType.ENERGY);
        itemInputHandler = new ListItemInputHandler(List.of(inputSlots), MekALRecipeErrors.NOT_ENOUGH_ITEM_INPUT);
        catalystHandler = InputHelper.getInputHandler(catalystSlot, RecipeError.NOT_ENOUGH_LEFT_INPUT);
        fluidInputHandler = InputHelper.getInputHandler(inputFluidTank, MekALRecipeErrors.NOT_ENOUGH_FLUID_INPUT);
        chemicalInputHandler = InputHelper.getInputHandler(inputChemicalTank,
                MekALRecipeErrors.NOT_ENOUGH_CHEMICAL_INPUT);
        outputHandler = new UniversalOutputHandler(
                outputSlot, RecipeError.NOT_ENOUGH_OUTPUT_SPACE,
                outputFluidTank, RecipeError.NOT_ENOUGH_OUTPUT_SPACE,
                outputChemicalTank, RecipeError.NOT_ENOUGH_OUTPUT_SPACE);
    }

    protected TileEntityCompositeInputToUniversalOutputMachine(Holder<Block> blockProvider, BlockPos pos,
            BlockState state) {
        this(blockProvider, pos, state, BASE_TICKS_REQUIRED);
    }

    @NotNull
    @Override
    protected IChemicalTankHolder getInitialChemicalTanks(IContentsListener listener,
            IContentsListener recipeCacheListener, IContentsListener recipeCacheUnpauseListener) {
        ChemicalTankHelper builder = ChemicalTankHelper.forSideWithConfig(this);
        builder.addTank(inputChemicalTank = MekALChemicalTankUtils.createInputTank(
                isRadioactiveInputEnabled(),
                getInitialChemicalTankCapacity(),
                stack -> containsChemicalRecipeWithOther(
                        itemInputHandler.getInput(),
                        catalystHandler.getInput(),
                        fluidInputHandler.getInput(),
                        stack),
                this::containsChemicalRecipe,
                recipeCacheListener));
        builder.addTank(outputChemicalTank = BasicChemicalTank.output(getInitialChemicalTankCapacity(),
                recipeCacheUnpauseListener));
        return builder.build();
    }

    protected boolean isRadioactiveInputEnabled() {
        return true;
    }

    protected long getInitialChemicalTankCapacity() {
        return 64_000L;
    }

    @NotNull
    @Override
    protected IEnergyContainerHolder getInitialEnergyContainers(IContentsListener listener,
            IContentsListener recipeCacheListener, IContentsListener recipeCacheUnpauseListener) {
        EnergyContainerHelper builder = EnergyContainerHelper.forSideWithConfig(this);
        builder.addContainer(energyContainer = AdvancedUsageEnergyContainer.input(this, recipeCacheUnpauseListener));
        return builder.build();
    }

    @NotNull
    @Override
    protected IFluidTankHolder getInitialFluidTanks(IContentsListener listener,
            IContentsListener recipeCacheListener, IContentsListener recipeCacheUnpauseListener) {
        FluidTankHelper builder = FluidTankHelper.forSideWithConfig(this);
        builder.addTank(inputFluidTank = BasicFluidTank.input(
                getInitialFluidTankCapacity(),
                stack -> containsFluidRecipeWithOther(
                        itemInputHandler.getInput(),
                        catalystHandler.getInput(),
                        stack,
                        chemicalInputHandler.getInput()),
                this::containsFluidRecipe,
                recipeCacheListener));
        builder.addTank(
                outputFluidTank = BasicFluidTank.output(getInitialFluidTankCapacity(), recipeCacheUnpauseListener));
        return builder.build();
    }

    protected int getInitialFluidTankCapacity() {
        return 10_000;
    }

    @Override
    protected IInventorySlotHolder getInitialInventory(IContentsListener listener,
            IContentsListener recipeCacheListener, IContentsListener recipeCacheUnpauseListener) {
        InventorySlotHelper builder = InventorySlotHelper.forSideWithConfig(this);
        int colums = getInputSlotColumns(), rows = getInputSlotRows();
        inputSlots = new IInventorySlot[colums * rows];
        for (int x = 0; x < colums; x++) {
            for (int y = 0; y < rows; y++) {
                int i = colums * y + x;
                builder.addSlot(inputSlots[i] = createInputSlot(
                        stack -> containsItemRecipeWithOther(
                                stack,
                                itemInputHandler.getOtherSlotInput(i),
                                catalystHandler.getInput(),
                                fluidInputHandler.getInput(),
                                chemicalInputHandler.getInput()),
                        this::containsItemRecipe,
                        listener, 18 * x + 45, 18 * y + 17));
            }
        }
        builder.addSlot(catalystSlot = new ExpandedInputInventorySlot(
                stack -> containsCatalystRecipeWithOther(
                        itemInputHandler.getInput(),
                        stack,
                        fluidInputHandler.getInput(),
                        chemicalInputHandler.getInput()),
                this::containsCatalystRecipe,
                recipeCacheListener, 5, 17));
        builder.addSlot(outputSlot = createOutputSlot(recipeCacheUnpauseListener, 18 * colums + 89, 9 * rows + 8));
        builder.addSlot(energySlot = EnergyInventorySlot.fillOrConvert(energyContainer, this::getLevel,
                recipeCacheUnpauseListener, 25, 17));
        return builder.build();
    }

    public int getInputSlotColumns() {
        return 3;
    }

    public int getInputSlotRows() {
        return 3;
    }

    protected IInventorySlot createInputSlot(Predicate<ItemStack> insertPredicate, Predicate<ItemStack> isItemVaild,
            IContentsListener listener, int x, int y) {
        return new ExpandedInputInventorySlot(insertPredicate, isItemVaild, listener, x, y);
    }

    protected IInventorySlot createOutputSlot(IContentsListener listener, int x, int y) {
        return new ExpandedOutputInventorySlot(listener, x, y);
    }

    @Override
    protected boolean onUpdateServer() {
        boolean sendUpdatePacket = super.onUpdateServer();
        energySlot.fillContainerOrConvert();
        lastEnergyUsed = recipeCacheLookupMonitor.updateAndProcess(energyContainer);
        return sendUpdatePacket;
    }

    @Override
    public @Nullable CompositeInputToUniversalOutputRecipe getRecipe(int cacheIndex) {
        return findFirstRecipe(itemInputHandler, catalystHandler, fluidInputHandler, chemicalInputHandler);
    }

    @Override
    public @NotNull CachedRecipe<CompositeInputToUniversalOutputRecipe> createNewCachedRecipe(
            @NotNull CompositeInputToUniversalOutputRecipe recipe, int cacheIndex) {
        return CompositeInputCachedRecipe
                .toUniversal(recipe, recheckAllRecipeErrors,
                        itemInputHandler, catalystHandler, fluidInputHandler, chemicalInputHandler,
                        outputHandler)
                .setErrorsChanged(this::onErrorsChanged)
                .setCanHolderFunction(this::canFunction)
                .setActive(this::setActive)
                .setEnergyRequirements(energyContainer::getEnergyPerTick, energyContainer)
                .setRequiredTicks(this::getTicksRequired)
                .setOnFinish(this::markForSave)
                .setOperatingTicksChanged(this::setOperatingTicks)
                .setBaselineMaxOperations(this::getOperationsPerTick);
    }

    @Override
    public void onCachedRecipeChanged(@Nullable CachedRecipe<CompositeInputToUniversalOutputRecipe> cachedRecipe,
            int cacheIndex) {
        super.onCachedRecipeChanged(cachedRecipe, cacheIndex);
        if (cachedRecipe == null) {
            energyContainer.setAdditionalEnergyRequired(0L);
            energyContainer.updateEnergyPerTick();
        } else {
            energyContainer.setAdditionalEnergyRequired(cachedRecipe.getRecipe().getEnergyRequired());
            energyContainer.updateEnergyPerTick();
        }
    }

    public MachineEnergyContainer<?> getEnergyContainer() {
        return energyContainer;
    }

    public IExtendedFluidTank getInputFluidTank() {
        return inputFluidTank;
    }

    public IExtendedFluidTank getOutputFluidTank() {
        return outputFluidTank;
    }

    public IChemicalTank getInputChemicalTank() {
        return inputChemicalTank;
    }

    public IChemicalTank getOutputChemicalTank() {
        return outputChemicalTank;
    }

    public long getEnergyUsed() {
        return lastEnergyUsed;
    }

    @Override
    public void addContainerTrackers(MekanismContainer container) {
        super.addContainerTrackers(container);
        container.track(SyncableLong.create(this::getEnergyUsed, v -> lastEnergyUsed = v));
    }

    @Override
    public int getExtraWidth() {
        return Math.max(0, getInputSlotColumns() * 18 - 15);
    }

    @Override
    public int getExtraHeight() {
        return Math.max(0, getInputSlotRows() * 18 - 54);
    }

}
