package takenokoshi.mekut.common.tile.machine;

import org.jetbrains.annotations.NotNull;
import mekanism.client.recipe_viewer.type.IRecipeViewerRecipeType;
import mekanism.common.recipe.IMekanismRecipeTypeProvider;
import mekanism.common.recipe.lookup.cache.InputRecipeCache.SingleItem;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import takenokoshi.mekal.api.recipes.ItemStackToDoubleItemStackRecipe;
import takenokoshi.mekal.common.tile.machine.TileEntityItemStackToDoubleItemStackMachine;
import takenokoshi.mekut.client.recipe_viewer.type.MekUtRVRecipeType;
import takenokoshi.mekut.common.recipe.MekUtRecipeType;

public class TileEntityButcheringMachine extends TileEntityItemStackToDoubleItemStackMachine {

    public TileEntityButcheringMachine(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        super(blockProvider, pos, state);
    }

    @Override
    public @NotNull IMekanismRecipeTypeProvider<?, ItemStackToDoubleItemStackRecipe, SingleItem<ItemStackToDoubleItemStackRecipe>> getRecipeType() {
        return MekUtRecipeType.BUTCHERING;
    }

    @Override
    public  IRecipeViewerRecipeType<ItemStackToDoubleItemStackRecipe> recipeViewerType() {
        return MekUtRVRecipeType.BUTCHERING;
    }

}
