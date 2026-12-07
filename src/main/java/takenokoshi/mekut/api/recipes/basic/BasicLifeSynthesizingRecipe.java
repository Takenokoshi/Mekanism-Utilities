package takenokoshi.mekut.api.recipes.basic;

import mekanism.api.recipes.ingredients.ItemStackIngredient;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeSerializer;
import takenokoshi.mekal.api.recipes.basic.BasicItemStackItemStackToItemStackRecipe;
import takenokoshi.mekut.api.recipes.MekUtRecipeSerializers;
import takenokoshi.mekut.api.recipes.MekUtRecipeTypes;

public class BasicLifeSynthesizingRecipe extends BasicItemStackItemStackToItemStackRecipe {

    public BasicLifeSynthesizingRecipe(ItemStackIngredient mainInput, ItemStackIngredient extraInput, ItemStack output) {
        super(MekUtRecipeTypes.TYPE_LIFE_SYNTHESIZING.value(), mainInput, extraInput, output);
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return MekUtRecipeSerializers.LIFE_SYNTHESIZING.value();
    }
    
}
