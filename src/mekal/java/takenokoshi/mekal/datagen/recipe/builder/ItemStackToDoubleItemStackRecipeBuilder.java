package takenokoshi.mekal.datagen.recipe.builder;

import com.mojang.datafixers.util.Function3;

import mekanism.api.datagen.recipe.MekanismRecipeBuilder;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;

public class ItemStackToDoubleItemStackRecipeBuilder
        extends MekanismRecipeBuilder<ItemStackToDoubleItemStackRecipeBuilder> {

    protected final Function3<ItemStackIngredient, ItemStack, ItemStack, Recipe<?>> factory;
    protected final ItemStackIngredient input;
    protected final ItemStack mainOutput, extraOutput;

    protected ItemStackToDoubleItemStackRecipeBuilder(
            Function3<ItemStackIngredient, ItemStack, ItemStack, Recipe<?>> factory, ItemStackIngredient input,
            ItemStack mainOutput, ItemStack extraOutput) {
        this.factory = factory;
        this.input = input;
        this.mainOutput = mainOutput;
        this.extraOutput = extraOutput;

    }

    @Override
    protected Recipe<?> asRecipe() {
        return factory.apply(input, mainOutput, extraOutput);
    }

}
