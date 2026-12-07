package takenokoshi.mekut.datagen.recipe;

import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import mekanism.generators.common.MekanismGenerators;
import mekanism.generators.common.registries.GeneratorsFluids;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.world.item.Items;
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
                        IngredientCreatorAccess.item().from(Items.SUGAR_CANE, 1),
                        GeneratorsFluids.BIOETHANOL.asStack(100))
                .addCondition(new ModLoadedCondition(MekanismGenerators.MODID))
                .build(recipeOutput, MekUt.rl("squeezing/bioethanol/from_sugar_cane"));
    }
}
