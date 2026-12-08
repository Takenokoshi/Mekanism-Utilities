package takenokoshi.mekut.api.recipes.basic;

import mekanism.api.recipes.ingredients.ItemStackIngredient;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeSerializer;
import takenokoshi.mekal.api.recipes.basic.BasicItemStackToDoubleItemStackRecipe;
import takenokoshi.mekut.api.recipes.MekUtRecipeSerializers;
import takenokoshi.mekut.api.recipes.MekUtRecipeTypes;

public class BasicButcheringRecipe extends BasicItemStackToDoubleItemStackRecipe {

    public BasicButcheringRecipe(ItemStackIngredient input, ItemStack mainOutput, ItemStack extraOutput) {
        super(MekUtRecipeTypes.TYPE_BUTCHERING.value(), input, mainOutput, extraOutput);
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return MekUtRecipeSerializers.BUTCHERING.value();
    }

}
