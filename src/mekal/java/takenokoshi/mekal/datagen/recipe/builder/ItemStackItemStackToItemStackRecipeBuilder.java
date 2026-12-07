package takenokoshi.mekal.datagen.recipe.builder;

import com.mojang.datafixers.util.Function3;

import mekanism.api.datagen.recipe.MekanismRecipeBuilder;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;

public class ItemStackItemStackToItemStackRecipeBuilder
        extends MekanismRecipeBuilder<ItemStackItemStackToItemStackRecipeBuilder> {

    protected final Function3<ItemStackIngredient, ItemStackIngredient, ItemStack, Recipe<?>> factory;
    protected final ItemStackIngredient mainInput, extraInput;
    protected final ItemStack output;

    protected ItemStackItemStackToItemStackRecipeBuilder(
            Function3<ItemStackIngredient, ItemStackIngredient, ItemStack, Recipe<?>> factory,
            ItemStackIngredient mainInput, ItemStackIngredient extraInput, ItemStack output) {
        this.factory = factory;
        this.mainInput = mainInput;
        this.extraInput = extraInput;
        this.output = output;
    }

    @Override
    protected Recipe<?> asRecipe() {
        return factory.apply(mainInput, extraInput, output);
    }

}
