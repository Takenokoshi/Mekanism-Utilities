package takenokoshi.mekut.common.tile.machine;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import mekanism.client.recipe_viewer.type.IRecipeViewerRecipeType;
import mekanism.common.recipe.IMekanismRecipeTypeProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import takenokoshi.mekut.api.recipes.CompositeInputToItemStackRecipe;
import takenokoshi.mekut.client.recipe_viewer.type.MekUtRVRecipeType;
import takenokoshi.mekut.common.recipe.MekUtRecipeType;
import takenokoshi.mekut.common.recipe.lookup.cache.CompositeInputRecipeCache;

public class TileEntityFabricationMachine extends TileEntityCompositeInputToItemStackMachine {

    public  TileEntityFabricationMachine(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        super(blockProvider, pos, state);
    }

    @Override
    public @NotNull IMekanismRecipeTypeProvider<?, CompositeInputToItemStackRecipe, CompositeInputRecipeCache<CompositeInputToItemStackRecipe>> getRecipeType() {
        return MekUtRecipeType.FABRICATION;
    }

    @Override
    public @Nullable IRecipeViewerRecipeType<CompositeInputToItemStackRecipe> recipeViewerType() {
        return MekUtRVRecipeType.FABRICATION;
    }
    
}
