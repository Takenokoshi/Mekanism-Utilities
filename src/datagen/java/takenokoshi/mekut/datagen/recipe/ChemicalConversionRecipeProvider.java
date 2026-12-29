package takenokoshi.mekut.datagen.recipe;

import mekanism.api.datagen.recipe.builder.ItemStackToChemicalRecipeBuilder;
import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import mekanism.common.tags.MekanismTags;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.Tags;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.registries.MekUtChemicals;
import takenokoshi.mekut.common.registries.MekUtItems;

class ChemicalConversionRecipeProvider {
    static void buildRecipes(RecipeOutput recipeOutput) {
        ItemStackToChemicalRecipeBuilder
                .chemicalConversion(
                        IngredientCreatorAccess.item().from(Tags.Items.DUSTS_GLOWSTONE, 1),
                        MekUtChemicals.GLOWSTONE.asStack(10L))
                .build(recipeOutput, MekUt.rl("chemical_conversion/glowstone/from_dust"));
        ItemStackToChemicalRecipeBuilder
                .chemicalConversion(
                        IngredientCreatorAccess.item().from(Items.GLOWSTONE, 1),
                        MekUtChemicals.GLOWSTONE.asStack(40L))
                .build(recipeOutput, MekUt.rl("chemical_conversion/glowstone/from_block"));
        ItemStackToChemicalRecipeBuilder
                .chemicalConversion(
                        IngredientCreatorAccess.item().from(MekUtItems.ENRICHED_GLOWSTONE, 1),
                        MekUtChemicals.GLOWSTONE.asStack(80L))
                .build(recipeOutput, MekUt.rl("chemical_conversion/glowstone/from_enriched"));
        ItemStackToChemicalRecipeBuilder
                .chemicalConversion(
                        IngredientCreatorAccess.item().from(MekanismTags.Items.DUSTS_EMERALD, 1),
                        MekUtChemicals.EMERALD.asStack(10L))
                .build(recipeOutput, MekUt.rl("chemical_conversion/emerald/from_dust"));
        ItemStackToChemicalRecipeBuilder
                .chemicalConversion(
                        IngredientCreatorAccess.item().from(MekUtItems.ENRICHED_EMERALD, 1),
                        MekUtChemicals.EMERALD.asStack(80L))
                .build(recipeOutput, MekUt.rl("chemical_conversion/emerald/from_enriched"));
        ItemStackToChemicalRecipeBuilder
                .chemicalConversion(
                        IngredientCreatorAccess.item().from(Items.SCULK, 1),
                        MekUtChemicals.SCULK.asStack(10L))
                .build(recipeOutput, MekUt.rl("chemical_conversion/sculk"));
        ItemStackToChemicalRecipeBuilder
                .chemicalConversion(
                        IngredientCreatorAccess.item().from(MekUtItems.RARE_EARTH_DUST, 1),
                        MekUtChemicals.RARE_EARTHS.asStack(100L))
                .build(recipeOutput, MekUt.rl("chemical_conversion/rare_earths"));
    }
}
