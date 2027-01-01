package takenokoshi.mekut.common.tile.machine;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import mekanism.api.IContentsListener;
import mekanism.api.RelativeSide;
import mekanism.api.chemical.ChemicalStack;
import mekanism.api.chemical.IChemicalTank;
import mekanism.api.inventory.IInventorySlot;
import mekanism.api.recipes.cache.CachedRecipe;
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
import mekanism.common.inventory.container.sync.SyncableLong;
import mekanism.common.inventory.slot.EnergyInventorySlot;
import mekanism.common.lib.transmitter.TransmissionType;
import mekanism.common.recipe.IMekanismRecipeTypeProvider;
import mekanism.common.tile.component.TileComponentEjector;
import mekanism.common.tile.component.config.ConfigInfo;
import mekanism.common.tile.component.config.DataType;
import mekanism.common.tile.component.config.slot.ChemicalSlotInfo;
import mekanism.common.tile.prefab.TileEntityProgressMachine;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import takenokoshi.mekal.common.RelativeOffset;
import takenokoshi.mekal.common.capabilities.energy.AdvancedUsageEnergyContainer;
import takenokoshi.mekal.common.tile.interfaces.IBoundingSideConfig;
import takenokoshi.mekal.common.util.MekALChemicalTankUtils;
import takenokoshi.mekut.api.recipes.RefiningRecipe;
import takenokoshi.mekut.api.recipes.cache.RefiningCachedRecipe;
import takenokoshi.mekut.client.recipe_viewer.type.MekUtRVRecipeType;
import takenokoshi.mekut.common.inventory.slot.ExpandedInputInventorySlot;
import takenokoshi.mekut.common.inventory.slot.ExpandedOutputInventorySlot;
import takenokoshi.mekut.common.recipe.MekUtRecipeType;
import takenokoshi.mekut.common.recipe.lookup.RefiningRecipeCacheLookupHandler;
import takenokoshi.mekut.common.recipe.lookup.cache.RefiningRecipeCache;

public class TileEntityRefiner extends TileEntityProgressMachine<RefiningRecipe>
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

    protected IInventorySlot inputSlot, catalystSlot, outputSlot;
    protected IChemicalTank firstChemicalTank, secondChemicalTank;
    protected MachineEnergyContainer<?> energyContainer;
    protected EnergyInventorySlot energySlot;

    protected IInputHandler<ItemStack> itemInputHandler, catalystHandler;
    protected IInputHandler<ChemicalStack> firstChemicalInputHandler, secondChemicalInputHandler;
    protected IOutputHandler<ItemStack> outputHandler;
    protected long lastEnergyUsed;

    public TileEntityRefiner(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        super(blockProvider, pos, state, TRACKED_ERROR_TYPES, 200);
        configComponent.setupItemIOExtraConfig(inputSlot, outputSlot, catalystSlot, energySlot);

        ConfigInfo chemicalConfig = configComponent.getConfig(TransmissionType.CHEMICAL);
        if (chemicalConfig != null) {
            chemicalConfig.addSlotInfo(DataType.INPUT_1, new ChemicalSlotInfo(true, false, firstChemicalTank));
            chemicalConfig.addSlotInfo(DataType.INPUT_2, new ChemicalSlotInfo(true, false, secondChemicalTank));
        }
        configComponent.setupInputConfig(TransmissionType.ENERGY, energyContainer);
        ejectorComponent = new TileComponentEjector(this);

        this.itemInputHandler = InputHelper.getInputHandler(inputSlot, RecipeError.NOT_ENOUGH_INPUT);
        this.catalystHandler = InputHelper.getInputHandler(catalystSlot, RecipeError.NOT_ENOUGH_SECONDARY_INPUT);
        this.firstChemicalInputHandler = InputHelper.getInputHandler(firstChemicalTank,
                RecipeError.NOT_ENOUGH_SECONDARY_INPUT);
        this.secondChemicalInputHandler = InputHelper.getInputHandler(secondChemicalTank,
                RecipeError.NOT_ENOUGH_SECONDARY_INPUT);
        this.outputHandler = OutputHelper.getOutputHandler(outputSlot, RecipeError.NOT_ENOUGH_OUTPUT_SPACE);
    }

    @Override
    protected IChemicalTankHolder getInitialChemicalTanks(IContentsListener listener,
            IContentsListener recipeCacheListener, IContentsListener recipeCacheUnpauseListener) {
        ChemicalTankHelper builder = ChemicalTankHelper.forSideWithConfig(this);
        builder.addTank(firstChemicalTank = MekALChemicalTankUtils.createInputTankRedioactiveEnabled(
                50_000L,
                stack -> containsFisrtChemicalRecipeWithOther(
                        itemInputHandler.getInput(),
                        catalystHandler.getInput(),
                        stack,
                        secondChemicalInputHandler.getInput()),
                this::containsFirstChemicalRecipe,
                recipeCacheListener));
        builder.addTank(secondChemicalTank = MekALChemicalTankUtils.createInputTankRedioactiveEnabled(
                50_000L,
                stack -> containsSecondChemicalRecipeWithOther(
                        itemInputHandler.getInput(),
                        catalystHandler.getInput(),
                        firstChemicalInputHandler.getInput(),
                        stack),
                this::containsSecondChemicalRecipe,
                recipeCacheListener));
        return builder.build();
    }

    @NotNull
    @Override
    protected IEnergyContainerHolder getInitialEnergyContainers(IContentsListener listener,
            IContentsListener recipeCacheListener, IContentsListener recipeCacheUnpauseListener) {
        EnergyContainerHelper builder = EnergyContainerHelper.forSideWithConfig(this);
        builder.addContainer(energyContainer = AdvancedUsageEnergyContainer.input(this, recipeCacheUnpauseListener));
        return builder.build();
    }

    @Override
    protected IInventorySlotHolder getInitialInventory(IContentsListener listener,
            IContentsListener recipeCacheListener, IContentsListener recipeCacheUnpauseListener) {
        InventorySlotHelper builder = InventorySlotHelper.forSideWithConfig(this);
        builder.addSlot(inputSlot = new ExpandedInputInventorySlot(
                stack -> containsItemRecipeWithOther(
                        stack,
                        catalystHandler.getInput(),
                        firstChemicalInputHandler.getInput(),
                        secondChemicalInputHandler.getInput()),
                this::containsItemRecipe,
                recipeCacheListener, 51, 43));
        builder.addSlot(catalystSlot = new ExpandedInputInventorySlot(
                stack -> containsCatalystRecipeWithOther(
                        itemInputHandler.getInput(),
                        stack,
                        firstChemicalInputHandler.getInput(),
                        secondChemicalInputHandler.getInput()),
                this::containsCatalystRecipe,
                recipeCacheListener, 23, 35));
        builder.addSlot(outputSlot = new ExpandedOutputInventorySlot(recipeCacheUnpauseListener, 109, 43));
        builder.addSlot(
                energySlot = EnergyInventorySlot.fillOrConvert(energyContainer, this::getLevel, listener, 143, 35));
        return builder.build();
    }

    @Override
    protected boolean onUpdateServer() {
        boolean sendUpdatePacket = super.onUpdateServer();
        energySlot.fillContainerOrConvert();
        lastEnergyUsed = recipeCacheLookupMonitor.updateAndProcess(energyContainer);
        return sendUpdatePacket;
    }

    @Override
    public @Nullable RefiningRecipe getRecipe(int cacheIndex) {
        return findFirstRecipe(itemInputHandler, catalystHandler, firstChemicalInputHandler,
                secondChemicalInputHandler);
    }

    @Override
    public @NotNull CachedRecipe<RefiningRecipe> createNewCachedRecipe(@NotNull RefiningRecipe recipe, int cacheIndex) {
        return new RefiningCachedRecipe(recipe, recheckAllRecipeErrors,
                itemInputHandler, catalystHandler, firstChemicalInputHandler, secondChemicalInputHandler,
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
    public @NotNull IMekanismRecipeTypeProvider<?, RefiningRecipe, RefiningRecipeCache> getRecipeType() {
        return MekUtRecipeType.REFINING;
    }

    public MachineEnergyContainer<?> getEnergyContainer() {
        return energyContainer;
    }

    public IChemicalTank getFirstChemicalTank() {
        return firstChemicalTank;
    }

    public IChemicalTank getSecondChemicalTank() {
        return secondChemicalTank;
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
    public RelativeOffset getRelativeOffset(RelativeSide side) {
        return RELATIVE_OFFSETS.get(side);
    }

    @Override
    public @Nullable IRecipeViewerRecipeType<RefiningRecipe> recipeViewerType() {
        return MekUtRVRecipeType.REFINING;
    }

}
