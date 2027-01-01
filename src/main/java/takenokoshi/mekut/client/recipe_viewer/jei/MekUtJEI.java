package takenokoshi.mekut.client.recipe_viewer.jei;

import mekanism.client.recipe_viewer.jei.CatalystRegistryHelper;
import mekanism.client.recipe_viewer.jei.MekanismJEI;
import mekanism.client.recipe_viewer.jei.RecipeRegistryHelper;
import mekanism.client.recipe_viewer.jei.machine.ItemStackToChemicalRecipeCategory;
import mekanism.client.recipe_viewer.jei.machine.ItemStackToItemStackRecipeCategory;
import mekanism.client.recipe_viewer.type.IRecipeViewerRecipeType;
import mekanism.client.recipe_viewer.type.RecipeViewerRecipeType;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.resources.ResourceLocation;
import takenokoshi.mekal.client.recipe_viewer.jei.machine.FluidChemicalToDoubleChemicalRecipeCategory;
import takenokoshi.mekal.client.recipe_viewer.jei.machine.FluidToItemStackRecipeCategory;
import takenokoshi.mekal.client.recipe_viewer.jei.machine.ItemStackFluidToItemStackRecipeCategory;
import takenokoshi.mekal.client.recipe_viewer.jei.machine.ItemStackItemStackToItemStackRecipeCateory;
import takenokoshi.mekal.client.recipe_viewer.jei.machine.ItemStackToDoubleItemStackRecipeCategory;
import takenokoshi.mekal.client.recipe_viewer.jei.machine.ItemStackToFluidRecipeCategory;
import takenokoshi.mekut.client.recipe_viewer.type.MekUtRVRecipeType;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.recipe.MekUtRecipeType;
import takenokoshi.mekut.common.registries.MekUtMachines;

@JeiPlugin
public class MekUtJEI implements IModPlugin {

    @Override
    public ResourceLocation getPluginUid() {
        return ResourceLocation.fromNamespaceAndPath(MekUt.MODID, "jei_plugin");
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registry) {
        IGuiHelper guiHelper = registry.getJeiHelpers().getGuiHelper();

        registry.addRecipeCategories(new IRecipeCategory[] {
                new ItemStackItemStackToItemStackRecipeCateory(guiHelper, MekUtRVRecipeType.BREEDING),
                new ItemStackToDoubleItemStackRecipeCategory(guiHelper, MekUtRVRecipeType.BUTCHERING),
                new ItemStackToItemStackRecipeCategory(guiHelper, MekUtRVRecipeType.CHARGING),
                new FluidChemicalToDoubleChemicalRecipeCategory(guiHelper, MekUtRVRecipeType.CHEMICAL_EXTRACTING),
                new CompositeInputToItemStackRecipeCategory(guiHelper, MekUtRVRecipeType.FABRICATION, 3, 3),
                new ItemStackItemStackToItemStackRecipeCateory(guiHelper, MekUtRVRecipeType.FEEDING),
                new FluidToItemStackRecipeCategory(guiHelper, MekUtRVRecipeType.FREEZING),
                new ItemStackFluidToItemStackRecipeCategory(guiHelper, MekUtRVRecipeType.HYDRAULIC_EXTRACTING),
                new ItemStackItemStackToItemStackRecipeCateory(guiHelper, MekUtRVRecipeType.LIFE_SYNTHESIZING),
                new ItemStackToItemStackRecipeCategory(guiHelper, MekUtRVRecipeType.MINERAL_EXTRACTING),
                new NeutronIrradiationRecipeCategory(guiHelper, MekUtRVRecipeType.NEUTRON_IRRADIATION),
                new CompositeInputToUniversalOutputRecipeCategory(guiHelper, MekUtRVRecipeType.QUANTUM_FORGING, 5, 3),
                new RefiningRecipeCategory(guiHelper, MekUtRVRecipeType.REFINING),
                new ItemStackToChemicalRecipeCategory<>(guiHelper, MekUtRVRecipeType.SCULK_EXTRACTING, false),
                new ItemStackToDoubleItemStackRecipeCategory(guiHelper, MekUtRVRecipeType.SHEARING),
                new SpallationRecipeCategory(guiHelper, MekUtRVRecipeType.SPALLATION),
                new ItemStackItemStackToItemStackRecipeCateory(guiHelper, MekUtRVRecipeType.SPAWNING),
                new ItemStackToFluidRecipeCategory(guiHelper, MekUtRVRecipeType.SQUEEZING),
                new CompositeInputToUniversalOutputRecipeCategory(guiHelper, MekUtRVRecipeType.SYNTHESIZING, 3, 3),
        });
    }

    @Override
    public void registerRecipes(IRecipeRegistration registry) {
        RecipeRegistryHelper.register(registry,
                MekUtRVRecipeType.BREEDING, MekUtRVRecipeType.BREEDING);
        RecipeRegistryHelper.register(registry,
                MekUtRVRecipeType.BUTCHERING, MekUtRVRecipeType.BUTCHERING);
        RecipeRegistryHelper.register(registry,
                MekUtRVRecipeType.CHARGING, MekUtRecipeType.CHARGING);
        RecipeRegistryHelper.register(registry,
                MekUtRVRecipeType.CHEMICAL_EXTRACTING, MekUtRecipeType.CHEMICAL_EXTRACTING);
        RecipeRegistryHelper.register(registry,
                MekUtRVRecipeType.FABRICATION, MekUtRecipeType.FABRICATION);
        RecipeRegistryHelper.register(registry,
                MekUtRVRecipeType.FEEDING, MekUtRVRecipeType.FEEDING);
        RecipeRegistryHelper.register(registry,
                MekUtRVRecipeType.FREEZING, MekUtRVRecipeType.FREEZING);
        RecipeRegistryHelper.register(registry,
                MekUtRVRecipeType.HYDRAULIC_EXTRACTING, MekUtRVRecipeType.HYDRAULIC_EXTRACTING);
        RecipeRegistryHelper.register(registry,
                MekUtRVRecipeType.LIFE_SYNTHESIZING, MekUtRVRecipeType.LIFE_SYNTHESIZING);
        RecipeRegistryHelper.register(registry,
                MekUtRVRecipeType.MINERAL_EXTRACTING, MekUtRecipeType.MINERAL_EXTRACTING);
        RecipeRegistryHelper.register(registry,
                MekUtRVRecipeType.NEUTRON_IRRADIATION, MekUtRecipeType.NEUTRON_IRRADIATION);
        RecipeRegistryHelper.register(registry,
                MekUtRVRecipeType.QUANTUM_FORGING, MekUtRecipeType.QUANTUM_FORGING);
        RecipeRegistryHelper.register(registry,
                MekUtRVRecipeType.REFINING, MekUtRecipeType.REFINING);
        RecipeRegistryHelper.register(registry,
                MekUtRVRecipeType.SCULK_EXTRACTING, MekUtRecipeType.SCULK_EXTRACTING);
        RecipeRegistryHelper.register(registry,
                MekUtRVRecipeType.SHEARING, MekUtRVRecipeType.SHEARING);
        RecipeRegistryHelper.register(registry,
                MekUtRVRecipeType.SPALLATION, MekUtRVRecipeType.SPALLATION);
        RecipeRegistryHelper.register(registry,
                MekUtRVRecipeType.SPAWNING, MekUtRVRecipeType.SPAWNING);
        RecipeRegistryHelper.register(registry,
                MekUtRVRecipeType.SQUEEZING, MekUtRecipeType.SQUEEZING);
        RecipeRegistryHelper.register(registry,
                MekUtRVRecipeType.SYNTHESIZING, MekUtRecipeType.SYNTHESIZING);
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registry) {
        CatalystRegistryHelper.register(registry, new IRecipeViewerRecipeType[] {
                MekUtRVRecipeType.BREEDING,
                MekUtRVRecipeType.BUTCHERING,
                MekUtRVRecipeType.CHARGING,
                MekUtRVRecipeType.CHEMICAL_EXTRACTING,
                MekUtRVRecipeType.FABRICATION,
                MekUtRVRecipeType.FEEDING,
                MekUtRVRecipeType.FREEZING,
                MekUtRVRecipeType.HYDRAULIC_EXTRACTING,
                MekUtRVRecipeType.LIFE_SYNTHESIZING,
                MekUtRVRecipeType.MINERAL_EXTRACTING,
                MekUtRVRecipeType.NEUTRON_IRRADIATION,
                MekUtRVRecipeType.QUANTUM_FORGING,
                MekUtRVRecipeType.REFINING,
                MekUtRVRecipeType.SCULK_EXTRACTING,
                MekUtRVRecipeType.SHEARING,
                MekUtRVRecipeType.SPALLATION,
                MekUtRVRecipeType.SPAWNING,
                MekUtRVRecipeType.SQUEEZING,
                MekUtRVRecipeType.SYNTHESIZING,
        });
        registry.addRecipeCatalyst(MekUtMachines.SUBMATERIAL_CONVERTER, new RecipeType[] {
                MekanismJEI.genericRecipeType(RecipeViewerRecipeType.CHEMICAL_CONVERSION),
        });
    }

}
