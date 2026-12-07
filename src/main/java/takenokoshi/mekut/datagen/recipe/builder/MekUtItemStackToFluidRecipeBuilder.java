package takenokoshi.mekut.datagen.recipe.builder;

import java.util.function.BiFunction;

import mekanism.api.recipes.ingredients.ItemStackIngredient;
import net.minecraft.world.item.crafting.Recipe;
import net.neoforged.neoforge.fluids.FluidStack;
import takenokoshi.mekal.datagen.recipe.builder.ItemStackToFluidRecipeBuilder;
import takenokoshi.mekut.api.recipes.basic.BasicSqueezingRecipe;

public class MekUtItemStackToFluidRecipeBuilder extends ItemStackToFluidRecipeBuilder {

    protected MekUtItemStackToFluidRecipeBuilder(BiFunction<ItemStackIngredient, FluidStack, Recipe<?>> factory,
            ItemStackIngredient input, FluidStack output) {
        super(factory, input, output);
    }

    public static MekUtItemStackToFluidRecipeBuilder squeezing(ItemStackIngredient input, FluidStack output) {
        return new MekUtItemStackToFluidRecipeBuilder(BasicSqueezingRecipe::new, input, output);
    }
}
