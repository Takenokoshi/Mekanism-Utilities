package takenokoshi.mekal.api.recipes;

import java.util.List;
import java.util.function.BiPredicate;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import mekanism.api.recipes.MekanismRecipe;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.level.Level;

public abstract class ItemStackItemStackToItemStackRecipe extends MekanismRecipe<RecipeInput>
        implements BiPredicate<@NotNull ItemStack, @NotNull ItemStack> {

    @Override
    public abstract boolean test(ItemStack input, ItemStack extra);

    public abstract ItemStackIngredient getMainInput();

    public abstract ItemStackIngredient getExtraInput();

    @NotNull
    @Override
    public ItemStack assemble(RecipeInput input, HolderLookup.Provider provider) {
        if (!isIncomplete() && input.size() == 2) {
            ItemStack mainInput = input.getItem(0);
            ItemStack extraInput = input.getItem(1);
            if (test(mainInput, extraInput)) {
                return getOutput(mainInput, extraInput);
            }
        }
        return ItemStack.EMPTY;
    }

    @Override
    public boolean matches(RecipeInput input, Level level) {
        return !isIncomplete() && input.size() == 2 && test(input.getItem(0), input.getItem(1));
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width * height > 1;
    }

    @Contract(value = "_, _ -> new", pure = true)
    public abstract ItemStack getOutput(@NotNull ItemStack input, @NotNull ItemStack extra);

    @NotNull
    @Override
    public abstract ItemStack getResultItem(@NotNull HolderLookup.Provider provider);

    /**
     * For JEI, gets the output representations to display.
     *
     * @return Representation of the output, <strong>MUST NOT</strong> be modified.
     */
    public abstract List<ItemStack> getOutputDefinition();

    @Override
    public boolean isIncomplete() {
        return getMainInput().hasNoMatchingInstances() || getExtraInput().hasNoMatchingInstances();
    }

    @Override
    public void logMissingTags() {
        getMainInput().logMissingTags();
        getExtraInput().logMissingTags();
    }
}
