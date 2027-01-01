package takenokoshi.mekut.common.registries;

import mekanism.api.chemical.ChemicalStack;
import mekanism.common.recipe.serializer.MekanismRecipeSerializer;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.neoforge.registries.DeferredRegister;
import takenokoshi.mekal.common.recipe.serializer.MekALRecipeSerializer;
import takenokoshi.mekut.api.recipes.MekUtRecipeSerializers;
import takenokoshi.mekut.api.recipes.advanced.*;
import takenokoshi.mekut.api.recipes.basic.*;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.recipe.serializer.MekUtRecipeSerializer;

public class MekUtRecipeSerializersInternal {

    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS = DeferredRegister
            .create(Registries.RECIPE_SERIALIZER, MekUt.MODID);

    static {
        MekUtRecipeSerializers.BREEDING = RECIPE_SERIALIZERS.register(
                "breeding",
                () -> MekALRecipeSerializer.itemItemToItem(BasicBreedingRecipe::new));
        MekUtRecipeSerializers.BUTCHERING = RECIPE_SERIALIZERS.register(
                "butchering",
                () -> MekALRecipeSerializer.itemToDoubleItem(BasicButcheringRecipe::new));
        MekUtRecipeSerializers.CHARGING = RECIPE_SERIALIZERS.register(
                "charging",
                () -> MekanismRecipeSerializer.itemToItem(BasicChargingRecipe::new));
        MekUtRecipeSerializers.CHEMICAL_EXTRACTING = RECIPE_SERIALIZERS.register(
                "chemical_extracting",
                () -> MekALRecipeSerializer.fluidChemicalToDoubleChemical(BasicChemicalExtractingRecipe::new));
        MekUtRecipeSerializers.FABRICATION = RECIPE_SERIALIZERS.register(
                "fabrication",
                () -> MekUtRecipeSerializer.compositeToItem(BasicFabricationRecipe::new, 9));
        MekUtRecipeSerializers.FEEDING = RECIPE_SERIALIZERS.register(
                "feeding",
                () -> MekALRecipeSerializer.itemItemToItem(BasicFeedingRecipe::new));
        MekUtRecipeSerializers.FREEZING = RECIPE_SERIALIZERS.register(
                "freezing",
                () -> MekALRecipeSerializer.fluidToItem(BasicFreezingRecipe::new));
        MekUtRecipeSerializers.HYDRAULIC_EXTRACTING = RECIPE_SERIALIZERS.register(
                "hydraulic_extracting",
                () -> MekALRecipeSerializer.itemFluidToItem(BasicHydraulicExtractingRecipe::new));
        MekUtRecipeSerializers.LIFE_SYNTHESIZING = RECIPE_SERIALIZERS.register(
                "life_synthesizing",
                () -> MekALRecipeSerializer.itemItemToItem(BasicLifeSynthesizingRecipe::new));
        MekUtRecipeSerializers.MINERAL_EXTRACTING = RECIPE_SERIALIZERS.register(
                "mineral_extracting",
                () -> MekanismRecipeSerializer.itemToItem(BasicMineralExtractingRecipe::new));
        MekUtRecipeSerializers.NEUTRON_IRRADIATION = RECIPE_SERIALIZERS.register(
                "neutron_irradiation",
                MekUtRecipeSerializer::neutronIrradiation);
        MekUtRecipeSerializers.QUANTUM_FORGING = RECIPE_SERIALIZERS.register(
                "quantum_forging",
                () -> MekUtRecipeSerializer.compositeToUniversal(BasicQuantumForgingRecipe::new, 9));
        MekUtRecipeSerializers.REFINING = RECIPE_SERIALIZERS.register(
                "refining", MekUtRecipeSerializer::basicRefining);
        MekUtRecipeSerializers.SCULK_EXTRACTING = RECIPE_SERIALIZERS.register(
                "sculk_extracting", () -> MekanismRecipeSerializer.itemToChemical(BasicSculkExtractingRecipe::new,
                        ChemicalStack.MAP_CODEC, ChemicalStack.STREAM_CODEC));
        MekUtRecipeSerializers.SHEARING = RECIPE_SERIALIZERS.register(
                "shearing",
                () -> MekALRecipeSerializer.itemToDoubleItem(BasicShearingRecipe::new));
        MekUtRecipeSerializers.SPALLATION = RECIPE_SERIALIZERS.register(
                "spallation",
                MekUtRecipeSerializer::spallation);
        MekUtRecipeSerializers.SPAWNING = RECIPE_SERIALIZERS.register(
                "spawning",
                () -> MekALRecipeSerializer.itemItemToItem(BasicSpawningRecipe::new));
        MekUtRecipeSerializers.SQUEEZING = RECIPE_SERIALIZERS.register(
                "squeezing",
                () -> MekALRecipeSerializer.itemToFluid(BasicSqueezingRecipe::new, BasicSqueezingRecipe::getOutputRaw));
        MekUtRecipeSerializers.SYNTHESIZING = RECIPE_SERIALIZERS.register(
                "synthesizing",
                () -> MekUtRecipeSerializer.compositeToUniversal(BasicSynthesizingRecipe::new, 9));
        MekUtRecipeSerializers.ADVANCED_MINERAL_EXTRACTING = RECIPE_SERIALIZERS.register(
                "advanced_mineral_extracting",
                () -> MekALRecipeSerializer.itemToItemIngredient(AdvancedMineralExtractingRecipe::new));
        MekUtRecipeSerializers.ADVANCED_REFINING = RECIPE_SERIALIZERS.register(
                "advanced_refining",
                MekUtRecipeSerializer::advancedRefining);
    }

}
