package takenokoshi.mekal.api.recipes.inputs;

import java.util.function.Predicate;

import mekanism.api.chemical.ChemicalStack;
import mekanism.api.recipes.ingredients.InputIngredient;
import mekanism.api.recipes.inputs.IInputHandler;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.fluids.FluidStack;

public class OptionalIngredientHelper {

    public static boolean testItem(InputIngredient<ItemStack> ingredient, ItemStack input) {
        if (ingredient != null) {
            return ingredient.test(input);
        } else {
            return input.isEmpty();
        }
    }

    public static boolean testFluid(InputIngredient<FluidStack> ingredient, FluidStack input) {
        if (ingredient != null) {
            return ingredient.test(input);
        } else {
            return input.isEmpty();
        }
    }

    public static boolean testChemical(InputIngredient<ChemicalStack> ingredient, ChemicalStack input) {
        if (ingredient != null) {
            return ingredient.test(input);
        } else {
            return input.isEmpty();
        }
    }

    public static boolean testItemForInput(InputIngredient<ItemStack> ingredient, ItemStack input) {
        if (input.isEmpty()) {
            return true;
        } else {
            return ingredient != null && ingredient.testType(input);
        }
    }

    public static boolean testFluidForInput(InputIngredient<FluidStack> ingredient, FluidStack input) {
        if (input.isEmpty()) {
            return true;
        } else {
            return ingredient != null && ingredient.testType(input);
        }
    }

    public static boolean testChemicalForInput(InputIngredient<ChemicalStack> ingredient, ChemicalStack input) {
        if (input.isEmpty()) {
            return true;
        } else {
            return ingredient != null && ingredient.testType(input);
        }
    }

    /**
     * Retrieves an optional recipe input from the given input handler.
     * <p>
     * If the ingredient is {@code null}, returns {@code emptyValue} if the current
     * input is empty,
     * or {@code null} otherwise.
     * If the ingredient is not {@code null}, retrieves the corresponding recipe
     * input and returns
     * it if it is not empty, or {@code null} otherwise.
     * <p>
     * A {@code null} return value indicates that the input does not match the
     * ingredient.
     *
     * @param <T>          the input type
     * @param ingredient   the ingredient to match, or {@code null} if the
     *                     ingredient is optional
     * @param inputHandler the handler providing the input
     * @param emptyValue   the value to return when the ingredient is absent and the
     *                     current input is empty
     * @param isEmpty      the predicate used to determine whether an input is empty
     * @return the retrieved input if it is not empty, {@code emptyValue} if the
     *         ingredient is absent
     *         and the current input is empty, or {@code null} if the input does not
     *         match
     */
    private static <T> T getOptionalRecipeInput(InputIngredient<T> ingredient, IInputHandler<T> inputHandler,
            T emptyValue, Predicate<T> isEmpty) {
        if (ingredient == null) {
            if (isEmpty.test(inputHandler.getInput())) {
                return emptyValue;
            } else {
                return null;
            }
        }
        T value = inputHandler.getRecipeInput(ingredient);
        return isEmpty.test(value) ? null : value;
    }

    /**
     * Retrieves an optional item input from the given input handler.
     * <p>
     * If the ingredient is {@code null}, returns {@link ItemStack#EMPTY} if the
     * current input is empty,
     * or {@code null} otherwise.
     * If the ingredient is not {@code null}, returns the corresponding recipe input
     * if it is not empty,
     * or {@code null} otherwise.
     *
     * @param ingredient   the item ingredient to match, or {@code null} if the
     *                     ingredient is optional
     * @param inputHandler the handler providing the item input
     * @return the retrieved item input, {@link ItemStack#EMPTY} if the ingredient
     *         is absent and the current
     *         input is empty, or {@code null} if the input does not match
     */
    public static ItemStack getOptionalItemInput(InputIngredient<ItemStack> ingredient,
            IInputHandler<ItemStack> inputHandler) {
        return getOptionalRecipeInput(ingredient, inputHandler, ItemStack.EMPTY, ItemStack::isEmpty);
    }

    /**
     * Retrieves an optional fluid input from the given input handler.
     * <p>
     * If the ingredient is {@code null}, returns {@link FluidStack#EMPTY} if the
     * current input is empty,
     * or {@code null} otherwise.
     * If the ingredient is not {@code null}, returns the corresponding recipe input
     * if it is not empty,
     * or {@code null} otherwise.
     *
     * @param ingredient   the fluid ingredient to match, or {@code null} if the
     *                     ingredient is optional
     * @param inputHandler the handler providing the fluid input
     * @return the retrieved fluid input, {@link FluidStack#EMPTY} if the ingredient
     *         is absent and the current
     *         input is empty, or {@code null} if the input does not match
     */
    public static FluidStack getOptionalFluidInput(InputIngredient<FluidStack> ingredient,
            IInputHandler<FluidStack> inputHandler) {
        return getOptionalRecipeInput(ingredient, inputHandler, FluidStack.EMPTY, FluidStack::isEmpty);
    }

    /**
     * Retrieves an optional chemical input from the given input handler.
     * <p>
     * If the ingredient is {@code null}, returns {@link ChemicalStack#EMPTY} if the
     * current input is empty,
     * or {@code null} otherwise.
     * If the ingredient is not {@code null}, returns the corresponding recipe input
     * if it is not empty,
     * or {@code null} otherwise.
     *
     * @param ingredient   the chemical ingredient to match, or {@code null} if the
     *                     ingredient is optional
     * @param inputHandler the handler providing the chemical input
     * @return the retrieved chemical input, {@link ChemicalStack#EMPTY} if the
     *         ingredient is absent and the current
     *         input is empty, or {@code null} if the input does not match
     */
    public static ChemicalStack getOptionalChemicalInput(InputIngredient<ChemicalStack> ingredient,
            IInputHandler<ChemicalStack> inputHandler) {
        return getOptionalRecipeInput(ingredient, inputHandler, ChemicalStack.EMPTY, ChemicalStack::isEmpty);
    }
}
