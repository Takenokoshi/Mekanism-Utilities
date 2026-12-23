package takenokoshi.mekut.datagen.recipe.builder;

import mekanism.api.chemical.ChemicalStack;
import mekanism.api.recipes.ingredients.ChemicalStackIngredient;
import mekanism.api.recipes.ingredients.FluidStackIngredient;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.fluids.FluidStack;
import takenokoshi.mekal.datagen.recipe.builder.FluidChemicalToDoubleChemicalRecipeBuilder;
import takenokoshi.mekal.datagen.recipe.builder.FluidToItemStackRecipeBuilder;
import takenokoshi.mekal.datagen.recipe.builder.ItemStackFluidToItemStackRecipeBuilder;
import takenokoshi.mekal.datagen.recipe.builder.ItemStackItemStackToItemStackRecipeBuilder;
import takenokoshi.mekal.datagen.recipe.builder.ItemStackToDoubleItemStackRecipeBuilder;
import takenokoshi.mekal.datagen.recipe.builder.ItemStackToFluidRecipeBuilder;
import takenokoshi.mekal.datagen.recipe.builder.ItemStackToItemStackIngredientRecipeBuilder;
import takenokoshi.mekut.api.recipes.advanced.AdvancedMineralExtractingRecipe;
import takenokoshi.mekut.api.recipes.basic.BasicBreedingRecipe;
import takenokoshi.mekut.api.recipes.basic.BasicButcheringRecipe;
import takenokoshi.mekut.api.recipes.basic.BasicChemicalExtractingRecipe;
import takenokoshi.mekut.api.recipes.basic.BasicFeedingRecipe;
import takenokoshi.mekut.api.recipes.basic.BasicFreezingRecipe;
import takenokoshi.mekut.api.recipes.basic.BasicHydraulicExtractingRecipe;
import takenokoshi.mekut.api.recipes.basic.BasicLifeSynthesizingRecipe;
import takenokoshi.mekut.api.recipes.basic.BasicShearingRecipe;
import takenokoshi.mekut.api.recipes.basic.BasicSpawningRecipe;
import takenokoshi.mekut.api.recipes.basic.BasicSqueezingRecipe;

public class MekUtRecipeBuilder {

    public static FluidChemicalToDoubleChemicalRecipeBuilder chemicalExtracting(FluidStackIngredient fluidInput,
            ChemicalStackIngredient chemicalInput, ChemicalStack mainOutput,
            ChemicalStack secondaryOutput) {
        return new FluidChemicalToDoubleChemicalRecipeBuilder(BasicChemicalExtractingRecipe::new, fluidInput,
                chemicalInput, mainOutput, secondaryOutput);
    }

    public static ItemStackToItemStackIngredientRecipeBuilder advancedMineralExtracting(ItemStackIngredient input,
            ItemStackIngredient output) {
        return new ItemStackToItemStackIngredientRecipeBuilder(AdvancedMineralExtractingRecipe::new, input,
                output);
    }

    public static ItemStackToFluidRecipeBuilder squeezing(ItemStackIngredient input, FluidStack output) {
        return new ItemStackToFluidRecipeBuilder(BasicSqueezingRecipe::new, input, output);
    }

    public static FluidToItemStackRecipeBuilder freezing(FluidStackIngredient input,
            ItemStack output) {
        return new FluidToItemStackRecipeBuilder(BasicFreezingRecipe::new, input, output);
    }

    public static ItemStackFluidToItemStackRecipeBuilder hydraulicExtracting(ItemStackIngredient itemInput,
            FluidStackIngredient fluidInput, ItemStack output, boolean perTickUsage) {
        return new ItemStackFluidToItemStackRecipeBuilder(BasicHydraulicExtractingRecipe::new , itemInput, fluidInput, output, perTickUsage);
    }

    public static ItemStackItemStackToItemStackRecipeBuilder breeding(ItemStackIngredient mainInput,
            ItemStackIngredient extraInput, ItemStack output) {
        return new ItemStackItemStackToItemStackRecipeBuilder(BasicBreedingRecipe::new, mainInput,
                extraInput, output);
    }

    public static ItemStackItemStackToItemStackRecipeBuilder feeding(ItemStackIngredient mainInput,
            ItemStackIngredient extraInput, ItemStack output) {
        return new ItemStackItemStackToItemStackRecipeBuilder(BasicFeedingRecipe::new, mainInput,
                extraInput, output);
    }

    public static ItemStackItemStackToItemStackRecipeBuilder lifeSynthesizing(ItemStackIngredient mainInput,
            ItemStackIngredient extraInput, ItemStack output) {
        return new ItemStackItemStackToItemStackRecipeBuilder(BasicLifeSynthesizingRecipe::new, mainInput,
                extraInput, output);
    }

    public static ItemStackItemStackToItemStackRecipeBuilder spawning(ItemStackIngredient mainInput,
            ItemStackIngredient extraInput, ItemStack output) {
        return new ItemStackItemStackToItemStackRecipeBuilder(BasicSpawningRecipe::new, mainInput,
                extraInput, output);
    }

    public static ItemStackToDoubleItemStackRecipeBuilder butchering(ItemStackIngredient input,
            ItemStack mainOutput, ItemStack extraOutput) {
        return new ItemStackToDoubleItemStackRecipeBuilder(BasicButcheringRecipe::new, input, mainOutput,
                extraOutput);
    }

    public static ItemStackToDoubleItemStackRecipeBuilder shearing(ItemStackIngredient input,
            ItemStack mainOutput, ItemStack extraOutput) {
        return new ItemStackToDoubleItemStackRecipeBuilder(BasicShearingRecipe::new, input, mainOutput,
                extraOutput);
    }
}
