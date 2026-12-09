package takenokoshi.mekut.datagen.recipe.builder;

import mekanism.api.chemical.ChemicalStack;
import mekanism.api.datagen.recipe.builder.ItemStackToChemicalRecipeBuilder;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import takenokoshi.mekut.api.recipes.basic.BasicSculkExtractingRecipe;

public class MekUtItemStackToChemicalRecipeBuilder extends ItemStackToChemicalRecipeBuilder {

    protected MekUtItemStackToChemicalRecipeBuilder(ItemStackIngredient input, ChemicalStack output, Factory factory) {
        super(input, output, factory);
    }

    public static ItemStackToChemicalRecipeBuilder sculkExtracting(ItemStackIngredient input, ChemicalStack output) {
        return new MekUtItemStackToChemicalRecipeBuilder(input, output, BasicSculkExtractingRecipe::new);
    }

}
