package takenokoshi.mekut.datagen.recipe.builder;

import java.util.function.BiFunction;

import mekanism.api.recipes.ingredients.FluidStackIngredient;
import net.minecraft.world.item.ItemStack;
import takenokoshi.mekal.api.recipes.FluidToItemStackRecipe;
import takenokoshi.mekal.datagen.recipe.builder.FluidToItemStackRecipeBuilder;
import takenokoshi.mekut.api.recipes.basic.BasicFreezingRecipe;

public class MekUtFluidToItemStackRecipeBuilder extends FluidToItemStackRecipeBuilder {

    protected MekUtFluidToItemStackRecipeBuilder(
            BiFunction<FluidStackIngredient, ItemStack, FluidToItemStackRecipe> factory, FluidStackIngredient input,
            ItemStack output) {
        super(factory, input, output);
    }

    public static MekUtFluidToItemStackRecipeBuilder freezing(FluidStackIngredient input,
            ItemStack output) {
        return new MekUtFluidToItemStackRecipeBuilder(BasicFreezingRecipe::new, input, output);
    }

}
