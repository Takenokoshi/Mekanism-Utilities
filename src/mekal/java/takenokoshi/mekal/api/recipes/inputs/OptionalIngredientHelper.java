package takenokoshi.mekal.api.recipes.inputs;

import mekanism.api.chemical.ChemicalStack;
import mekanism.api.recipes.ingredients.InputIngredient;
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
}
