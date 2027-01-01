package takenokoshi.mekut.api.recipes.cache;

import java.util.function.BooleanSupplier;

import org.jetbrains.annotations.NotNull;

import mekanism.api.chemical.ChemicalStack;
import mekanism.api.recipes.cache.CachedRecipe;
import mekanism.api.recipes.inputs.IInputHandler;
import mekanism.api.recipes.outputs.IOutputHandler;
import net.minecraft.world.item.ItemStack;
import takenokoshi.mekut.api.recipes.RefiningRecipe;

public class RefiningCachedRecipe extends CachedRecipe<RefiningRecipe> {

    protected final IInputHandler<ItemStack> itemInputHandler, catalystHandler;
    protected final IInputHandler<ChemicalStack> firstChemicalInputHandler, secondChemicalInputHandler;
    protected final IOutputHandler<ItemStack> outputHandler;

    @NotNull
    protected ItemStack recipeItemInput, recipeCatalyst, recipeOutput;
    @NotNull
    protected ChemicalStack recipeFirstChemicalInput, recipeSecondChemicalInput;

    public RefiningCachedRecipe(RefiningRecipe recipe, BooleanSupplier recheckAllErrors,
            IInputHandler<ItemStack> itemInputHandler, IInputHandler<ItemStack> catalystHandler,
            IInputHandler<ChemicalStack> firstChemicalInputHandler,
            IInputHandler<ChemicalStack> secondChemicalInputHandler,
            IOutputHandler<ItemStack> outputHandler) {
        super(recipe, recheckAllErrors);
        this.itemInputHandler = itemInputHandler;
        this.catalystHandler = catalystHandler;
        this.firstChemicalInputHandler = firstChemicalInputHandler;
        this.secondChemicalInputHandler = secondChemicalInputHandler;
        this.outputHandler = outputHandler;

        this.recipeItemInput = ItemStack.EMPTY;
        this.recipeCatalyst = ItemStack.EMPTY;
        this.recipeFirstChemicalInput = ChemicalStack.EMPTY;
        this.recipeSecondChemicalInput = ChemicalStack.EMPTY;
        this.recipeOutput = ItemStack.EMPTY;
    }

    @Override
    protected void calculateOperationsThisTick(OperationTracker tracker) {
        super.calculateOperationsThisTick(tracker);
        if (!tracker.shouldContinueChecking()) {
            return;
        }
        recipeItemInput = itemInputHandler.getRecipeInput(recipe.getItemInput());
        recipeCatalyst = catalystHandler.getRecipeInput(recipe.getCatalyst());
        recipeFirstChemicalInput = firstChemicalInputHandler.getRecipeInput(recipe.getFirstChemicalInput());
        recipeSecondChemicalInput = secondChemicalInputHandler.getRecipeInput(recipe.getSecondChemicalInput());

        if (recipeItemInput.isEmpty() || recipeCatalyst.isEmpty() || recipeFirstChemicalInput.isEmpty()
                || recipeSecondChemicalInput.isEmpty()) {
            tracker.mismatchedRecipe();
            tracker.updateOperations(0);
            return;
        }

        recipeOutput = recipe.getOutput(recipeItemInput, recipeCatalyst, recipeSecondChemicalInput,
                recipeFirstChemicalInput);

        itemInputHandler.calculateOperationsCanSupport(tracker, recipeItemInput);
        catalystHandler.calculateOperationsCanSupport(tracker, recipeCatalyst);
        firstChemicalInputHandler.calculateOperationsCanSupport(tracker, recipeFirstChemicalInput);
        secondChemicalInputHandler.calculateOperationsCanSupport(tracker, recipeSecondChemicalInput);
        outputHandler.calculateOperationsCanSupport(tracker, recipeOutput);
    }

    @Override
    public boolean isInputValid() {
        return recipe.test(itemInputHandler.getInput(), catalystHandler.getInput(),
                firstChemicalInputHandler.getInput(), secondChemicalInputHandler.getInput());
    }

    @Override
    protected void finishProcessing(int operations) {
        if (recipeItemInput.isEmpty() || recipeCatalyst.isEmpty() || recipeFirstChemicalInput.isEmpty()
                || recipeSecondChemicalInput.isEmpty() || recipeOutput.isEmpty()) {
            return;
        }
        itemInputHandler.use(recipeItemInput, operations);
        firstChemicalInputHandler.use(recipeFirstChemicalInput, operations);
        secondChemicalInputHandler.use(recipeSecondChemicalInput, operations);
        outputHandler.handleOutput(recipeOutput, operations);
    }

}
