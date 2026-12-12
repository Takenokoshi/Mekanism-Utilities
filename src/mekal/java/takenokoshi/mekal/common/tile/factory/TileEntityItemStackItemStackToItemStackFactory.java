package takenokoshi.mekal.common.tile.factory;

import java.util.List;
import java.util.Set;
import java.util.function.Predicate;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import mekanism.api.Action;
import mekanism.api.IContentsListener;
import mekanism.api.RelativeSide;
import mekanism.api.inventory.IInventorySlot;
import mekanism.api.math.MathUtils;
import mekanism.api.recipes.cache.CachedRecipe;
import mekanism.api.recipes.cache.CachedRecipe.OperationTracker.RecipeError;
import mekanism.api.recipes.inputs.IInputHandler;
import mekanism.api.recipes.inputs.InputHelper;
import mekanism.api.recipes.outputs.IOutputHandler;
import mekanism.api.recipes.outputs.OutputHelper;
import mekanism.common.capabilities.holder.slot.IInventorySlotHolder;
import mekanism.common.capabilities.holder.slot.InventorySlotHelper;
import mekanism.common.inventory.slot.EnergyInventorySlot;
import mekanism.common.inventory.slot.InputInventorySlot;
import mekanism.common.inventory.slot.OutputInventorySlot;
import mekanism.common.inventory.warning.WarningTracker.WarningType;
import mekanism.common.lib.transmitter.TransmissionType;
import mekanism.common.recipe.lookup.IDoubleRecipeLookupHandler.DoubleItemRecipeLookupHandler;
import mekanism.common.recipe.lookup.monitor.FactoryRecipeCacheLookupMonitor;
import mekanism.common.tile.component.ITileComponent;
import mekanism.common.tile.component.TileComponentEjector;
import mekanism.common.tile.component.config.ConfigInfo;
import mekanism.common.tile.component.config.DataType;
import mekanism.common.tile.component.config.slot.InventorySlotInfo;
import mekanism.common.upgrade.CombinerUpgradeData;
import mekanism.common.upgrade.IUpgradeData;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import takenokoshi.mekal.api.recipes.ItemStackItemStackToItemStackRecipe;
import takenokoshi.mekal.api.recipes.cache.MekALTwoInputCachedRecipe;
import takenokoshi.mekal.common.tile.prefab.TileEntityItemStackItemStackToItemStackMachine;

public abstract class TileEntityItemStackItemStackToItemStackFactory
        extends TileEntityMekALFactory<ItemStackItemStackToItemStackRecipe>
        implements DoubleItemRecipeLookupHandler<ItemStackItemStackToItemStackRecipe> {
    public static final List<RecipeError> TRACKED_ERROR_TYPES = List.of(
            RecipeError.NOT_ENOUGH_ENERGY,
            RecipeError.NOT_ENOUGH_INPUT,
            RecipeError.NOT_ENOUGH_SECONDARY_INPUT,
            RecipeError.NOT_ENOUGH_OUTPUT_SPACE,
            RecipeError.INPUT_DOESNT_PRODUCE_OUTPUT);
    public static final Set<RecipeError> GLOBAL_ERROR_TYPES = Set.of(
            RecipeError.NOT_ENOUGH_ENERGY,
            RecipeError.NOT_ENOUGH_SECONDARY_INPUT);

    protected IInventorySlot[] mainInputSlots, outputSlots;
    protected InputInventorySlot extraInputSlot;
    protected EnergyInventorySlot energySlot;

    protected final IInputHandler<ItemStack>[] mainInputHandlers;
    protected final IInputHandler<ItemStack> extraInputHandler;
    protected final IOutputHandler<ItemStack>[] outputHandlers;
    protected final int[] inputRequiredPerRecipe;

    public TileEntityItemStackItemStackToItemStackFactory(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        this(blockProvider, pos, state, TileEntityItemStackItemStackToItemStackMachine.BASE_TICKS_REQUIRED);
    }

    @SuppressWarnings("unchecked")
    public TileEntityItemStackItemStackToItemStackFactory(Holder<Block> blockProvider, BlockPos pos, BlockState state,
            int baseTicksRequired) {
        super(blockProvider, pos, state, TRACKED_ERROR_TYPES, GLOBAL_ERROR_TYPES, baseTicksRequired);
        ConfigInfo itemConfig = configComponent.setupItemIOConfig(List.of(mainInputSlots), List.of(outputSlots),
                energySlot,
                false);
        itemConfig.addSlotInfo(DataType.EXTRA, new InventorySlotInfo(true, false, extraInputSlot));
        itemConfig.setDataType(DataType.EXTRA, RelativeSide.BOTTOM);
        configComponent.setupInputConfig(TransmissionType.ENERGY, energyContainer);
        ejectorComponent = new TileComponentEjector(this);
        ejectorComponent.setOutputData(configComponent, TransmissionType.ITEM);
        this.mainInputHandlers = new IInputHandler[processes];
        extraInputHandler = InputHelper.getInputHandler(extraInputSlot, RecipeError.NOT_ENOUGH_SECONDARY_INPUT);
        this.outputHandlers = new IOutputHandler[processes];
        this.inputRequiredPerRecipe = new int[processes];
        for (int i = 0; i < processes; i++) {
            mainInputHandlers[i] = InputHelper.getInputHandler(mainInputSlots[i], RecipeError.NOT_ENOUGH_INPUT);
            outputHandlers[i] = OutputHelper.getOutputHandler(outputSlots[i], RecipeError.NOT_ENOUGH_OUTPUT_SPACE);
        }
    }

    @Override
    protected IInventorySlotHolder getInitialInventory(IContentsListener listener) {
        InventorySlotHelper builder = InventorySlotHelper.forSideWithConfig(this);
        this.mainInputSlots = new IInventorySlot[processes];
        for (int i = 0; i < processes; i++) {
            int index = i;
            builder.addSlot(mainInputSlots[i] = createMainInputSlot(
                    stack -> containsRecipeAB(stack, extraInputSlot.getStack()),
                    this::containsRecipeA,
                    () -> {
                        recipeCacheLookupMonitors[index].onContentsChanged();
                        sortingNeeded = true;
                    },
                    getXpos(i), 13, i));
        }
        builder.addSlot(extraInputSlot = createExtraInputSlot(this::containsRecipeB, () -> {
            for (FactoryRecipeCacheLookupMonitor<?> monitor : recipeCacheLookupMonitors) {
                monitor.onContentsChanged();
            }
        }, 7, 57));
        this.outputSlots = new IInventorySlot[processes];
        for (int i = 0; i < processes; i++) {
            builder.addSlot(outputSlots[i] = createOutputSlot(recipeCacheLookupMonitors[i]::unpause,
                    getXpos(i), 57, i));
        }
        builder.addSlot(
                energySlot = EnergyInventorySlot.fillOrConvert(energyContainer, this::getLevel, listener, 7, 13));
        return builder.build();
    }

    /** 返り値を変えればMekExtrasのファクトリー用スロットも使える */
    protected IInventorySlot createMainInputSlot(Predicate<ItemStack> insertPredicate,
            Predicate<ItemStack> isItemVaild,
            IContentsListener listener,
            int x, int y, int index) {
        InputInventorySlot result = InputInventorySlot.at(insertPredicate, isItemVaild, listener, x, y);
        result.tracksWarnings(slot -> slot.warning(WarningType.NO_MATCHING_RECIPE,
                getWarningCheck(RecipeError.NOT_ENOUGH_INPUT, index)));
        return result;
    }

    /** 返り値を変えればMekExtrasのファクトリー用スロットも使える */
    protected InputInventorySlot createExtraInputSlot(
            Predicate<ItemStack> isItemVaild,
            IContentsListener listener,
            int x, int y) {
        InputInventorySlot result = InputInventorySlot.at(isItemVaild, listener, x, y);
        result.tracksWarnings(slot -> slot.warning(WarningType.NO_MATCHING_RECIPE,
                getWarningCheck(RecipeError.NOT_ENOUGH_SECONDARY_INPUT, 0)));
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
        long prev = energyContainer.getEnergy();
        for (int i = 0; i < recipeCacheLookupMonitors.length; i++) {
            if (!recipeCacheLookupMonitors[i].updateAndProcess()) {
                activeStates[i] = false;
            }
        }
        boolean isActive = false;
        for (boolean state : activeStates) {
            if (state) {
                isActive = true;
                break;
            }
        }
        setActive(isActive);
        lastUsage = isActive ? prev - energyContainer.getEnergy() : 0L;
        return sendUpdatePacket;
    }

    @Override
    public @Nullable ItemStackItemStackToItemStackRecipe getRecipe(int cacheIndex) {
        return findFirstRecipe(mainInputHandlers[cacheIndex], extraInputHandler);
    }

    @Override
    public @NotNull CachedRecipe<ItemStackItemStackToItemStackRecipe> createNewCachedRecipe(
            @NotNull ItemStackItemStackToItemStackRecipe recipe, int cacheIndex) {
        return MekALTwoInputCachedRecipe
                .itemItemToItem(recipe, recheckAllRecipeErrors[cacheIndex],
                        mainInputHandlers[cacheIndex], extraInputHandler, outputHandlers[cacheIndex])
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
    public void onCachedRecipeChanged(@Nullable CachedRecipe<ItemStackItemStackToItemStackRecipe> cachedRecipe,
            int cacheIndex) {

        if (cachedRecipe == null) {
            this.inputRequiredPerRecipe[cacheIndex] = 0;
        } else {
            this.inputRequiredPerRecipe[cacheIndex] = MathUtils.clampToInt(
                    cachedRecipe.getRecipe().getMainInput()
                            .getNeededAmount(this.mainInputSlots[cacheIndex].getStack()));
        }
    }

    @Override
    public @Nullable IUpgradeData getUpgradeData(Provider provider) {
        return new CombinerUpgradeData(provider, redstone, getControlType(), getEnergyContainer(), progress, energySlot,
                extraInputSlot, List.of(mainInputSlots), List.of(outputSlots), isSorting(), getComponents());
    }

    @Override
    public void parseUpgradeData(Provider provider, @NotNull IUpgradeData upgradeData) {
        if (upgradeData instanceof CombinerUpgradeData data) {
            this.redstone = data.redstone;
            setControlType(data.controlType);
            getEnergyContainer().setEnergy(data.energyContainer.getEnergy());
            this.sorting = data.sorting;
            this.energySlot.deserializeNBT(provider, data.energySlot.serializeNBT(provider));
            System.arraycopy(data.progress, 0, this.progress, 0, data.progress.length);
            for (int i = 0; i < data.inputSlots.size(); i++) {
                mainInputSlots[i].deserializeNBT(provider, data.inputSlots.get(i).serializeNBT(provider));
            }
            for (int i = 0; i < data.outputSlots.size(); i++) {
                outputSlots[i].setStack(data.outputSlots.get(i).getStack());
            }
            this.extraInputSlot.deserializeNBT(provider, data.extraSlot.serializeNBT(provider));
            for (ITileComponent component : getComponents()) {
                component.read(data.components, provider);
            }
        } else {
            super.parseUpgradeData(provider, upgradeData);
        }
    }

    @Override
    protected void sort() {
        int targetIndex = -1;
        int targetOperations = 0;
        int emptyLines = 0;
        for (int i = 0; i < processes; i++) {
            if (mainInputSlots[i].isEmpty()) {
                emptyLines++;
            } else {
                if (inputRequiredPerRecipe[i] == 0 || getRecipe(i) == null) {
                    continue;
                }
                int operations = mainInputSlots[i].getCount() / inputRequiredPerRecipe[i];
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
        ItemStack sortingItem = mainInputSlots[targetIndex].getStack();
        if (extraOperations == 0) {
            mainInputSlots[targetIndex].shrinkStack(
                    (operationsPerLine * emptyLines) * inputRequiredPerRecipe[targetIndex],
                    Action.EXECUTE);
            for (int i = 0; i < processes; i++) {
                if (!mainInputSlots[i].isEmpty()) {
                    continue;
                }
                mainInputSlots[i]
                        .setStack(sortingItem.copyWithCount(inputRequiredPerRecipe[targetIndex] * operationsPerLine));
            }
        } else {
            mainInputSlots[targetIndex].shrinkStack(
                    (operationsPerLine * emptyLines + extraOperations - 1) * inputRequiredPerRecipe[targetIndex],
                    Action.EXECUTE);
            int emptyLineIndex = 0;
            for (int i = 0; i < processes; i++) {
                if (!mainInputSlots[i].isEmpty()) {
                    continue;
                }
                int operations = emptyLineIndex < extraOperations - 1 ? operationsPerLine + 1 : operationsPerLine;
                mainInputSlots[i].setStack(sortingItem.copyWithCount(inputRequiredPerRecipe[targetIndex] * operations));
                emptyLineIndex++;
            }
        }
    }

}
