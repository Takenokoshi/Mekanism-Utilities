package takenokoshi.mekut.common.tile.factory;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import mekanism.api.recipes.ItemStackToFluidRecipe;
import mekanism.client.recipe_viewer.type.IRecipeViewerRecipeType;
import mekanism.common.block.attribute.Attribute;
import mekanism.common.recipe.IMekanismRecipeTypeProvider;
import mekanism.common.recipe.lookup.cache.InputRecipeCache.SingleItem;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import takenokoshi.mekal.common.tile.factory.TileEntityItemStackToFluidFactory;
import takenokoshi.mekut.client.recipe_viewer.type.MekUtRVRecipeType;
import takenokoshi.mekut.common.recipe.MekUtRecipeType;
import takenokoshi.mekut.common.tier.MekUtTier;

public class TileEntitySqueezingFactory extends TileEntityItemStackToFluidFactory {

    public TileEntitySqueezingFactory(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        super(blockProvider, pos, state);
    }

    @Override
    protected int getInitialProcesses() {
        return Attribute.get(getBlockHolder(), MekUtTier.AttributeMekUtTier.class).tier().factoryProcesses;
    }

    @Override
    public @NotNull IMekanismRecipeTypeProvider<?, ItemStackToFluidRecipe, SingleItem<ItemStackToFluidRecipe>> getRecipeType() {
        return MekUtRecipeType.SQUEEZING;
    }

    @Override
    public @Nullable IRecipeViewerRecipeType<ItemStackToFluidRecipe> recipeViewerType() {
        return MekUtRVRecipeType.SQUEEZING;
    }
    
}
