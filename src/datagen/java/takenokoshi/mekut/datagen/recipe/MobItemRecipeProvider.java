package takenokoshi.mekut.datagen.recipe;

import mekanism.api.datagen.recipe.builder.NucleosynthesizingRecipeBuilder;
import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import mekanism.common.registries.MekanismChemicals;
import mekanism.common.registries.MekanismItems;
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
import takenokoshi.mekut.common.tags.MekUtTags;
import takenokoshi.mekut.datagen.recipe.builder.MekUtItemStackItemStackToItemStackRecipeBuilder;

public class MobItemRecipeProvider {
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
                        MekUtItems.BROWN_MOOSHROOM.asStack(1))
                .build(recipeOutput, MekUt.rl("life_synthesizing/brown_mooshroom"));

        for (DyeColor dyeColor : DyeColor.values()) {
            MekUtItemStackItemStackToItemStackRecipeBuilder
                    .lifeSynthesizing(
                            IngredientCreatorAccess.item().from(Items.MUTTON, 16),
                            IngredientCreatorAccess.item().from(getWool(dyeColor), 16),
                            MekUtItems.SHEEPS.get(dyeColor).asStack(1))
                    .build(recipeOutput, MekUt.rl("life_synthesizing/" + dyeColor.getName() + "_sheep"));
        }
        MekUtItemStackItemStackToItemStackRecipeBuilder
                .lifeSynthesizing(
                        IngredientCreatorAccess.item().from(Items.CARVED_PUMPKIN, 1),
                        IngredientCreatorAccess.item().from(Items.SNOW_BLOCK, 2),
                        MekUtItems.SNOW_GOLEM.asStack(1))
                .build(recipeOutput, MekUt.rl("life_synthesizing/snow_golem"));
        MekUtItemStackItemStackToItemStackRecipeBuilder
                .lifeSynthesizing(
                        IngredientCreatorAccess.item().from(Items.ENDER_PEARL, 16),
                        IngredientCreatorAccess.item().from(MekUtTags.Items.ENDERMAN_HOLDABLE, 16),
                        MekUtItems.ENDERMAN.asStack(1))
                .build(recipeOutput, MekUt.rl("life_synthesizing/enderman"));
        MekUtItemStackItemStackToItemStackRecipeBuilder
                .lifeSynthesizing(
                        IngredientCreatorAccess.item().from(Items.SHULKER_SHELL, 16),
                        IngredientCreatorAccess.item().from(MekanismItems.ANTIMATTER_PELLET, 1),
                        MekUtItems.SHULKER.asStack(1))
                .build(recipeOutput, MekUt.rl("life_synthesizing/shulker"));
        MekUtItemStackItemStackToItemStackRecipeBuilder
                .lifeSynthesizing(
                        IngredientCreatorAccess.item().from(Items.PRISMARINE_CRYSTALS, 16),
                        IngredientCreatorAccess.item().from(Items.COD, 16),
                        MekUtItems.GUARDIAN.asStack(1))
                .build(recipeOutput, MekUt.rl("life_synthesizing/guardian"));
        NucleosynthesizingRecipeBuilder
                .nucleosynthesizing(
                        IngredientCreatorAccess.item().from(MekUtItems.PIG, 1),
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.ANTIMATTER, 2),
                        MekUtItems.CREEPER.asStack(1), 50, false)
                .build(recipeOutput, MekUt.rl("nucleosynthesizing/creeper"));
        NucleosynthesizingRecipeBuilder
                .nucleosynthesizing(
                        IngredientCreatorAccess.item().from(MekUtItems.BABY_PIG, 1),
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.ANTIMATTER, 2),
                        MekUtItems.BABY_CREEPER.asStack(1), 50, false)
                .build(recipeOutput, MekUt.rl("nucleosynthesizing/baby_creeper"));
        NucleosynthesizingRecipeBuilder
                .nucleosynthesizing(
                        IngredientCreatorAccess.item().from(MekUtItems.GUARDIAN, 64),
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.ANTIMATTER, 5),
                        MekUtItems.ELDER_GUARDIAN.asStack(1), 50, false)
                .build(recipeOutput, MekUt.rl("nucleosynthesizing/elder_guardian"));

    }

    private static Item getWool(DyeColor dyeColor) {
        return BuiltInRegistries.ITEM.get(ResourceLocation.withDefaultNamespace(dyeColor.getName() + "_wool"));
    }
}
