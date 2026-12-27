package takenokoshi.mekut.api.recipes.basic;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import mekanism.api.chemical.ChemicalStack;
import mekanism.api.recipes.ingredients.ChemicalStackIngredient;
import mekanism.api.recipes.ingredients.FluidStackIngredient;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.neoforge.fluids.FluidStack;
import takenokoshi.mekal.api.recipes.inputs.ListIngredientHelper;
import takenokoshi.mekal.api.recipes.inputs.OptionalIngredientHelper;
import takenokoshi.mekut.api.recipes.CompositeInputToUniversalOutputRecipe;
import takenokoshi.mekut.api.recipes.outputs.UniversalOutput;

public abstract class BasicCompositeInputToUniversalOutputRecipe extends CompositeInputToUniversalOutputRecipe {

    private final RecipeType<? extends CompositeInputToUniversalOutputRecipe> recipeType;
    protected final List<ItemStackIngredient> itemInputs;
    @Nullable
    protected final ItemStackIngredient catalyst;
    @Nullable
    protected final FluidStackIngredient fluidInput;
    @Nullable
    protected final ChemicalStackIngredient chemicalInput;

    protected final ItemStack itemOutput;
    protected final FluidStack fluidOutput;
    protected final ChemicalStack chemicalOutput;

    protected final long energyRequired;

    public BasicCompositeInputToUniversalOutputRecipe(
            RecipeType<? extends CompositeInputToUniversalOutputRecipe> recipeType,
            List<ItemStackIngredient> itemInputs,
            Optional<ItemStackIngredient> catalyst,
            Optional<FluidStackIngredient> fluidInput,
            Optional<ChemicalStackIngredient> chemicalInput,
            ItemStack itemOutput,
            FluidStack fluidOutput,
            ChemicalStack chemicalOutput, 
            long energyRequired) {
        this.recipeType = recipeType;
        this.itemInputs = List.copyOf(itemInputs);
        this.catalyst = catalyst.orElse(null);
        this.fluidInput = fluidInput.orElse(null);
        this.chemicalInput = chemicalInput.orElse(null);
        this.itemOutput = itemOutput;
        this.fluidOutput = fluidOutput;
        this.chemicalOutput = chemicalOutput;
        this.energyRequired = energyRequired;
    }

    @Override
    public RecipeType<?> getType() {
        return recipeType;
    }

    @Override
    public List<ItemStackIngredient> getItemInputs() {
        return itemInputs;
    }

    @Override
    public ItemStackIngredient getCatalyst() {
        return catalyst;
    }

    @Override
    public FluidStackIngredient getFluidInput() {
        return fluidInput;
    }

    @Override
    public ChemicalStackIngredient getChemicalInput() {
        return chemicalInput;
    }

    @Override
    public List<@NotNull UniversalOutput> getOutputDefinition() {
        return Collections.singletonList(new UniversalOutput(itemOutput, fluidOutput, chemicalOutput));
    }

    @Override
    public UniversalOutput getOutput(List<ItemStack> itemInputs, ItemStack catalyst, FluidStack fluidInput,
            ChemicalStack chemicalInput) {
        return new UniversalOutput(itemOutput.copy(), fluidOutput.copy(), chemicalOutput.copy());
    }

    @Override
    public boolean test(List<ItemStack> itemInputs, ItemStack catalyst, FluidStack fluidInput,
            ChemicalStack chemicalInput) {
        if (!OptionalIngredientHelper.testItem(this.catalyst, catalyst)) {
            return false;
        }
        if (!OptionalIngredientHelper.testFluid(this.fluidInput, fluidInput)) {
            return false;
        }
        if (!OptionalIngredientHelper.testChemical(this.chemicalInput, chemicalInput)) {
            return false;
        }
        return ListIngredientHelper.test(this.itemInputs, itemInputs);
    }

    @Override
    public boolean testForInput(List<ItemStack> itemInputs, ItemStack catalyst, FluidStack fluidInput,
            ChemicalStack chemicalInput) {
        if (!OptionalIngredientHelper.testItemForInput(this.catalyst, catalyst)) {
            return false;
        }
        if (!OptionalIngredientHelper.testFluidForInput(this.fluidInput, fluidInput)) {
            return false;
        }
        if (!OptionalIngredientHelper.testChemicalForInput(this.chemicalInput, chemicalInput)) {
            return false;
        }
        return ListIngredientHelper.testForInput(this.itemInputs, itemInputs);
    }

    public ItemStack getItemOutputRaw() {
        return itemOutput;
    }

    public FluidStack getFluidOutputRaw() {
        return fluidOutput;
    }

    public ChemicalStack getChemicalOutputRaw() {
        return chemicalOutput;
    }

    @Override
    public long getEnergyRequired() {
        return energyRequired;
    }
}
