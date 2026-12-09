package takenokoshi.mekut.datagen.recipe;

import mekanism.api.datagen.recipe.builder.ItemStackChemicalToItemStackRecipeBuilder;
import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import mekanism.common.registries.MekanismChemicals;
import mekanism.common.resource.PrimaryResource;
import mekanism.common.resource.ResourceType;
import mekanism.common.tags.MekanismTags;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.Tags;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.registries.MekUtChemicals;
import takenokoshi.mekut.common.registries.MekUtItems;

public class MetallurgicInfusingRecipeProvider {
    static void buildRecipes(RecipeOutput recipeOutput) {
        ItemStackChemicalToItemStackRecipeBuilder
                .metallurgicInfusing(
                        IngredientCreatorAccess.item().from(
                                MekanismTags.Items.PROCESSED_RESOURCES.get(ResourceType.INGOT, PrimaryResource.TIN),
                                1),
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.REDSTONE, 10L),
                        MekUtItems.PINK_ALLOY.asStack(1),
                        false)
                .build(recipeOutput, MekUt.rl("metallurgic_infusing/pink_alloy"));
        ItemStackChemicalToItemStackRecipeBuilder
                .metallurgicInfusing(
                        IngredientCreatorAccess.item().from(MekUtItems.PINK_ALLOY, 1),
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekUtChemicals.EMERALD, 20L),
                        MekUtItems.GREEN_ALLOY.asStack(1),
                        false)
                .build(recipeOutput, MekUt.rl("metallurgic_infusing/green_alloy"));
        ItemStackChemicalToItemStackRecipeBuilder
                .metallurgicInfusing(
                        IngredientCreatorAccess.item().from(MekUtItems.GREEN_ALLOY, 1),
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.LITHIUM, 40L),
                        MekUtItems.ORANGE_ALLOY.asStack(1),
                        false)
                .build(recipeOutput, MekUt.rl("metallurgic_infusing/orange_alloy"));
        ItemStackChemicalToItemStackRecipeBuilder
                .metallurgicInfusing(
                        IngredientCreatorAccess.item().from(Tags.Items.SANDS, 1),
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekUtChemicals.SCULK, 40L),
                        new ItemStack(Items.SOUL_SAND),
                        false)
                .build(recipeOutput, MekUt.rl("metallurgic_infusing/soul_sand"));
        ItemStackChemicalToItemStackRecipeBuilder
                .metallurgicInfusing(
                        IngredientCreatorAccess.item().from(Items.DIRT, 1),
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekUtChemicals.SCULK, 40L),
                        new ItemStack(Items.SOUL_SOIL),
                        false)
                .build(recipeOutput, MekUt.rl("metallurgic_infusing/soul_soil"));
    }
}
