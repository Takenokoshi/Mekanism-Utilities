package takenokoshi.mekut.common.tile.factory;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import mekanism.api.Action;
import mekanism.api.IContentsListener;
import mekanism.api.RelativeSide;
import mekanism.api.chemical.ChemicalStack;
import mekanism.api.chemical.IChemicalTank;
import mekanism.api.inventory.IInventorySlot;
import mekanism.api.math.MathUtils;
import mekanism.api.recipes.cache.CachedRecipe;
import mekanism.api.recipes.cache.CachedRecipe.OperationTracker.RecipeError;
import mekanism.api.recipes.inputs.IInputHandler;
import mekanism.api.recipes.inputs.InputHelper;
import mekanism.api.recipes.outputs.IOutputHandler;
import mekanism.api.recipes.outputs.OutputHelper;
import mekanism.client.recipe_viewer.type.IRecipeViewerRecipeType;
import mekanism.common.block.attribute.Attribute;
import mekanism.common.capabilities.holder.chemical.ChemicalTankHelper;
import mekanism.common.capabilities.holder.chemical.IChemicalTankHolder;
import mekanism.common.capabilities.holder.slot.IInventorySlotHolder;
import mekanism.common.capabilities.holder.slot.InventorySlotHelper;
import mekanism.common.inventory.slot.EnergyInventorySlot;
import mekanism.common.inventory.slot.InputInventorySlot;
import mekanism.common.inventory.slot.OutputInventorySlot;
import mekanism.common.inventory.warning.WarningTracker.WarningType;
import mekanism.common.lib.transmitter.TransmissionType;
import mekanism.common.recipe.IMekanismRecipeTypeProvider;
import mekanism.common.recipe.lookup.monitor.FactoryRecipeCacheLookupMonitor;
import mekanism.common.tile.component.TileComponentEjector;
import mekanism.common.tile.component.config.ConfigInfo;
import mekanism.common.tile.component.config.DataType;
import mekanism.common.tile.component.config.slot.ChemicalSlotInfo;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import takenokoshi.mekal.common.RelativeOffset;
import takenokoshi.mekal.common.tile.component.ConfigComponentUtils;
import takenokoshi.mekal.common.tile.factory.TileEntityMekALFactory;
import takenokoshi.mekal.common.tile.interfaces.IBoundingSideConfig;
import takenokoshi.mekal.common.util.MekALChemicalTankUtils;
import takenokoshi.mekut.api.recipes.RefiningRecipe;
import takenokoshi.mekut.api.recipes.cache.RefiningCachedRecipe;
import takenokoshi.mekut.client.recipe_viewer.type.MekUtRVRecipeType;
import takenokoshi.mekut.common.inventory.slot.ExpandedInputInventorySlot;
import takenokoshi.mekut.common.recipe.MekUtRecipeType;
import takenokoshi.mekut.common.recipe.lookup.RefiningRecipeCacheLookupHandler;
import takenokoshi.mekut.common.recipe.lookup.cache.RefiningRecipeCache;
import takenokoshi.mekut.common.tier.MekUtTier;

public class TileEntityRefiningFactory extends TileEntityMekALFactory<RefiningRecipe>
        implements RefiningRecipeCacheLookupHandler, IBoundingSideConfig {

    public static final Map<RelativeSide, RelativeOffset> RELATIVE_OFFSETS = new EnumMap<>(RelativeSide.class);
    static {
        RELATIVE_OFFSETS.put(RelativeSide.FRONT, RelativeOffset.ZERO);
        RELATIVE_OFFSETS.put(RelativeSide.LEFT, new RelativeOffset(0, -2, 0));
        RELATIVE_OFFSETS.put(RelativeSide.RIGHT, new RelativeOffset(0, 2, 0));
        RELATIVE_OFFSETS.put(RelativeSide.BACK, RelativeOffset.ZERO);
        RELATIVE_OFFSETS.put(RelativeSide.TOP, RelativeOffset.ZERO);
        RELATIVE_OFFSETS.put(RelativeSide.BOTTOM, RelativeOffset.ZERO);
    }
    public static final List<RecipeError> TRACKED_ERROR_TYPES = List.of(
            RecipeError.NOT_ENOUGH_ENERGY,
            RecipeError.NOT_ENOUGH_ENERGY_REDUCED_RATE,
            RecipeError.NOT_ENOUGH_INPUT,
            RecipeError.NOT_ENOUGH_SECONDARY_INPUT,
            RecipeError.NOT_ENOUGH_OUTPUT_SPACE);
    public static final Set<RecipeError> GLOBAL_ERROR_TYPES = Set.of(
            RecipeError.NOT_ENOUGH_ENERGY,
            RecipeError.NOT_ENOUGH_SECONDARY_INPUT);

    protected IInventorySlot[] inputSlots, outputSlots;
    protected IInventorySlot catalystSlot;
    protected IChemicalTank firstChemicalTank, secondChemicalTank;
    protected EnergyInventorySlot energySlot;

    protected IInputHandler<ItemStack>[] itemInputHandlers;
    protected IInputHandler<ItemStack> catalystHandler;
    protected IInputHandler<ChemicalStack> firstChemicalInputHandler, secondChemicalInputHandler;
    protected IOutputHandler<ItemStack>[] outputHandlers;
    protected final int[] inputRequiredPerRecipe;

    @SuppressWarnings("unchecked")
    public TileEntityRefiningFactory(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        super(blockProvider, pos, state, TRACKED_ERROR_TYPES, GLOBAL_ERROR_TYPES, 200);
        ConfigComponentUtils.setupItemIOExtraConfig(configComponent, List.of(inputSlots), List.of(outputSlots),
                catalystSlot, energySlot, false);
        
        ConfigInfo chemicalConfig = configComponent.getConfig(TransmissionType.CHEMICAL);
        if (chemicalConfig != null) {
            chemicalConfig.addSlotInfo(DataType.INPUT_1, new ChemicalSlotInfo(true, false, firstChemicalTank));
            chemicalConfig.addSlotInfo(DataType.INPUT_2, new ChemicalSlotInfo(true, false, secondChemicalTank));
        }
        configComponent.setupInputConfig(TransmissionType.ENERGY, energyContainer);
        ejectorComponent = new TileComponentEjector(this);

        this.itemInputHandlers = new IInputHandler[processes];
        this.outputHandlers = new IOutputHandler[processes];
        this.catalystHandler = InputHelper.getInputHandler(catalystSlot, RecipeError.NOT_ENOUGH_SECONDARY_INPUT);
        this.firstChemicalInputHandler = InputHelper.getInputHandler(firstChemicalTank,
                RecipeError.NOT_ENOUGH_SECONDARY_INPUT);
        this.secondChemicalInputHandler = InputHelper.getInputHandler(secondChemicalTank,
                RecipeError.NOT_ENOUGH_SECONDARY_INPUT);
        for (int i = 0; i < processes; i++) {
            itemInputHandlers[i] = InputHelper.getInputHandler(inputSlots[i], RecipeError.NOT_ENOUGH_INPUT);
            outputHandlers[i] = OutputHelper.getOutputHandler(outputSlots[i], RecipeError.NOT_ENOUGH_OUTPUT_SPACE);
        }
        this.inputRequiredPerRecipe = new int[processes];
    }

    @Override
    protected int getInitialProcesses() {
        return Attribute.get(getBlockHolder(), MekUtTier.AttributeMekUtTier.class).tier().factoryProcesses;
    }

    @Override
    public @Nullable IChemicalTankHolder getInitialChemicalTanks(IContentsListener listener) {
        ChemicalTankHelper builder = ChemicalTankHelper.forSideWithConfig(this);
        builder.addTank(firstChemicalTank = MekALChemicalTankUtils.createInputTankRedioactiveEnabled(
                50_000L * processes,
                stack -> containsFisrtChemicalRecipeWithOther(
                        ItemStack.EMPTY,
                        catalystHandler.getInput(),
                        stack,
                        secondChemicalInputHandler.getInput()),
                this::containsFirstChemicalRecipe,
                () -> {
                    for (FactoryRecipeCacheLookupMonitor<?> monitor : recipeCacheLookupMonitors) {
                        monitor.onContentsChanged();
                    }
                }));
        builder.addTank(secondChemicalTank = MekALChemicalTankUtils.createInputTankRedioactiveEnabled(
                50_000L * processes,
                stack -> containsSecondChemicalRecipeWithOther(
                        ItemStack.EMPTY,
                        catalystHandler.getInput(),
                        firstChemicalInputHandler.getInput(),
                        stack),
                this::containsSecondChemicalRecipe,
                () -> {
                    for (FactoryRecipeCacheLookupMonitor<?> monitor : recipeCacheLookupMonitors) {
                        monitor.onContentsChanged();
                    }
                }));
        return builder.build();
    }

    @Override
    protected @Nullable IInventorySlotHolder getInitialInventory(IContentsListener listener) {
        InventorySlotHelper builder = InventorySlotHelper.forSideWithConfig(this);
        inputSlots = new IInventorySlot[processes];
        for (int i = 0; i < processes; i++) {
            int index = i;
            builder.addSlot(inputSlots[i] = createInputSlot(
                    stack -> containsItemRecipeWithOther(
                            stack,
                            catalystHandler.getInput(),
                            firstChemicalInputHandler.getInput(),
                            secondChemicalInputHandler.getInput()),
                    this::containsItemRecipe,
                    () -> {
                        recipeCacheLookupMonitors[index].onContentsChanged();
                        sortingNeeded = true;
                    },
                    getXpos(i), 13, i));
        }
        builder.addSlot(catalystSlot = new ExpandedInputInventorySlot(
                stack -> containsCatalystRecipeWithOther(
                        ItemStack.EMPTY,
                        stack,
                        firstChemicalInputHandler.getInput(),
                        secondChemicalInputHandler.getInput()),
                this::containsCatalystRecipe,
                () -> {
                    for (FactoryRecipeCacheLookupMonitor<?> monitor : recipeCacheLookupMonitors) {
                        monitor.onContentsChanged();
                    }
                }, 7, 57));
        outputSlots = new IInventorySlot[processes];
        for (int i = 0; i < processes; i++) {
            builder.addSlot(outputSlots[i] = createOutputSlot(recipeCacheLookupMonitors[i]::unpause,
                    getXpos(i), 57, i));
        }
        builder.addSlot(
                energySlot = EnergyInventorySlot.fillOrConvert(energyContainer, this::getLevel, listener, 7, 13));
        return builder.build();
    }

    /** 返り値を変えればMekExtrasのファクトリー用スロットも使える */
    protected IInventorySlot createInputSlot(Predicate<ItemStack> insertPredicate,
            Predicate<ItemStack> isItemVaild,
            IContentsListener listener,
            int x, int y, int index) {
        InputInventorySlot result = InputInventorySlot.at(insertPredicate, isItemVaild, listener, x, y);
        result.tracksWarnings(slot -> slot.warning(WarningType.NO_MATCHING_RECIPE,
                getWarningCheck(RecipeError.NOT_ENOUGH_INPUT, index)));
        return result;
    }

    /** 返り値を変えればMekExtrasのファクトリー用スロットも使える */
    protected IInventorySlot createOutputSlot(IContentsListener listener, int x, int y, int index) {
        OutputInventorySlot result = OutputInventorySlot.at(listener, x, y);
        result.tracksWarnings(slot -> slot.warning(WarningType.NO_SPACE_IN_OUTPUT,
                getWarningCheck(RecipeError.NOT_ENOUGH_OUTPUT_SPACE, index)));
        return result;
    }

    @Override
    protected boolean onUpdateServer() {
        boolean sendUpdatePacket = super.onUpdateServer();
        energySlot.fillContainerOrConvert();
        monitorsUpdateAndProcess();
        return sendUpdatePacket;
    }

    @Override
    public @Nullable RefiningRecipe getRecipe(int cacheIndex) {
        return findFirstRecipe(itemInputHandlers[cacheIndex], catalystHandler, firstChemicalInputHandler,
                secondChemicalInputHandler);
    }

    @Override
    public @NotNull CachedRecipe<RefiningRecipe> createNewCachedRecipe(@NotNull RefiningRecipe recipe, int cacheIndex) {
        return new RefiningCachedRecipe(recipe, recheckAllRecipeErrors[cacheIndex],
                itemInputHandlers[cacheIndex], catalystHandler, firstChemicalInputHandler, secondChemicalInputHandler,
                outputHandlers[cacheIndex])
                .setErrorsChanged(errors -> errorTracker.onErrorsChanged(errors, cacheIndex))
                .setCanHolderFunction(this::canFunction)
                .setActive(state -> setActiveState(state, cacheIndex))
                .setEnergyRequirements(energyContainer::getEnergyPerTick, energyContainer)
                .setRequiredTicks(this::getTicksRequired)
                .setOnFinish(this::markForSave)
                .setOperatingTicksChanged(operatingTicks -> progress[cacheIndex] = operatingTicks)
                .setBaselineMaxOperations(this::getOperationsPerTick);
    }

    @Override
    public void onCachedRecipeChanged(@Nullable CachedRecipe<RefiningRecipe> cachedRecipe, int cacheIndex) {
        super.onCachedRecipeChanged(cachedRecipe, cacheIndex);
        if (cachedRecipe == null) {
            this.inputRequiredPerRecipe[cacheIndex] = 0;
        } else {
            this.inputRequiredPerRecipe[cacheIndex] = MathUtils.clampToInt(
                    cachedRecipe.getRecipe().getItemInput()
                            .getNeededAmount(this.inputSlots[cacheIndex].getStack()));
        }
    }

    @Override
    public @NotNull IMekanismRecipeTypeProvider<?, RefiningRecipe, RefiningRecipeCache> getRecipeType() {
        return MekUtRecipeType.REFINING;
    }

    @Override
    protected void sort() {
        int targetIndex = -1;
        int targetOperations = 0;
        int emptyLines = 0;
        for (int i = 0; i < processes; i++) {
            if (inputSlots[i].isEmpty()) {
                emptyLines++;
            } else {
                if (inputRequiredPerRecipe[i] == 0 || getRecipe(i) == null) {
                    continue;
                }
                int operations = inputSlots[i].getCount() / inputRequiredPerRecipe[i];
                if (operations > targetOperations) {
                    targetIndex = i;
                    targetOperations = operations;
                }
            }
        }
        if (targetIndex == -1 || emptyLines == 0) {
            return;
        }
        int operationsPerLine = targetOperations / (emptyLines + 1);
        int extraOperations = targetOperations % (emptyLines + 1);
        ItemStack sortingItem = inputSlots[targetIndex].getStack();
        if (extraOperations == 0) {
            inputSlots[targetIndex].shrinkStack(
                    (operationsPerLine * emptyLines) * inputRequiredPerRecipe[targetIndex],
                    Action.EXECUTE);
            for (int i = 0; i < processes; i++) {
                if (!inputSlots[i].isEmpty()) {
                    continue;
                }
                inputSlots[i]
                        .setStack(sortingItem.copyWithCount(inputRequiredPerRecipe[targetIndex] * operationsPerLine));
            }
        } else {
            inputSlots[targetIndex].shrinkStack(
                    (operationsPerLine * emptyLines + extraOperations - 1) * inputRequiredPerRecipe[targetIndex],
                    Action.EXECUTE);
            int emptyLineIndex = 0;
            for (int i = 0; i < processes; i++) {
                if (!inputSlots[i].isEmpty()) {
                    continue;
                }
                int operations = emptyLineIndex < extraOperations - 1 ? operationsPerLine + 1 : operationsPerLine;
                inputSlots[i].setStack(sortingItem.copyWithCount(inputRequiredPerRecipe[targetIndex] * operations));
                emptyLineIndex++;
            }
        }
    }

    @Override
    public int getExtraHeight() {
        return 22;
    }

    public IChemicalTank getFirstChemicalTank() {
        return firstChemicalTank;
    }

    public IChemicalTank getSecondChemicalTank() {
        return secondChemicalTank;
    }

    @Override
    public RelativeOffset getRelativeOffset(RelativeSide side) {
        return RELATIVE_OFFSETS.get(side);
    }

    @Override
    public @Nullable IRecipeViewerRecipeType<RefiningRecipe> recipeViewerType() {
        return MekUtRVRecipeType.REFINING;
    }

}
