package takenokoshi.mekut.api.recipes.basic;

import java.util.List;
import java.util.Optional;

import mekanism.api.recipes.ingredients.ChemicalStackIngredient;
import mekanism.api.recipes.ingredients.FluidStackIngredient;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeSerializer;
import takenokoshi.mekut.api.recipes.MekUtRecipeSerializers;
import takenokoshi.mekut.api.recipes.MekUtRecipeTypes;

public class BasicFabricationRecipe extends BasicCompositeInputToItemStackRecipe {

    public BasicFabricationRecipe(
            List<ItemStackIngredient> itemInputs, Optional<ItemStackIngredient> catalyst,
            Optional<FluidStackIngredient> fluidInput, Optional<ChemicalStackIngredient> chemicalInput,
            ItemStack output, long energyRequired) {
        super(MekUtRecipeTypes.TYPE_FABRICATION.value(), itemInputs, catalyst, fluidInput, chemicalInput, output, energyRequired);
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return MekUtRecipeSerializers.FABRICATION.value();
    }
    
}
