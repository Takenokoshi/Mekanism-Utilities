package takenokoshi.mekal.common.tile.factory;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import mekanism.api.Action;
import mekanism.api.IContentsListener;
import mekanism.api.RelativeSide;
import mekanism.api.SerializationConstants;
import mekanism.api.Upgrade;
import mekanism.api.fluid.IExtendedFluidTank;
import mekanism.api.inventory.IInventorySlot;
import mekanism.api.math.MathUtils;
import mekanism.api.recipes.cache.CachedRecipe;
import mekanism.api.recipes.cache.CachedRecipe.OperationTracker.RecipeError;
import mekanism.api.recipes.inputs.IInputHandler;
import mekanism.api.recipes.inputs.InputHelper;
import mekanism.api.recipes.outputs.IOutputHandler;
import mekanism.api.recipes.outputs.OutputHelper;
import mekanism.common.capabilities.energy.MachineEnergyContainer;
import mekanism.common.capabilities.fluid.BasicFluidTank;
import mekanism.common.capabilities.holder.energy.EnergyContainerHelper;
import mekanism.common.capabilities.holder.energy.IEnergyContainerHolder;
import mekanism.common.capabilities.holder.fluid.FluidTankHelper;
import mekanism.common.capabilities.holder.fluid.IFluidTankHolder;
import mekanism.common.capabilities.holder.slot.IInventorySlotHolder;
import mekanism.common.capabilities.holder.slot.InventorySlotHelper;
import mekanism.common.inventory.slot.EnergyInventorySlot;
import mekanism.common.inventory.slot.FluidInventorySlot;
import mekanism.common.inventory.slot.InputInventorySlot;
import mekanism.common.inventory.slot.OutputInventorySlot;
import mekanism.common.inventory.warning.WarningTracker.WarningType;
import mekanism.common.lib.transmitter.TransmissionType;
import mekanism.common.recipe.lookup.monitor.FactoryRecipeCacheLookupMonitor;
import mekanism.common.tile.component.ITileComponent;
import mekanism.common.tile.component.TileComponentEjector;
import mekanism.common.tile.component.config.ConfigInfo;
import mekanism.common.tile.component.config.DataType;
import mekanism.common.tile.component.config.slot.InventorySlotInfo;
import mekanism.common.tile.interfaces.IHasDumpButton;
import mekanism.common.upgrade.IUpgradeData;
import mekanism.common.util.MekanismUtils;
import mekanism.common.util.StatUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.fluids.FluidStack;
import takenokoshi.mekal.api.recipes.ItemStackFluidToItemStackRecipe;
import takenokoshi.mekal.api.recipes.cache.ItemStackConstantFluidToObjectCachedRecipe;
import takenokoshi.mekal.api.recipes.cache.MekALTwoInputCachedRecipe;
import takenokoshi.mekal.common.recipe.lookup.ItemFluidRecipeLookupHandler;
import takenokoshi.mekal.common.recipe.lookup.monitor.ItemStackConstantFluidFactoryRecipeLookupMonitor;
import takenokoshi.mekal.common.tile.prefab.TileEntityItemStackFluidToItemStackMachine;
import takenokoshi.mekal.common.upgrade.ItemStackFluidToItemStackMachineUpgradeData;
import takenokoshi.mekal.common.util.MekALUpgradeUtils;

public abstract class TileEntityItemStackFluidToItemStackFactory
        extends TileEntityMekALFactory<ItemStackFluidToItemStackRecipe>
        implements ItemFluidRecipeLookupHandler<ItemStackFluidToItemStackRecipe>, IHasDumpButton {
    public static final List<RecipeError> TRACKED_ERROR_TYPES = List.of(
            RecipeError.NOT_ENOUGH_ENERGY,
            RecipeError.NOT_ENOUGH_INPUT,
            RecipeError.NOT_ENOUGH_SECONDARY_INPUT,
            RecipeError.NOT_ENOUGH_OUTPUT_SPACE,
            RecipeError.INPUT_DOESNT_PRODUCE_OUTPUT);
    public static final Set<RecipeError> GLOBAL_ERROR_TYPES = Set.of(
            RecipeError.NOT_ENOUGH_ENERGY,
            RecipeError.NOT_ENOUGH_SECONDARY_INPUT);

    protected final ItemStackConstantFluidToObjectCachedRecipe.FluidUsageMultiplier fluidUsageMultiplier;
    protected double fluidPerTickMeanMultiplier = 1.0D;
    protected int baseTotalUsage;
    protected final int[] usedSoFar;

    protected MachineEnergyContainer<TileEntityItemStackFluidToItemStackFactory> energyContainer;
    protected IInventorySlot[] inputSlots, outputSlots;
    protected IExtendedFluidTank fluidTank;
    protected EnergyInventorySlot energySlot;
    protected FluidInventorySlot fluidSlot;
    protected OutputInventorySlot bucketSlot;

    protected final IInputHandler<ItemStack>[] itemInputHandlers;
    protected final IInputHandler<FluidStack> fluidInputHandler;
    protected final IOutputHandler<ItemStack>[] outputHandlers;
    protected final int[] inputRequiredPerRecipe;

    public TileEntityItemStackFluidToItemStackFactory(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        this(blockProvider, pos, state, TileEntityItemStackFluidToItemStackMachine.BASE_TICKS_REQUIRED);
    }

    @SuppressWarnings("unchecked")
    public TileEntityItemStackFluidToItemStackFactory(Holder<Block> blockProvider, BlockPos pos, BlockState state,
            int baseTicksRequired) {
        super(blockProvider, pos, state, TRACKED_ERROR_TYPES, GLOBAL_ERROR_TYPES, baseTicksRequired);

        ConfigInfo itemConfig = configComponent.setupItemIOConfig(List.of(inputSlots), List.of(outputSlots), energySlot,
                false);
        itemConfig.addSlotInfo(DataType.EXTRA, new InventorySlotInfo(true, true, fluidSlot));
        itemConfig.setDataType(DataType.EXTRA, RelativeSide.BOTTOM);
        configComponent.setupInputConfig(TransmissionType.FLUID, fluidTank);
        configComponent.setupInputConfig(TransmissionType.ENERGY, energyContainer);
        ejectorComponent = new TileComponentEjector(this);
        ejectorComponent.setOutputData(configComponent, TransmissionType.ITEM);
        usedSoFar = new int[processes];
        if (useStatisticalMechanics()) {
            fluidUsageMultiplier = (usedSoFar, operatingTicks) -> StatUtils.inversePoisson(fluidPerTickMeanMultiplier);
        } else {
            fluidUsageMultiplier = ItemStackConstantFluidToObjectCachedRecipe.FluidUsageMultiplier
                    .constantUse(() -> baseTotalUsage, this::getTicksRequired);
        }
        this.itemInputHandlers = new IInputHandler[processes];
        this.fluidInputHandler = InputHelper.getInputHandler(fluidTank, RecipeError.NOT_ENOUGH_SECONDARY_INPUT);
        this.outputHandlers = new IOutputHandler[processes];
        this.inputRequiredPerRecipe = new int[processes];
        for (int i = 0; i < processes; i++) {
            itemInputHandlers[i] = InputHelper.getInputHandler(inputSlots[i], RecipeError.NOT_ENOUGH_INPUT);
            outputHandlers[i] = OutputHelper.getOutputHandler(outputSlots[i], RecipeError.NOT_ENOUGH_OUTPUT_SPACE);
        }
    }

    @Override
    protected FactoryRecipeCacheLookupMonitor<ItemStackFluidToItemStackRecipe> createNewCacheMonitor(int index,
            Runnable setSortingNeeded) {
        return new ItemStackConstantFluidFactoryRecipeLookupMonitor<>(this, index, setSortingNeeded,
                this::getSavedUsedSoFar);
    }

    protected boolean useStatisticalMechanics() {
        return false;
    }

    @NotNull
    @Override
    protected IEnergyContainerHolder getInitialEnergyContainers(IContentsListener listener) {
        EnergyContainerHelper builder = EnergyContainerHelper.forSideWithConfig(this);
        builder.addContainer(energyContainer = MachineEnergyContainer.input(this, () -> {
            listener.onContentsChanged();
            for (FactoryRecipeCacheLookupMonitor<?> cacheLookupMonitor : recipeCacheLookupMonitors) {
                cacheLookupMonitor.unpause();
            }
        }));
        return builder.build();
    }

    @NotNull
    @Override
    protected IFluidTankHolder getInitialFluidTanks(IContentsListener listener) {
        FluidTankHelper builder = FluidTankHelper.forSideWithConfig(this);
        builder.addTank(fluidTank = BasicFluidTank.input(getInitialFluidTankCapacity(),
                this::containsRecipeB,
                () -> {
                    for (FactoryRecipeCacheLookupMonitor<?> monitor : recipeCacheLookupMonitors) {
                        monitor.onContentsChanged();
                    }
                }));
        return builder.build();
    }

    protected int getInitialFluidTankCapacity() {
        return TileEntityItemStackFluidToItemStackMachine.MAX_FLUID * processes;
    }

    @Override
    protected IInventorySlotHolder getInitialInventory(IContentsListener listener) {
        InventorySlotHelper builder = InventorySlotHelper.forSideWithConfig(this);
        this.inputSlots = new IInventorySlot[processes];
        for (int i = 0; i < processes; i++) {
            int index = i;
            builder.addSlot(inputSlots[i] = createInputSlot(
                    stack -> containsRecipeAB(stack, fluidTank.getFluid()),
                    this::containsRecipeA,
                    () -> {
                        recipeCacheLookupMonitors[index].onContentsChanged();
                        sortingNeeded = true;
                    },
                    getXpos(i), 13, i));
        }
        builder.addSlot(fluidSlot = FluidInventorySlot.fill(fluidTank, listener, BASE_WIDTH + getExtraWidth() + 4, 51));
        this.outputSlots = new IInventorySlot[processes];
        for (int i = 0; i < processes; i++) {
            builder.addSlot(outputSlots[i] = createOutputSlot(recipeCacheLookupMonitors[i]::unpause,
                    getXpos(i), 57, i));
        }
        builder.addSlot(bucketSlot = OutputInventorySlot.at(listener, BASE_WIDTH + getExtraWidth() + 4, 82));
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
        fluidSlot.fillTank(bucketSlot);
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
    public @Nullable ItemStackFluidToItemStackRecipe getRecipe(int cacheIndex) {
        return findFirstRecipe(itemInputHandlers[cacheIndex], fluidInputHandler);
    }

    @Override
    public @NotNull CachedRecipe<ItemStackFluidToItemStackRecipe> createNewCachedRecipe(
            @NotNull ItemStackFluidToItemStackRecipe recipe, int cacheIndex) {

        return (recipe.perTickUsage()
                ? ItemStackConstantFluidToObjectCachedRecipe.toItem(recipe, recheckAllRecipeErrors[cacheIndex],
                        itemInputHandlers[cacheIndex],
                        fluidInputHandler, fluidUsageMultiplier, used -> usedSoFar[cacheIndex] = used,
                        outputHandlers[cacheIndex])
                : MekALTwoInputCachedRecipe.itemFluidToItem(recipe, recheckAllRecipeErrors[cacheIndex],
                        itemInputHandlers[cacheIndex],
                        fluidInputHandler, outputHandlers[cacheIndex]))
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
    public void onCachedRecipeChanged(@Nullable CachedRecipe<ItemStackFluidToItemStackRecipe> cachedRecipe,
            int cacheIndex) {
        super.onCachedRecipeChanged(cachedRecipe, cacheIndex);
        if (cachedRecipe == null) {
            this.inputRequiredPerRecipe[cacheIndex] = 0;
        } else {
            this.inputRequiredPerRecipe[cacheIndex] = MathUtils.clampToInt(
                    cachedRecipe.getRecipe().getItemInput().getNeededAmount(this.inputSlots[cacheIndex].getStack()));
        }
    }

    @Override
    public void recalculateUpgrades(Upgrade upgrade) {
        super.recalculateUpgrades(upgrade);
        if (MekALUpgradeUtils.isSpeedModifier(upgrade)
                || (upgrade == Upgrade.CHEMICAL && supportsUpgrade(Upgrade.CHEMICAL))) {
            if (useStatisticalMechanics()) {
                fluidPerTickMeanMultiplier = MekanismUtils.getGasPerTickMeanMultiplier(this);
            } else {
                baseTotalUsage = MathUtils.clampToInt(MekanismUtils.getBaseUsage(this, baseTicksRequired));
            }
        }
    }

    public MachineEnergyContainer<TileEntityItemStackFluidToItemStackFactory> getEnergyContainer() {
        return energyContainer;
    }

    public IExtendedFluidTank getFluidTank() {
        return fluidTank;
    }

    public int getSavedUsedSoFar(int index) {
        return usedSoFar[index];
    }

    @Override
    public void loadAdditional(@NotNull CompoundTag nbt, @NotNull HolderLookup.Provider provider) {
        super.loadAdditional(nbt, provider);
        if (nbt.contains(SerializationConstants.USED_SO_FAR, Tag.TAG_INT_ARRAY)) {
            int[] savedUsed = nbt.getIntArray(SerializationConstants.USED_SO_FAR);
            if (savedUsed.length != processes) {
                Arrays.fill(usedSoFar, 0);
            }
            for (int i = 0; i < processes && i < savedUsed.length; i++) {
                usedSoFar[i] = savedUsed[i];
            }
        } else {
            Arrays.fill(usedSoFar, 0);
        }
    }

    @Override
    public void saveAdditional(@NotNull CompoundTag nbtTags, @NotNull HolderLookup.Provider provider) {
        super.saveAdditional(nbtTags, provider);
        nbtTags.putIntArray(SerializationConstants.USED_SO_FAR, Arrays.copyOf(usedSoFar, usedSoFar.length));
    }

    @Override
    public IUpgradeData getUpgradeData(Provider provider) {
        return new ItemStackFluidToItemStackMachineUpgradeData(provider, redstone, getControlType(), energyContainer,
                progress, usedSoFar, fluidTank, fluidSlot, bucketSlot, energySlot, List.of(inputSlots),
                List.of(outputSlots), sorting, getComponents());
    }

    @Override
    public void parseUpgradeData(Provider provider, @NotNull IUpgradeData upgradeData) {
        if (upgradeData instanceof ItemStackFluidToItemStackMachineUpgradeData data) {
            this.redstone = data.redstone;
            setControlType(data.controlType);
            getEnergyContainer().setEnergy(data.energyContainer.getEnergy());
            this.sorting = data.sorting;
            this.energySlot.deserializeNBT(provider, data.energySlot.serializeNBT(provider));
            System.arraycopy(data.progress, 0, this.progress, 0, data.progress.length);
            for (int i = 0; i < data.inputSlots.size(); i++) {
                inputSlots[i].deserializeNBT(provider, data.inputSlots.get(i).serializeNBT(provider));
            }
            for (int i = 0; i < data.outputSlots.size(); i++) {
                outputSlots[i].setStack(data.outputSlots.get(i).getStack());
            }
            this.fluidTank.deserializeNBT(provider, data.stored.serializeNBT(provider));
            this.fluidSlot.deserializeNBT(provider, data.fluidSlot.serializeNBT(provider));
            this.bucketSlot.deserializeNBT(provider, data.bucketSlot.serializeNBT(provider));
            System.arraycopy(data.usedSoFar, 0, this.usedSoFar, 0, data.usedSoFar.length);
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
        return 11;
    }

    @Override
    public void dump() {
        fluidTank.setEmpty();
    }

}
