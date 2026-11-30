package takenokoshi.mekal.api.recipes.outputs;

import org.jetbrains.annotations.NotNull;

import mekanism.api.chemical.ChemicalStack;

public record DoubleChemicalRecipeOutput(@NotNull ChemicalStack main, @NotNull ChemicalStack secondary) {

    public boolean isEmpty() {
        return main.isEmpty() && secondary.isEmpty();
    }
}
