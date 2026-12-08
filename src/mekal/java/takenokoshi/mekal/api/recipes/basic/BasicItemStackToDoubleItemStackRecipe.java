package takenokoshi.mekal.api.recipes.basic;

import java.util.Collections;
import java.util.List;

import mekanism.api.recipes.ingredients.ItemStackIngredient;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import takenokoshi.mekal.api.recipes.ItemStackToDoubleItemStackRecipe;
import takenokoshi.mekal.api.recipes.outputs.DoubleItemStackRecipeOutput;

public abstract class BasicItemStackToDoubleItemStackRecipe extends ItemStackToDoubleItemStackRecipe {

    private final RecipeType<? extends ItemStackToDoubleItemStackRecipe> recipeType;
    protected final ItemStack mainOutput, extraOutput;
    private final ItemStackIngredient input;

    public BasicItemStackToDoubleItemStackRecipe(RecipeType<? extends ItemStackToDoubleItemStackRecipe> recipeType,
            ItemStackIngredient input,
            ItemStack mainOutput,
            ItemStack extraOutput) {
        this.recipeType = recipeType;
        this.mainOutput = mainOutput;
        this.extraOutput = extraOutput;
        this.input = input;
    }

    @Override
    public RecipeType<? extends ItemStackToDoubleItemStackRecipe> getType() {
        return recipeType;
    }

    @Override
    public boolean test(ItemStack itemStack) {
        return input.test(itemStack);
    }

    @Override
    public ItemStackIngredient getInput() {
        return input;
    }

    @Override
    public List<DoubleItemStackRecipeOutput> getOutputDefinition() {
        return Collections.singletonList(new DoubleItemStackRecipeOutput(mainOutput, extraOutput));
    }

    @Override
    public List<ItemStack> getMainOutputDefinition() {
        return Collections.singletonList(mainOutput);
    }

    @Override
    public List<ItemStack> getExtraOutputDefinition() {
        return Collections.singletonList(extraOutput);
    }

    @Override
    public DoubleItemStackRecipeOutput getOutput(ItemStack itemStack) {
        return new DoubleItemStackRecipeOutput(mainOutput.copy(), extraOutput.copy());
    }

    public ItemStack getMainOutputRaw() {
        return mainOutput;
    }

    public ItemStack getExtraOutputRaw() {
        return extraOutput;
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        } else if (o == null || getClass() != o.getClass()) {
            return false;
        }
        BasicItemStackToDoubleItemStackRecipe other = (BasicItemStackToDoubleItemStackRecipe) o;
        return mainOutput.equals(other.mainOutput) && extraOutput.equals(other.extraOutput)
                && input.equals(other.input);
    }

    @Override
    public int hashCode() {
        int result = input.hashCode();
        result = result * 31 + ItemStack.hashItemAndComponents(mainOutput);
        result = result * 31 + mainOutput.getCount();
        result = result * 31 + ItemStack.hashItemAndComponents(extraOutput);
        result = result * 31 + extraOutput.getCount();
        return result;
    }
}
