package takenokoshi.mekut.datagen.recipe.builder;

import com.mojang.datafixers.util.Function4;

import mekanism.api.recipes.ingredients.FluidStackIngredient;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import takenokoshi.mekal.datagen.recipe.builder.ItemStackFluidToItemStackRecipeBuilder;
import takenokoshi.mekut.api.recipes.basic.BasicHydraulicExtractingRecipe;

public class MekUtItemStackFluidToItemStackRecipeBuilder extends ItemStackFluidToItemStackRecipeBuilder {

    protected MekUtItemStackFluidToItemStackRecipeBuilder(
            Function4<ItemStackIngredient, FluidStackIngredient, ItemStack, Boolean, Recipe<?>> factory,
            ItemStackIngredient itemInput, FluidStackIngredient fluidInput, ItemStack output, boolean perTickUsage) {
        super(factory, itemInput, fluidInput, output, perTickUsage);
    }

    public static MekUtItemStackFluidToItemStackRecipeBuilder hydraulicExtracting(ItemStackIngredient itemInput,
            FluidStackIngredient fluidInput, ItemStack output, boolean perTickUsage) {
        return new MekUtItemStackFluidToItemStackRecipeBuilder(BasicHydraulicExtractingRecipe::new , itemInput, fluidInput, output, perTickUsage);
    }

}
