package takenokoshi.mekut.api.recipes.cache;

import java.util.function.BooleanSupplier;
import mekanism.api.recipes.cache.CachedRecipe.OperationTracker;
import mekanism.api.recipes.cache.TwoInputCachedRecipe;
import mekanism.api.recipes.ingredients.InputIngredient;
import mekanism.api.recipes.inputs.IInputHandler;
import mekanism.api.recipes.outputs.IOutputHandler;
import net.minecraft.world.item.ItemStack;
import takenokoshi.mekal.api.recipes.ItemStackItemStackToItemStackRecipe;
import takenokoshi.mekal.api.recipes.cache.MekALTwoInputCachedRecipe;

public class BreedingCachedRecipe {

    public static TwoInputCachedRecipe<ItemStack, ItemStack, ItemStack, ItemStackItemStackToItemStackRecipe> create(
            ItemStackItemStackToItemStackRecipe recipe,
            BooleanSupplier recheckAllErrors,
            IInputHandler<ItemStack> inputHandler,
            IInputHandler<ItemStack> secondaryInputHandler,
            IOutputHandler<ItemStack> outputHandler) {
        return MekALTwoInputCachedRecipe.itemItemToItem(recipe, recheckAllErrors,
                new BreedingMainInputHandler(inputHandler), secondaryInputHandler, outputHandler);
    }

    private static class BreedingMainInputHandler implements IInputHandler<ItemStack> {

        private final IInputHandler<ItemStack> delegate;

        private BreedingMainInputHandler(IInputHandler<ItemStack> delegate) {
            this.delegate = delegate;
        }

        @Override
        public void calculateOperationsCanSupport(OperationTracker tracker, ItemStack recipeInput, int multiplier) {
            delegate.calculateOperationsCanSupport(tracker, recipeInput, multiplier);
        }

        @Override
        public ItemStack getInput() {
            return delegate.getInput();
        }

        @Override
        public ItemStack getRecipeInput(InputIngredient<ItemStack> ingredient) {
            return delegate.getRecipeInput(ingredient);
        }

        @Override
        public void use(ItemStack arg0, int arg1) {
            /** Breeding should not consume main input. */
        }
    }

}
