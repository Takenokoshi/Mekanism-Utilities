package takenokoshi.mekal.api.recipes.basic;

import java.util.Collections;
import java.util.List;

import org.jetbrains.annotations.NotNull;

import mekanism.api.recipes.basic.IBasicItemStackOutput;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import takenokoshi.mekal.api.recipes.ItemStackItemStackToItemStackRecipe;

public abstract class BasicItemStackItemStackToItemStackRecipe extends ItemStackItemStackToItemStackRecipe
        implements IBasicItemStackOutput {

    private final RecipeType<? extends ItemStackItemStackToItemStackRecipe> recipeType;
    private final ItemStackIngredient mainInput, extraInput;
    protected final ItemStack output;

    public BasicItemStackItemStackToItemStackRecipe(
            RecipeType<? extends ItemStackItemStackToItemStackRecipe> recipeType, ItemStackIngredient mainInput,
            ItemStackIngredient extraInput, ItemStack output) {
        this.recipeType = recipeType;
        this.mainInput = mainInput;
        this.extraInput = extraInput;
        this.output = output;
    }

    @Override
    public RecipeType<? extends ItemStackItemStackToItemStackRecipe> getType() {
        return recipeType;
    }

    @Override
    public ItemStackIngredient getMainInput() {
        return mainInput;
    }

    @Override
    public ItemStackIngredient getExtraInput() {
        return extraInput;
    }

    @Override
    public ItemStack getOutput(@NotNull ItemStack input, @NotNull ItemStack extra) {
        return output.copy();
    }

    @Override
    public @NotNull ItemStack getResultItem(@NotNull HolderLookup.Provider provider) {
        return output.copy();
    }

    @Override
    public boolean test(ItemStack input, ItemStack extra) {
        return mainInput.test(input) && extraInput.test(extra);
    }

    @Override
    public ItemStack getOutputRaw() {
        return output;
    }

    @Override
    public List<ItemStack> getOutputDefinition() {
        return Collections.singletonList(output);
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        } else if (o != null && getClass() == o.getClass()) {
            BasicItemStackItemStackToItemStackRecipe other = (BasicItemStackItemStackToItemStackRecipe) o;
            return mainInput.equals(other.mainInput) && extraInput.equals(other.extraInput)
                    && output.equals(other.output);
        } else {
            return false;
        }
    }

    @Override
    public int hashCode() {
        int result = mainInput.hashCode();
        result = result * 31 + extraInput.hashCode();
        result = result * 31 + ItemStack.hashItemAndComponents(output);
        return result * 31 + output.getCount();
    }

}
