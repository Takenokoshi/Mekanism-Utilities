package takenokoshi.mekal.common.tile.factory;

import java.util.List;
import java.util.Set;
import java.util.function.Predicate;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import mekanism.api.Action;
import mekanism.api.IContentsListener;
import mekanism.api.RelativeSide;
import mekanism.api.chemical.BasicChemicalTank;
import mekanism.api.chemical.ChemicalStack;
import mekanism.api.chemical.IChemicalTank;
import mekanism.api.inventory.IInventorySlot;
import mekanism.api.math.MathUtils;
import mekanism.api.recipes.ItemStackToChemicalRecipe;
import mekanism.api.recipes.cache.CachedRecipe;
import mekanism.api.recipes.cache.CachedRecipe.OperationTracker.RecipeError;
import mekanism.api.recipes.cache.OneInputCachedRecipe;
import mekanism.api.recipes.inputs.IInputHandler;
import mekanism.api.recipes.inputs.InputHelper;
import mekanism.api.recipes.outputs.IOutputHandler;
import mekanism.api.recipes.outputs.OutputHelper;
import mekanism.common.capabilities.holder.chemical.ChemicalTankHelper;
import mekanism.common.capabilities.holder.chemical.IChemicalTankHolder;
import mekanism.common.capabilities.holder.slot.IInventorySlotHolder;
import mekanism.common.capabilities.holder.slot.InventorySlotHelper;
import mekanism.common.inventory.slot.BasicInventorySlot;
import mekanism.common.inventory.slot.EnergyInventorySlot;
import mekanism.common.inventory.slot.InputInventorySlot;
import mekanism.common.inventory.warning.WarningTracker.WarningType;
import mekanism.common.lib.transmitter.TransmissionType;
import mekanism.common.recipe.lookup.ISingleRecipeLookupHandler.ItemRecipeLookupHandler;
import mekanism.common.tile.component.ITileComponent;
import mekanism.common.tile.component.TileComponentEjector;
import mekanism.common.tile.component.config.ConfigInfo;
import mekanism.common.tile.component.config.DataType;
import mekanism.common.tile.component.config.slot.ChemicalSlotInfo;
import mekanism.common.upgrade.IUpgradeData;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import takenokoshi.mekal.common.tile.machine.TileEntityItemStackToChemicalMachine;
import takenokoshi.mekal.common.upgrade.ItemStackToChemicalUpgradeData;

public abstract class TileEntityItemStackToChemicalFactory extends TileEntityMekALFactory<ItemStackToChemicalRecipe>
        implements ItemRecipeLookupHandler<ItemStackToChemicalRecipe> {

    public static final List<RecipeError> TRACKED_ERROR_TYPES = List.of(
            RecipeError.NOT_ENOUGH_ENERGY,
            RecipeError.NOT_ENOUGH_INPUT,
            RecipeError.NOT_ENOUGH_OUTPUT_SPACE,
            RecipeError.INPUT_DOESNT_PRODUCE_OUTPUT);
    public static final Set<RecipeError> GLOBAL_ERROR_TYPES = Set.of(RecipeError.NOT_ENOUGH_ENERGY);

    protected IInventorySlot[] inputSlots;
    protected IChemicalTank[] outputTanks;
    protected IInventorySlot chemicalSlot; // Just for Normal machine.
    protected EnergyInventorySlot energySlot;

    protected final IInputHandler<ItemStack>[] inputHandlers;
    protected final IOutputHandler<ChemicalStack>[] outputHandlers;
    protected final int[] inputRequiredPerRecipe;

    public TileEntityItemStackToChemicalFactory(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        this(blockProvider, pos, state, TileEntityItemStackToChemicalMachine.BASE_TICKS_REQUIRED);

    }

    @SuppressWarnings("unchecked")
    public TileEntityItemStackToChemicalFactory(Holder<Block> blockProvider, BlockPos pos, BlockState state,
            int baseTicksRequired) {
        super(blockProvider, pos, state, TRACKED_ERROR_TYPES, GLOBAL_ERROR_TYPES, baseTicksRequired);
        configComponent.setupItemIOConfig(List.of(inputSlots), List.of(chemicalSlot), energySlot, false);
        ConfigInfo chemicalConfig = configComponent.getConfig(TransmissionType.CHEMICAL);
        chemicalConfig.addSlotInfo(DataType.OUTPUT, new ChemicalSlotInfo(false, true, outputTanks));
        chemicalConfig.setCanEject(true);
        chemicalConfig.setEjecting(true);
        chemicalConfig.setDataType(DataType.OUTPUT, RelativeSide.RIGHT);
        configComponent.setupInputConfig(TransmissionType.ENERGY, energyContainer);

        ejectorComponent = new TileComponentEjector(this);
        ejectorComponent.setOutputData(configComponent, TransmissionType.CHEMICAL);
        this.inputHandlers = new IInputHandler[processes];
        this.outputHandlers = new IOutputHandler[processes];
        this.inputRequiredPerRecipe = new int[processes];
        for (int i = 0; i < processes; i++) {
            inputHandlers[i] = InputHelper.getInputHandler(inputSlots[i], RecipeError.NOT_ENOUGH_INPUT);
            outputHandlers[i] = OutputHelper.getOutputHandler(outputTanks[i], RecipeError.NOT_ENOUGH_OUTPUT_SPACE);
        }
    }

    @Override
    public @NotNull IChemicalTankHolder getInitialChemicalTanks(IContentsListener listener) {
        ChemicalTankHelper builder = ChemicalTankHelper.forSideWithConfig(this);
        outputTanks = new IChemicalTank[processes];
        for (int i = 0; i < processes; i++) {
            builder.addTank(outputTanks[i] = BasicChemicalTank.output(getInitialChemicalTankCapacity(),
                    recipeCacheLookupMonitors[i]::unpause));
        }
        return builder.build();
    }

    protected long getInitialChemicalTankCapacity() {
        return TileEntityItemStackToChemicalMachine.MAX_GAS;
    }

    @Override
    protected IInventorySlotHolder getInitialInventory(IContentsListener listener) {
        InventorySlotHelper builder = InventorySlotHelper.forSideWithConfig(this);
        this.inputSlots = new IInventorySlot[processes];
        for (int i = 0; i < processes; i++) {
            int index = i;
            builder.addSlot(inputSlots[i] = createInputSlot(this::containsRecipe,
                    () -> {
                        recipeCacheLookupMonitors[index].onContentsChanged();
                        sortingNeeded = true;
                    },
                    getXpos(i), 13, i));
        }
        builder.addSlot(chemicalSlot = BasicInventorySlot.at(listener, 7, 31));
        builder.addSlot(
                energySlot = EnergyInventorySlot.fillOrConvert(energyContainer, this::getLevel, listener, 7, 13));
        return builder.build();
    }

    /** 返り値を変えればMekExtrasのファクトリー用スロットも使える */
    protected IInventorySlot createInputSlot(Predicate<ItemStack> isItemVaild, IContentsListener listener,
            int x, int y, int index) {
        InputInventorySlot result = InputInventorySlot.at(isItemVaild, listener, x, y);
        result.tracksWarnings(slot -> slot.warning(WarningType.NO_MATCHING_RECIPE,
                getWarningCheck(RecipeError.NOT_ENOUGH_INPUT, index)));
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
    public @Nullable ItemStackToChemicalRecipe getRecipe(int cacheIndex) {
        return findFirstRecipe(inputHandlers[cacheIndex]);
    }

    @Override
    public @NotNull CachedRecipe<ItemStackToChemicalRecipe> createNewCachedRecipe(
            @NotNull ItemStackToChemicalRecipe recipe, int cacheIndex) {
        return OneInputCachedRecipe
                .itemToChemical(recipe, recheckAllRecipeErrors[cacheIndex],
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
    public void onCachedRecipeChanged(@Nullable CachedRecipe<ItemStackToChemicalRecipe> cachedRecipe, int cacheIndex) {
        super.onCachedRecipeChanged(cachedRecipe, cacheIndex);
        if (cachedRecipe == null) {
            this.inputRequiredPerRecipe[cacheIndex] = 0;
        } else {
            this.inputRequiredPerRecipe[cacheIndex] = MathUtils.clampToInt(
                    cachedRecipe.getRecipe().getInput().getNeededAmount(this.inputSlots[cacheIndex].getStack()));
        }
    }

    @Override
    public @Nullable IUpgradeData getUpgradeData(Provider provider) {
        return new ItemStackToChemicalUpgradeData(provider, redstone, getControlType(), energyContainer, progress,
                energySlot, inputSlots, outputTanks, chemicalSlot, sorting, getComponents());
    }

    @Override
    public void parseUpgradeData(Provider provider, @NotNull IUpgradeData upgradeData) {
        if (upgradeData instanceof ItemStackToChemicalUpgradeData data) {
            redstone = data.redstone;
            setControlType(data.controlType);
            getEnergyContainer().setEnergy(data.energyContainer.getEnergy());
            sorting = data.sorting;
            energySlot.deserializeNBT(provider, data.energySlot.serializeNBT(provider));
            System.arraycopy(data.progress, 0, progress, 0, data.progress.length);
            for (int i = 0; i < data.inputSlots.length; i++) {
                inputSlots[i].deserializeNBT(provider, data.inputSlots[i].serializeNBT(provider));
            }
            for (int i = 0; i < data.outputTanks.length; i++) {
                outputTanks[i].deserializeNBT(provider, data.outputTanks[i].serializeNBT(provider));
            }
            chemicalSlot.deserializeNBT(provider, data.chemicalSlot.serializeNBT(provider));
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
                if (inputRequiredPerRecipe[i] == 0) {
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

    public IChemicalTank getOutputTank(int index){
        return outputTanks[index];
    }

    @Override
    public int getExtraHeight() {
        return 10;
    }

}
