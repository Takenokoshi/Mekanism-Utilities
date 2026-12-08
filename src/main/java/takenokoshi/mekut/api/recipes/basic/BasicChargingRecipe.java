package takenokoshi.mekut.api.recipes.basic;

import mekanism.api.recipes.basic.BasicItemStackToItemStackRecipe;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeSerializer;
import takenokoshi.mekut.api.recipes.MekUtRecipeSerializers;
import takenokoshi.mekut.api.recipes.MekUtRecipeTypes;

public class BasicChargingRecipe extends BasicItemStackToItemStackRecipe {

    public BasicChargingRecipe(ItemStackIngredient input, ItemStack output) {
        super(input, output, MekUtRecipeTypes.TYPE_CHARGING.value());
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return MekUtRecipeSerializers.CHARGING.value();
    }
    
}
