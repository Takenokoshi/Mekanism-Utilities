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
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.ANTIMATTER, 1),
                        MekUtItems.CREEPER.asStack(1), 50, false)
                .build(recipeOutput, MekUt.rl("nucleosynthesizing/creeper"));
        NucleosynthesizingRecipeBuilder
                .nucleosynthesizing(
                        IngredientCreatorAccess.item().from(MekUtItems.BABY_PIG, 1),
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.ANTIMATTER, 1),
                        MekUtItems.BABY_CREEPER.asStack(1), 50, false)
                .build(recipeOutput, MekUt.rl("nucleosynthesizing/baby_creeper"));
        NucleosynthesizingRecipeBuilder
                .nucleosynthesizing(
                        IngredientCreatorAccess.item().from(MekUtItems.GUARDIAN, 64),
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.ANTIMATTER, 5),
                        MekUtItems.ELDER_GUARDIAN.asStack(1), 50, false)
                .build(recipeOutput, MekUt.rl("nucleosynthesizing/elder_guardian"));

        MekUtItemStackItemStackToItemStackRecipeBuilder
                .breeding(
                        IngredientCreatorAccess.item().from(MekUtItems.CHICKEN, 2),
                        IngredientCreatorAccess.item().from(Tags.Items.SEEDS, 2),
                        MekUtItems.BABY_CHICKEN.asStack(1))
                .build(recipeOutput, MekUt.rl("breeding/baby_chicken"));
        MekUtItemStackItemStackToItemStackRecipeBuilder
                .breeding(
                        IngredientCreatorAccess.item().from(MekUtItems.PIG, 2),
                        IngredientCreatorAccess.item().from(ItemTags.PIG_FOOD, 2),
                        MekUtItems.BABY_PIG.asStack(1))
                .build(recipeOutput, MekUt.rl("breeding/baby_pig"));
        MekUtItemStackItemStackToItemStackRecipeBuilder
                .breeding(
                        IngredientCreatorAccess.item().from(MekUtItems.COW, 2),
                        IngredientCreatorAccess.item().from(ItemTags.COW_FOOD, 2),
                        MekUtItems.BABY_COW.asStack(1))
                .build(recipeOutput, MekUt.rl("breeding/baby_cow"));
        MekUtItemStackItemStackToItemStackRecipeBuilder
                .breeding(
                        IngredientCreatorAccess.item().from(MekUtItems.RABBIT, 2),
                        IngredientCreatorAccess.item().from(ItemTags.RABBIT_FOOD, 2),
                        MekUtItems.BABY_RABBIT.asStack(1))
                .build(recipeOutput, MekUt.rl("breeding/baby_rabbit"));
        MekUtItemStackItemStackToItemStackRecipeBuilder
                .breeding(
                        IngredientCreatorAccess.item().from(MekUtItems.HOGLIN, 2),
                        IngredientCreatorAccess.item().from(ItemTags.HOGLIN_FOOD, 2),
                        MekUtItems.BABY_HOGLIN.asStack(1))
                .build(recipeOutput, MekUt.rl("breeding/baby_hoglin"));
        MekUtItemStackItemStackToItemStackRecipeBuilder
                .breeding(
                        IngredientCreatorAccess.item().from(MekUtItems.MOOSHROOM, 2),
                        IngredientCreatorAccess.item().from(ItemTags.COW_FOOD, 2),
                        MekUtItems.BABY_MOOSHROOM.asStack(1))
                .build(recipeOutput, MekUt.rl("breeding/baby_mooshroom"));
        MekUtItemStackItemStackToItemStackRecipeBuilder
                .breeding(
                        IngredientCreatorAccess.item().from(MekUtItems.BROWN_MOOSHROOM, 2),
                        IngredientCreatorAccess.item().from(ItemTags.COW_FOOD, 2),
                        MekUtItems.BABY_BROWN_MOOSHROOM.asStack(1))
                .build(recipeOutput, MekUt.rl("breeding/baby_brown_mooshroom"));
        for (DyeColor dyeColor : DyeColor.values()) {
            MekUtItemStackItemStackToItemStackRecipeBuilder
                    .breeding(
                            IngredientCreatorAccess.item().from(MekUtItems.SHEEPS.get(dyeColor), 2),
                            IngredientCreatorAccess.item().from(ItemTags.SHEEP_FOOD, 2),
                            MekUtItems.BABY_SHEEPS.get(dyeColor).asStack(1))
                    .build(recipeOutput, MekUt.rl("breeding/" + dyeColor.getName() + "_baby_sheep"));
        }
        MekUtItemStackItemStackToItemStackRecipeBuilder
                .breeding(
                        IngredientCreatorAccess.item().from(MekUtItems.ENDERMAN, 2),
                        IngredientCreatorAccess.item().from(Items.CHORUS_FRUIT, 2),
                        MekUtItems.BABY_ENDERMAN.asStack(1))
                .build(recipeOutput, MekUt.rl("breeding/baby_enderman"));
        MekUtItemStackItemStackToItemStackRecipeBuilder
                .breeding(
                        IngredientCreatorAccess.item().from(MekUtItems.SHULKER, 2),
                        IngredientCreatorAccess.item().from(Items.CHORUS_FRUIT, 2),
                        MekUtItems.SHULKER.asStack(1))
                .build(recipeOutput, MekUt.rl("breeding/shulker"));
        MekUtItemStackItemStackToItemStackRecipeBuilder
                .breeding(
                        IngredientCreatorAccess.item().from(MekUtItems.GUARDIAN, 2),
                        IngredientCreatorAccess.item().from(Items.KELP, 16),
                        MekUtItems.GUARDIAN.asStack(1))
                .build(recipeOutput, MekUt.rl("breeding/guardian"));

        MekUtItemStackItemStackToItemStackRecipeBuilder
                .feeding(
                        IngredientCreatorAccess.item().from(MekUtItems.BABY_CHICKEN, 1),
                        IngredientCreatorAccess.item().from(Tags.Items.SEEDS, 8),
                        MekUtItems.CHICKEN.asStack(1))
                .build(recipeOutput, MekUt.rl("feeding/chicken"));
        MekUtItemStackItemStackToItemStackRecipeBuilder
                .feeding(
                        IngredientCreatorAccess.item().from(MekUtItems.BABY_PIG, 1),
                        IngredientCreatorAccess.item().from(ItemTags.PIG_FOOD, 8),
                        MekUtItems.PIG.asStack(1))
                .build(recipeOutput, MekUt.rl("feeding/pig"));
        MekUtItemStackItemStackToItemStackRecipeBuilder
                .feeding(
                        IngredientCreatorAccess.item().from(MekUtItems.BABY_COW, 1),
                        IngredientCreatorAccess.item().from(ItemTags.COW_FOOD, 8),
                        MekUtItems.COW.asStack(1))
                .build(recipeOutput, MekUt.rl("feeding/cow"));
        MekUtItemStackItemStackToItemStackRecipeBuilder
                .feeding(
                        IngredientCreatorAccess.item().from(MekUtItems.BABY_RABBIT, 1),
                        IngredientCreatorAccess.item().from(ItemTags.RABBIT_FOOD, 8),
                        MekUtItems.RABBIT.asStack(1))
                .build(recipeOutput, MekUt.rl("feeding/rabbit"));
        MekUtItemStackItemStackToItemStackRecipeBuilder
                .feeding(
                        IngredientCreatorAccess.item().from(MekUtItems.BABY_HOGLIN, 1),
                        IngredientCreatorAccess.item().from(ItemTags.HOGLIN_FOOD, 8),
                        MekUtItems.HOGLIN.asStack(1))
                .build(recipeOutput, MekUt.rl("feeding/hoglin"));
        MekUtItemStackItemStackToItemStackRecipeBuilder
                .feeding(
                        IngredientCreatorAccess.item().from(MekUtItems.BABY_MOOSHROOM, 1),
                        IngredientCreatorAccess.item().from(ItemTags.COW_FOOD, 8),
                        MekUtItems.MOOSHROOM.asStack(1))
                .build(recipeOutput, MekUt.rl("feeding/mooshroom"));
        MekUtItemStackItemStackToItemStackRecipeBuilder
                .feeding(
                        IngredientCreatorAccess.item().from(MekUtItems.BABY_BROWN_MOOSHROOM, 1),
                        IngredientCreatorAccess.item().from(ItemTags.COW_FOOD, 8),
                        MekUtItems.BROWN_MOOSHROOM.asStack(1))
                .build(recipeOutput, MekUt.rl("feeding/brown_mooshroom"));

        for (DyeColor color : DyeColor.values()) {
            MekUtItemStackItemStackToItemStackRecipeBuilder
                    .feeding(
                            IngredientCreatorAccess.item().from(MekUtItems.BABY_SHEEPS.get(color), 1),
                            IngredientCreatorAccess.item().from(ItemTags.SHEEP_FOOD, 8),
                            MekUtItems.SHEEPS.get(color).asStack(1))
                    .build(recipeOutput, MekUt.rl("feeding/" + color.getName() + "_sheep"));
            MekUtItemStackItemStackToItemStackRecipeBuilder
                    .feeding(
                            IngredientCreatorAccess.item().from(MekUtItems.SHEARED_SHEEPS.get(color), 1),
                            IngredientCreatorAccess.item().from(ItemTags.SHEEP_FOOD, 1),
                            MekUtItems.SHEEPS.get(color).asStack(1))
                    .build(recipeOutput, MekUt.rl("feeding/" + color.getName() + "_sheep_from_sheared"));
        }
        MekUtItemStackItemStackToItemStackRecipeBuilder
                .feeding(
                        IngredientCreatorAccess.item().from(MekUtItems.BABY_ENDERMAN, 1),
                        IngredientCreatorAccess.item().from(Items.CHORUS_FRUIT, 8),
                        MekUtItems.ENDERMAN.asStack(1))
                .build(recipeOutput, MekUt.rl("feeding/enderman"));

    }

    private static Item getWool(DyeColor dyeColor) {
        return BuiltInRegistries.ITEM.get(ResourceLocation.withDefaultNamespace(dyeColor.getName() + "_wool"));
    }
}
