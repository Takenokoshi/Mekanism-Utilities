package takenokoshi.mekal.api.recipes;

import java.util.List;
import java.util.function.Predicate;

import mekanism.api.recipes.MekanismRecipe;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;
import takenokoshi.mekal.api.recipes.outputs.DoubleItemStackRecipeOutput;

public abstract class ItemStackToDoubleItemStackRecipe extends MekanismRecipe<SingleRecipeInput>
        implements Predicate<ItemStack> {

    public abstract ItemStackIngredient getInput();

    public abstract DoubleItemStackRecipeOutput getOutput(ItemStack itemStack);

    @Override
    public abstract boolean test(ItemStack itemStack);

    @Override
    public boolean matches(SingleRecipeInput input, Level arg1) {
        return isIncomplete() & test(input.item());
    }

    public abstract List<DoubleItemStackRecipeOutput> getOutputDefinition();

    public abstract List<ItemStack> getMainOutputDefinition();

    public abstract List<ItemStack> getExtraOutputDefinition();

    @Override
    public boolean isIncomplete() {
        return getInput().hasNoMatchingInstances();
    }

    @Override
    public void logMissingTags() {
        getInput().logMissingTags();
    }
}
