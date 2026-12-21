package takenokoshi.mekut.api.recipes.basic;

import java.util.Collections;
import java.util.List;

import mekanism.api.chemical.ChemicalStack;
import mekanism.api.recipes.ingredients.ChemicalStackIngredient;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import takenokoshi.mekut.api.recipes.MekUtRecipeSerializers;
import takenokoshi.mekut.api.recipes.MekUtRecipeTypes;
import takenokoshi.mekut.api.recipes.NeutronIrradiationRecipe;

public class BasicNeutronIrradiationRecipe extends NeutronIrradiationRecipe {

    private final ChemicalStackIngredient input;
    private final ChemicalStack output;
    private final ResourceLocation replacement;

    public BasicNeutronIrradiationRecipe(ChemicalStackIngredient input, ChemicalStack output,
            ResourceLocation replacement) {
        this.input = input;
        this.output = output;
        this.replacement = replacement;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return MekUtRecipeSerializers.NEUTRON_IRRADIATION.value();
    }

    @Override
    public RecipeType<?> getType() {
        return MekUtRecipeTypes.TYPE_NEUTRON_IRRADIATION.value();
    }

    @Override
    public ResourceLocation getReplacement() {
        return replacement;
    }

    @Override
    public ChemicalStackIngredient getInput() {
        return input;
    }

    @Override
    public ChemicalStack getOutput(ChemicalStack arg0) {
        return output.copy();
    }

    @Override
    public List<ChemicalStack> getOutputDefinition() {
        return Collections.singletonList(output);
    }

    @Override
    public boolean test(ChemicalStack arg0) {
        return input.test(arg0);
    }

    public ChemicalStack getOutputRaw(){
        return output;
    }

}
