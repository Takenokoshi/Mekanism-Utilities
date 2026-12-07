package takenokoshi.mekut.api.recipes.basic;

import mekanism.api.recipes.ingredients.FluidStackIngredient;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeSerializer;
import takenokoshi.mekal.api.recipes.basic.BasicItemStackFluidToItemStackRecipe;
import takenokoshi.mekut.api.recipes.MekUtRecipeSerializers;
import takenokoshi.mekut.api.recipes.MekUtRecipeTypes;

public class BasicHydraulicExtractingRecipe extends BasicItemStackFluidToItemStackRecipe {

    public BasicHydraulicExtractingRecipe(
            ItemStackIngredient itemInput, FluidStackIngredient fluidInput, ItemStack output, boolean perTickUsage) {
        super(MekUtRecipeTypes.TYPE_HYDRAULIC_EXTRACTING.value(), itemInput, fluidInput, output, perTickUsage);
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return MekUtRecipeSerializers.HYDRAULIC_EXTRACTING.value();
    }
    
}
