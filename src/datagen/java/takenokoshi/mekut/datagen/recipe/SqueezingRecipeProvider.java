package takenokoshi.mekut.datagen.recipe;

import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import mekanism.generators.common.MekanismGenerators;
import mekanism.generators.common.registries.GeneratorsFluids;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.common.conditions.ModLoadedCondition;
import net.neoforged.neoforge.fluids.FluidStack;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.datagen.recipe.builder.MekUtItemStackToFluidRecipeBuilder;

public class SqueezingRecipeProvider {

    static void buildRecipes(RecipeOutput recipeOutput) {
        MekUtItemStackToFluidRecipeBuilder
                .squeezing(
                        IngredientCreatorAccess.item().from(Items.MAGMA_CREAM, 1),
                        new FluidStack(Fluids.LAVA, 100))
                .build(recipeOutput, MekUt.rl("squeezing/lava/from_magma_cream"));
        MekUtItemStackToFluidRecipeBuilder
                .squeezing(
                        IngredientCreatorAccess.item().from(Items.SNOWBALL, 1),
                        new FluidStack(Fluids.WATER, 100))
                .build(recipeOutput, MekUt.rl("squeezing/water/from_snowball"));
        MekUtItemStackToFluidRecipeBuilder
                .squeezing(
                        IngredientCreatorAccess.item().from(Ingredient.of(new ItemLike[] {
                                Items.SUGAR_CANE,
                                Items.MELON_SLICE,
                                Items.POTATO,
                                Items.POISONOUS_POTATO,
                                Items.SWEET_BERRIES,
                                Items.GLOW_BERRIES,
                        }), 1),
                        GeneratorsFluids.BIOETHANOL.asStack(250))
                .addCondition(new ModLoadedCondition(MekanismGenerators.MODID))
                .build(recipeOutput, MekUt.rl("squeezing/bioethanol/from_sugar_cane"));
        MekUtItemStackToFluidRecipeBuilder
                .squeezing(
                        IngredientCreatorAccess.item().from(Ingredient.of(new ItemLike[] {
                                Items.APPLE,
                                Items.CACTUS,
                                Items.BEETROOT,
                        }), 1),
                        GeneratorsFluids.BIOETHANOL.asStack(500))
                .addCondition(new ModLoadedCondition(MekanismGenerators.MODID))
                .build(recipeOutput, MekUt.rl("squeezing/bioethanol/from_apple"));
    }
}
