package takenokoshi.mekut.datagen.recipe;

import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import mekanism.common.registries.MekanismChemicals;
import net.minecraft.data.recipes.RecipeOutput;
import net.neoforged.neoforge.common.Tags;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.registries.MekUtChemicals;
import takenokoshi.mekut.datagen.recipe.builder.MekUtRecipeBuilder;

class ChemicalExtractingRecipeProvider {

    static void buildRecipes(RecipeOutput recipeOutput) {
        MekUtRecipeBuilder
                .chemicalExtracting(
                        IngredientCreatorAccess.fluid().from(Tags.Fluids.WATER, 2),
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.URANIUM_HEXAFLUORIDE, 1L),
                        MekanismChemicals.FISSILE_FUEL.asStack(1L),
                        MekUtChemicals.DEPLETED_URANIUM.asStack(1L))
                .build(recipeOutput, MekUt.rl("chemical_extracting/fissile_fuel"));
    }
}
