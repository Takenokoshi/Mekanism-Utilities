package takenokoshi.mekal.datagen.recipe.builder;

import com.mojang.datafixers.util.Function4;

import mekanism.api.chemical.ChemicalStack;
import mekanism.api.datagen.recipe.MekanismRecipeBuilder;
import mekanism.api.recipes.ingredients.ChemicalStackIngredient;
import mekanism.api.recipes.ingredients.FluidStackIngredient;
import net.minecraft.world.item.crafting.Recipe;

public class FluidChemicalToDoubleChemicalRecipeBuilder
        extends MekanismRecipeBuilder<FluidChemicalToDoubleChemicalRecipeBuilder> {

    protected final Function4<FluidStackIngredient, ChemicalStackIngredient, ChemicalStack, ChemicalStack, Recipe<?>> factory;
    protected final FluidStackIngredient fluidInput;
    protected final ChemicalStackIngredient chemicalInput;
    protected final ChemicalStack mainOutput;
    protected final ChemicalStack secondaryOutput;

    public FluidChemicalToDoubleChemicalRecipeBuilder(
            Function4<FluidStackIngredient, ChemicalStackIngredient, ChemicalStack, ChemicalStack, Recipe<?>> factory,
            FluidStackIngredient fluidInput, ChemicalStackIngredient chemicalInput, ChemicalStack mainOutput,
            ChemicalStack secondaryOutput) {
        this.factory = factory;
        this.fluidInput = fluidInput;
        this.chemicalInput = chemicalInput;
        this.mainOutput = mainOutput;
        this.secondaryOutput = secondaryOutput;
    }

    @Override
    protected Recipe<?> asRecipe() {
        return factory.apply(fluidInput, chemicalInput, mainOutput, secondaryOutput);
    }

}
