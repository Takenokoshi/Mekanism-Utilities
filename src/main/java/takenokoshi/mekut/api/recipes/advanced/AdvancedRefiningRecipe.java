package takenokoshi.mekut.api.recipes.advanced;

import java.util.List;
import java.util.Objects;

import mekanism.api.chemical.ChemicalStack;
import mekanism.api.recipes.ingredients.ChemicalStackIngredient;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import takenokoshi.mekut.api.recipes.MekUtRecipeSerializers;
import takenokoshi.mekut.api.recipes.MekUtRecipeTypes;
import takenokoshi.mekut.api.recipes.RefiningRecipe;

public class AdvancedRefiningRecipe extends RefiningRecipe {

    protected final ItemStackIngredient inputItem, catalyst;
    protected final ChemicalStackIngredient inputFirstChemical, inputSecondChemical;
    protected final ItemStackIngredient output;

    public AdvancedRefiningRecipe(ItemStackIngredient inputItem, ItemStackIngredient catalyst,
            ChemicalStackIngredient inputFirstChemical, ChemicalStackIngredient inputSecondChemical,
            ItemStackIngredient output) {
        this.inputItem = inputItem;
        this.catalyst = catalyst;
        this.inputFirstChemical = inputFirstChemical;
        this.inputSecondChemical = inputSecondChemical;
        this.output = output;
    }

    @Override
    public RecipeType<?> getType() {
        return MekUtRecipeTypes.TYPE_REFINING.value();
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return MekUtRecipeSerializers.ADVANCED_REFINING.value();
    }

    @Override
    public ItemStackIngredient getItemInput() {
        return inputItem;
    }

    @Override
    public ItemStackIngredient getCatalyst() {
        return catalyst;
    }

    @Override
    public ChemicalStackIngredient getFirstChemicalInput() {
        return inputFirstChemical;
    }

    @Override
    public ChemicalStackIngredient getSecondChemicalInput() {
        return inputSecondChemical;
    }

    @Override
    public ItemStack getOutput(ItemStack itemInput, ItemStack catalyst, ChemicalStack firstInput,
            ChemicalStack secondInput) {
        List<ItemStack> outputRepresentations = output.getRepresentations();
        return outputRepresentations.isEmpty() ? ItemStack.EMPTY : outputRepresentations.getFirst();
    }

    @Override
    public List<ItemStack> getOutputDefinition() {
        return output.getRepresentations();
    }

    public ItemStackIngredient getOutputRaw() {
        return output;
    }

    @Override
    public boolean isIncomplete() {
        return super.isIncomplete() || output.hasNoMatchingInstances();
    }

    @Override
    public void logMissingTags() {
        super.logMissingTags();
        output.logMissingTags();
    }

    @Override
    public int hashCode() {
        return Objects.hash(inputItem, catalyst, inputFirstChemical, inputSecondChemical, output);
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        } else if (o != null && o.getClass() == this.getClass()) {
            AdvancedRefiningRecipe other = (AdvancedRefiningRecipe) o;
            return this.inputItem.equals(other.inputItem)
                    && this.catalyst.equals(other.catalyst)
                    && this.inputFirstChemical.equals(other.inputFirstChemical)
                    && this.inputSecondChemical.equals(other.inputSecondChemical)
                    && this.output.equals(other.output);
        } else {
            return false;
        }
    }

}
