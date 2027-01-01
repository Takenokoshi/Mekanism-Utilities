package takenokoshi.mekut.common.recipe.lookup;

import mekanism.api.chemical.ChemicalStack;
import mekanism.api.recipes.inputs.IInputHandler;
import mekanism.common.recipe.lookup.IRecipeLookupHandler.IRecipeTypedLookupHandler;
import net.minecraft.world.item.ItemStack;
import takenokoshi.mekut.api.recipes.RefiningRecipe;
import takenokoshi.mekut.common.recipe.lookup.cache.RefiningRecipeCache;

public interface RefiningRecipeCacheLookupHandler
        extends IRecipeTypedLookupHandler<RefiningRecipe, RefiningRecipeCache> {

    default boolean containsItemRecipe(ItemStack input) {
        return getRecipeType().getInputCache().containsItem(getLevel(), input);
    }

    default boolean containsCatalystRecipe(ItemStack catalyst) {
        return getRecipeType().getInputCache().containsCatalyst(getLevel(), catalyst);
    }

    default boolean containsFirstChemicalRecipe(ChemicalStack input) {
        return getRecipeType().getInputCache().containsFirstChemical(getLevel(), input);
    }

    default boolean containsSecondChemicalRecipe(ChemicalStack input) {
        return getRecipeType().getInputCache().containsSecondChemical(getLevel(), input);
    }

    default boolean containsItemRecipeWithOther(ItemStack itemInput,
            ItemStack catalyst,
            ChemicalStack firstChemicalInput,
            ChemicalStack secondChemicalInput) {
        return getRecipeType().getInputCache().containsItemWithOther(getLevel(), itemInput, catalyst,
                firstChemicalInput, secondChemicalInput);
    }

    default boolean containsCatalystRecipeWithOther(ItemStack itemInput,
            ItemStack catalyst,
            ChemicalStack firstChemicalInput,
            ChemicalStack secondChemicalInput) {
        return getRecipeType().getInputCache().containsCatalystWithOther(getLevel(), itemInput, catalyst,
                firstChemicalInput, secondChemicalInput);
    }

    default boolean containsFisrtChemicalRecipeWithOther(ItemStack itemInput,
            ItemStack catalyst,
            ChemicalStack firstChemicalInput,
            ChemicalStack secondChemicalInput) {
        return getRecipeType().getInputCache().containsFirstChemicalWithOther(getLevel(), itemInput, catalyst,
                firstChemicalInput, secondChemicalInput);
    }

    default boolean containsSecondChemicalRecipeWithOther(ItemStack itemInput,
            ItemStack catalyst,
            ChemicalStack firstChemicalInput,
            ChemicalStack secondChemicalInput) {
        return getRecipeType().getInputCache().containsSecondChemicalWithOther(getLevel(), itemInput, catalyst,
                firstChemicalInput, secondChemicalInput);
    }

    default RefiningRecipe findFirstRecipe(ItemStack itemInput,
            ItemStack catalyst,
            ChemicalStack firstChemicalInput,
            ChemicalStack secondChemicalInput) {
        return getRecipeType().getInputCache().findFirstRecipe(getLevel(), itemInput, catalyst, firstChemicalInput,
                secondChemicalInput);
    }

    default RefiningRecipe findFirstRecipe(IInputHandler<ItemStack> itemInputHandler,
            IInputHandler<ItemStack> catalystHandler, IInputHandler<ChemicalStack> firstChemicalInputHandler,
            IInputHandler<ChemicalStack> secondChemicalInputHandler) {
        return findFirstRecipe(itemInputHandler.getInput(), catalystHandler.getInput(),
                firstChemicalInputHandler.getInput(), secondChemicalInputHandler.getInput());
    }
}
