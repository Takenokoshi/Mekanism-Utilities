package takenokoshi.mekut.datagen.recipe.builder;

import mekanism.api.chemical.ChemicalStack;
import mekanism.api.datagen.recipe.MekanismRecipeBuilder;
import mekanism.api.recipes.ingredients.ChemicalStackIngredient;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Recipe;
import takenokoshi.mekut.api.recipes.basic.BasicNeutronIrradiationRecipe;

public class NeutronIrradiationRecipeBuilder extends MekanismRecipeBuilder<NeutronIrradiationRecipeBuilder> {

    private final ChemicalStackIngredient input;
    private final ChemicalStack output;
    private final ResourceLocation replacement;

    public NeutronIrradiationRecipeBuilder(ChemicalStackIngredient input, ChemicalStack output,
            ResourceLocation replacement) {
        this.input = input;
        this.output = output;
        this.replacement = replacement;
    }

    public static NeutronIrradiationRecipeBuilder neutronIrradiation(ChemicalStackIngredient input,
            ChemicalStack output,
            ResourceLocation replacement) {
        return new NeutronIrradiationRecipeBuilder(input, output, replacement);
    }

    @Override
    protected Recipe<?> asRecipe() {
        return new BasicNeutronIrradiationRecipe(input, output, replacement);
    }

}
