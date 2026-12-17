package takenokoshi.mekut.api.recipes.cache;

import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.function.DoubleConsumer;
import java.util.function.DoubleSupplier;

import mekanism.api.chemical.ChemicalStack;
import mekanism.api.math.MathUtils;
import mekanism.api.recipes.cache.CachedRecipe;
import mekanism.api.recipes.inputs.IInputHandler;
import mekanism.api.recipes.outputs.IOutputHandler;
import takenokoshi.mekut.api.recipes.SpallationRecipe;

public class SpallationCachedRecipe extends CachedRecipe<SpallationRecipe> {

    protected final IInputHandler<ChemicalStack> inputHandler;
    protected final DoubleSupplier protonHandler;
    protected final IOutputHandler<List<ChemicalStack>> outputHandler;
    protected final DoubleConsumer neutronHandler;

    protected ChemicalStack recipeInput = ChemicalStack.EMPTY;
    protected final double recipeProton;
    protected List<ChemicalStack> recipeOutput = List.of();
    protected final double recipeNeutron;

    protected SpallationCachedRecipe(
            SpallationRecipe recipe,
            BooleanSupplier recheckAllErrors,
            IInputHandler<ChemicalStack> inputHandler,
            DoubleSupplier protonHandler,
            IOutputHandler<List<ChemicalStack>> outputHandler,
            DoubleConsumer neutronHandler) {
        super(recipe, recheckAllErrors);
        this.inputHandler = inputHandler;
        this.protonHandler = protonHandler;
        this.outputHandler = outputHandler;
        this.neutronHandler = neutronHandler;

        this.recipeProton = recipe.getProtonRequired();
        this.recipeNeutron = recipe.getNeutronProduction();
    }

    public static SpallationCachedRecipe create(SpallationRecipe recipe,
            BooleanSupplier recheckAllErrors,
            IInputHandler<ChemicalStack> inputHandler,
            DoubleSupplier protonHandler,
            IOutputHandler<List<ChemicalStack>> outputHandler,
            DoubleConsumer neutronHandler) {
        return new SpallationCachedRecipe(recipe, recheckAllErrors, inputHandler, protonHandler, outputHandler,
                neutronHandler);
    }

    @Override
    protected void calculateOperationsThisTick(OperationTracker tracker) {
        super.calculateOperationsThisTick(tracker);
        if (!tracker.shouldContinueChecking()) {
            return;
        }
        recipeInput = inputHandler.getRecipeInput(recipe.getInput());
        if (recipeInput.isEmpty()) {
            tracker.mismatchedRecipe();
            return;
        }
        recipeOutput = recipe.getOutput(recipeInput);
        if (recipeOutput.isEmpty()) {
            tracker.mismatchedRecipe();
            return;
        }
        inputHandler.calculateOperationsCanSupport(tracker, recipeInput);
        if (recipeProton > 0) {
            tracker.updateOperations(MathUtils.clampToInt(protonHandler.getAsDouble() / recipeProton));
        }
        outputHandler.calculateOperationsCanSupport(tracker, recipeOutput);
    }

    @Override
    protected void finishProcessing(int operations) {
        if (recipeInput.isEmpty() || recipeOutput.isEmpty()) {
            return;
        }
        inputHandler.use(recipeInput, operations);
        outputHandler.handleOutput(recipeOutput, operations);
        if (recipeNeutron > 0) {
            neutronHandler.accept(recipeNeutron * operations);
        }
    }

    @Override
    public boolean isInputValid() {
        return recipe.getInput().test(inputHandler.getInput());
    }

}
