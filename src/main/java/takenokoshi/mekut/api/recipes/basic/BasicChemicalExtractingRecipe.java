package takenokoshi.mekut.api.recipes.basic;

import mekanism.api.chemical.ChemicalStack;
import mekanism.api.recipes.ingredients.ChemicalStackIngredient;
import mekanism.api.recipes.ingredients.FluidStackIngredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import takenokoshi.mekal.api.recipes.basic.BasicFluidChemicalToDoubleChemicalRecipe;
import takenokoshi.mekut.api.recipes.MekUtRecipeSerializers;
import takenokoshi.mekut.api.recipes.MekUtRecipeTypes;

public class BasicChemicalExtractingRecipe extends BasicFluidChemicalToDoubleChemicalRecipe {

    public BasicChemicalExtractingRecipe(
            FluidStackIngredient fluidInput,
            ChemicalStackIngredient chemicalInput,
            ChemicalStack mainOutput,
            ChemicalStack secondaryOutput) {
        super(MekUtRecipeTypes.TYPE_CHEMICAL_EXTRACTING.value(), fluidInput, chemicalInput, mainOutput,
                secondaryOutput);
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return MekUtRecipeSerializers.CHEMICAL_EXTRACTING.value();
    }

}
