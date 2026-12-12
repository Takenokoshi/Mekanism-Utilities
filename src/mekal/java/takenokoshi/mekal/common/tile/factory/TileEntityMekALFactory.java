package takenokoshi.mekal.common.tile.factory;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.function.BooleanSupplier;

import org.jetbrains.annotations.NotNull;

import it.unimi.dsi.fastutil.ints.IntArraySet;
import it.unimi.dsi.fastutil.ints.IntSet;
import mekanism.api.IContentsListener;
import mekanism.api.SerializationConstants;
import mekanism.api.Upgrade;
import mekanism.api.recipes.MekanismRecipe;
import mekanism.api.recipes.cache.CachedRecipe.OperationTracker.RecipeError;
import mekanism.common.block.attribute.Attribute;
import mekanism.common.capabilities.energy.MachineEnergyContainer;
import mekanism.common.capabilities.holder.energy.EnergyContainerHelper;
import mekanism.common.capabilities.holder.energy.IEnergyContainerHolder;
import mekanism.common.inventory.container.MekanismContainer;
import mekanism.common.inventory.container.sync.SyncableBoolean;
import mekanism.common.inventory.container.sync.SyncableInt;
import mekanism.common.inventory.container.sync.SyncableLong;
import mekanism.common.recipe.lookup.IRecipeLookupHandler;
import mekanism.common.recipe.lookup.monitor.FactoryRecipeCacheLookupMonitor;
import mekanism.common.registries.MekanismDataComponents;
import mekanism.common.tier.FactoryTier;
import mekanism.common.tile.prefab.TileEntityConfigurableMachine;
import mekanism.common.tile.prefab.TileEntityRecipeMachine;
import mekanism.common.util.MekanismUtils;
import mekanism.common.util.NBTUtils;
import mekanism.common.util.UpgradeUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import takenokoshi.mekal.common.tile.interfaces.IHasGuiSizeOffset;
import takenokoshi.mekal.common.tile.interfaces.ISortableFactory;
import takenokoshi.mekal.common.util.MekALUpgradeUtils;

/**
 * スロットやタンク、エネルギーコンテナのフィールドはサブクラスで管理させる
 * (configComponent/ejectorComponentも同様)
 * このクラスはファクトリーとしての基礎部分のみを提供する
 */
public abstract class TileEntityMekALFactory<RECIPE extends MekanismRecipe<?>>
        extends TileEntityConfigurableMachine
        implements IRecipeLookupHandler<RECIPE>, IHasGuiSizeOffset, ISortableFactory {

    public static final int BASE_WIDTH = 176, BASE_HEIGHT = 166, BASE_PROGRESS_HEIGHT = 33;

    protected FactoryRecipeCacheLookupMonitor<RECIPE>[] recipeCacheLookupMonitors;
    protected BooleanSupplier[] recheckAllRecipeErrors;
    protected final ErrorTracker errorTracker;
    protected final boolean[] activeStates;

    public int processes;
    public final int[] progress;

    protected final int baseTicksRequired;

    protected int ticksRequired;
    protected int operationsPerTick = 1;
    protected boolean sorting;
    protected boolean sortingNeeded = true;
    protected long lastUsage = 0L;

    protected MachineEnergyContainer<TileEntityMekALFactory<RECIPE>> energyContainer;

    public TileEntityMekALFactory(Holder<Block> blockProvider, BlockPos pos, BlockState state,
            List<RecipeError> errorTypes, Set<RecipeError> globalErrorTypes,
            int baseTicksRequired) {
        super(blockProvider, pos, state);
        progress = new int[this.processes];
        activeStates = new boolean[this.processes];
        recheckAllRecipeErrors = new BooleanSupplier[this.processes];
        for (int i = 0; i < recheckAllRecipeErrors.length; i++) {
            recheckAllRecipeErrors[i] = TileEntityRecipeMachine.shouldRecheckAllErrors(this);
        }
        this.errorTracker = new ErrorTracker(errorTypes, globalErrorTypes, this.processes);
        this.baseTicksRequired = baseTicksRequired;
        this.ticksRequired = this.baseTicksRequired;
    }

    @SuppressWarnings("unchecked")
    @Override
    protected void presetVariables() {
        super.presetVariables();
        processes = getInitialProcesses();
        recipeCacheLookupMonitors = new FactoryRecipeCacheLookupMonitor[processes];
        Runnable setSortingNeeded = () -> sortingNeeded = true;
        for (int i = 0; i < recipeCacheLookupMonitors.length; i++) {
            recipeCacheLookupMonitors[i] = createNewCacheMonitor(i, setSortingNeeded);
        }
    }

    protected FactoryRecipeCacheLookupMonitor<RECIPE> createNewCacheMonitor(int index, Runnable setSortingNeeded) {
        return new FactoryRecipeCacheLookupMonitor<>(this, index, setSortingNeeded);
    }

    /**
     * 中身を変えれば MekExtras や EMExtras のファクトリーティアにも対応可能
     * MekUtでもオリジナルのファクトリーティアを実装する予定がある
     */
    protected int getInitialProcesses() {
        return Attribute.getTier(getBlockHolder(), FactoryTier.class).processes;
    }

    @NotNull
    @Override
    protected IEnergyContainerHolder getInitialEnergyContainers(IContentsListener listener) {
        EnergyContainerHelper builder = EnergyContainerHelper.forSideWithConfig(this);
        builder.addContainer(energyContainer = MachineEnergyContainer.input(this, () -> {
            listener.onContentsChanged();
            for (FactoryRecipeCacheLookupMonitor<RECIPE> cacheLookupMonitor : recipeCacheLookupMonitors) {
                cacheLookupMonitor.unpause();
            }
        }));
        return builder.build();
    }

    public BooleanSupplier getWarningCheck(RecipeError error, int processIndex) {
        return errorTracker.getWarningCheck(error, processIndex);
    }

    @Override
    public void clearRecipeErrors(int cacheIndex) {
        Arrays.fill(errorTracker.trackedErrors[cacheIndex], false);
    }

    protected void setActiveState(boolean state, int cacheIndex) {
        activeStates[cacheIndex] = state;
    }

    public int getProgress(int cacheIndex) {
        return progress[cacheIndex];
    }

    @Override
    public int getSavedOperatingTicks(int cacheIndex) {
        return getProgress(cacheIndex);
    }

    public double getScaledProgress(int i, int process) {
        return (double) getProgress(process) * i / ticksRequired;
    }

    public void toggleSorting() {
        sorting = !isSorting();
        markForSave();
    }

    public boolean isSorting() {
        return sorting;
    }

    public long getLastUsage() {
        return lastUsage;
    }

    public int getTicksRequired() {
        return ticksRequired;
    }

    public int getOperationsPerTick() {
        return this.operationsPerTick;
    }

    @Override
    public void loadAdditional(@NotNull CompoundTag nbt, @NotNull HolderLookup.Provider provider) {
        super.loadAdditional(nbt, provider);
        if (nbt.contains(SerializationConstants.PROGRESS, Tag.TAG_INT_ARRAY)) {
            int[] savedProgress = nbt.getIntArray(SerializationConstants.PROGRESS);
            if (processes != savedProgress.length) {
                Arrays.fill(progress, 0);
            }
            for (int i = 0; i < processes && i < savedProgress.length; i++) {
                progress[i] = savedProgress[i];
            }
        }
    }

    @Override
    public void saveAdditional(@NotNull CompoundTag nbtTags, @NotNull HolderLookup.Provider provider) {
        super.saveAdditional(nbtTags, provider);
        nbtTags.putIntArray(SerializationConstants.PROGRESS, Arrays.copyOf(progress, progress.length));
    }

    @Override
    public void writeSustainedData(HolderLookup.Provider provider, CompoundTag data) {
        super.writeSustainedData(provider, data);
        data.putBoolean(SerializationConstants.SORTING, isSorting());
    }

    @Override
    public void readSustainedData(HolderLookup.Provider provider, @NotNull CompoundTag data) {
        super.readSustainedData(provider, data);
        NBTUtils.setBooleanIfPresent(data, SerializationConstants.SORTING, value -> sorting = value);
    }

    @Override
    protected void collectImplicitComponents(@NotNull DataComponentMap.Builder builder) {
        super.collectImplicitComponents(builder);
        builder.set(MekanismDataComponents.SORTING, isSorting());
    }

    @Override
    protected void applyImplicitComponents(@NotNull BlockEntity.DataComponentInput input) {
        super.applyImplicitComponents(input);
        sorting = input.getOrDefault(MekanismDataComponents.SORTING, sorting);
    }

    @Override
    public void recalculateUpgrades(Upgrade upgrade) {
        super.recalculateUpgrades(upgrade);
        if (MekALUpgradeUtils.isSpeedModifier(upgrade)) {
            ticksRequired = MekanismUtils.getTicks(this, baseTicksRequired);
            operationsPerTick = MekanismUtils.getOperationsPerTick(this, baseTicksRequired, 1);
        }
    }

    @NotNull
    @Override
    public List<Component> getInfo(@NotNull Upgrade upgrade) {
        return UpgradeUtils.getMultScaledInfo(this, upgrade);
    }

    @Override
    public void addContainerTrackers(MekanismContainer container) {
        super.addContainerTrackers(container);
        container.trackArray(progress);
        errorTracker.track(container);
        container.track(SyncableLong.create(this::getLastUsage, value -> lastUsage = value));
        container.track(SyncableBoolean.create(this::isSorting, value -> sorting = value));
        container.track(SyncableInt.create(this::getTicksRequired, value -> ticksRequired = value));
    }

    public int getWidthPerProcess() {
        return 19;
    }

    public int getLeftSpaceWidth() {
        return 27;
    }

    public int getRightSpaceWidth() {
        return 12;
    }

    @Override
    public int getExtraWidth() {
        int totalWidth = getWidthPerProcess() * processes + getLeftSpaceWidth() + getRightSpaceWidth();
        return BASE_WIDTH >= totalWidth ? 0 : totalWidth - BASE_WIDTH;
    }

    public int getXpos(int processIndex) {
        int totalWidth = getWidthPerProcess() * processes + getLeftSpaceWidth() + getRightSpaceWidth();
        if (totalWidth >= BASE_WIDTH) {
            return getWidthPerProcess() * processIndex + getLeftSpaceWidth();
        }
        int extraSpaceWidth = (BASE_WIDTH - totalWidth) / (processes - 1);
        return (getWidthPerProcess() + extraSpaceWidth) * processIndex + getLeftSpaceWidth();
    }

    protected void sortIfNeeded() {
        if (sortingNeeded && isSorting()) {
            sortingNeeded = false;
            sort();
        }
    }

    protected void sort() {
    }

    @Override
    protected boolean onUpdateServer() {
        boolean sendUpdatePacket = super.onUpdateServer();
        sortIfNeeded();
        return sendUpdatePacket;
    }

    protected void monitorsUpdateAndProcess(){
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
    }

    public MachineEnergyContainer<TileEntityMekALFactory<RECIPE>> getEnergyContainer() {
        return energyContainer;
    }

    public int getProgressYpos(){
        return BASE_PROGRESS_HEIGHT;
    }

    /**
     * Copied From
     * https://github.com/mekanism/Mekanism/blob/1.21.x/src/main/java/mekanism/common/tile/factory/TileEntityFactory.java
     * (Visility is modified after copy)
     */
    protected static class ErrorTracker {

        protected final List<RecipeError> errorTypes;
        protected final IntSet globalTypes;
        protected final boolean[][] trackedErrors;
        protected final int processes;

        public ErrorTracker(List<RecipeError> errorTypes, Set<RecipeError> globalErrorTypes, int processes) {
            this.errorTypes = List.copyOf(errorTypes);
            globalTypes = new IntArraySet(globalErrorTypes.size());
            for (int i = 0; i < this.errorTypes.size(); i++) {
                RecipeError error = this.errorTypes.get(i);
                if (globalErrorTypes.contains(error)) {
                    globalTypes.add(i);
                }
            }
            this.processes = processes;
            trackedErrors = new boolean[this.processes][];
            int errors = this.errorTypes.size();
            for (int i = 0; i < trackedErrors.length; i++) {
                trackedErrors[i] = new boolean[errors];
            }
        }

        protected void track(MekanismContainer container) {
            container.trackArray(trackedErrors);
        }

        public void onErrorsChanged(Set<RecipeError> errors, int processIndex) {
            boolean[] processTrackedErrors = trackedErrors[processIndex];
            for (int i = 0; i < processTrackedErrors.length; i++) {
                processTrackedErrors[i] = errors.contains(errorTypes.get(i));
            }
        }

        protected BooleanSupplier getWarningCheck(RecipeError error, int processIndex) {
            if (processIndex >= 0 && processIndex < processes) {
                int errorIndex = errorTypes.indexOf(error);
                if (errorIndex >= 0) {
                    if (globalTypes.contains(errorIndex)) {
                        return () -> {
                            for (boolean[] tracked : trackedErrors) {
                                if (tracked[errorIndex]) {
                                    return true;
                                }
                            }
                            return false;
                        };
                    }
                    return () -> trackedErrors[processIndex][errorIndex];
                }
            }
            return () -> false;
        }
    }

}
