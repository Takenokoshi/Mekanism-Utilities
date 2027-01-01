package takenokoshi.mekut.datagen.recipe;

import mekanism.api.datagen.recipe.builder.ChemicalChemicalToChemicalRecipeBuilder;
import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import mekanism.common.registries.MekanismChemicals;
import mekanism.common.tags.MekanismTags;
import net.minecraft.data.recipes.RecipeOutput;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.registries.MekUtChemicals;
import takenokoshi.mekut.common.tags.MekUtTags;

class ChemicalInfusingRecipeProvider {
    static void buildRecipes(RecipeOutput recipeOutput) {
        ChemicalChemicalToChemicalRecipeBuilder
                .chemicalInfusing(
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.SODIUM, 1L),
                        IngredientCreatorAccess.chemicalStack().from(MekanismTags.Chemicals.WATER_VAPOR, 1L),
                        MekUtChemicals.SODIUM_HYDROXIDE.asStack(1L))
                .build(recipeOutput, MekUt.rl("chemical_infusing/sodium_hydroxide"));
        ChemicalChemicalToChemicalRecipeBuilder
                .chemicalInfusing(
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.ETHENE, 1L),
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.CHLORINE, 1L),
                        MekUtChemicals.I_II_DICHLOROETHANE.asStack(1L))
                .build(recipeOutput, MekUt.rl("chemical_infusing/1.2-dichloroethane/from_chlorine"));
        ChemicalChemicalToChemicalRecipeBuilder
                .chemicalInfusing(
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.ETHENE, 2L),
                        IngredientCreatorAccess.chemicalStack()
                                .fromHolder(MekUtChemicals.HYDROGEN_CHLORIDE_OXIGEN_MIXED_GAS, 5L),
                        MekUtChemicals.I_II_DICHLOROETHANE.asStack(2L))
                .build(recipeOutput,
                        MekUt.rl("chemical_infusing/1.2-dichloroethane/from_hydrogen_chloride-oxygen_mixed_gas"));
        ChemicalChemicalToChemicalRecipeBuilder
                .chemicalInfusing(
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.CARBON, 2L),
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.OXYGEN, 1L),
                        MekUtChemicals.CARBON_MONOXIDE.asStack(2L))
                .build(recipeOutput, MekUt.rl("chemical_infusing/carbon_monoxide"));
        ChemicalChemicalToChemicalRecipeBuilder
                .chemicalInfusing(
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekUtChemicals.BENZENE, 1L),
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.HYDROGEN, 3L),
                        MekUtChemicals.CYCLOHEXANE.asStack(1L))
                .build(recipeOutput, MekUt.rl("chemical_infusing/cyclohexane"));
        ChemicalChemicalToChemicalRecipeBuilder
                .chemicalInfusing(
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekUtChemicals.ADIPAMIDE, 1L),
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.HYDROGEN, 6L),
                        MekUtChemicals.HEXAMETHYLENE_DIAMINE.asStack(1L))
                .build(recipeOutput, MekUt.rl("chemical_infusing/hexamethylene_diamine"));
        ChemicalChemicalToChemicalRecipeBuilder
                .chemicalInfusing(
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.HYDROGEN_CHLORIDE, 4L),
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.OXYGEN, 1L),
                        MekUtChemicals.HYDROGEN_CHLORIDE_OXIGEN_MIXED_GAS.asStack(5L))
                .build(recipeOutput, MekUt.rl("chemical_infusing/hydrogen_chloride-oxigen_mixed_gas"));
        ChemicalChemicalToChemicalRecipeBuilder
                .chemicalInfusing(
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekUtChemicals.CYCLOHEXANE, 4L),
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.OXYGEN, 1L),
                        MekUtChemicals.KA_OIL.asStack(4L))
                .build(recipeOutput, MekUt.rl("chemical_infusing/ka_oil"));
        ChemicalChemicalToChemicalRecipeBuilder
                .chemicalInfusing(
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekUtChemicals.CARBON_MONOXIDE, 1L),
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.HYDROGEN, 2L),
                        MekUtChemicals.METHANOL.asStack(1L))
                .build(recipeOutput, MekUt.rl("chemical_infusing/methanol"));
        ChemicalChemicalToChemicalRecipeBuilder
                .chemicalInfusing(
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekUtChemicals.HEXAMETHYLENE_DIAMINE, 1L),
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekUtChemicals.ADIPIC_ACID, 1L),
                        MekUtChemicals.POLYAMIDE_FIBER.asStack(1L))
                .build(recipeOutput, MekUt.rl("chemical_infusing/polyamide_fiber"));
        ChemicalChemicalToChemicalRecipeBuilder
                .chemicalInfusing(
                        IngredientCreatorAccess.chemicalStack().from(MekUtTags.Chemicals.NITRIC_ACID, 1L),
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.HYDROGEN_CHLORIDE, 3L),
                        MekUtChemicals.AQUA_REGIA.asStack(1L))
                .build(recipeOutput, MekUt.rl("chemical_infusing/aqua_regia"));
        ChemicalChemicalToChemicalRecipeBuilder
                .chemicalInfusing(
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekUtChemicals.KA_OIL, 1L),
                        IngredientCreatorAccess.chemicalStack().from(MekUtTags.Chemicals.NITRIC_ACID, 1L),
                        MekUtChemicals.ADIPIC_ACID.asStack(1L))
                .build(recipeOutput, MekUt.rl("chemical_infusing/adipic_acid"));
    }
}
