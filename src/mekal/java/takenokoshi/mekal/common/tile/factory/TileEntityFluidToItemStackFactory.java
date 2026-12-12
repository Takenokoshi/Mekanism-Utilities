package takenokoshi.mekal.common.tile.factory;

import java.util.List;
import java.util.Set;
import java.util.function.Predicate;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import mekanism.api.Action;
import mekanism.api.IContentsListener;
import mekanism.api.RelativeSide;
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
import mekanism.common.inventory.slot.OutputInventorySlot;
import mekanism.common.inventory.warning.WarningTracker.WarningType;
import mekanism.common.lib.transmitter.TransmissionType;
import mekanism.common.recipe.lookup.ISingleRecipeLookupHandler.FluidRecipeLookupHandler;
import mekanism.common.recipe.lookup.monitor.FactoryRecipeCacheLookupMonitor;
import mekanism.common.tile.component.ITileComponent;
import mekanism.common.tile.component.TileComponentEjector;
import mekanism.common.tile.component.config.ConfigInfo;
import mekanism.common.tile.component.config.DataType;
import mekanism.common.tile.component.config.slot.FluidSlotInfo;
import mekanism.common.tile.component.config.slot.InventorySlotInfo;
import mekanism.common.upgrade.IUpgradeData;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.fluids.FluidStack;
import takenokoshi.mekal.api.recipes.FluidToItemStackRecipe;
import takenokoshi.mekal.api.recipes.cache.MekALOneInputCachedRecipe;
import takenokoshi.mekal.common.tile.prefab.TileEntityFluidToItemStackMachine;
import takenokoshi.mekal.common.upgrade.FluidToItemStackMachineUpgradeData;

public abstract class TileEntityFluidToItemStackFactory
        extends TileEntityMekALFactory<FluidToItemStackRecipe>
        implements FluidRecipeLookupHandler<FluidToItemStackRecipe> {

    public static final List<RecipeError> TRACKED_ERROR_TYPES = List.of(
            RecipeError.NOT_ENOUGH_ENERGY,
            RecipeError.NOT_ENOUGH_INPUT,
            RecipeError.NOT_ENOUGH_OUTPUT_SPACE,
            RecipeError.INPUT_DOESNT_PRODUCE_OUTPUT);
    public static final Set<RecipeError> GLOBAL_ERROR_TYPES = Set.of(RecipeError.NOT_ENOUGH_ENERGY);

    protected MachineEnergyContainer<TileEntityFluidToItemStackFactory> energyContainer;
    protected IExtendedFluidTank[] inputTanks;
    protected IInventorySlot[] outputSlots;
    protected EnergyInventorySlot energySlot;

    protected final IInputHandler<FluidStack>[] inputHandlers;
    protected final IOutputHandler<ItemStack>[] outputHandlers;
    protected final int[] inputRequiredPerRecipe;

    public TileEntityFluidToItemStackFactory(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        this(blockProvider, pos, state, TileEntityFluidToItemStackMachine.BASE_TICKS_REQUIRED);
    }

    @SuppressWarnings("unchecked")
    public TileEntityFluidToItemStackFactory(Holder<Block> blockProvider, BlockPos pos, BlockState state,
            int baseTicksRequired) {
        super(blockProvider, pos, state, TRACKED_ERROR_TYPES, GLOBAL_ERROR_TYPES, baseTicksRequired);
        ConfigInfo itemConfig = configComponent.getConfig(TransmissionType.ITEM);
        itemConfig.addSlotInfo(DataType.OUTPUT, new InventorySlotInfo(false, true, outputSlots));
        itemConfig.addSlotInfo(DataType.ENERGY, new InventorySlotInfo(true, true, energySlot));
        itemConfig.setDataType(DataType.OUTPUT, RelativeSide.RIGHT);
        itemConfig.setDataType(DataType.ENERGY, RelativeSide.BACK);
        itemConfig.setCanEject(true);
        ConfigInfo fluidConfig = configComponent.getConfig(TransmissionType.FLUID);
        fluidConfig.addSlotInfo(DataType.INPUT, new FluidSlotInfo(true, false, inputTanks));
        for (RelativeSide side : RelativeSide.values()) {
            fluidConfig.setDataType(DataType.INPUT, side);
        }
        configComponent.setupInputConfig(TransmissionType.ENERGY, energyContainer);
        ejectorComponent = new TileComponentEjector(this);
        ejectorComponent.setOutputData(configComponent, TransmissionType.ITEM);
        this.inputHandlers = new IInputHandler[processes];
        this.outputHandlers = new IOutputHandler[processes];
        this.inputRequiredPerRecipe = new int[processes];
        for (int i = 0; i < processes; i++) {
            inputHandlers[i] = InputHelper.getInputHandler(inputTanks[i], RecipeError.NOT_ENOUGH_INPUT);
            outputHandlers[i] = OutputHelper.getOutputHandler(outputSlots[i], RecipeError.NOT_ENOUGH_OUTPUT_SPACE);
        }
    }

    @NotNull
    @Override
    protected IEnergyContainerHolder getInitialEnergyContainers(IContentsListener listener) {
        EnergyContainerHelper builder = EnergyContainerHelper.forSideWithConfig(this);
        builder.addContainer(energyContainer = MachineEnergyContainer.input(this, () -> {
            listener.onContentsChanged();
            for (FactoryRecipeCacheLookupMonitor<FluidToItemStackRecipe> cacheLookupMonitor : recipeCacheLookupMonitors) {
                cacheLookupMonitor.unpause();
            }
        }));
        return builder.build();
    }

    @Override
    protected @Nullable IFluidTankHolder getInitialFluidTanks(IContentsListener listener) {
        FluidTankHelper builder = FluidTankHelper.forSideWithConfig(this);
        inputTanks = new IExtendedFluidTank[processes];
        for (int i = 0; i < processes; i++) {
            int index = i;
            builder.addTank(inputTanks[i] = createInputTank(this::containsRecipe,
                    () -> {
                        recipeCacheLookupMonitors[index].onContentsChanged();
                        sortingNeeded = true;
                    }, i));
        }
        return builder.build();
    }

    protected IExtendedFluidTank createInputTank(Predicate<FluidStack> validator, IContentsListener listener,
            int index) {
        return BasicFluidTank.input(TileEntityFluidToItemStackMachine.MAX_FLUID, validator, listener);
    }

    @Override
    protected IInventorySlotHolder getInitialInventory(IContentsListener listener) {
        InventorySlotHelper builder = InventorySlotHelper.forSideWithConfig(this);
        this.outputSlots = new IInventorySlot[processes];
        for (int i = 0; i < processes; i++) {
            builder.addSlot(outputSlots[i] = createOutputSlot(recipeCacheLookupMonitors[i]::unpause,
                    getXpos(i), 67, i));
        }
        builder.addSlot(
                energySlot = EnergyInventorySlot.fillOrConvert(energyContainer, this::getLevel, listener, 7, 13));
        return builder.build();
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
    public @Nullable FluidToItemStackRecipe getRecipe(int cacheIndex) {
        return findFirstRecipe(inputHandlers[cacheIndex]);
    }

    @Override
    public @NotNull CachedRecipe<FluidToItemStackRecipe> createNewCachedRecipe(
            @NotNull FluidToItemStackRecipe recipe, int cacheIndex) {
        return MekALOneInputCachedRecipe
                .fluidToItem(recipe, recheckAllRecipeErrors[cacheIndex],
                        inputHandlers[cacheIndex], outputHandlers[cacheIndex])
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
    public void onCachedRecipeChanged(@Nullable CachedRecipe<FluidToItemStackRecipe> cachedRecipe, int cacheIndex) {
        if (cachedRecipe == null) {
            this.inputRequiredPerRecipe[cacheIndex] = 0;
        } else {
            this.inputRequiredPerRecipe[cacheIndex] = MathUtils.clampToInt(
                    cachedRecipe.getRecipe().getInput().getNeededAmount(this.inputTanks[cacheIndex].getFluid()));
        }
    }

    public IExtendedFluidTank getInputTank(int index) {
        return inputTanks[index];
    }

    @Override
    public FluidToItemStackMachineUpgradeData getUpgradeData(Provider provider) {
        return new FluidToItemStackMachineUpgradeData(provider, redstone, getControlType(), energyContainer, progress,
                energySlot, inputTanks, outputSlots, sorting, getComponents());
    }

    @Override
    public void parseUpgradeData(Provider provider, @NotNull IUpgradeData upgradeData) {
        if (upgradeData instanceof FluidToItemStackMachineUpgradeData data) {
            this.redstone = data.redstone;
            setControlType(data.controlType);
            getEnergyContainer().setEnergy(data.energyContainer.getEnergy());
            this.sorting = data.sorting;
            this.energySlot.deserializeNBT(provider, data.energySlot.serializeNBT(provider));
            System.arraycopy(data.progress, 0, this.progress, 0, data.progress.length);
            for (int i = 0; i < data.inputTanks.length; i++) {
                this.inputTanks[i].deserializeNBT(provider, data.inputTanks[i].serializeNBT(provider));
            }
            for (int i = 0; i < data.outputSlots.length; i++) {
                this.outputSlots[i].deserializeNBT(provider, data.outputSlots[i].serializeNBT(provider));
            }
            for (ITileComponent component : getComponents()) {
                component.read(data.components, provider);
            }
        } else {
            super.parseUpgradeData(provider, upgradeData);
        }
    }

    public MachineEnergyContainer<TileEntityFluidToItemStackFactory> getEnergyContainer() {
        return energyContainer;
    }

    @Override
    public int getExtraHeight() {
        return 10;
    }

    @Override
    protected void sort() {
        int targetIndex = -1;
        int targetOperations = 0;
        int emptyLines = 0;
        for (int i = 0; i < processes; i++) {
            if (inputTanks[i].isEmpty()) {
                emptyLines++;
            } else {
                if (inputRequiredPerRecipe[i] == 0) {
                    continue;
                }
                int operations = inputTanks[i].getFluidAmount() / inputRequiredPerRecipe[i];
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
        FluidStack sortingFluid = inputTanks[targetIndex].getFluid();
        if (extraOperations == 0) {
            inputTanks[targetIndex].shrinkStack(
                    (operationsPerLine * emptyLines) * inputRequiredPerRecipe[targetIndex],
                    Action.EXECUTE);
            for (int i = 0; i < processes; i++) {
                if (!inputTanks[i].isEmpty()) {
                    continue;
                }
                inputTanks[i]
                        .setStack(sortingFluid.copyWithAmount(inputRequiredPerRecipe[targetIndex] * operationsPerLine));
            }
        } else {
            inputTanks[targetIndex].shrinkStack(
                    (operationsPerLine * emptyLines + extraOperations - 1) * inputRequiredPerRecipe[targetIndex],
                    Action.EXECUTE);
            int emptyLineIndex = 0;
            for (int i = 0; i < processes; i++) {
                if (!inputTanks[i].isEmpty()) {
                    continue;
                }
                int operations = emptyLineIndex < extraOperations - 1 ? operationsPerLine + 1 : operationsPerLine;
                inputTanks[i].setStack(sortingFluid.copyWithAmount(inputRequiredPerRecipe[targetIndex] * operations));
                emptyLineIndex++;
            }
        }
    }

}
