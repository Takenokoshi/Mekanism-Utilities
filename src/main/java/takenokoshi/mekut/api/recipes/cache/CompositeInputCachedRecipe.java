package takenokoshi.mekut.api.recipes.cache;

import java.util.List;
import java.util.function.BooleanSupplier;

import org.jetbrains.annotations.NotNull;

import mekanism.api.chemical.ChemicalStack;
import mekanism.api.recipes.cache.CachedRecipe;
import mekanism.api.recipes.inputs.IInputHandler;
import mekanism.api.recipes.outputs.IOutputHandler;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.fluids.FluidStack;
import takenokoshi.mekal.api.recipes.inputs.OptionalIngredientHelper;
import takenokoshi.mekut.api.recipes.CompositeInputRecipe;
import takenokoshi.mekut.api.recipes.CompositeInputToItemStackRecipe;
import takenokoshi.mekut.api.recipes.CompositeInputToUniversalOutputRecipe;
import takenokoshi.mekut.api.recipes.inputs.ListItemInputHandler;
import takenokoshi.mekut.api.recipes.outputs.UniversalOutput;

public class CompositeInputCachedRecipe<OUTPUT, RECIPE extends CompositeInputRecipe<OUTPUT>>
        extends CachedRecipe<RECIPE> {

    protected final ListItemInputHandler itemInputHandler;
    protected final IInputHandler<ItemStack> catalystHandler;
    protected final IInputHandler<FluidStack> fluidInputHandler;
    protected final IInputHandler<ChemicalStack> chemicalInputHandler;
    protected final IOutputHandler<OUTPUT> outputHandler;

    protected List<ItemStack> recipeItemInput;
    protected ItemStack recipeCatalyst;
    protected FluidStack recipeFluidInput;
    protected ChemicalStack recipeChemicalInput;

    @NotNull
    protected int[] slotIndexCache;

    protected OUTPUT output;

    public CompositeInputCachedRecipe(RECIPE recipe, BooleanSupplier recheckAllErrors,
            ListItemInputHandler itemInputHandler,
            IInputHandler<ItemStack> catalystHandler,
            IInputHandler<FluidStack> fluidInputHandler,
            IInputHandler<ChemicalStack> chemicalInputHandler,
            IOutputHandler<OUTPUT> outputHandler) {
        super(recipe, recheckAllErrors);
        this.itemInputHandler = itemInputHandler;
        this.catalystHandler = catalystHandler;
        this.fluidInputHandler = fluidInputHandler;
        this.chemicalInputHandler = chemicalInputHandler;
        this.outputHandler = outputHandler;

        this.slotIndexCache = new int[0];
    }

    public static <RECIPE extends CompositeInputToItemStackRecipe> CompositeInputCachedRecipe<ItemStack, RECIPE> toItem(
            RECIPE recipe, BooleanSupplier recheckAllErrors,
            ListItemInputHandler itemInputHandler,
            IInputHandler<ItemStack> catalystHandler,
            IInputHandler<FluidStack> fluidInputHandler,
            IInputHandler<ChemicalStack> chemicalInputHandler,
            IOutputHandler<ItemStack> outputHandler) {
        return new CompositeInputCachedRecipe<>(recipe, recheckAllErrors, itemInputHandler, catalystHandler,
                fluidInputHandler, chemicalInputHandler, outputHandler);
    }

    public static <RECIPE extends CompositeInputToUniversalOutputRecipe> CompositeInputCachedRecipe<UniversalOutput, RECIPE> toUniversal(
            RECIPE recipe, BooleanSupplier recheckAllErrors,
            ListItemInputHandler itemInputHandler,
            IInputHandler<ItemStack> catalystHandler,
            IInputHandler<FluidStack> fluidInputHandler,
            IInputHandler<ChemicalStack> chemicalInputHandler,
            IOutputHandler<UniversalOutput> outputHandler) {
        return new CompositeInputCachedRecipe<>(recipe, recheckAllErrors, itemInputHandler, catalystHandler,
                fluidInputHandler, chemicalInputHandler, outputHandler);
    }

    @Override
    protected void calculateOperationsThisTick(OperationTracker tracker) {
        super.calculateOperationsThisTick(tracker);
        if (!tracker.shouldContinueChecking()) {
            return;
        }
        recipeItemInput = itemInputHandler.getRecipeInput(recipe.getItemInputs(), v -> slotIndexCache = v);
        recipeCatalyst = OptionalIngredientHelper.getOptionalItemInput(recipe.getCatalyst(), catalystHandler);
        recipeFluidInput = OptionalIngredientHelper.getOptionalFluidInput(recipe.getFluidInput(), fluidInputHandler);
        recipeChemicalInput = OptionalIngredientHelper.getOptionalChemicalInput(recipe.getChemicalInput(),
                chemicalInputHandler);
        if (recipeItemInput == null || recipeCatalyst == null || recipeFluidInput == null
                || recipeChemicalInput == null) {
            tracker.mismatchedRecipe();
            tracker.updateOperations(0);
            return;
        }
        output = recipe.getOutput(recipeItemInput, recipeCatalyst, recipeFluidInput, recipeChemicalInput);
        itemInputHandler.calculateOperationsCanSupport(tracker, recipeItemInput, slotIndexCache);
        OptionalIngredientHelper.calculateOperationsCanSupportItem(catalystHandler, tracker, recipeCatalyst);
        OptionalIngredientHelper.calculateOperationsCanSupportFluid(fluidInputHandler, tracker, recipeFluidInput);
        OptionalIngredientHelper.calculateOperationsCanSupportChemical(chemicalInputHandler, tracker, recipeChemicalInput);
        outputHandler.calculateOperationsCanSupport(tracker, output);
    }

    @Override
    public boolean isInputValid() {
        return recipe.test(itemInputHandler.getInput(), catalystHandler.getInput(), fluidInputHandler.getInput(),
                chemicalInputHandler.getInput());
    }

    @Override
    protected void finishProcessing(int operations) {
        if (recipeItemInput == null || recipeCatalyst == null || recipeFluidInput == null
                || recipeChemicalInput == null || output == null || recipeItemInput.size() != slotIndexCache.length) {
            return;
        }
        itemInputHandler.use(recipeItemInput, slotIndexCache, operations);
        fluidInputHandler.use(recipeFluidInput, operations);
        chemicalInputHandler.use(recipeChemicalInput, operations);
        outputHandler.handleOutput(output, operations);
    }

}
