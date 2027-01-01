package takenokoshi.mekut.client.recipe_viewer.emi;

import dev.emi.emi.api.EmiEntrypoint;
import dev.emi.emi.api.EmiPlugin;
import dev.emi.emi.api.EmiRegistry;
import mekanism.client.recipe_viewer.emi.MekanismEmi;
import mekanism.client.recipe_viewer.emi.recipe.ItemStackToChemicalEmiRecipe;
import mekanism.client.recipe_viewer.emi.recipe.ItemStackToItemStackEmiRecipe;
import takenokoshi.mekal.client.recipe_viewer.emi.recipe.FluidChemicalToDoubleChemicalEmiRecipe;
import takenokoshi.mekal.client.recipe_viewer.emi.recipe.FluidToItemStackEmiRecipe;
import takenokoshi.mekal.client.recipe_viewer.emi.recipe.ItemStackFluidToItemStackEmiRecipe;
import takenokoshi.mekal.client.recipe_viewer.emi.recipe.ItemStackItemStackToItemStackEmiRecipe;
import takenokoshi.mekal.client.recipe_viewer.emi.recipe.ItemStackToDoubleItemStackEmiRecipe;
import takenokoshi.mekal.client.recipe_viewer.emi.recipe.MekALItemStackToFluidEmiRecipe;
import takenokoshi.mekut.client.recipe_viewer.type.MekUtRVRecipeType;

@EmiEntrypoint
public class MekUtEmi implements EmiPlugin {

    @Override
    public void register(EmiRegistry registry) {
        addCategories(registry);
    }

    private void addCategories(EmiRegistry registry) {
        MekanismEmi.addCategoryAndRecipes(registry, MekUtRVRecipeType.BREEDING,
                ItemStackItemStackToItemStackEmiRecipe::new);
        MekanismEmi.addCategoryAndRecipes(registry, MekUtRVRecipeType.BUTCHERING,
                ItemStackToDoubleItemStackEmiRecipe::new);
        MekanismEmi.addCategoryAndRecipes(registry, MekUtRVRecipeType.CHARGING,
                ItemStackToItemStackEmiRecipe::new);
        MekanismEmi.addCategoryAndRecipes(registry, MekUtRVRecipeType.CHEMICAL_EXTRACTING,
                FluidChemicalToDoubleChemicalEmiRecipe::new);
        MekanismEmi.addCategoryAndRecipes(registry, MekUtRVRecipeType.FABRICATION,
                (category, holder) -> new CompositeInputToItemStackEmiRecipe(category, holder, 3, 3));
        MekanismEmi.addCategoryAndRecipes(registry, MekUtRVRecipeType.FREEZING,
                FluidToItemStackEmiRecipe::new);
        MekanismEmi.addCategoryAndRecipes(registry, MekUtRVRecipeType.HYDRAULIC_EXTRACTING,
                ItemStackFluidToItemStackEmiRecipe::new);
        MekanismEmi.addCategoryAndRecipes(registry, MekUtRVRecipeType.LIFE_SYNTHESIZING,
                ItemStackItemStackToItemStackEmiRecipe::new);
        MekanismEmi.addCategoryAndRecipes(registry, MekUtRVRecipeType.MINERAL_EXTRACTING,
                ItemStackToItemStackEmiRecipe::new);
        MekanismEmi.addCategoryAndRecipes(registry, MekUtRVRecipeType.NEUTRON_IRRADIATION,
                NeutronIrradiationEmiRecipe::new);
        MekanismEmi.addCategoryAndRecipes(registry, MekUtRVRecipeType.QUANTUM_FORGING,
                (category, holder) -> new CompositeInputToUniversalOutputEmiRecipe(category, holder, 5, 3));
        MekanismEmi.addCategoryAndRecipes(registry, MekUtRVRecipeType.REFINING,
                RefiningEmiRecipe::new);
        MekanismEmi.addCategoryAndRecipes(registry, MekUtRVRecipeType.SCULK_EXTRACTING,
                (category, holder) -> new ItemStackToChemicalEmiRecipe<>(category, holder, 100));
        MekanismEmi.addCategoryAndRecipes(registry, MekUtRVRecipeType.SHEARING,
                ItemStackToDoubleItemStackEmiRecipe::new);
        MekanismEmi.addCategoryAndRecipes(registry, MekUtRVRecipeType.SPALLATION,
                SpallationEmiRecipe::new);
        MekanismEmi.addCategoryAndRecipes(registry, MekUtRVRecipeType.SPAWNING,
                ItemStackItemStackToItemStackEmiRecipe::new);
        MekanismEmi.addCategoryAndRecipes(registry, MekUtRVRecipeType.SQUEEZING,
                MekALItemStackToFluidEmiRecipe::new);
        MekanismEmi.addCategoryAndRecipes(registry, MekUtRVRecipeType.SYNTHESIZING,
                (category, holder) -> new CompositeInputToUniversalOutputEmiRecipe(category, holder, 3, 3));
    }

}
