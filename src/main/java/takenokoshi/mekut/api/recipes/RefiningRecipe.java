package takenokoshi.mekut.api.recipes;

import java.util.List;

import mekanism.api.chemical.ChemicalStack;
import mekanism.api.recipes.MekanismRecipe;
import mekanism.api.recipes.ingredients.ChemicalStackIngredient;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.level.Level;

public abstract class RefiningRecipe extends MekanismRecipe<RecipeInput> {

    public abstract ItemStackIngredient getItemInput();

    public abstract ItemStackIngredient getCatalyst();

    public abstract ChemicalStackIngredient getFirstChemicalInput();

    public abstract ChemicalStackIngredient getSecondChemicalInput();

    public abstract ItemStack getOutput(ItemStack itemInput, ItemStack catalyst, ChemicalStack firstInput,
            ChemicalStack secondInput);

    public abstract List<ItemStack> getOutputDefinition();

    public boolean test(ItemStack inputItem, ItemStack catalyst, ChemicalStack inputFirstChemical,
            ChemicalStack inputSecondChemical) {
        return getItemInput().test(inputItem)
                && getCatalyst().test(catalyst)
                && getFirstChemicalInput().test(inputFirstChemical)
                && getSecondChemicalInput().test(inputSecondChemical);
    }

    public boolean testForInput(ItemStack inputItem, ItemStack catalyst, ChemicalStack inputFirstChemical,
            ChemicalStack inputSecondChemical) {
        return (inputItem.isEmpty() || getItemInput().testType(inputItem))
                && (catalyst.isEmpty() || getCatalyst().testType(catalyst))
                && (inputFirstChemical.isEmpty() || getFirstChemicalInput().testType(inputFirstChemical))
                && (inputSecondChemical.isEmpty() || getSecondChemicalInput().testType(inputSecondChemical));
    }

    /** Vanilla system check is not supported. */
    @Override
    public boolean matches(RecipeInput arg0, Level arg1) {
        return false;
    }

    @Override
    public boolean isIncomplete() {
        return getItemInput().hasNoMatchingInstances()
                || getCatalyst().hasNoMatchingInstances()
                || getFirstChemicalInput().hasNoMatchingInstances()
                || getSecondChemicalInput().hasNoMatchingInstances();
    }

    @Override
    public void logMissingTags() {
        getItemInput().logMissingTags();
        getCatalyst().logMissingTags();
        getFirstChemicalInput().logMissingTags();
        getSecondChemicalInput().logMissingTags();
    }
}
