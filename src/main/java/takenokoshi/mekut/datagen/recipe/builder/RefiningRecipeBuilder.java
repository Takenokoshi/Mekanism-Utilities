package takenokoshi.mekut.datagen.recipe.builder;

import mekanism.api.datagen.recipe.MekanismRecipeBuilder;
import mekanism.api.recipes.ingredients.ChemicalStackIngredient;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import takenokoshi.mekut.api.recipes.advanced.AdvancedRefiningRecipe;
import takenokoshi.mekut.api.recipes.basic.BasicRefiningRecipe;

public class RefiningRecipeBuilder extends MekanismRecipeBuilder<RefiningRecipeBuilder> {

    private final ItemStackIngredient itemInput, catalyst;
    private final ChemicalStackIngredient firstChemicalInput, secondChemicalInput;

    private final ItemStack basicOutput;
    private final ItemStackIngredient advancedOutput;

    private RefiningRecipeBuilder(ItemStackIngredient itemInput, ItemStackIngredient catalyst,
            ChemicalStackIngredient firstChemicalInput, ChemicalStackIngredient secondChemicalInput,
            ItemStack basicOutput, ItemStackIngredient advancedOutput) {
        this.itemInput = itemInput;
        this.catalyst = catalyst;
        this.firstChemicalInput = firstChemicalInput;
        this.secondChemicalInput = secondChemicalInput;
        this.basicOutput = basicOutput;
        this.advancedOutput = advancedOutput;
    }

    public static RefiningRecipeBuilder basic(ItemStackIngredient itemInput, ItemStackIngredient catalyst,
            ChemicalStackIngredient firstChemicalInput, ChemicalStackIngredient secondChemicalInput,
            ItemStack output) {
        return new RefiningRecipeBuilder(itemInput, catalyst, firstChemicalInput, secondChemicalInput, output, null);
    }

    public static RefiningRecipeBuilder advanced(ItemStackIngredient itemInput, ItemStackIngredient catalyst,
            ChemicalStackIngredient firstChemicalInput, ChemicalStackIngredient secondChemicalInput,
            ItemStackIngredient output) {
        return new RefiningRecipeBuilder(itemInput, catalyst, firstChemicalInput, secondChemicalInput, ItemStack.EMPTY, output);
    }

    @Override
    protected Recipe<?> asRecipe() {
        return (basicOutput == null || basicOutput.isEmpty())
                ? new AdvancedRefiningRecipe(itemInput, catalyst, firstChemicalInput, secondChemicalInput,
                        advancedOutput)
                : new BasicRefiningRecipe(itemInput, catalyst, firstChemicalInput, secondChemicalInput, basicOutput);
    }

}
