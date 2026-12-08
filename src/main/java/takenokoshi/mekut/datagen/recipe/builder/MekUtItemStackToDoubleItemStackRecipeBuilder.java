package takenokoshi.mekut.datagen.recipe.builder;

import com.mojang.datafixers.util.Function3;

import mekanism.api.recipes.ingredients.ItemStackIngredient;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import takenokoshi.mekal.datagen.recipe.builder.ItemStackToDoubleItemStackRecipeBuilder;
import takenokoshi.mekut.api.recipes.basic.BasicButcheringRecipe;
import takenokoshi.mekut.api.recipes.basic.BasicShearingRecipe;

public class MekUtItemStackToDoubleItemStackRecipeBuilder extends ItemStackToDoubleItemStackRecipeBuilder {

    protected MekUtItemStackToDoubleItemStackRecipeBuilder(
            Function3<ItemStackIngredient, ItemStack, ItemStack, Recipe<?>> factory, ItemStackIngredient input,
            ItemStack mainOutput, ItemStack extraOutput) {
        super(factory, input, mainOutput, extraOutput);
    }

    public static ItemStackToDoubleItemStackRecipeBuilder butchering(ItemStackIngredient input,
            ItemStack mainOutput, ItemStack extraOutput) {
        return new MekUtItemStackToDoubleItemStackRecipeBuilder(BasicButcheringRecipe::new, input, mainOutput,
                extraOutput);
    }

    public static ItemStackToDoubleItemStackRecipeBuilder shearing(ItemStackIngredient input,
            ItemStack mainOutput, ItemStack extraOutput) {
        return new MekUtItemStackToDoubleItemStackRecipeBuilder(BasicShearingRecipe::new, input, mainOutput,
                extraOutput);
    }

}
