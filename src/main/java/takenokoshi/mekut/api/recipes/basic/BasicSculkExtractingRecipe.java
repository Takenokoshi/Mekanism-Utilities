package takenokoshi.mekut.api.recipes.basic;

import mekanism.api.chemical.ChemicalStack;
import mekanism.api.recipes.basic.BasicItemStackToChemicalRecipe;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import takenokoshi.mekut.api.recipes.MekUtRecipeSerializers;
import takenokoshi.mekut.api.recipes.MekUtRecipeTypes;

public class BasicSculkExtractingRecipe extends BasicItemStackToChemicalRecipe {

    public BasicSculkExtractingRecipe(ItemStackIngredient input, ChemicalStack output) {
        super(input, output, MekUtRecipeTypes.TYPE_SCULK_EXTRACTING.value());
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return MekUtRecipeSerializers.SCULK_EXTRACTING.value();
    }

}
