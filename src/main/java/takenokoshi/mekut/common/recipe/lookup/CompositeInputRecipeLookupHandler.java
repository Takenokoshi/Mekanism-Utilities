package takenokoshi.mekut.common.recipe.lookup;

import java.util.List;

import mekanism.api.chemical.ChemicalStack;
import mekanism.api.recipes.inputs.IInputHandler;
import mekanism.common.recipe.lookup.IRecipeLookupHandler.IRecipeTypedLookupHandler;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.fluids.FluidStack;
import takenokoshi.mekut.api.recipes.CompositeInputRecipe;
import takenokoshi.mekut.api.recipes.inputs.ListItemInputHandler;
import takenokoshi.mekut.common.recipe.lookup.cache.CompositeInputRecipeCache;

public interface CompositeInputRecipeLookupHandler<RECIPE extends CompositeInputRecipe<?>>
        extends IRecipeTypedLookupHandler<RECIPE, CompositeInputRecipeCache<RECIPE>> {

    default boolean containsItemRecipe(ItemStack input) {
        return getRecipeType().getInputCache().containsItem(getLevel(), input);
    }

    default boolean containsCatalystRecipe(ItemStack catalyst) {
        return getRecipeType().getInputCache().containsCatalyst(getLevel(), catalyst);
    }

    default boolean containsFluidRecipe(FluidStack input) {
        return getRecipeType().getInputCache().containsFluid(getLevel(), input);
    }

    default boolean containsChemicalRecipe(ChemicalStack input) {
        return getRecipeType().getInputCache().containsChemical(getLevel(), input);
    }

    default boolean containsItemRecipeWithOther(ItemStack itemInput, List<ItemStack> otherItemInputs,
            ItemStack catalyst, FluidStack fluidInput, ChemicalStack chemicalInput) {
        return getRecipeType().getInputCache().containsItemWithOther(getLevel(), itemInput, otherItemInputs, catalyst,
                fluidInput, chemicalInput);
    }

    default boolean containsCatalystRecipeWithOther(List<ItemStack> itemInputs,
            ItemStack catalyst, FluidStack fluidInput, ChemicalStack chemicalInput) {
        return getRecipeType().getInputCache().containsCatalystWithOther(getLevel(), itemInputs, catalyst, fluidInput,
                chemicalInput);
    }

    default boolean containsFluidRecipeWithOther(List<ItemStack> itemInputs,
            ItemStack catalyst, FluidStack fluidInput, ChemicalStack chemicalInput) {
        return getRecipeType().getInputCache().containsFluidWithOther(getLevel(), itemInputs, catalyst, fluidInput,
                chemicalInput);
    }

    default boolean containsChemicalRecipeWithOther(List<ItemStack> itemInputs,
            ItemStack catalyst, FluidStack fluidInput, ChemicalStack chemicalInput) {
        return getRecipeType().getInputCache().containsChemicalWithOther(getLevel(), itemInputs, catalyst, fluidInput,
                chemicalInput);
    }

    default RECIPE findFirstRecipe(List<ItemStack> itemInputs,
            ItemStack catalyst, FluidStack fluidInput, ChemicalStack chemicalInput) {
        return getRecipeType().getInputCache().findFirstRecipe(getLevel(), itemInputs, catalyst, fluidInput,
                chemicalInput);
    }

    default RECIPE findFirstRecipe(ListItemInputHandler itemInputHandler, IInputHandler<ItemStack> catalystHandler,
            IInputHandler<FluidStack> fluidInputHandler, IInputHandler<ChemicalStack> chemicalInputHandler) {
        return findFirstRecipe(itemInputHandler.getInput(), catalystHandler.getInput(), fluidInputHandler.getInput(),
                chemicalInputHandler.getInput());
    }
}
