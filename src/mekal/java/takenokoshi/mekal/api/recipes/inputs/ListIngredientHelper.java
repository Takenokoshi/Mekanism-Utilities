package takenokoshi.mekal.api.recipes.inputs;

import java.util.List;

import mekanism.api.recipes.ingredients.InputIngredient;

public class ListIngredientHelper {

    public static <T> boolean test(List<? extends InputIngredient<T>> ingredients, List<T> inputs) {
        if (ingredients.size() != inputs.size()) {
            return false;
        }
        boolean[] usedInputIndex = new boolean[ingredients.size()];
        for (int i = 0; i < usedInputIndex.length; i++) {
            InputIngredient<T> ingredient = ingredients.get(i);
            boolean found = false;
            for (int j = 0; j < usedInputIndex.length; j++) {
                if (usedInputIndex[j]) {
                    continue;
                }
                if (ingredient.test(inputs.get(j))) {
                    found = true;
                    usedInputIndex[j] = true;
                    break;
                }
            }
            if (!found) {
                return false;
            }
        }
        return true;
    }

    public static <T> boolean testForInput(List<? extends InputIngredient<T>> ingredients, List<T> inputs) {
        if (ingredients.size() < inputs.size()) {
            return false;
        }
        boolean[] usedIngredientIndex = new boolean[ingredients.size()];
        for (T input : inputs) {
            boolean matched = false;
            for (int i = 0; i < usedIngredientIndex.length; i++) {
                if (usedIngredientIndex[i]) {
                    continue;
                }
                if (ingredients.get(i).testType(input)) {
                    matched = true;
                    usedIngredientIndex[i] = true;
                    break;
                }
            }
            if (!matched) {
                return false;
            }
        }
        return true;
    }
}
