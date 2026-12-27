package takenokoshi.mekut.datagen.recipe.builder;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.mojang.datafixers.util.Function8;

import mekanism.api.chemical.ChemicalStack;
import mekanism.api.datagen.recipe.MekanismRecipeBuilder;
import mekanism.api.recipes.ingredients.ChemicalStackIngredient;
import mekanism.api.recipes.ingredients.FluidStackIngredient;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.neoforged.neoforge.fluids.FluidStack;
import takenokoshi.mekut.api.recipes.basic.BasicQuantumForgingRecipe;
import takenokoshi.mekut.api.recipes.basic.BasicSynthesizingRecipe;

public class CompositeInputToUniversalOutputRecipeBuilder
        extends MekanismRecipeBuilder<CompositeInputToUniversalOutputRecipeBuilder> {

    protected final Function8<List<ItemStackIngredient>, Optional<ItemStackIngredient>, Optional<FluidStackIngredient>, Optional<ChemicalStackIngredient>, ItemStack, FluidStack, ChemicalStack, Long, Recipe<?>> factory;
    protected final List<ItemStackIngredient> itemInputs;

    protected ItemStackIngredient catalyst;
    protected FluidStackIngredient fluidInput;
    protected ChemicalStackIngredient chemicalInput;

    protected final ItemStack itemOutput;
    protected final FluidStack fluidOutput;
    protected final ChemicalStack chemicalOutput;

    protected long energyRequired;

    public CompositeInputToUniversalOutputRecipeBuilder(
            Function8<List<ItemStackIngredient>, Optional<ItemStackIngredient>, Optional<FluidStackIngredient>, Optional<ChemicalStackIngredient>, ItemStack, FluidStack, ChemicalStack, Long, Recipe<?>> factory,
            ItemStack itemOutput, FluidStack fluidOutput, ChemicalStack chemicalOutput) {
        this.factory = factory;
        this.itemInputs = new ArrayList<>();
        this.itemOutput = itemOutput;
        this.fluidOutput = fluidOutput;
        this.chemicalOutput = chemicalOutput;
    }

    public static CompositeInputToUniversalOutputRecipeBuilder synthesizing(ItemStack itemOutput,
            FluidStack fluidOutput, ChemicalStack chemicalOutput) {
        return new CompositeInputToUniversalOutputRecipeBuilder(BasicSynthesizingRecipe::new, itemOutput, fluidOutput,
                chemicalOutput);
    }

    public static CompositeInputToUniversalOutputRecipeBuilder quantumForging(ItemStack itemOutput,
            FluidStack fluidOutput, ChemicalStack chemicalOutput) {
        return new CompositeInputToUniversalOutputRecipeBuilder(BasicQuantumForgingRecipe::new, itemOutput, fluidOutput,
                chemicalOutput);
    }

    public CompositeInputToUniversalOutputRecipeBuilder addItemInput(ItemStackIngredient itemInput) {
        itemInputs.add(itemInput);
        return this;
    }

    public CompositeInputToUniversalOutputRecipeBuilder setCatalyst(ItemStackIngredient catalyst) {
        this.catalyst = catalyst;
        return this;
    }

    public CompositeInputToUniversalOutputRecipeBuilder setFluidInput(FluidStackIngredient fluidInput) {
        this.fluidInput = fluidInput;
        return this;
    }

    public CompositeInputToUniversalOutputRecipeBuilder setChemicalInput(ChemicalStackIngredient chemicalInput) {
        this.chemicalInput = chemicalInput;
        return this;
    }

    public CompositeInputToUniversalOutputRecipeBuilder setEnergyRequired(long energyRequired) {
        this.energyRequired = energyRequired;
        return this;
    }

    @Override
    protected Recipe<?> asRecipe() {
        return factory.apply(
                itemInputs,
                Optional.ofNullable(catalyst),
                Optional.ofNullable(fluidInput),
                Optional.ofNullable(chemicalInput),
                itemOutput,
                fluidOutput,
                chemicalOutput,
                energyRequired);
    }

}
