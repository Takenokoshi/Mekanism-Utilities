package takenokoshi.mekut.api.recipes.advanced;

import mekanism.api.recipes.ingredients.ItemStackIngredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import takenokoshi.mekal.api.recipes.basic.BasicItemStackToItemStackIngredientRecipe;
import takenokoshi.mekut.api.recipes.MekUtRecipeSerializers;
import takenokoshi.mekut.api.recipes.MekUtRecipeTypes;

public class AdvancedMineralExtractingRecipe extends BasicItemStackToItemStackIngredientRecipe {

    public AdvancedMineralExtractingRecipe(ItemStackIngredient input, ItemStackIngredient output) {
        super(input, output, MekUtRecipeTypes.TYPE_MINERAL_EXTRACTING.value());
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return MekUtRecipeSerializers.ADVANCED_MINERAL_EXTRACTING.value();
    }
    
}
