package takenokoshi.mekal.api.recipes.cache;

import mekanism.api.recipes.cache.CachedRecipe.OperationTracker.RecipeError;
import mekanism.common.tile.machine.TileEntityPressurizedReactionChamber;

public class MekALRecipeErrors {

    public static final RecipeError NOT_ENOUGH_ITEM_INPUT = TileEntityPressurizedReactionChamber.NOT_ENOUGH_ITEM_INPUT_ERROR;
    public static final RecipeError NOT_ENOUGH_FLUID_INPUT = TileEntityPressurizedReactionChamber.NOT_ENOUGH_FLUID_INPUT_ERROR;
    public static final RecipeError NOT_ENOUGH_CHEMICAL_INPUT = TileEntityPressurizedReactionChamber.NOT_ENOUGH_CHEMICAL_INPUT_ERROR;

    public static final RecipeError NOT_ENOUGH_MAIN_OUTPUT_SPACE = RecipeError.create();
    public static final RecipeError NOT_ENOUGH_SECONDARY_OUTPUT_SPACE = RecipeError.create();
    public static final RecipeError NOT_ENOUGH_TERTIARY_OUTPUT_SPACE = RecipeError.create();
}
