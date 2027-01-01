package takenokoshi.mekut.api.recipes;

import mekanism.api.recipes.ItemStackToChemicalRecipe;
import mekanism.api.recipes.ItemStackToFluidRecipe;
import mekanism.api.recipes.ItemStackToItemStackRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.neoforge.registries.DeferredHolder;
import takenokoshi.mekal.api.recipes.FluidChemicalToDoubleChemicalRecipe;
import takenokoshi.mekal.api.recipes.FluidToItemStackRecipe;
import takenokoshi.mekal.api.recipes.ItemStackFluidToItemStackRecipe;
import takenokoshi.mekal.api.recipes.ItemStackItemStackToItemStackRecipe;
import takenokoshi.mekal.api.recipes.ItemStackToDoubleItemStackRecipe;
import takenokoshi.mekut.common.MekUt;

public class MekUtRecipeTypes {
    public static final ResourceLocation NAME_BREEDING = ResourceLocation
            .fromNamespaceAndPath(MekUt.MODID, "breeding");
    public static final ResourceLocation NAME_BUTCHERING = ResourceLocation
            .fromNamespaceAndPath(MekUt.MODID, "butchering");
    public static final ResourceLocation NAME_CHARGING = ResourceLocation
            .fromNamespaceAndPath(MekUt.MODID, "charging");
    public static final ResourceLocation NAME_CHEMICAL_EXTRACTING = ResourceLocation
            .fromNamespaceAndPath(MekUt.MODID, "chemical_extracting");
    public static final ResourceLocation NAME_FABRICATION = ResourceLocation
            .fromNamespaceAndPath(MekUt.MODID, "fabrication");
    public static final ResourceLocation NAME_FEEDING = ResourceLocation
            .fromNamespaceAndPath(MekUt.MODID, "feeding");
    public static final ResourceLocation NAME_FREEZING = ResourceLocation
            .fromNamespaceAndPath(MekUt.MODID, "freezing");
    public static final ResourceLocation NAME_HYDRAULIC_EXTRACTING = ResourceLocation
            .fromNamespaceAndPath(MekUt.MODID, "hydraulic_extracting");
    public static final ResourceLocation NAME_LIFE_SYNTHESIZING = ResourceLocation
            .fromNamespaceAndPath(MekUt.MODID, "life_synthesizing");
    public static final ResourceLocation NAME_MINERAL_EXTRACTING = ResourceLocation
            .fromNamespaceAndPath(MekUt.MODID, "mineral_extracting");
    public static final ResourceLocation NAME_NEUTRON_IRRADIATION = ResourceLocation
            .fromNamespaceAndPath(MekUt.MODID, "neutron_irradiation");
    public static final ResourceLocation NAME_QUANTUM_FORGING = ResourceLocation
            .fromNamespaceAndPath(MekUt.MODID, "quantum_forging");
    public static final ResourceLocation NAME_REFINING = ResourceLocation
            .fromNamespaceAndPath(MekUt.MODID, "refining");
    public static final ResourceLocation NAME_SCULK_EXTRACTING = ResourceLocation
            .fromNamespaceAndPath(MekUt.MODID, "sculk_extracting");
    public static final ResourceLocation NAME_SHEARING = ResourceLocation
            .fromNamespaceAndPath(MekUt.MODID, "shearing");
    public static final ResourceLocation NAME_SPALLATION = ResourceLocation
            .fromNamespaceAndPath(MekUt.MODID, "spallation");
    public static final ResourceLocation NAME_SPAWNING = ResourceLocation
            .fromNamespaceAndPath(MekUt.MODID, "spawning");
    public static final ResourceLocation NAME_SQUEEZING = ResourceLocation
            .fromNamespaceAndPath(MekUt.MODID, "squeezing");
    public static final ResourceLocation NAME_SYNTHESIZING = ResourceLocation
            .fromNamespaceAndPath(MekUt.MODID, "synthesizing");

    public static final DeferredHolder<RecipeType<?>, RecipeType<ItemStackItemStackToItemStackRecipe>> TYPE_BREEDING = DeferredHolder
            .create(Registries.RECIPE_TYPE, NAME_BREEDING);
    public static final DeferredHolder<RecipeType<?>, RecipeType<ItemStackToDoubleItemStackRecipe>> TYPE_BUTCHERING = DeferredHolder
            .create(Registries.RECIPE_TYPE, NAME_BUTCHERING);
    public static final DeferredHolder<RecipeType<?>, RecipeType<ItemStackToItemStackRecipe>> TYPE_CHARGING = DeferredHolder
            .create(Registries.RECIPE_TYPE, NAME_CHARGING);
    public static final DeferredHolder<RecipeType<?>, RecipeType<FluidChemicalToDoubleChemicalRecipe>> TYPE_CHEMICAL_EXTRACTING = DeferredHolder
            .create(Registries.RECIPE_TYPE, NAME_CHEMICAL_EXTRACTING);
    public static final DeferredHolder<RecipeType<?>, RecipeType<CompositeInputToItemStackRecipe>> TYPE_FABRICATION = DeferredHolder
            .create(Registries.RECIPE_TYPE, NAME_FABRICATION);
    public static final DeferredHolder<RecipeType<?>, RecipeType<ItemStackItemStackToItemStackRecipe>> TYPE_FEEDING = DeferredHolder
            .create(Registries.RECIPE_TYPE, NAME_FEEDING);
    public static final DeferredHolder<RecipeType<?>, RecipeType<FluidToItemStackRecipe>> TYPE_FREEZING = DeferredHolder
            .create(Registries.RECIPE_TYPE, NAME_FREEZING);
    public static final DeferredHolder<RecipeType<?>, RecipeType<ItemStackFluidToItemStackRecipe>> TYPE_HYDRAULIC_EXTRACTING = DeferredHolder
            .create(Registries.RECIPE_TYPE, NAME_HYDRAULIC_EXTRACTING);
    public static final DeferredHolder<RecipeType<?>, RecipeType<ItemStackItemStackToItemStackRecipe>> TYPE_LIFE_SYNTHESIZING = DeferredHolder
            .create(Registries.RECIPE_TYPE, NAME_LIFE_SYNTHESIZING);
    public static final DeferredHolder<RecipeType<?>, RecipeType<ItemStackToItemStackRecipe>> TYPE_MINERAL_EXTRACTING = DeferredHolder
            .create(Registries.RECIPE_TYPE, NAME_MINERAL_EXTRACTING);
    public static final DeferredHolder<RecipeType<?>, RecipeType<NeutronIrradiationRecipe>> TYPE_NEUTRON_IRRADIATION = DeferredHolder
            .create(Registries.RECIPE_TYPE, NAME_NEUTRON_IRRADIATION);
    public static final DeferredHolder<RecipeType<?>, RecipeType<CompositeInputToUniversalOutputRecipe>> TYPE_QUANTUM_FORGING = DeferredHolder
            .create(Registries.RECIPE_TYPE, NAME_QUANTUM_FORGING);
    public static final DeferredHolder<RecipeType<?>, RecipeType<RefiningRecipe>> TYPE_REFINING = DeferredHolder
            .create(Registries.RECIPE_TYPE, NAME_REFINING);
    public static final DeferredHolder<RecipeType<?>, RecipeType<ItemStackToChemicalRecipe>> TYPE_SCULK_EXTRACTING = DeferredHolder
            .create(Registries.RECIPE_TYPE, NAME_SCULK_EXTRACTING);
    public static final DeferredHolder<RecipeType<?>, RecipeType<ItemStackToDoubleItemStackRecipe>> TYPE_SHEARING = DeferredHolder
            .create(Registries.RECIPE_TYPE, NAME_SHEARING);
    public static final DeferredHolder<RecipeType<?>, RecipeType<SpallationRecipe>> TYPE_SPALLATION = DeferredHolder
            .create(Registries.RECIPE_TYPE, NAME_SPALLATION);
    public static final DeferredHolder<RecipeType<?>, RecipeType<ItemStackItemStackToItemStackRecipe>> TYPE_SPAWNING = DeferredHolder
            .create(Registries.RECIPE_TYPE, NAME_SPAWNING);
    public static final DeferredHolder<RecipeType<?>, RecipeType<ItemStackToFluidRecipe>> TYPE_SQUEEZING = DeferredHolder
            .create(Registries.RECIPE_TYPE, NAME_SQUEEZING);
    public static final DeferredHolder<RecipeType<?>, RecipeType<CompositeInputToUniversalOutputRecipe>> TYPE_SYNTHESIZING = DeferredHolder
            .create(Registries.RECIPE_TYPE, NAME_SYNTHESIZING);
}
