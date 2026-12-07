package takenokoshi.mekut.datagen.recipe;

import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.Tags;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.registries.MekUtItems;
import takenokoshi.mekut.datagen.recipe.builder.MekUtItemStackItemStackToItemStackRecipeBuilder;

public class LifeSynthesizeRecipeProvider {
    static void buildRecipes(RecipeOutput recipeOutput) {
        MekUtItemStackItemStackToItemStackRecipeBuilder
                .lifeSynthesizing(
                        IngredientCreatorAccess.item().from(Items.CHICKEN, 16),
                        IngredientCreatorAccess.item().from(Tags.Items.FEATHERS, 16),
                        MekUtItems.CHICKEN.asStack(1))
                .build(recipeOutput, MekUt.rl("life_synthesizing/chicken"));
        MekUtItemStackItemStackToItemStackRecipeBuilder
                .lifeSynthesizing(
                        IngredientCreatorAccess.item().from(Items.PORKCHOP, 16),
                        IngredientCreatorAccess.item().from(ItemTags.PIG_FOOD, 16),
                        MekUtItems.PIG.asStack(1))
                .build(recipeOutput, MekUt.rl("life_synthesizing/pig"));
        MekUtItemStackItemStackToItemStackRecipeBuilder
                .lifeSynthesizing(
                        IngredientCreatorAccess.item().from(Items.BEEF, 16),
                        IngredientCreatorAccess.item().from(Tags.Items.LEATHERS, 16),
                        MekUtItems.COW.asStack(1))
                .build(recipeOutput, MekUt.rl("life_synthesizing/cow"));
        MekUtItemStackItemStackToItemStackRecipeBuilder
                .lifeSynthesizing(
                        IngredientCreatorAccess.item().from(Items.RABBIT, 16),
                        IngredientCreatorAccess.item().from(Items.RABBIT_HIDE, 16),
                        MekUtItems.RABBIT.asStack(1))
                .build(recipeOutput, MekUt.rl("life_synthesizing/rabbit"));
        MekUtItemStackItemStackToItemStackRecipeBuilder
                .lifeSynthesizing(
                        IngredientCreatorAccess.item().from(Items.PORKCHOP, 16),
                        IngredientCreatorAccess.item().from(Tags.Items.LEATHERS, 16),
                        MekUtItems.HOGLIN.asStack(1))
                .build(recipeOutput, MekUt.rl("life_synthesizing/hoglin"));
        MekUtItemStackItemStackToItemStackRecipeBuilder
                .lifeSynthesizing(
                        IngredientCreatorAccess.item().from(Items.BEEF, 16),
                        IngredientCreatorAccess.item().from(Items.RED_MUSHROOM, 16),
                        MekUtItems.MOOSHROOM.asStack(1))
                .build(recipeOutput, MekUt.rl("life_synthesizing/mooshroom"));
        MekUtItemStackItemStackToItemStackRecipeBuilder
                .lifeSynthesizing(
                        IngredientCreatorAccess.item().from(Items.BEEF, 16),
                        IngredientCreatorAccess.item().from(Items.BROWN_MUSHROOM, 16),
                        MekUtItems.COW.asStack(1))
                .build(recipeOutput, MekUt.rl("life_synthesizing/brown_mooshroom"));

        for (DyeColor dyeColor : DyeColor.values()) {
            MekUtItemStackItemStackToItemStackRecipeBuilder
                    .lifeSynthesizing(
                            IngredientCreatorAccess.item().from(Items.MUTTON, 16),
                            IngredientCreatorAccess.item().from(getWool(dyeColor), 16),
                            MekUtItems.SHEEPS.get(dyeColor).asStack(1))
                    .build(recipeOutput, MekUt.rl("life_synthesizing/" + dyeColor.getName() + "_sheep"));
        }
    }

    private static Item getWool(DyeColor dyeColor) {
        return BuiltInRegistries.ITEM.get(ResourceLocation.withDefaultNamespace(dyeColor.getName() + "_wool"));
    }
}
