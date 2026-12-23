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
import mekanism.api.recipes.cache.CachedRecipe;
import mekanism.api.recipes.cache.CachedRecipe.OperationTracker.RecipeError;
import mekanism.api.recipes.inputs.IInputHandler;
import mekanism.api.recipes.inputs.InputHelper;
import mekanism.api.recipes.outputs.IOutputHandler;
import mekanism.common.capabilities.energy.MachineEnergyContainer;
import mekanism.common.capabilities.holder.chemical.ChemicalTankHelper;
import mekanism.common.capabilities.holder.chemical.IChemicalTankHolder;
import mekanism.common.capabilities.holder.energy.EnergyContainerHelper;
import mekanism.common.capabilities.holder.energy.IEnergyContainerHolder;
import mekanism.common.capabilities.holder.slot.IInventorySlotHolder;
import mekanism.common.capabilities.holder.slot.InventorySlotHelper;
import mekanism.common.inventory.container.MekanismContainer;
import mekanism.common.inventory.container.slot.SlotOverlay;
import mekanism.common.inventory.container.sync.SyncableLong;
import mekanism.common.inventory.slot.EnergyInventorySlot;
import mekanism.common.inventory.slot.chemical.ChemicalInventorySlot;
import mekanism.common.lib.transmitter.TransmissionType;
import mekanism.common.recipe.lookup.ISingleRecipeLookupHandler.ChemicalRecipeLookupHandler;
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
import takenokoshi.mekal.api.recipes.ChemicalToDoubleChemicalRecipe;
import takenokoshi.mekal.api.recipes.cache.MekALOneInputCachedRecipe;
import takenokoshi.mekal.api.recipes.cache.MekALRecipeErrors;
import takenokoshi.mekal.api.recipes.outputs.DoubleChemicalRecipeOutput;
import takenokoshi.mekal.api.recipes.outputs.MekALOutputHelper;
import takenokoshi.mekal.common.util.MekALChemicalTankUtils;
import takenokoshi.mekal.common.util.MekALUpgradeUtils;

public abstract class TileEntityChemicalToDoubleChemicalMachine
        extends TileEntityRecipeMachine<ChemicalToDoubleChemicalRecipe>
        implements ChemicalRecipeLookupHandler<ChemicalToDoubleChemicalRecipe> {

    public static final Long TANK_CAPACITY = 10_000L;

    protected static final List<RecipeError> TRACKED_ERROR_TYPES = List.of(
            RecipeError.NOT_ENOUGH_ENERGY,
            RecipeError.NOT_ENOUGH_INPUT,
            MekALRecipeErrors.NOT_ENOUGH_MAIN_OUTPUT_SPACE,
            MekALRecipeErrors.NOT_ENOUGH_SECONDARY_OUTPUT_SPACE,
            RecipeError.INPUT_DOESNT_PRODUCE_OUTPUT);

    protected IChemicalTank inputTank, mainOutputTank, secondaryOutputTank;
    protected MachineEnergyContainer<TileEntityChemicalToDoubleChemicalMachine> energyContainer;
    protected ChemicalInventorySlot inputSlot, mainOutputSlot, secondaryOutputSlot;
    protected EnergyInventorySlot energySlot;

    protected final IInputHandler<ChemicalStack> inputHandler;
    protected final IOutputHandler<DoubleChemicalRecipeOutput> outputHandler;

    protected int operationsPerTick;

    protected long lastEnergyUsed;

    protected TileEntityChemicalToDoubleChemicalMachine(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        super(blockProvider, pos, state, TRACKED_ERROR_TYPES);
        ConfigInfo chemicalConfig = configComponent.getConfig(TransmissionType.CHEMICAL);
        chemicalConfig.addSlotInfo(DataType.INPUT, new ChemicalSlotInfo(true, false, List.of(inputTank)));
        chemicalConfig.addSlotInfo(DataType.OUTPUT_1, new ChemicalSlotInfo(false, true, List.of(mainOutputTank)));
        chemicalConfig.addSlotInfo(DataType.OUTPUT_2, new ChemicalSlotInfo(false, true, List.of(secondaryOutputTank)));
        chemicalConfig.addSlotInfo(DataType.INPUT_OUTPUT,
                new ChemicalSlotInfo(true, true, List.of(inputTank, mainOutputTank, secondaryOutputTank)));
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
        itemConfig.addSlotInfo(DataType.INPUT, new InventorySlotInfo(true, true, List.of(inputSlot)));
        itemConfig.addSlotInfo(DataType.OUTPUT_1, new InventorySlotInfo(true, true, List.of(mainOutputSlot)));
        itemConfig.addSlotInfo(DataType.OUTPUT_2, new InventorySlotInfo(true, true, List.of(secondaryOutputSlot)));
        itemConfig.addSlotInfo(DataType.INPUT_OUTPUT, new InventorySlotInfo(true, true,
                List.of(inputSlot, mainOutputSlot, secondaryOutputSlot)));
        itemConfig.addSlotInfo(DataType.ENERGY, new InventorySlotInfo(true, true, List.of(energySlot)));
        itemConfig.addSlotInfo(DataType.ENERGY, new InventorySlotInfo(true, true, List.of(energySlot)));
        itemConfig.setDataType(DataType.INPUT, RelativeSide.FRONT);
        itemConfig.setDataType(DataType.INPUT, RelativeSide.LEFT);
        itemConfig.setDataType(DataType.INPUT, RelativeSide.TOP);
        itemConfig.setDataType(DataType.OUTPUT_1, RelativeSide.RIGHT);
        itemConfig.setDataType(DataType.OUTPUT_2, RelativeSide.BOTTOM);
        itemConfig.setDataType(DataType.ENERGY, RelativeSide.BACK);
        itemConfig.setCanEject(true);
        itemConfig.setEjecting(false);
        configComponent.setupInputConfig(TransmissionType.ENERGY, energyContainer);
        ejectorComponent = new TileComponentEjector(this, () -> Long.MAX_VALUE).setOutputData(configComponent,
                TransmissionType.CHEMICAL, TransmissionType.ITEM);
        ejectorComponent.setCanChemicalTankEject((type, tank) -> tank != inputTank);
        this.inputHandler = InputHelper.getInputHandler(inputTank, RecipeError.NOT_ENOUGH_INPUT);
        this.outputHandler = MekALOutputHelper.getOutputHandler(
                mainOutputTank, MekALRecipeErrors.NOT_ENOUGH_MAIN_OUTPUT_SPACE,
                secondaryOutputTank, MekALRecipeErrors.NOT_ENOUGH_SECONDARY_OUTPUT_SPACE);
        this.operationsPerTick = getBaseOperationsPerTick();
    }

    @NotNull
    @Override
    protected IChemicalTankHolder getInitialChemicalTanks(IContentsListener listener,
            IContentsListener recipeCacheListener, IContentsListener recipeCacheUnpauseListener) {
        ChemicalTankHelper builder = ChemicalTankHelper.forSideWithConfig(this);
        builder.addTank(inputTank = MekALChemicalTankUtils.createInputTank(
                isRadioactiveInputEnabled(),
                getInitialChemicalTankCapacity(),
                this::containsRecipe,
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

    @NotNull
    @Override
    protected IInventorySlotHolder getInitialInventory(IContentsListener listener,
            IContentsListener recipeCacheListener, IContentsListener recipeCacheUnpauseListener) {
        InventorySlotHelper builder = InventorySlotHelper.forSideWithConfig(this);
        builder.addSlot(inputSlot = ChemicalInventorySlot.fillOrConvert(inputTank, this::getLevel, listener,
                28, 56)).setSlotOverlay(SlotOverlay.MINUS);
        builder.addSlot(mainOutputSlot = ChemicalInventorySlot.drain(mainOutputTank, listener,
                152, 36)).setSlotOverlay(SlotOverlay.PLUS);
        builder.addSlot(secondaryOutputSlot = ChemicalInventorySlot.drain(secondaryOutputTank, listener,
                152, 56)).setSlotOverlay(SlotOverlay.PLUS);
        builder.addSlot(energySlot = EnergyInventorySlot.fillOrConvert(energyContainer, this::getLevel, listener,
                152, 14));
        return builder.build();
    }

    @Override
    protected boolean onUpdateServer() {
        boolean sendUpdatePacket = super.onUpdateServer();
        inputSlot.fillTankOrConvert();
        mainOutputSlot.drainTank();
        secondaryOutputSlot.drainTank();
        energySlot.fillContainerOrConvert();
        lastEnergyUsed = recipeCacheLookupMonitor.updateAndProcess(energyContainer);
        return sendUpdatePacket;
    }

    @Override
    public @NotNull CachedRecipe<ChemicalToDoubleChemicalRecipe> createNewCachedRecipe(
            @NotNull ChemicalToDoubleChemicalRecipe recipe, int cacheIndex) {
        return MekALOneInputCachedRecipe
                .chemicalToDoubleChemical(recipe, recheckAllRecipeErrors, inputHandler, outputHandler)
                .setErrorsChanged(this::onErrorsChanged)
                .setCanHolderFunction(this::canFunction)
                .setActive(this::setActive)
                .setEnergyRequirements(energyContainer::getEnergyPerTick, energyContainer)
                .setOnFinish(this::markForSave)
                .setBaselineMaxOperations(this::getOperationsPerTick);
    }

    @Override
    public @Nullable ChemicalToDoubleChemicalRecipe getRecipe(int cacheIndex) {
        return findFirstRecipe(inputHandler);
    }

    public int getOperationsPerTick() {
        return operationsPerTick;
    }

    public MachineEnergyContainer<TileEntityChemicalToDoubleChemicalMachine> getEnergyContainer() {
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

    protected int getBaseOperationsPerTick() {
        return 1;
    }

    public IChemicalTank getInputTank() {
        return inputTank;
    }

    public IChemicalTank getMainOutputTank() {
        return mainOutputTank;
    }

    public IChemicalTank getSecondaryOutputTank() {
        return secondaryOutputTank;
    }

    @Override
    public void addContainerTrackers(MekanismContainer container) {
        super.addContainerTrackers(container);
        container.track(SyncableLong.create(this::getEnergyUsed, v -> lastEnergyUsed = v));
    }
}
