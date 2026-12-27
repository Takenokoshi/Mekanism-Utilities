package takenokoshi.mekut.common.recipe.lookup;

import java.util.List;

import mekanism.api.chemical.ChemicalStack;
import mekanism.common.recipe.lookup.IRecipeLookupHandler.IRecipeTypedLookupHandler;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.fluids.FluidStack;
import takenokoshi.mekut.api.recipes.CompositeInputRecipe;
import takenokoshi.mekut.common.recipe.lookup.cache.CompositeInputRecipeCache;

public interface CompositeInputRecipeLookupHandler<RECIPE extends CompositeInputRecipe<?>>
        extends IRecipeTypedLookupHandler<RECIPE, CompositeInputRecipeCache<RECIPE>> {

    default boolean containsItem(ItemStack input) {
        return getRecipeType().getInputCache().containsItem(getLevel(), input);
    }

    default boolean containsCatalyst(ItemStack catalyst) {
        return getRecipeType().getInputCache().containsCatalyst(getLevel(), catalyst);
    }

    default boolean containsFluid(FluidStack input) {
        return getRecipeType().getInputCache().containsFluid(getLevel(), input);
    }

    default boolean containsChemical(ChemicalStack input) {
        return getRecipeType().getInputCache().containsChemical(getLevel(), input);
    }

    default boolean containsItemWithOther(ItemStack itemInput, List<ItemStack> otherItemInputs,
            ItemStack catalyst, FluidStack fluidInput, ChemicalStack chemicalInput) {
        return getRecipeType().getInputCache().containsItemWithOther(getLevel(), itemInput, otherItemInputs, catalyst,
                fluidInput, chemicalInput);
    }

    default boolean containsCatalystWithOther(List<ItemStack> itemInputs,
            ItemStack catalyst, FluidStack fluidInput, ChemicalStack chemicalInput) {
        return getRecipeType().getInputCache().containsCatalystWithOther(getLevel(), itemInputs, catalyst, fluidInput,
                chemicalInput);
    }

    default boolean containsFluidWithOther(List<ItemStack> itemInputs,
            ItemStack catalyst, FluidStack fluidInput, ChemicalStack chemicalInput) {
        return getRecipeType().getInputCache().containsFluidWithOther(getLevel(), itemInputs, catalyst, fluidInput,
                chemicalInput);
    }

    default boolean containsChemicalWithOther(List<ItemStack> itemInputs,
            ItemStack catalyst, FluidStack fluidInput, ChemicalStack chemicalInput) {
        return getRecipeType().getInputCache().containsChemicalWithOther(getLevel(), itemInputs, catalyst, fluidInput,
                chemicalInput);
    }
}
