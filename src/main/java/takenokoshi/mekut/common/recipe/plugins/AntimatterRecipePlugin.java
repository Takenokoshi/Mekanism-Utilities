package takenokoshi.mekut.common.recipe.plugins;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import mekanism.common.config.MekanismConfig;
import mekanism.common.registries.MekanismChemicals;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.neoforged.neoforge.fluids.FluidStack;
import takenokoshi.mekut.api.recipes.CompositeInputToUniversalOutputRecipe;
import takenokoshi.mekut.api.recipes.basic.BasicQuantumForgingRecipe;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.recipe.QuantumForgeingRecipeType.AdditionalRuntimeQuantumForgingRecipePlugin;
import takenokoshi.mekut.common.recipe.QuantumForgeingRecipeType.IAdditionalRuntimeQuantumForgingRecipePlugin;

@AdditionalRuntimeQuantumForgingRecipePlugin
public class AntimatterRecipePlugin implements IAdditionalRuntimeQuantumForgingRecipePlugin {

    @Override
    public List<RecipeHolder<CompositeInputToUniversalOutputRecipe>> additionalRecipes() {
        int spsInputPerAntimatter = MekanismConfig.general.spsInputPerAntimatter.getAsInt();
        long spsEnergyPerInput = MekanismConfig.general.spsEnergyPerInput.getAsLong();
        CompositeInputToUniversalOutputRecipe recipe = new BasicQuantumForgingRecipe(
                List.of(),
                Optional.empty(),
                Optional.empty(),
                Optional.of(IngredientCreatorAccess.chemicalStack().fromHolder(
                        MekanismChemicals.POLONIUM,
                        200L * spsInputPerAntimatter)),
                ItemStack.EMPTY,
                FluidStack.EMPTY,
                MekanismChemicals.ANTIMATTER.asStack(200L),
                // equals to 1MJ/t additional energy consume in default config & no upgrades.
                spsEnergyPerInput * spsInputPerAntimatter);

        // RecipeId's Namespace should be mod id of the plugin.
        return Collections.singletonList(
                new RecipeHolder<>(MekUt.rl("quantum_fabrication/runtime_generated/antimatter"), recipe));
    }

}
