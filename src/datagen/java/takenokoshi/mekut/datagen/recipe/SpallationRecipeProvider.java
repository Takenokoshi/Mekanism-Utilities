package takenokoshi.mekut.datagen.recipe;

import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import mekanism.common.registries.MekanismChemicals;
import net.minecraft.data.recipes.RecipeOutput;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.registries.MekUtChemicals;
import takenokoshi.mekut.datagen.recipe.builder.SpallationRecipeBuilder;

class SpallationRecipeProvider {
    static void buildRecipes(RecipeOutput recipeOutput) {
        SpallationRecipeBuilder
                .spallation(
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.SPENT_NUCLEAR_WASTE, 10L))
                .proton(5.0D)
                .neutron(2.0D)
                .addOutput(MekanismChemicals.TIN.asStack(5L))
                .addOutput(MekanismChemicals.GOLD.asStack(3L))
                .addOutput(MekanismChemicals.OSMIUM.asStack(1L))
                .addOutput(MekUtChemicals.RARE_EARTHS.asStack(1L))
                .build(recipeOutput, MekUt.rl("spallation/spent_nuclear_waste"));
        SpallationRecipeBuilder
                .spallation(
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekUtChemicals.DEPLETED_URANIUM, 4L))
                .proton(4.0D)
                .neutron(4.0D)
                .addOutput(MekUtChemicals.THORIUM.asStack(3L))
                .addOutput(MekUtChemicals.RADIUM.asStack(1L))
                .build(recipeOutput, MekUt.rl("spallation/depleted_uranium"));
    }
}
