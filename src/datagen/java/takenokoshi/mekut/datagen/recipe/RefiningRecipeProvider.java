package takenokoshi.mekut.datagen.recipe;

import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import mekanism.common.registries.MekanismChemicals;
import mekanism.common.tags.MekanismTags;
import net.minecraft.data.recipes.RecipeOutput;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.conditions.NotCondition;
import net.neoforged.neoforge.common.conditions.TagEmptyCondition;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.registries.MekUtItems;
import takenokoshi.mekut.common.registries.MekUtMetalType;
import takenokoshi.mekut.datagen.recipe.builder.RefiningRecipeBuilder;

class RefiningRecipeProvider {

    static void buildRecipes(RecipeOutput recipeOutput) {
        for (MekUtMetalType metalType : MekUtMetalType.values()) {
            RefiningRecipeBuilder
                    .basic(
                            IngredientCreatorAccess.item().from(metalType.crystalTag, 1),
                            IngredientCreatorAccess.item().from(MekanismTags.Items.CLUMPS, 1),
                            IngredientCreatorAccess.chemicalStack().fromHolder(
                                    MekanismChemicals.HYDROGEN_CHLORIDE, 20L),
                            IngredientCreatorAccess.chemicalStack().fromHolder(
                                    MekanismChemicals.OXYGEN, 20L),
                            MekUtItems.METAL_CLUMPS.get(metalType).asStack(1))
                    .build(recipeOutput, MekUt.rl("refining/" + metalType.name + "/clump/from_crystal"));
            RefiningRecipeBuilder
                    .advanced(
                            IngredientCreatorAccess.item().from(metalType.crystalTag, 1),
                            IngredientCreatorAccess.item().from(Tags.Items.DUSTS, 1),
                            IngredientCreatorAccess.chemicalStack().fromHolder(
                                    MekanismChemicals.HYDROGEN_CHLORIDE, 20L),
                            IngredientCreatorAccess.chemicalStack().fromHolder(
                                    MekanismChemicals.OXYGEN, 20L),
                            IngredientCreatorAccess.item().from(metalType.dustTag, 1))
                    .addCondition(new NotCondition(new TagEmptyCondition(metalType.dustTag)))
                    .build(recipeOutput, MekUt.rl("refining/" + metalType.name + "/dust/from_crystal"));
            RefiningRecipeBuilder
                    .advanced(
                            IngredientCreatorAccess.item().from(metalType.crystalTag, 1),
                            IngredientCreatorAccess.item().from(Tags.Items.INGOTS, 1),
                            IngredientCreatorAccess.chemicalStack().fromHolder(
                                    MekanismChemicals.HYDROGEN_CHLORIDE, 20L),
                            IngredientCreatorAccess.chemicalStack().fromHolder(
                                    MekanismChemicals.OXYGEN, 20L),
                            IngredientCreatorAccess.item().from(metalType.ingotTag, 1))
                    .addCondition(new NotCondition(new TagEmptyCondition(metalType.ingotTag)))
                    .build(recipeOutput, MekUt.rl("refining/" + metalType.name + "/ingot/from_crystal"));

            if (4 * metalType.multiplier > 64) {
                continue;
            }
            RefiningRecipeBuilder
                    .advanced(
                            IngredientCreatorAccess.item().from(metalType.oreTag, 1),
                            IngredientCreatorAccess.item().from(Tags.Items.INGOTS, 1),
                            IngredientCreatorAccess.chemicalStack().fromHolder(
                                    MekanismChemicals.HYDROGEN_CHLORIDE, 20L),
                            IngredientCreatorAccess.chemicalStack().fromHolder(
                                    MekanismChemicals.OXYGEN, 80L * metalType.multiplier),
                            IngredientCreatorAccess.item().from(metalType.ingotTag, 4 * metalType.multiplier))
                    .addCondition(new NotCondition(new TagEmptyCondition(metalType.ingotTag)))
                    .addCondition(new NotCondition(new TagEmptyCondition(metalType.oreTag)))
                    .build(recipeOutput, MekUt.rl("refining/" + metalType.name + "/ingot/from_ore"));
            RefiningRecipeBuilder
                    .basic(
                            IngredientCreatorAccess.item().from(metalType.oreTag, 1),
                            IngredientCreatorAccess.item().from(MekanismTags.Items.CLUMPS, 1),
                            IngredientCreatorAccess.chemicalStack().fromHolder(
                                    MekanismChemicals.HYDROGEN_CHLORIDE, 20L),
                            IngredientCreatorAccess.chemicalStack().fromHolder(
                                    MekanismChemicals.OXYGEN, 80L * metalType.multiplier),
                            MekUtItems.METAL_CLUMPS.get(metalType).asStack(4 * metalType.multiplier))
                    .addCondition(new NotCondition(new TagEmptyCondition(metalType.oreTag)))
                    .build(recipeOutput, MekUt.rl("refining/" + metalType.name + "/clump/from_ore"));
            RefiningRecipeBuilder
                    .advanced(
                            IngredientCreatorAccess.item().from(metalType.oreTag, 1),
                            IngredientCreatorAccess.item().from(Tags.Items.DUSTS, 1),
                            IngredientCreatorAccess.chemicalStack().fromHolder(
                                    MekanismChemicals.HYDROGEN_CHLORIDE, 20L),
                            IngredientCreatorAccess.chemicalStack().fromHolder(
                                    MekanismChemicals.OXYGEN, 80L * metalType.multiplier),
                            IngredientCreatorAccess.item().from(metalType.dustTag, 4 * metalType.multiplier))
                    .addCondition(new NotCondition(new TagEmptyCondition(metalType.dustTag)))
                    .addCondition(new NotCondition(new TagEmptyCondition(metalType.oreTag)))
                    .build(recipeOutput, MekUt.rl("refining/" + metalType.name + "/dust/from_ore"));

                    
            if (8 * metalType.multiplier > 64) {
                continue;
            }
            RefiningRecipeBuilder
                    .basic(
                            IngredientCreatorAccess.item().from(metalType.rawTag, 3),
                            IngredientCreatorAccess.item().from(MekanismTags.Items.CLUMPS, 1),
                            IngredientCreatorAccess.chemicalStack().fromHolder(
                                    MekanismChemicals.HYDROGEN_CHLORIDE, 20L),
                            IngredientCreatorAccess.chemicalStack().fromHolder(
                                    MekanismChemicals.OXYGEN, 160L * metalType.multiplier),
                            MekUtItems.METAL_CLUMPS.get(metalType).asStack(8 * metalType.multiplier))
                    .addCondition(new NotCondition(new TagEmptyCondition(metalType.rawTag)))
                    .build(recipeOutput, MekUt.rl("refining/" + metalType.name + "/clump/from_raw_ore"));
            RefiningRecipeBuilder
                    .advanced(
                            IngredientCreatorAccess.item().from(metalType.rawTag, 3),
                            IngredientCreatorAccess.item().from(Tags.Items.DUSTS, 1),
                            IngredientCreatorAccess.chemicalStack().fromHolder(
                                    MekanismChemicals.HYDROGEN_CHLORIDE, 20L),
                            IngredientCreatorAccess.chemicalStack().fromHolder(
                                    MekanismChemicals.OXYGEN, 160L * metalType.multiplier),
                            IngredientCreatorAccess.item().from(metalType.dustTag, 8 * metalType.multiplier))
                    .addCondition(new NotCondition(new TagEmptyCondition(metalType.dustTag)))
                    .addCondition(new NotCondition(new TagEmptyCondition(metalType.rawTag)))
                    .build(recipeOutput, MekUt.rl("refining/" + metalType.name + "/dust/from_raw_ore"));
            RefiningRecipeBuilder
                    .advanced(
                            IngredientCreatorAccess.item().from(metalType.rawTag, 3),
                            IngredientCreatorAccess.item().from(Tags.Items.INGOTS, 1),
                            IngredientCreatorAccess.chemicalStack().fromHolder(
                                    MekanismChemicals.HYDROGEN_CHLORIDE, 20L),
                            IngredientCreatorAccess.chemicalStack().fromHolder(
                                    MekanismChemicals.OXYGEN, 160L * metalType.multiplier),
                            IngredientCreatorAccess.item().from(metalType.ingotTag, 8 * metalType.multiplier))
                    .addCondition(new NotCondition(new TagEmptyCondition(metalType.ingotTag)))
                    .addCondition(new NotCondition(new TagEmptyCondition(metalType.rawTag)))
                    .build(recipeOutput, MekUt.rl("refining/" + metalType.name + "/ingot/from_raw_ore"));

                    
            if (24 * metalType.multiplier > 64) {
                continue;
            }
            RefiningRecipeBuilder
                    .basic(
                            IngredientCreatorAccess.item().from(metalType.rawBlockTag, 1),
                            IngredientCreatorAccess.item().from(MekanismTags.Items.CLUMPS, 1),
                            IngredientCreatorAccess.chemicalStack().fromHolder(
                                    MekanismChemicals.HYDROGEN_CHLORIDE, 40L),
                            IngredientCreatorAccess.chemicalStack().fromHolder(
                                    MekanismChemicals.OXYGEN, 480L * metalType.multiplier),
                            MekUtItems.METAL_CLUMPS.get(metalType).asStack(24 * metalType.multiplier))
                    .addCondition(new NotCondition(new TagEmptyCondition(metalType.rawBlockTag)))
                    .build(recipeOutput, MekUt.rl("refining/" + metalType.name + "/clump/from_raw_block"));
            RefiningRecipeBuilder
                    .advanced(
                            IngredientCreatorAccess.item().from(metalType.rawBlockTag, 1),
                            IngredientCreatorAccess.item().from(Tags.Items.DUSTS, 1),
                            IngredientCreatorAccess.chemicalStack().fromHolder(
                                    MekanismChemicals.HYDROGEN_CHLORIDE, 40L),
                            IngredientCreatorAccess.chemicalStack().fromHolder(
                                    MekanismChemicals.OXYGEN, 480L * metalType.multiplier),
                            IngredientCreatorAccess.item().from(metalType.dustTag, 24 * metalType.multiplier))
                    .addCondition(new NotCondition(new TagEmptyCondition(metalType.dustTag)))
                    .addCondition(new NotCondition(new TagEmptyCondition(metalType.rawBlockTag)))
                    .build(recipeOutput, MekUt.rl("refining/" + metalType.name + "/dust/from_raw_block"));
            RefiningRecipeBuilder
                    .advanced(
                            IngredientCreatorAccess.item().from(metalType.rawBlockTag, 1),
                            IngredientCreatorAccess.item().from(Tags.Items.INGOTS, 1),
                            IngredientCreatorAccess.chemicalStack().fromHolder(
                                    MekanismChemicals.HYDROGEN_CHLORIDE, 40L),
                            IngredientCreatorAccess.chemicalStack().fromHolder(
                                    MekanismChemicals.OXYGEN, 480L * metalType.multiplier),
                            IngredientCreatorAccess.item().from(metalType.ingotTag, 24 * metalType.multiplier))
                    .addCondition(new NotCondition(new TagEmptyCondition(metalType.ingotTag)))
                    .addCondition(new NotCondition(new TagEmptyCondition(metalType.rawBlockTag)))
                    .build(recipeOutput, MekUt.rl("refining/" + metalType.name + "/ingot/from_raw_block"));
        }
    }
}
