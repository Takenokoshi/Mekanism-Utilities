package takenokoshi.mekut.common.tile.machine;

import org.jetbrains.annotations.NotNull;

import mekanism.client.recipe_viewer.type.IRecipeViewerRecipeType;
import mekanism.common.recipe.IMekanismRecipeTypeProvider;
import mekanism.common.recipe.lookup.cache.InputRecipeCache.FluidChemical;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import takenokoshi.mekal.api.recipes.FluidChemicalToDoubleChemicalRecipe;
import takenokoshi.mekal.common.tile.machine.TileEntityFluidChemicalToDoubleChemicalMachine;
import takenokoshi.mekut.client.recipe_viewer.type.MekUtRVRecipeType;
import takenokoshi.mekut.common.recipe.MekUtRecipeType;

public class TileEntityChemicalExtractor extends TileEntityFluidChemicalToDoubleChemicalMachine {

    public  TileEntityChemicalExtractor(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        super(blockProvider, pos, state);
    }

    @Override
    public @NotNull IMekanismRecipeTypeProvider<?, FluidChemicalToDoubleChemicalRecipe, FluidChemical<FluidChemicalToDoubleChemicalRecipe>> getRecipeType() {
        return MekUtRecipeType.CHEMICAL_EXTRACTING;
    }

    @Override
    public IRecipeViewerRecipeType<FluidChemicalToDoubleChemicalRecipe> recipeViewerType() {
        return MekUtRVRecipeType.CHEMICAL_EXTRACTING;
    }
    
}
