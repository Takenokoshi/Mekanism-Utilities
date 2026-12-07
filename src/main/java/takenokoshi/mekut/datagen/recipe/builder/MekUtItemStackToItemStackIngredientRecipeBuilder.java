package takenokoshi.mekut.datagen.recipe.builder;

import java.util.function.BiFunction;

import mekanism.api.recipes.ItemStackToItemStackRecipe;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import takenokoshi.mekal.datagen.recipe.builder.ItemStackToItemStackIngredientRecipeBuilder;
import takenokoshi.mekut.api.recipes.advanced.AdvancedMineralExtractingRecipe;

public class MekUtItemStackToItemStackIngredientRecipeBuilder extends ItemStackToItemStackIngredientRecipeBuilder {

    protected MekUtItemStackToItemStackIngredientRecipeBuilder(
            BiFunction<ItemStackIngredient, ItemStackIngredient, ItemStackToItemStackRecipe> factory,
            ItemStackIngredient input, ItemStackIngredient output) {
        super(factory, input, output);
    }

    public static MekUtItemStackToItemStackIngredientRecipeBuilder mineralExtracting(ItemStackIngredient input,
            ItemStackIngredient output) {
        return new MekUtItemStackToItemStackIngredientRecipeBuilder(AdvancedMineralExtractingRecipe::new, input,
                output);
    }

}
