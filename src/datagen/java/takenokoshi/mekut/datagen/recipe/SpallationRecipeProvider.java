package takenokoshi.mekut.datagen.recipe;

import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import mekanism.common.registries.MekanismChemicals;
import mekanism.generators.common.registries.GeneratorsChemicals;
import net.minecraft.data.recipes.RecipeOutput;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.registries.MekUtChemicals;
import takenokoshi.mekut.datagen.recipe.builder.SpallationRecipeBuilder;

class SpallationRecipeProvider {
    static void buildRecipes(RecipeOutput recipeOutput) {
        SpallationRecipeBuilder
                .spallation(
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekUtChemicals.DEPLETED_URANIUM, 4L))
                .proton(4.0D)
                .neutron(8.0D)
                .addOutput(MekUtChemicals.THORIUM.asStack(3L))
                .addOutput(MekUtChemicals.RADIUM_226.asStack(1L))
                .build(recipeOutput, MekUt.rl("spallation/depleted_uranium"));
        SpallationRecipeBuilder
                .spallation(
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.CARBON, 20L))
                .proton(20.0D)
                .neutron(2.0D)
                .addOutput(MekUtChemicals.BORON.asStack(3L))
                .addOutput(MekUtChemicals.BERYLLIUM.asStack(1L))
                .addOutput(MekanismChemicals.LITHIUM.asStack(1L))
                .addOutput(MekUtChemicals.HELIUM.asStack(2L))
                .addOutput(MekUtChemicals.HELIUM_3.asStack(1L))
                .addOutput(GeneratorsChemicals.TRITIUM.asStack(1L))
                .addOutput(GeneratorsChemicals.DEUTERIUM.asStack(1L))
                .build(recipeOutput, MekUt.rl("spallation/carbon"));
    }
}
