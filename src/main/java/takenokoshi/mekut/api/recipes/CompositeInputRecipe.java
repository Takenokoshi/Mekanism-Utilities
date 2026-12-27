package takenokoshi.mekut.api.recipes;

import java.util.List;
import java.util.Optional;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import mekanism.api.chemical.ChemicalStack;
import mekanism.api.recipes.MekanismRecipe;
import mekanism.api.recipes.ingredients.ChemicalStackIngredient;
import mekanism.api.recipes.ingredients.FluidStackIngredient;
import mekanism.api.recipes.ingredients.InputIngredient;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.fluids.FluidStack;

public abstract class CompositeInputRecipe<OUTPUT> extends MekanismRecipe<RecipeInput> {

    public abstract List<ItemStackIngredient> getItemInputs();

    @Nullable
    public abstract ItemStackIngredient getCatalyst();

    public Optional<ItemStackIngredient> getCatalystAsOptional() {
        return Optional.ofNullable(getCatalyst());
    }

    @Nullable
    public abstract FluidStackIngredient getFluidInput();

    public Optional<FluidStackIngredient> getFluidInputAsOptional() {
        return Optional.ofNullable(getFluidInput());
    }

    @Nullable
    public abstract ChemicalStackIngredient getChemicalInput();

    public Optional<ChemicalStackIngredient> getChemicalInputAsOptional() {
        return Optional.ofNullable(getChemicalInput());
    }

    /** Vanilla system check is not supported. */
    @Override
    public boolean matches(RecipeInput input, Level level) {
        return false;
    }

    @Override
    public boolean isIncomplete() {
        for (ItemStackIngredient itemInput : getItemInputs()) {
            if (itemInput.hasNoMatchingInstances()) {
                return true;
            }
        }
        ItemStackIngredient catalyst = getCatalyst();
        if (catalyst != null && catalyst.hasNoMatchingInstances()) {
            return true;
        }
        FluidStackIngredient fluidInput = getFluidInput();
        if (fluidInput != null && fluidInput.hasNoMatchingInstances()) {
            return true;
        }
        ChemicalStackIngredient chemicalInput = getChemicalInput();
        if (chemicalInput != null && chemicalInput.hasNoMatchingInstances()) {
            return true;
        }
        return false;
    }

    @Override
    public void logMissingTags() {
        getItemInputs().forEach(InputIngredient::logMissingTags);
        getCatalystAsOptional().ifPresent(InputIngredient::logMissingTags);
        getFluidInputAsOptional().ifPresent(InputIngredient::logMissingTags);
        getChemicalInputAsOptional().ifPresent(InputIngredient::logMissingTags);
    }

    /**
     * Checks whether all required ingredients are available and no extraneous
     * ingredients are present.
     * <p>
     * Excess quantities of required ingredients are ignored.
     * <p>
     * This method is used to determine whether a recipe can be processed.
     * When this method returns {@code true}, the machine starts processing the
     * recipe.
     *
     * @return {@code true} if all required ingredients are available and no
     *         extraneous ingredients are present;
     *         {@code false} otherwise
     */
    public abstract boolean test(List<ItemStack> itemInputs, ItemStack catalyst, FluidStack fluidInput,
            ChemicalStack chemicalInput);

    /**
     * Checks whether any extraneous ingredients are present.
     * <p>
     * Returns {@code false} if any extraneous ingredients are present, even if the
     * required ingredients are incomplete.
     * Returns {@code true} if no extraneous ingredients are present, even if some
     * or all required ingredients are missing.
     * An entirely empty set of ingredients is considered valid.
     * <p>
     * This method is used to determine whether a machine can accept additional
     * ingredients.
     * When this method returns {@code false}, the machine rejects ingredient
     * insertion.
     *
     * @return {@code true} if no extraneous ingredients are present; {@code false}
     *         otherwise
     */
    public abstract boolean testForInput(List<ItemStack> itemInputs, ItemStack catalyst, FluidStack fluidInput,
            ChemicalStack chemicalInput);

    public abstract OUTPUT getOutput(List<ItemStack> itemInputs, ItemStack catalyst, FluidStack fluidInput,
            ChemicalStack chemicalInput);

    public abstract List<@NotNull OUTPUT> getOutputDefinition();

    public abstract long getEnergyRequired();

}
