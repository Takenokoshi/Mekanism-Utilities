package takenokoshi.mekut.datagen.recipe.builder;

import com.mojang.datafixers.util.Function3;

import mekanism.api.recipes.ingredients.ItemStackIngredient;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import takenokoshi.mekal.datagen.recipe.builder.ItemStackItemStackToItemStackRecipeBuilder;
import takenokoshi.mekut.api.recipes.basic.BasicBreedingRecipe;
import takenokoshi.mekut.api.recipes.basic.BasicFeedingRecipe;
import takenokoshi.mekut.api.recipes.basic.BasicLifeSynthesizingRecipe;
import takenokoshi.mekut.api.recipes.basic.BasicSpawningRecipe;

public class MekUtItemStackItemStackToItemStackRecipeBuilder extends ItemStackItemStackToItemStackRecipeBuilder {

    protected MekUtItemStackItemStackToItemStackRecipeBuilder(
            Function3<ItemStackIngredient, ItemStackIngredient, ItemStack, Recipe<?>> factory,
            ItemStackIngredient mainInput, ItemStackIngredient extraInput, ItemStack output) {
        super(factory, mainInput, extraInput, output);
    }

    public static MekUtItemStackItemStackToItemStackRecipeBuilder breeding(ItemStackIngredient mainInput,
            ItemStackIngredient extraInput, ItemStack output) {
        return new MekUtItemStackItemStackToItemStackRecipeBuilder(BasicBreedingRecipe::new, mainInput,
                extraInput, output);
    }

    public static MekUtItemStackItemStackToItemStackRecipeBuilder feeding(ItemStackIngredient mainInput,
            ItemStackIngredient extraInput, ItemStack output) {
        return new MekUtItemStackItemStackToItemStackRecipeBuilder(BasicFeedingRecipe::new, mainInput,
                extraInput, output);
    }

    public static MekUtItemStackItemStackToItemStackRecipeBuilder lifeSynthesizing(ItemStackIngredient mainInput,
            ItemStackIngredient extraInput, ItemStack output) {
        return new MekUtItemStackItemStackToItemStackRecipeBuilder(BasicLifeSynthesizingRecipe::new, mainInput,
                extraInput, output);
    }

    public static MekUtItemStackItemStackToItemStackRecipeBuilder spawning(ItemStackIngredient mainInput,
            ItemStackIngredient extraInput, ItemStack output) {
        return new MekUtItemStackItemStackToItemStackRecipeBuilder(BasicSpawningRecipe::new, mainInput,
                extraInput, output);
    }

}
