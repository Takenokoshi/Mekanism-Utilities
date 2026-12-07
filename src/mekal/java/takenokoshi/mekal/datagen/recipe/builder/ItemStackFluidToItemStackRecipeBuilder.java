package takenokoshi.mekal.datagen.recipe.builder;

import com.mojang.datafixers.util.Function4;

import mekanism.api.datagen.recipe.MekanismRecipeBuilder;
import mekanism.api.recipes.ingredients.FluidStackIngredient;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;

public class ItemStackFluidToItemStackRecipeBuilder
        extends MekanismRecipeBuilder<ItemStackFluidToItemStackRecipeBuilder> {

    protected final Function4<ItemStackIngredient, FluidStackIngredient, ItemStack, Boolean, Recipe<?>> factory;
    protected final ItemStackIngredient itemInput;
    protected final FluidStackIngredient fluidInput;
    protected final ItemStack output;
    protected final boolean perTickUsage;

    protected ItemStackFluidToItemStackRecipeBuilder(
            Function4<ItemStackIngredient, FluidStackIngredient, ItemStack, Boolean, Recipe<?>> factory,
            ItemStackIngredient itemInput, FluidStackIngredient fluidInput, ItemStack output, boolean perTickUsage) {
        this.factory = factory;
        this.itemInput = itemInput;
        this.fluidInput = fluidInput;
        this.output = output;
        this.perTickUsage = perTickUsage;
    }

    @Override
    protected Recipe<?> asRecipe() {
        return factory.apply(itemInput, fluidInput, output, perTickUsage);
    }

}
