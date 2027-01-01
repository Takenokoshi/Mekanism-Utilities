package takenokoshi.mekut.api.recipes.basic;

import java.util.Collections;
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

public class BasicRefiningRecipe extends RefiningRecipe {

    protected final ItemStackIngredient inputItem, catalyst;
    protected final ChemicalStackIngredient inputFirstChemical, inputSecondChemical;

    protected final ItemStack output;

    public BasicRefiningRecipe(ItemStackIngredient inputItem, ItemStackIngredient catalyst,
            ChemicalStackIngredient inputFirstChemical, ChemicalStackIngredient inputSecondChemical, ItemStack output) {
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
        return MekUtRecipeSerializers.REFINING.value();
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
        return output.copy();
    }

    @Override
    public List<ItemStack> getOutputDefinition() {
        return Collections.singletonList(output);
    }

    public ItemStack getOutputRaw() {
        return output;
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
            BasicRefiningRecipe other = (BasicRefiningRecipe) o;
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
