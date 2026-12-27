package takenokoshi.mekut.api.recipes.basic;

import java.util.List;
import java.util.Optional;

import mekanism.api.chemical.ChemicalStack;
import mekanism.api.recipes.ingredients.ChemicalStackIngredient;
import mekanism.api.recipes.ingredients.FluidStackIngredient;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.neoforge.fluids.FluidStack;
import takenokoshi.mekut.api.recipes.MekUtRecipeSerializers;
import takenokoshi.mekut.api.recipes.MekUtRecipeTypes;

public class BasicQuantumForgingRecipe extends BasicCompositeInputToUniversalOutputRecipe {

    public BasicQuantumForgingRecipe(
            List<ItemStackIngredient> itemInputs, Optional<ItemStackIngredient> catalyst,
            Optional<FluidStackIngredient> fluidInput, Optional<ChemicalStackIngredient> chemicalInput,
            ItemStack itemOutput, FluidStack fluidOutput, ChemicalStack chemicalOutput, long energyRequired) {
        super(MekUtRecipeTypes.TYPE_QUANTUM_FORGING.value(), itemInputs, catalyst, fluidInput, chemicalInput, itemOutput, fluidOutput, chemicalOutput,
                energyRequired);
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return MekUtRecipeSerializers.QUANTUM_FORGING.value();
    }
    
}
