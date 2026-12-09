package takenokoshi.mekut.datagen.recipe;

import mekanism.api.datagen.recipe.builder.CombinerRecipeBuilder;
import mekanism.api.datagen.recipe.builder.NucleosynthesizingRecipeBuilder;
import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import mekanism.common.registries.MekanismChemicals;
import mekanism.common.registries.MekanismItems;
import mekanism.common.resource.PrimaryResource;
import mekanism.common.resource.ResourceType;
import mekanism.common.tags.MekanismTags;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.Tags;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.registries.MekUtChemicals;
import takenokoshi.mekut.common.registries.MekUtItems;
import takenokoshi.mekut.common.tags.MekUtTags;
import takenokoshi.mekut.datagen.recipe.builder.MekUtItemStackItemStackToItemStackRecipeBuilder;
import takenokoshi.mekut.datagen.recipe.builder.MekUtItemStackToChemicalRecipeBuilder;
import takenokoshi.mekut.datagen.recipe.builder.MekUtItemStackToDoubleItemStackRecipeBuilder;
import takenokoshi.mekut.datagen.recipe.builder.MekUtItemStackToItemStackRecipeBuilder;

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
        MekUtItemStackItemStackToItemStackRecipeBuilder
                .lifeSynthesizing(
                        IngredientCreatorAccess.item().from(Items.ZOMBIE_HEAD, 1),
                        IngredientCreatorAccess.item().from(Items.ROTTEN_FLESH, 16),
                        MekUtItems.ZOMBIE.asStack(1))
                .build(recipeOutput, MekUt.rl("life_synthesizing/zombie"));
        MekUtItemStackItemStackToItemStackRecipeBuilder
                .lifeSynthesizing(
                        IngredientCreatorAccess.item().from(Items.ZOMBIE_HEAD, 1),
                        IngredientCreatorAccess.item().from(Items.IRON_INGOT, 64),
                        MekUtItems.BABY_ZOMBIE.asStack(1))
                .build(recipeOutput, MekUt.rl("life_synthesizing/baby_zombie"));
        MekUtItemStackItemStackToItemStackRecipeBuilder
                .lifeSynthesizing(
                        IngredientCreatorAccess.item().from(Items.SKELETON_SKULL, 1),
                        IngredientCreatorAccess.item().from(Items.BONE, 16),
                        MekUtItems.SKELETON.asStack(1))
                .build(recipeOutput, MekUt.rl("life_synthesizing/skeleton"));
        MekUtItemStackItemStackToItemStackRecipeBuilder
                .lifeSynthesizing(
                        IngredientCreatorAccess.item().from(Items.SKELETON_SKULL, 1),
                        IngredientCreatorAccess.item()
                                .from(MekanismTags.Items.PROCESSED_RESOURCES.get(ResourceType.INGOT,
                                        PrimaryResource.LEAD), 64),
                        MekUtItems.BABY_SKELETON.asStack(1))
                .build(recipeOutput, MekUt.rl("life_synthesizing/baby_skeleton"));
        MekUtItemStackItemStackToItemStackRecipeBuilder
                .lifeSynthesizing(
                        IngredientCreatorAccess.item().from(Items.BLAZE_ROD, 16),
                        IngredientCreatorAccess.item().from(Items.BLAZE_POWDER, 32),
                        MekUtItems.BLAZE.asStack(1))
                .build(recipeOutput, MekUt.rl("life_synthesizing/blaze"));
        MekUtItemStackItemStackToItemStackRecipeBuilder
                .lifeSynthesizing(
                        IngredientCreatorAccess.item().from(Items.WITHER_SKELETON_SKULL, 3),
                        IngredientCreatorAccess.item().from(Ingredient.of(new ItemLike[] {
                                Items.SOUL_SAND,
                                Items.SOUL_SOIL,
                        }), 4),
                        MekUtItems.WITHER.asStack(1))
                .build(recipeOutput, MekUt.rl("life_synthesizing/wither"));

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
                        IngredientCreatorAccess.item().from(MekUtItems.GUARDIAN, 16),
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.ANTIMATTER, 5),
                        MekUtItems.ELDER_GUARDIAN.asStack(1), 50, false)
                .build(recipeOutput, MekUt.rl("nucleosynthesizing/elder_guardian"));
        NucleosynthesizingRecipeBuilder
                .nucleosynthesizing(
                        IngredientCreatorAccess.item().from(MekUtItems.SKELETON, 1),
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.ANTIMATTER, 1),
                        MekUtItems.WITHER_SKELETON.asStack(1), 50, false)
                .build(recipeOutput, MekUt.rl("nucleosynthesizing/wither_skeleton"));
        NucleosynthesizingRecipeBuilder
                .nucleosynthesizing(
                        IngredientCreatorAccess.item().from(MekUtItems.BABY_SKELETON, 1),
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.ANTIMATTER, 1),
                        MekUtItems.BABY_WITHER_SKELETON.asStack(1), 50, false)
                .build(recipeOutput, MekUt.rl("nucleosynthesizing/baby_wither_skeleton"));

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

        MekUtItemStackToDoubleItemStackRecipeBuilder
                .butchering(
                        IngredientCreatorAccess.item().from(MekUtItems.CHICKEN, 1),
                        new ItemStack(Items.CHICKEN, 2),
                        new ItemStack(Items.FEATHER, 2))
                .build(recipeOutput, MekUt.rl("butchering/chicken"));
        MekUtItemStackToDoubleItemStackRecipeBuilder
                .butchering(
                        IngredientCreatorAccess.item().from(MekUtItems.PIG, 1),
                        new ItemStack(Items.PORKCHOP, 2),
                        ItemStack.EMPTY)
                .build(recipeOutput, MekUt.rl("butchering/porkchop"));
        MekUtItemStackToDoubleItemStackRecipeBuilder
                .butchering(
                        IngredientCreatorAccess.item().from(MekUtTags.Items.COWS, 1),
                        new ItemStack(Items.BEEF, 2),
                        new ItemStack(Items.LEATHER, 2))
                .build(recipeOutput, MekUt.rl("butchering/beef"));
        MekUtItemStackToDoubleItemStackRecipeBuilder
                .butchering(
                        IngredientCreatorAccess.item().from(MekUtItems.RABBIT, 1),
                        new ItemStack(Items.RABBIT, 2),
                        new ItemStack(Items.RABBIT_HIDE, 2))
                .build(recipeOutput, MekUt.rl("butchering/rabbit"));
        MekUtItemStackToDoubleItemStackRecipeBuilder
                .butchering(
                        IngredientCreatorAccess.item().from(MekUtItems.HOGLIN, 1),
                        new ItemStack(Items.PORKCHOP, 3),
                        new ItemStack(Items.LEATHER, 2))
                .build(recipeOutput, MekUt.rl("butchering/porkchop_from_hoglin"));
        for (DyeColor color : DyeColor.values()) {
            MekUtItemStackToDoubleItemStackRecipeBuilder
                    .butchering(
                            IngredientCreatorAccess.item().from(MekUtItems.SHEEPS.get(color), 1),
                            new ItemStack(Items.MUTTON, 2),
                            new ItemStack(getWool(color), 1))
                    .build(recipeOutput, MekUt.rl("butchering/mutton_with_" + color.getName() + "_wool"));
        }
        MekUtItemStackToDoubleItemStackRecipeBuilder
                .butchering(
                        IngredientCreatorAccess.item().from(MekUtTags.Items.SHEARED_SHEEPS, 1),
                        new ItemStack(Items.MUTTON, 3),
                        ItemStack.EMPTY)
                .build(recipeOutput, MekUt.rl("butchering/mutton"));
        MekUtItemStackToDoubleItemStackRecipeBuilder
                .butchering(
                        IngredientCreatorAccess.item().from(Ingredient.of(new ItemLike[] {
                                MekUtItems.CREEPER,
                                MekUtItems.BABY_CREEPER,
                                MekUtItems.CHARGED_CREEPER,
                                MekUtItems.CHARGED_BABY_CREEPER,
                        }), 1),
                        new ItemStack(Items.GUNPOWDER, 3),
                        ItemStack.EMPTY)
                .build(recipeOutput, MekUt.rl("butchering/gunpowder"));
        MekUtItemStackToDoubleItemStackRecipeBuilder
                .butchering(
                        IngredientCreatorAccess.item().from(Ingredient.of(new ItemLike[] {
                                MekUtItems.ENDERMAN,
                                MekUtItems.BABY_ENDERMAN,
                        }), 1),
                        new ItemStack(Items.ENDER_PEARL, 2),
                        ItemStack.EMPTY)
                .build(recipeOutput, MekUt.rl("butchering/ender_pearl"));
        MekUtItemStackToDoubleItemStackRecipeBuilder
                .butchering(
                        IngredientCreatorAccess.item().from(MekUtItems.SHULKER, 1),
                        new ItemStack(Items.SHULKER_SHELL, 2),
                        ItemStack.EMPTY)
                .build(recipeOutput, MekUt.rl("butchering/shulker_shell"));
        MekUtItemStackToDoubleItemStackRecipeBuilder
                .butchering(
                        IngredientCreatorAccess.item().from(Ingredient.of(new ItemLike[] {
                                MekUtItems.ZOMBIFIED_PIGLIN,
                                MekUtItems.BABY_ZOMBIFIED_PIGLIN,
                        }), 1),
                        new ItemStack(Items.ROTTEN_FLESH, 2),
                        new ItemStack(Items.GOLD_NUGGET, 4))
                .build(recipeOutput, MekUt.rl("butchering/rotten_flesh_and_gold_nugget"));
        MekUtItemStackToDoubleItemStackRecipeBuilder
                .butchering(
                        IngredientCreatorAccess.item().from(MekUtItems.GUARDIAN, 1),
                        new ItemStack(Items.PRISMARINE_CRYSTALS, 2),
                        new ItemStack(Items.PRISMARINE_SHARD, 3))
                .build(recipeOutput, MekUt.rl("butchering/prismarine_crystals"));
        MekUtItemStackToDoubleItemStackRecipeBuilder
                .butchering(
                        IngredientCreatorAccess.item().from(MekUtItems.ELDER_GUARDIAN, 1),
                        new ItemStack(Items.SPONGE, 1),
                        new ItemStack(Items.PRISMARINE_SHARD, 64))
                .build(recipeOutput, MekUt.rl("butchering/sponge"));
        MekUtItemStackToDoubleItemStackRecipeBuilder
                .butchering(
                        IngredientCreatorAccess.item().from(Ingredient.of(new ItemLike[] {
                                MekUtItems.ZOMBIE,
                                MekUtItems.BABY_ZOMBIE
                        }), 1),
                        new ItemStack(Items.ROTTEN_FLESH, 2),
                        ItemStack.EMPTY)
                .build(recipeOutput, MekUt.rl("butchering/rotten_flesh"));
        MekUtItemStackToDoubleItemStackRecipeBuilder
                .butchering(
                        IngredientCreatorAccess.item().from(Ingredient.of(new ItemLike[] {
                                MekUtItems.SKELETON,
                                MekUtItems.BABY_SKELETON
                        }), 1),
                        new ItemStack(Items.BONE, 2),
                        new ItemStack(Items.ARROW, 2))
                .build(recipeOutput, MekUt.rl("butchering/bone"));
        MekUtItemStackToDoubleItemStackRecipeBuilder
                .butchering(
                        IngredientCreatorAccess.item().from(Ingredient.of(new ItemLike[] {
                                MekUtItems.WITHER_SKELETON,
                                MekUtItems.BABY_WITHER_SKELETON
                        }), 1),
                        new ItemStack(Items.BONE, 2),
                        new ItemStack(Items.COAL, 2))
                .build(recipeOutput, MekUt.rl("butchering/bone_and_coal"));
        MekUtItemStackToDoubleItemStackRecipeBuilder
                .butchering(
                        IngredientCreatorAccess.item().from(MekUtItems.BLAZE, 1),
                        new ItemStack(Items.BLAZE_ROD, 2),
                        ItemStack.EMPTY)
                .build(recipeOutput, MekUt.rl("butchering/blaze_rod"));
        MekUtItemStackToDoubleItemStackRecipeBuilder
                .butchering(
                        IngredientCreatorAccess.item().from(MekUtItems.WITHER, 1),
                        new ItemStack(Items.NETHER_STAR, 1),
                        ItemStack.EMPTY)
                .build(recipeOutput, MekUt.rl("butchering/nether_star"));

        MekUtItemStackToDoubleItemStackRecipeBuilder
                .shearing(
                        IngredientCreatorAccess.item().from(MekUtItems.MOOSHROOM, 1),
                        MekUtItems.COW.asStack(1),
                        new ItemStack(Items.RED_MUSHROOM, 2))
                .build(recipeOutput, MekUt.rl("shearing/red_mushroom"));
        MekUtItemStackToDoubleItemStackRecipeBuilder
                .shearing(
                        IngredientCreatorAccess.item().from(MekUtItems.BROWN_MOOSHROOM, 1),
                        MekUtItems.COW.asStack(1),
                        new ItemStack(Items.BROWN_MUSHROOM, 2))
                .build(recipeOutput, MekUt.rl("shearing/brown_mushroom"));
        for (DyeColor color : DyeColor.values()) {
            MekUtItemStackToDoubleItemStackRecipeBuilder
                    .shearing(
                            IngredientCreatorAccess.item().from(MekUtItems.SHEEPS.get(color), 1),
                            MekUtItems.SHEARED_SHEEPS.get(color).asStack(1),
                            new ItemStack(getWool(color), 3))
                    .build(recipeOutput, MekUt.rl("shearing/" + color.getName() + "_wool"));
        }

        MekUtItemStackToItemStackRecipeBuilder
                .charging(
                        IngredientCreatorAccess.item().from(MekUtItems.PIG, 1),
                        MekUtItems.ZOMBIFIED_PIGLIN.asStack(1))
                .build(recipeOutput, MekUt.rl("charging/zombified_piglin"));
        MekUtItemStackToItemStackRecipeBuilder
                .charging(
                        IngredientCreatorAccess.item().from(MekUtItems.BABY_PIG, 1),
                        MekUtItems.BABY_ZOMBIFIED_PIGLIN.asStack(1))
                .build(recipeOutput, MekUt.rl("charging/baby_zombified_piglin"));
        MekUtItemStackToItemStackRecipeBuilder
                .charging(
                        IngredientCreatorAccess.item().from(MekUtItems.CREEPER, 1),
                        MekUtItems.CHARGED_CREEPER.asStack(1))
                .build(recipeOutput, MekUt.rl("charging/charged_creeper"));
        MekUtItemStackToItemStackRecipeBuilder
                .charging(
                        IngredientCreatorAccess.item().from(MekUtItems.BABY_CREEPER, 1),
                        MekUtItems.CHARGED_BABY_CREEPER.asStack(1))
                .build(recipeOutput, MekUt.rl("charging/charged_baby_creeper"));
        MekUtItemStackToItemStackRecipeBuilder
                .charging(
                        IngredientCreatorAccess.item().from(MekUtItems.MOOSHROOM, 1),
                        MekUtItems.BROWN_MOOSHROOM.asStack(1))
                .build(recipeOutput, MekUt.rl("charging/brown_mooshroom"));
        MekUtItemStackToItemStackRecipeBuilder
                .charging(
                        IngredientCreatorAccess.item().from(MekUtItems.BROWN_MOOSHROOM, 1),
                        MekUtItems.MOOSHROOM.asStack(1))
                .build(recipeOutput, MekUt.rl("charging/mooshroom"));

        MekUtItemStackItemStackToItemStackRecipeBuilder
                .spawning(
                        IngredientCreatorAccess.item().from(Items.FIRE_CHARGE, 1),
                        IngredientCreatorAccess.item().from(Items.OBSIDIAN, 64),
                        MekUtItems.ZOMBIFIED_PIGLIN.asStack(1))
                .build(recipeOutput, MekUt.rl("spawning/zombified_piglin"));
        MekUtItemStackItemStackToItemStackRecipeBuilder
                .spawning(
                        IngredientCreatorAccess.item().from(MekanismItems.REPROCESSED_FISSILE_FRAGMENT, 1),
                        IngredientCreatorAccess.item().from(MekUtItems.ZOMBIE, 1),
                        MekUtItems.ZOMBIE.asStack(4))
                .build(recipeOutput, MekUt.rl("spawning/zombie"));
        MekUtItemStackItemStackToItemStackRecipeBuilder
                .spawning(
                        IngredientCreatorAccess.item().from(MekanismItems.REPROCESSED_FISSILE_FRAGMENT, 1),
                        IngredientCreatorAccess.item().from(MekUtItems.SKELETON, 1),
                        MekUtItems.SKELETON.asStack(4))
                .build(recipeOutput, MekUt.rl("spawning/skeleton"));
        MekUtItemStackItemStackToItemStackRecipeBuilder
                .spawning(
                        IngredientCreatorAccess.item().from(MekanismItems.REPROCESSED_FISSILE_FRAGMENT, 2),
                        IngredientCreatorAccess.item().from(MekUtItems.BABY_ZOMBIE, 1),
                        MekUtItems.BABY_ZOMBIE.asStack(4))
                .build(recipeOutput, MekUt.rl("spawning/baby_zombie"));
        MekUtItemStackItemStackToItemStackRecipeBuilder
                .spawning(
                        IngredientCreatorAccess.item().from(MekanismItems.REPROCESSED_FISSILE_FRAGMENT, 1),
                        IngredientCreatorAccess.item().from(MekUtItems.BABY_SKELETON, 1),
                        MekUtItems.BABY_SKELETON.asStack(4))
                .build(recipeOutput, MekUt.rl("spawning/baby_skeleton"));
        MekUtItemStackItemStackToItemStackRecipeBuilder
                .spawning(
                        IngredientCreatorAccess.item().from(MekanismItems.REPROCESSED_FISSILE_FRAGMENT, 1),
                        IngredientCreatorAccess.item().from(MekUtItems.BLAZE, 1),
                        MekUtItems.BLAZE.asStack(4))
                .build(recipeOutput, MekUt.rl("spawning/blaze"));

        CombinerRecipeBuilder
                .combining(
                        IngredientCreatorAccess.item().from(Ingredient.of(new ItemLike[] {
                                MekUtItems.ZOMBIE,
                                MekUtItems.BABY_ZOMBIE,
                        }), 1),
                        IngredientCreatorAccess.item().from(Ingredient.of(new ItemLike[] {
                                MekUtItems.CHARGED_CREEPER,
                                MekUtItems.CHARGED_BABY_CREEPER,
                        }), 1),
                        new ItemStack(Items.ZOMBIE_HEAD, 1))
                .build(recipeOutput, MekUt.rl("combining/zombie_head"));
        CombinerRecipeBuilder
                .combining(
                        IngredientCreatorAccess.item().from(Ingredient.of(new ItemLike[] {
                                MekUtItems.SKELETON,
                                MekUtItems.BABY_SKELETON,
                        }), 1),
                        IngredientCreatorAccess.item().from(Ingredient.of(new ItemLike[] {
                                MekUtItems.CHARGED_CREEPER,
                                MekUtItems.CHARGED_BABY_CREEPER,
                        }), 1),
                        new ItemStack(Items.SKELETON_SKULL, 1))
                .build(recipeOutput, MekUt.rl("combining/skeleton_skull"));
        CombinerRecipeBuilder
                .combining(
                        IngredientCreatorAccess.item().from(Ingredient.of(new ItemLike[] {
                                MekUtItems.WITHER_SKELETON,
                                MekUtItems.BABY_WITHER_SKELETON,
                        }), 1),
                        IngredientCreatorAccess.item().from(Ingredient.of(new ItemLike[] {
                                MekUtItems.CHARGED_CREEPER,
                                MekUtItems.CHARGED_BABY_CREEPER,
                        }), 1),
                        new ItemStack(Items.WITHER_SKELETON_SKULL, 1))
                .build(recipeOutput, MekUt.rl("combining/wither_skeleton_skull"));

        MekUtItemStackToChemicalRecipeBuilder
                .sculkExtracting(
                        IngredientCreatorAccess.item().from(
                                Ingredient.of(new ItemLike[] {
                                        MekUtItems.CHICKEN,
                                        MekUtItems.PIG,
                                        MekUtItems.RABBIT,
                                        MekUtItems.HOGLIN,
                                        MekUtItems.BABY_HOGLIN,
                                }), 1),
                        MekUtChemicals.SCULK.asStack(30L))
                .build(recipeOutput, MekUt.rl("sculk_extracting/basic_animals"));
        MekUtItemStackToChemicalRecipeBuilder
                .sculkExtracting(
                        IngredientCreatorAccess.item().from(MekUtTags.Items.COWS, 1),
                        MekUtChemicals.SCULK.asStack(30L))
                .build(recipeOutput, MekUt.rl("sculk_extracting/cows"));
        MekUtItemStackToChemicalRecipeBuilder
                .sculkExtracting(
                        IngredientCreatorAccess.item().from(MekUtTags.Items.SHEEPS, 1),
                        MekUtChemicals.SCULK.asStack(30L))
                .build(recipeOutput, MekUt.rl("sculk_extracting/sheeps"));
        MekUtItemStackToChemicalRecipeBuilder
                .sculkExtracting(
                        IngredientCreatorAccess.item().from(MekUtTags.Items.SHEARED_SHEEPS, 1),
                        MekUtChemicals.SCULK.asStack(30L))
                .build(recipeOutput, MekUt.rl("sculk_extracting/sheared_sheeps"));
        MekUtItemStackToChemicalRecipeBuilder
                .sculkExtracting(
                        IngredientCreatorAccess.item().from(Ingredient.of(new ItemLike[] {
                                MekUtItems.CREEPER,
                                MekUtItems.BABY_CREEPER,
                                MekUtItems.CHARGED_CREEPER,
                                MekUtItems.CHARGED_BABY_CREEPER,
                                MekUtItems.ENDERMAN,
                                MekUtItems.BABY_ENDERMAN,
                                MekUtItems.SHULKER,
                                MekUtItems.ZOMBIFIED_PIGLIN,
                                MekUtItems.BABY_ZOMBIFIED_PIGLIN,
                                MekUtItems.ELDER_GUARDIAN,
                                MekUtItems.GUARDIAN,
                                MekUtItems.ZOMBIE,
                                MekUtItems.BABY_ZOMBIE,
                                MekUtItems.SKELETON,
                                MekUtItems.BABY_SKELETON,
                                MekUtItems.WITHER_SKELETON,
                                MekUtItems.BABY_WITHER_SKELETON,
                                MekUtItems.BLAZE,
                        }), 1),
                        MekUtChemicals.SCULK.asStack(50L))
                .build(recipeOutput, MekUt.rl("sculk_extracting/basic_monstars"));

    }

    private static Item getWool(DyeColor dyeColor) {
        return BuiltInRegistries.ITEM.get(ResourceLocation.withDefaultNamespace(dyeColor.getName() + "_wool"));
    }
}
