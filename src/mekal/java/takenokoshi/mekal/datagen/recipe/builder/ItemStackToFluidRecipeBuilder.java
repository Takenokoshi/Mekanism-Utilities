package takenokoshi.mekal.datagen.recipe.builder;

import java.util.function.BiFunction;

import mekanism.api.datagen.recipe.MekanismRecipeBuilder;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import net.minecraft.world.item.crafting.Recipe;
import net.neoforged.neoforge.fluids.FluidStack;

public class ItemStackToFluidRecipeBuilder extends MekanismRecipeBuilder<ItemStackToFluidRecipeBuilder> {

    protected final BiFunction<ItemStackIngredient, FluidStack, Recipe<?>> factory;
    protected final ItemStackIngredient input;
    protected final FluidStack output;

    protected ItemStackToFluidRecipeBuilder(BiFunction<ItemStackIngredient, FluidStack, Recipe<?>> factory,
            ItemStackIngredient input, FluidStack output) {
        this.factory = factory;
        this.input = input;
        this.output = output;
    }

    @Override
    protected Recipe<?> asRecipe() {
        return factory.apply(input, output);
    }

}
