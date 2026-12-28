package takenokoshi.mekut.common.tile.machine;

import org.jetbrains.annotations.NotNull;

import mekanism.common.recipe.IMekanismRecipeTypeProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import takenokoshi.mekut.api.recipes.CompositeInputToUniversalOutputRecipe;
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

}
