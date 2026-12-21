package takenokoshi.mekut.datagen.recipe;

import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import mekanism.common.registries.MekanismChemicals;
import mekanism.generators.common.MekanismGenerators;
import mekanism.generators.common.registries.GeneratorsChemicals;
import net.minecraft.data.recipes.RecipeOutput;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.datagen.recipe.builder.NeutronIrradiationRecipeBuilder;

class NeutronIrradiationRecipeProvider {

    static void buildRecipes(RecipeOutput recipeOutput) {
        NeutronIrradiationRecipeBuilder
                .neutronIrradiation(
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.LITHIUM, 1L),
                        GeneratorsChemicals.TRITIUM.asStack(1L),
                        MekanismGenerators.rl("activating/tritium"))
                .build(recipeOutput, MekUt.rl("neutron_irradiation/tritium"));
    }
}
