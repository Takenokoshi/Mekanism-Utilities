package takenokoshi.mekut.common.recipe;

import java.util.function.Function;

import mekanism.api.recipes.ItemStackToChemicalRecipe;
import mekanism.api.recipes.ItemStackToFluidRecipe;
import mekanism.api.recipes.ItemStackToItemStackRecipe;
import mekanism.api.recipes.MekanismRecipe;
import mekanism.api.recipes.vanilla_input.SingleChemicalRecipeInput;
import mekanism.api.recipes.vanilla_input.SingleFluidChemicalRecipeInput;
import mekanism.api.recipes.vanilla_input.SingleFluidRecipeInput;
import mekanism.common.recipe.MekanismRecipeType;
import mekanism.common.recipe.lookup.cache.IInputRecipeCache;
import mekanism.common.recipe.lookup.cache.InputRecipeCache.DoubleItem;
import mekanism.common.recipe.lookup.cache.InputRecipeCache.FluidChemical;
import mekanism.common.recipe.lookup.cache.InputRecipeCache.SingleChemical;
import mekanism.common.recipe.lookup.cache.InputRecipeCache.SingleFluid;
import mekanism.common.recipe.lookup.cache.InputRecipeCache.SingleItem;
import mekanism.common.registration.impl.RecipeTypeDeferredRegister;
import mekanism.common.registration.impl.RecipeTypeRegistryObject;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import takenokoshi.mekal.api.recipes.FluidChemicalToDoubleChemicalRecipe;
import takenokoshi.mekal.api.recipes.FluidToItemStackRecipe;
import takenokoshi.mekal.api.recipes.ItemStackFluidToItemStackRecipe;
import takenokoshi.mekal.api.recipes.ItemStackItemStackToItemStackRecipe;
import takenokoshi.mekal.api.recipes.ItemStackToDoubleItemStackRecipe;
import takenokoshi.mekal.api.recipes.vanilla_input.SingleItemFluidRecipeInput;
import takenokoshi.mekal.common.recipe.lookup.cache.MekALInputRecipeCache;
import takenokoshi.mekal.common.recipe.lookup.cache.MekALInputRecipeCache.ItemFluid;
import takenokoshi.mekut.api.recipes.CompositeInputToItemStackRecipe;
import takenokoshi.mekut.api.recipes.CompositeInputToUniversalOutputRecipe;
import takenokoshi.mekut.api.recipes.MekUtRecipeTypes;
import takenokoshi.mekut.api.recipes.NeutronIrradiationRecipe;
import takenokoshi.mekut.api.recipes.RefiningRecipe;
import takenokoshi.mekut.api.recipes.SpallationRecipe;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.recipe.lookup.cache.CompositeInputRecipeCache;
import takenokoshi.mekut.common.recipe.lookup.cache.RefiningRecipeCache;

public class MekUtRecipeType {

    public static final RecipeTypeDeferredRegister RECIPE_TYPES = new RecipeTypeDeferredRegister(MekUt.MODID);

    public static final RecipeTypeRegistryObject<RecipeInput, ItemStackItemStackToItemStackRecipe, DoubleItem<ItemStackItemStackToItemStackRecipe>> BREEDING = register(
            MekUtRecipeTypes.NAME_BREEDING,
            MekALInputRecipeCache::doubleItemtoItem);

    public static final RecipeTypeRegistryObject<SingleRecipeInput, ItemStackToDoubleItemStackRecipe, SingleItem<ItemStackToDoubleItemStackRecipe>> BUTCHERING = register(
            MekUtRecipeTypes.NAME_BUTCHERING,
            MekALInputRecipeCache::itemToDoubleItem);

    public static final RecipeTypeRegistryObject<SingleRecipeInput, ItemStackToItemStackRecipe, SingleItem<ItemStackToItemStackRecipe>> CHARGING = register(
            MekUtRecipeTypes.NAME_CHARGING,
            recipeType -> new SingleItem<>(recipeType, ItemStackToItemStackRecipe::getInput));

    public static final RecipeTypeRegistryObject<SingleFluidChemicalRecipeInput, FluidChemicalToDoubleChemicalRecipe, FluidChemical<FluidChemicalToDoubleChemicalRecipe>> CHEMICAL_EXTRACTING = register(
            MekUtRecipeTypes.NAME_CHEMICAL_EXTRACTING,
            MekALInputRecipeCache::fluidChemicalToDoubleChemical);

    public static final RecipeTypeRegistryObject<RecipeInput, CompositeInputToItemStackRecipe, CompositeInputRecipeCache<CompositeInputToItemStackRecipe>> FABRICATION = registerExtension(
            MekUtRecipeTypes.NAME_FABRICATION,
            FabricationRecipeType::new);

    public static final RecipeTypeRegistryObject<RecipeInput, ItemStackItemStackToItemStackRecipe, DoubleItem<ItemStackItemStackToItemStackRecipe>> FEEDING = register(
            MekUtRecipeTypes.NAME_FEEDING,
            MekALInputRecipeCache::doubleItemtoItem);

    public static final RecipeTypeRegistryObject<SingleFluidRecipeInput, FluidToItemStackRecipe, SingleFluid<FluidToItemStackRecipe>> FREEZING = register(
            MekUtRecipeTypes.NAME_FREEZING,
            recipeType -> new SingleFluid<>(recipeType, FluidToItemStackRecipe::getInput));

    public static final RecipeTypeRegistryObject<SingleItemFluidRecipeInput, ItemStackFluidToItemStackRecipe, ItemFluid<ItemStackFluidToItemStackRecipe>> HYDRAULIC_EXTRACTING = register(
            MekUtRecipeTypes.NAME_HYDRAULIC_EXTRACTING,
            ItemFluid::createSimple);

    public static final RecipeTypeRegistryObject<RecipeInput, ItemStackItemStackToItemStackRecipe, DoubleItem<ItemStackItemStackToItemStackRecipe>> LIFE_SYNTHESIZING = register(
            MekUtRecipeTypes.NAME_LIFE_SYNTHESIZING,
            MekALInputRecipeCache::doubleItemtoItem);

    public static final RecipeTypeRegistryObject<SingleRecipeInput, ItemStackToItemStackRecipe, SingleItem<ItemStackToItemStackRecipe>> MINERAL_EXTRACTING = register(
            MekUtRecipeTypes.NAME_MINERAL_EXTRACTING,
            recipeType -> new SingleItem<>(recipeType, ItemStackToItemStackRecipe::getInput));

    public static final RecipeTypeRegistryObject<SingleChemicalRecipeInput, NeutronIrradiationRecipe, SingleChemical<NeutronIrradiationRecipe>> NEUTRON_IRRADIATION = registerExtension(
            MekUtRecipeTypes.NAME_NEUTRON_IRRADIATION,
            NeutronIrradiationRecipeType::new);

    public static final RecipeTypeRegistryObject<RecipeInput, CompositeInputToUniversalOutputRecipe, CompositeInputRecipeCache<CompositeInputToUniversalOutputRecipe>> QUANTUM_FORGING = registerExtension(
            MekUtRecipeTypes.NAME_QUANTUM_FORGING,
            QuantumForgeingRecipeType::new);

    public static final RecipeTypeRegistryObject<RecipeInput, RefiningRecipe, RefiningRecipeCache> REFINING = register(
            MekUtRecipeTypes.NAME_REFINING,
            RefiningRecipeCache::new);

    public static final RecipeTypeRegistryObject<SingleRecipeInput, ItemStackToChemicalRecipe, SingleItem<ItemStackToChemicalRecipe>> SCULK_EXTRACTING = register(
            MekUtRecipeTypes.NAME_SCULK_EXTRACTING,
            recipeType -> new SingleItem<>(recipeType, ItemStackToChemicalRecipe::getInput));

    public static final RecipeTypeRegistryObject<SingleRecipeInput, ItemStackToDoubleItemStackRecipe, SingleItem<ItemStackToDoubleItemStackRecipe>> SHEARING = register(
            MekUtRecipeTypes.NAME_SHEARING,
            MekALInputRecipeCache::itemToDoubleItem);

    public static final RecipeTypeRegistryObject<SingleChemicalRecipeInput, SpallationRecipe, SingleChemical<SpallationRecipe>> SPALLATION = register(
            MekUtRecipeTypes.NAME_SPALLATION,
            recipeType -> new SingleChemical<>(recipeType, SpallationRecipe::getInput));

    public static final RecipeTypeRegistryObject<RecipeInput, ItemStackItemStackToItemStackRecipe, DoubleItem<ItemStackItemStackToItemStackRecipe>> SPAWNING = register(
            MekUtRecipeTypes.NAME_SPAWNING,
            MekALInputRecipeCache::doubleItemtoItem);

    public static final RecipeTypeRegistryObject<SingleRecipeInput, ItemStackToFluidRecipe, SingleItem<ItemStackToFluidRecipe>> SQUEEZING = register(
            MekUtRecipeTypes.NAME_SQUEEZING,
            recipeType -> new SingleItem<>(recipeType, ItemStackToFluidRecipe::getInput));

    public static final RecipeTypeRegistryObject<RecipeInput, CompositeInputToUniversalOutputRecipe, CompositeInputRecipeCache<CompositeInputToUniversalOutputRecipe>> SYNTHESIZING = registerExtension(
            MekUtRecipeTypes.NAME_SYNTHESIZING,
            SynthesizingRecipeType::new);

    private static <VANILLA_INPUT extends RecipeInput, RECIPE extends MekanismRecipe<VANILLA_INPUT>, INPUT_CACHE extends IInputRecipeCache> RecipeTypeRegistryObject<VANILLA_INPUT, RECIPE, INPUT_CACHE> register(
            ResourceLocation name,
            Function<MekanismRecipeType<VANILLA_INPUT, RECIPE, INPUT_CACHE>, INPUT_CACHE> inputCacheCreator) {
        if (!MekUt.MODID.equals(name.getNamespace())) {
            throw new IllegalStateException("Name must be in " + MekUt.MODID + " namespace");
        }
        return RECIPE_TYPES.registerMek(name.getPath(),
                registryName -> new MekanismRecipeType<>(registryName, inputCacheCreator));
    }

    private static <VANILLA_INPUT extends RecipeInput, RECIPE extends MekanismRecipe<VANILLA_INPUT>, INPUT_CACHE extends IInputRecipeCache> RecipeTypeRegistryObject<VANILLA_INPUT, RECIPE, INPUT_CACHE> registerExtension(
            ResourceLocation name,
            Function<ResourceLocation, MekanismRecipeType<VANILLA_INPUT, RECIPE, INPUT_CACHE>> recipeTypeConstructor) {
        if (!MekUt.MODID.equals(name.getNamespace())) {
            throw new IllegalStateException("Name must be in " + MekUt.MODID + " namespace");
        }
        return RECIPE_TYPES.registerMek(name.getPath(), recipeTypeConstructor);
    }
}
