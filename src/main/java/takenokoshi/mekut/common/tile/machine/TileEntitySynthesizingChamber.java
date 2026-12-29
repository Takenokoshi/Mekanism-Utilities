package takenokoshi.mekut.common.tile.machine;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import mekanism.client.recipe_viewer.type.IRecipeViewerRecipeType;
import mekanism.common.recipe.IMekanismRecipeTypeProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import takenokoshi.mekut.api.recipes.CompositeInputToUniversalOutputRecipe;
import takenokoshi.mekut.client.recipe_viewer.type.MekUtRVRecipeType;
import takenokoshi.mekut.common.recipe.MekUtRecipeType;
import takenokoshi.mekut.common.recipe.lookup.cache.CompositeInputRecipeCache;

public class TileEntitySynthesizingChamber extends TileEntityCompositeInputToUniversalOutputMachine {

    public TileEntitySynthesizingChamber(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        super(blockProvider, pos, state);
    }

    @Override
    public @NotNull IMekanismRecipeTypeProvider<?, CompositeInputToUniversalOutputRecipe, CompositeInputRecipeCache<CompositeInputToUniversalOutputRecipe>> getRecipeType() {
        return MekUtRecipeType.SYNTHESIZING;
    }

    @Override
    public @Nullable IRecipeViewerRecipeType<CompositeInputToUniversalOutputRecipe> recipeViewerType() {
        return MekUtRVRecipeType.SYNTHESIZING;
    }

}
