package takenokoshi.mekut.api.recipes;

import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.neoforge.registries.DeferredHolder;
import takenokoshi.mekut.api.recipes.advanced.*;
import takenokoshi.mekut.api.recipes.basic.*;

public class MekUtRecipeSerializers {
    public static DeferredHolder<RecipeSerializer<?>, RecipeSerializer<BasicBreedingRecipe>> BREEDING;
    public static DeferredHolder<RecipeSerializer<?>, RecipeSerializer<BasicButcheringRecipe>> BUTCHERING;
    public static DeferredHolder<RecipeSerializer<?>, RecipeSerializer<BasicChargingRecipe>> CHARGING;
    public static DeferredHolder<RecipeSerializer<?>, RecipeSerializer<BasicChemicalExtractingRecipe>> CHEMICAL_EXTRACTING;
    public static DeferredHolder<RecipeSerializer<?>, RecipeSerializer<BasicFabricationRecipe>> FABRICATION;
    public static DeferredHolder<RecipeSerializer<?>, RecipeSerializer<BasicFeedingRecipe>> FEEDING;
    public static DeferredHolder<RecipeSerializer<?>, RecipeSerializer<BasicFreezingRecipe>> FREEZING;
    public static DeferredHolder<RecipeSerializer<?>, RecipeSerializer<BasicHydraulicExtractingRecipe>> HYDRAULIC_EXTRACTING;
    public static DeferredHolder<RecipeSerializer<?>, RecipeSerializer<BasicLifeSynthesizingRecipe>> LIFE_SYNTHESIZING;
    public static DeferredHolder<RecipeSerializer<?>, RecipeSerializer<BasicMineralExtractingRecipe>> MINERAL_EXTRACTING;
    public static DeferredHolder<RecipeSerializer<?>, RecipeSerializer<BasicNeutronIrradiationRecipe>> NEUTRON_IRRADIATION;
    public static DeferredHolder<RecipeSerializer<?>, RecipeSerializer<BasicQuantumForgingRecipe>> QUANTUM_FORGING;
    public static DeferredHolder<RecipeSerializer<?>, RecipeSerializer<BasicRefiningRecipe>> REFINING;
    public static DeferredHolder<RecipeSerializer<?>, RecipeSerializer<BasicSculkExtractingRecipe>> SCULK_EXTRACTING;
    public static DeferredHolder<RecipeSerializer<?>, RecipeSerializer<BasicShearingRecipe>> SHEARING;
    public static DeferredHolder<RecipeSerializer<?>, RecipeSerializer<BasicSpallationRecipe>> SPALLATION;
    public static DeferredHolder<RecipeSerializer<?>, RecipeSerializer<BasicSpawningRecipe>> SPAWNING;
    public static DeferredHolder<RecipeSerializer<?>, RecipeSerializer<BasicSqueezingRecipe>> SQUEEZING;
    public static DeferredHolder<RecipeSerializer<?>, RecipeSerializer<BasicSynthesizingRecipe>> SYNTHESIZING;

    public static DeferredHolder<RecipeSerializer<?>, RecipeSerializer<AdvancedMineralExtractingRecipe>> ADVANCED_MINERAL_EXTRACTING;
    public static DeferredHolder<RecipeSerializer<?>, RecipeSerializer<AdvancedRefiningRecipe>> ADVANCED_REFINING;
}
