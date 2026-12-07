package takenokoshi.mekut.datagen.recipe;

import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import mekanism.common.registries.MekanismItems;
import mekanism.common.tags.MekanismTags;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.Tags;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.datagen.recipe.builder.MekUtFluidToItemStackRecipeBuilder;

public class FreezingRecipeProvider {
    static void buildRecipes(RecipeOutput recipeOutput) {
        MekUtFluidToItemStackRecipeBuilder
                .freezing(
                        IngredientCreatorAccess.fluid().from(Tags.Fluids.WATER, 1000),
                        new ItemStack(Items.ICE, 1))
                .build(recipeOutput, MekUt.rl("freezing/ice"));
        MekUtFluidToItemStackRecipeBuilder
                .freezing(
                        IngredientCreatorAccess.fluid().from(Tags.Fluids.LAVA, 1000),
                        new ItemStack(Items.OBSIDIAN, 1))
                .build(recipeOutput, MekUt.rl("freezing/obsidian"));
        MekUtFluidToItemStackRecipeBuilder
                .freezing(
                        IngredientCreatorAccess.fluid().from(MekanismTags.Fluids.STEAM, 250),
                        new ItemStack(Items.SNOWBALL, 1))
                .build(recipeOutput, MekUt.rl("freezing/snowball"));
        MekUtFluidToItemStackRecipeBuilder
                .freezing(
                        IngredientCreatorAccess.fluid().from(MekanismTags.Fluids.LITHIUM, 100),
                        MekanismItems.LITHIUM_DUST.asStack(1))
                .build(recipeOutput, MekUt.rl("freezing/lithium_dust"));
    }
}
