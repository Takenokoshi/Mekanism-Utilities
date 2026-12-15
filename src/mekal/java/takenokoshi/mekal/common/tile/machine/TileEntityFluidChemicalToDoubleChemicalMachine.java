package takenokoshi.mekal.common.tile.machine;

import java.util.List;

import mekanism.api.chemical.IChemicalTank;
import mekanism.api.fluid.IExtendedFluidTank;
import mekanism.api.recipes.cache.CachedRecipe.OperationTracker.RecipeError;
import mekanism.api.recipes.outputs.IOutputHandler;
import mekanism.common.tile.prefab.TileEntityRecipeMachine;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import takenokoshi.mekal.api.recipes.FluidChemicalToDoubleChemicalRecipe;
import takenokoshi.mekal.api.recipes.cache.MekALRecipeErrors;
import takenokoshi.mekal.api.recipes.outputs.DoubleChemicalRecipeOutput;
import takenokoshi.mekal.api.recipes.outputs.MekALOutputHelper;

public abstract class TileEntityFluidChemicalToDoubleChemicalMachine
        extends TileEntityRecipeMachine<FluidChemicalToDoubleChemicalRecipe> {

    protected static final List<RecipeError> TRACKED_ERROR_TYPES = List.of(
            RecipeError.NOT_ENOUGH_ENERGY,
            MekALRecipeErrors.NOT_ENOUGH_FLUID_INPUT_ERROR,
            MekALRecipeErrors.NOT_ENOUGH_CHEMICAL_INPUT_ERROR,
            MekALRecipeErrors.NOT_ENOUGH_MAIN_OUTPUT_SPACE,
            MekALRecipeErrors.NOT_ENOUGH_SECONDARY_OUTPUT_SPACE,
            RecipeError.INPUT_DOESNT_PRODUCE_OUTPUT);

    protected IExtendedFluidTank inputFluidTank;
    protected IChemicalTank inputChemicalTank, mainOutputTank, secondaryOutputTank;
    protected final IOutputHandler<DoubleChemicalRecipeOutput> outputHandler;

    protected TileEntityFluidChemicalToDoubleChemicalMachine(Holder<Block> blockProvider, BlockPos pos,
            BlockState state, List<RecipeError> errorTypes) {
        super(blockProvider, pos, state, errorTypes);
        this.outputHandler = MekALOutputHelper.getOutputHandler(
                mainOutputTank, MekALRecipeErrors.NOT_ENOUGH_MAIN_OUTPUT_SPACE,
                secondaryOutputTank, MekALRecipeErrors.NOT_ENOUGH_SECONDARY_OUTPUT_SPACE);
    }

    // TODO

}
