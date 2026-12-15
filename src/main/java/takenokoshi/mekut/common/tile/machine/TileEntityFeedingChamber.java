package takenokoshi.mekut.common.tile.machine;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import mekanism.client.recipe_viewer.type.IRecipeViewerRecipeType;
import mekanism.common.recipe.IMekanismRecipeTypeProvider;
import mekanism.common.recipe.lookup.cache.InputRecipeCache.DoubleItem;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import takenokoshi.mekal.api.recipes.ItemStackItemStackToItemStackRecipe;
import takenokoshi.mekal.common.tile.machine.TileEntityItemStackItemStackToItemStackMachine;
import takenokoshi.mekut.client.recipe_viewer.type.MekUtRVRecipeType;
import takenokoshi.mekut.common.recipe.MekUtRecipeType;

public class TileEntityFeedingChamber extends TileEntityItemStackItemStackToItemStackMachine {

    public TileEntityFeedingChamber(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        super(blockProvider, pos, state);
    }

    @Override
    public @NotNull IMekanismRecipeTypeProvider<?, ItemStackItemStackToItemStackRecipe, DoubleItem<ItemStackItemStackToItemStackRecipe>> getRecipeType() {
        return MekUtRecipeType.FEEDING;
    }

    @Override
    public @Nullable IRecipeViewerRecipeType<ItemStackItemStackToItemStackRecipe> recipeViewerType() {
        return MekUtRVRecipeType.FEEDING;
    }

}
