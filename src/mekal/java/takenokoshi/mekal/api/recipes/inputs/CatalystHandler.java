package takenokoshi.mekal.api.recipes.inputs;

import mekanism.api.recipes.cache.CachedRecipe.OperationTracker;
import mekanism.api.recipes.ingredients.InputIngredient;
import mekanism.api.recipes.inputs.IInputHandler;

public class CatalystHandler<T> implements IInputHandler<T> {

    private final IInputHandler<T> delegate;
    

    public CatalystHandler(IInputHandler<T> delegate){
        this.delegate = delegate;}


    @Override
    public void calculateOperationsCanSupport(OperationTracker tracker, T input, int multiplier) {
        delegate.calculateOperationsCanSupport(tracker, input, multiplier);
    }


    @Override
    public T getInput() {
        return delegate.getInput();
    }


    @Override
    public T getRecipeInput(InputIngredient<T> ingredient) {
        return delegate.getRecipeInput(ingredient);
    }


    @Override
    public void use(T input, int operations) {
        /** Non Consume */
    }
}
