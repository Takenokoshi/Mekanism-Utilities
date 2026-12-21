package takenokoshi.mekut.common.recipe;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import mekanism.api.chemical.ChemicalStack;
import mekanism.api.recipes.ChemicalToChemicalRecipe;
import mekanism.api.recipes.MekanismRecipeTypes;
import mekanism.api.recipes.basic.BasicChemicalToChemicalRecipe;
import mekanism.api.recipes.vanilla_input.SingleChemicalRecipeInput;
import mekanism.common.recipe.MekanismRecipeType;
import mekanism.common.recipe.lookup.cache.InputRecipeCache.SingleChemical;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import takenokoshi.mekut.api.recipes.NeutronIrradiationRecipe;
import takenokoshi.mekut.api.recipes.basic.BasicNeutronIrradiationRecipe;

public class NeutronIrradiationRecipeType extends
        MekanismRecipeType<SingleChemicalRecipeInput, NeutronIrradiationRecipe, SingleChemical<NeutronIrradiationRecipe>> {

    public NeutronIrradiationRecipeType(ResourceLocation name) {
        super(name, NeutronIrradiationRecipeType::createInputCache);
    }

    private static SingleChemical<NeutronIrradiationRecipe> createInputCache(
            MekanismRecipeType<SingleChemicalRecipeInput, NeutronIrradiationRecipe, SingleChemical<NeutronIrradiationRecipe>> type) {
        return new SingleChemical<>(type, NeutronIrradiationRecipe::getInput);
    }

    // Mekanismの電動精錬機のように、太陽中性子反応機のレシピを取得して変換する
    // 一部のレシピは、ここでの変換倍率である10倍とは異なる倍率を適用したいので
    // 元のレシピの一部は変換しない仕組みがある
    @Override
    protected @NotNull List<RecipeHolder<NeutronIrradiationRecipe>> getRecipesUncached(
            @NotNull RecipeManager recipeManager, @Nullable RegistryAccess registryAccess) {
        List<RecipeHolder<NeutronIrradiationRecipe>> result = new ArrayList<>(
                super.getRecipesUncached(recipeManager, registryAccess));

        Set<ResourceLocation> replaced = new HashSet<>(result.stream().map(RecipeHolder::value)
                .map(NeutronIrradiationRecipe::getReplacement)
                .toList());

        for (RecipeHolder<ChemicalToChemicalRecipe> holder : recipeManager
                .getAllRecipesFor(MekanismRecipeTypes.TYPE_ACTIVATING.value())) {
            ResourceLocation id = holder.id();
            if (replaced.contains(id)) {
                continue;
            }
            ChemicalToChemicalRecipe recipe = holder.value();
            if (recipe instanceof BasicChemicalToChemicalRecipe basicRecipe) {
                NeutronIrradiationRecipe converted = convert(id, basicRecipe);
                ResourceLocation newId = ResourceLocation.fromNamespaceAndPath(id.getNamespace(),
                        "mekut_generated/" + id.getPath());
                result.add(new RecipeHolder<>(newId, converted));
            }
        }

        return Collections.unmodifiableList(result);
    }

    private static NeutronIrradiationRecipe convert(ResourceLocation id, BasicChemicalToChemicalRecipe recipe) {
        ChemicalStack newOutput = recipe.getOutputRaw().copy();
        if (newOutput.getAmount() < Long.MAX_VALUE / 10L) {
            newOutput.setAmount(newOutput.getAmount() * 10L);
        }
        return new BasicNeutronIrradiationRecipe(recipe.getInput(), newOutput, id);
    }

}
