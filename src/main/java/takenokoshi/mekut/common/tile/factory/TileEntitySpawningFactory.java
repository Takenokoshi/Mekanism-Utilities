package takenokoshi.mekut.common.tile.factory;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import mekanism.api.recipes.cache.CachedRecipe;
import mekanism.client.recipe_viewer.type.IRecipeViewerRecipeType;
import mekanism.common.block.attribute.Attribute;
import mekanism.common.recipe.IMekanismRecipeTypeProvider;
import mekanism.common.recipe.lookup.cache.InputRecipeCache.DoubleItem;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import takenokoshi.mekal.api.recipes.ItemStackItemStackToItemStackRecipe;
import takenokoshi.mekal.api.recipes.cache.MekALTwoInputCachedRecipe;
import takenokoshi.mekal.api.recipes.inputs.CatalystHandler;
import takenokoshi.mekal.common.tile.factory.TileEntityItemStackItemStackToItemStackFactory;
import takenokoshi.mekut.client.recipe_viewer.type.MekUtRVRecipeType;
import takenokoshi.mekut.common.recipe.MekUtRecipeType;
import takenokoshi.mekut.common.tier.MekUtTier;

public class TileEntitySpawningFactory extends TileEntityItemStackItemStackToItemStackFactory {

    private final CatalystHandler<ItemStack> catalystHandler;

    public TileEntitySpawningFactory(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        super(blockProvider, pos, state);
        this.catalystHandler = new CatalystHandler<>(extraInputHandler);
    }

    @Override
    protected int getInitialProcesses() {
        return Attribute.get(getBlockHolder(), MekUtTier.AttributeMekUtTier.class).tier().factoryProcesses;
    }

    @Override
    public @NotNull IMekanismRecipeTypeProvider<?, ItemStackItemStackToItemStackRecipe, DoubleItem<ItemStackItemStackToItemStackRecipe>> getRecipeType() {
        return MekUtRecipeType.SPAWNING;
    }

    @Override
    public @Nullable IRecipeViewerRecipeType<ItemStackItemStackToItemStackRecipe> recipeViewerType() {
        return MekUtRVRecipeType.SPAWNING;
    }

    @Override
    public @NotNull CachedRecipe<ItemStackItemStackToItemStackRecipe> createNewCachedRecipe(
            @NotNull ItemStackItemStackToItemStackRecipe recipe, int cacheIndex) {
        return MekALTwoInputCachedRecipe
                .itemItemToItem(recipe, recheckAllRecipeErrors[cacheIndex],
                        mainInputHandlers[cacheIndex], catalystHandler, outputHandlers[cacheIndex])
                .setErrorsChanged(errors -> errorTracker.onErrorsChanged(errors, cacheIndex))
                .setCanHolderFunction(this::canFunction)
                .setActive(state -> setActiveState(state, cacheIndex))
                .setEnergyRequirements(energyContainer::getEnergyPerTick, energyContainer)
                .setRequiredTicks(this::getTicksRequired)
                .setOnFinish(this::markForSave)
                .setOperatingTicksChanged(operatingTicks -> progress[cacheIndex] = operatingTicks)
                .setBaselineMaxOperations(this::getOperationsPerTick);
    }
    
}
