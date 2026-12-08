package takenokoshi.mekut.api.recipes.basic;

import mekanism.api.recipes.ingredients.ItemStackIngredient;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeSerializer;
import takenokoshi.mekal.api.recipes.basic.BasicItemStackToDoubleItemStackRecipe;
import takenokoshi.mekut.api.recipes.MekUtRecipeSerializers;
import takenokoshi.mekut.api.recipes.MekUtRecipeTypes;

public class BasicShearingRecipe extends BasicItemStackToDoubleItemStackRecipe {

    public BasicShearingRecipe(ItemStackIngredient input, ItemStack mainOutput, ItemStack extraOutput) {
        super(MekUtRecipeTypes.TYPE_SHEARING.value(), input, mainOutput, extraOutput);
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return MekUtRecipeSerializers.SHEARING.value();
    }

}
