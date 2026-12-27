package takenokoshi.mekut.common.recipe.serializer;

import java.util.List;
import java.util.Optional;

import com.mojang.datafixers.util.Function6;
import com.mojang.datafixers.util.Function8;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import mekanism.api.SerializationConstants;
import mekanism.api.chemical.ChemicalStack;
import mekanism.api.recipes.ingredients.ChemicalStackIngredient;
import mekanism.api.recipes.ingredients.FluidStackIngredient;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import mekanism.common.recipe.serializer.MekanismRecipeSerializer;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.fluids.FluidStack;
import takenokoshi.mekut.api.MekUtSerializationConstants;
import takenokoshi.mekut.api.recipes.basic.BasicCompositeInputToItemStackRecipe;
import takenokoshi.mekut.api.recipes.basic.BasicCompositeInputToUniversalOutputRecipe;
import takenokoshi.mekut.api.recipes.basic.BasicNeutronIrradiationRecipe;
import takenokoshi.mekut.api.recipes.basic.BasicSpallationRecipe;
import takenokoshi.mekut.common.network.codec.MekUtStreamCodec;

public class MekUtRecipeSerializer {
    public static MekanismRecipeSerializer<BasicSpallationRecipe> spallation() {
        return new MekanismRecipeSerializer<>(
                RecordCodecBuilder.mapCodec(instance -> instance.group(
                        IngredientCreatorAccess.chemicalStack().codec().fieldOf(SerializationConstants.INPUT)
                                .forGetter(BasicSpallationRecipe::getInput),
                        ChemicalStack.CODEC.listOf(1, 9).fieldOf(SerializationConstants.OUTPUT)
                                .forGetter(BasicSpallationRecipe::getOutputRaw),
                        Codec.DOUBLE.fieldOf(MekUtSerializationConstants.PROTON_REQUIRED)
                                .forGetter(BasicSpallationRecipe::getProtonRequired),
                        Codec.DOUBLE.fieldOf(MekUtSerializationConstants.NEUTRON_PRODUCTION)
                                .forGetter(BasicSpallationRecipe::getNeutronProduction))
                        .apply(instance, BasicSpallationRecipe::new)),
                StreamCodec.composite(
                        IngredientCreatorAccess.chemicalStack().streamCodec(),
                        BasicSpallationRecipe::getInput,
                        ChemicalStack.STREAM_CODEC.apply(ByteBufCodecs.list()),
                        BasicSpallationRecipe::getOutputRaw,
                        ByteBufCodecs.DOUBLE,
                        BasicSpallationRecipe::getProtonRequired,
                        ByteBufCodecs.DOUBLE,
                        BasicSpallationRecipe::getNeutronProduction,
                        BasicSpallationRecipe::new));
    }

    public static MekanismRecipeSerializer<BasicNeutronIrradiationRecipe> neutronIrradiation() {
        return new MekanismRecipeSerializer<>(
                RecordCodecBuilder.mapCodec(instance -> instance.group(
                        IngredientCreatorAccess.chemicalStack().codec().fieldOf(SerializationConstants.INPUT)
                                .forGetter(BasicNeutronIrradiationRecipe::getInput),
                        ChemicalStack.CODEC.fieldOf(SerializationConstants.OUTPUT)
                                .forGetter(BasicNeutronIrradiationRecipe::getOutputRaw),
                        ResourceLocation.CODEC.fieldOf("replacement")
                                .forGetter(BasicNeutronIrradiationRecipe::getReplacement))
                        .apply(instance, BasicNeutronIrradiationRecipe::new)),
                StreamCodec.composite(
                        IngredientCreatorAccess.chemicalStack().streamCodec(),
                        BasicNeutronIrradiationRecipe::getInput,
                        ChemicalStack.STREAM_CODEC,
                        BasicNeutronIrradiationRecipe::getOutputRaw,
                        ResourceLocation.STREAM_CODEC,
                        BasicNeutronIrradiationRecipe::getReplacement,
                        BasicNeutronIrradiationRecipe::new));
    }

    public static <RECIPE extends BasicCompositeInputToItemStackRecipe> MekanismRecipeSerializer<RECIPE> compositeToItem(
            Function6<List<ItemStackIngredient>, Optional<ItemStackIngredient>, Optional<FluidStackIngredient>, Optional<ChemicalStackIngredient>, ItemStack, Long, RECIPE> factory,
            int maxItemInputs) {
        return new MekanismRecipeSerializer<>(
                RecordCodecBuilder.mapCodec(instance -> instance.group(
                        IngredientCreatorAccess.item().codec().sizeLimitedListOf(maxItemInputs)
                                .fieldOf(SerializationConstants.ITEM_INPUT)
                                .forGetter(RECIPE::getItemInputs),
                        IngredientCreatorAccess.item().codec()
                                .optionalFieldOf(MekUtSerializationConstants.CATALYST)
                                .forGetter(RECIPE::getCatalystAsOptional),
                        IngredientCreatorAccess.fluid().codec()
                                .optionalFieldOf(SerializationConstants.FLUID_INPUT)
                                .forGetter(RECIPE::getFluidInputAsOptional),
                        IngredientCreatorAccess.chemicalStack().codec()
                                .optionalFieldOf(SerializationConstants.CHEMICAL_INPUT)
                                .forGetter(RECIPE::getChemicalInputAsOptional),
                        ItemStack.CODEC
                                .fieldOf(SerializationConstants.OUTPUT)
                                .forGetter(RECIPE::getOutputRaw),
                        Codec.LONG
                                .optionalFieldOf(SerializationConstants.ENERGY_REQUIRED, 0L)
                                .forGetter(RECIPE::getEnergyRequired))
                        .apply(instance, factory)),
                StreamCodec.composite(
                        IngredientCreatorAccess.item().streamCodec().apply(ByteBufCodecs.list(maxItemInputs)),
                        RECIPE::getItemInputs,
                        IngredientCreatorAccess.item().streamCodec().apply(ByteBufCodecs::optional),
                        RECIPE::getCatalystAsOptional,
                        IngredientCreatorAccess.fluid().streamCodec().apply(ByteBufCodecs::optional),
                        RECIPE::getFluidInputAsOptional,
                        IngredientCreatorAccess.chemicalStack().streamCodec().apply(ByteBufCodecs::optional),
                        RECIPE::getChemicalInputAsOptional,
                        ItemStack.STREAM_CODEC,
                        RECIPE::getOutputRaw,
                        ByteBufCodecs.VAR_LONG,
                        RECIPE::getEnergyRequired,
                        factory));
    }

    public static <RECIPE extends BasicCompositeInputToUniversalOutputRecipe> MekanismRecipeSerializer<RECIPE> compositeToUniversal(
            Function8<List<ItemStackIngredient>, Optional<ItemStackIngredient>, Optional<FluidStackIngredient>, Optional<ChemicalStackIngredient>, ItemStack, FluidStack, ChemicalStack, Long, RECIPE> factory,
            int maxItemInputs) {
        return new MekanismRecipeSerializer<>(
                RecordCodecBuilder.mapCodec(instance -> instance.group(
                        IngredientCreatorAccess.item().codec().sizeLimitedListOf(maxItemInputs)
                                .fieldOf(SerializationConstants.ITEM_INPUT)
                                .forGetter(RECIPE::getItemInputs),
                        IngredientCreatorAccess.item().codec()
                                .optionalFieldOf(MekUtSerializationConstants.CATALYST)
                                .forGetter(RECIPE::getCatalystAsOptional),
                        IngredientCreatorAccess.fluid().codec()
                                .optionalFieldOf(SerializationConstants.FLUID_INPUT)
                                .forGetter(RECIPE::getFluidInputAsOptional),
                        IngredientCreatorAccess.chemicalStack().codec()
                                .optionalFieldOf(SerializationConstants.CHEMICAL_INPUT)
                                .forGetter(RECIPE::getChemicalInputAsOptional),
                        ItemStack.CODEC
                                .optionalFieldOf(SerializationConstants.ITEM_OUTPUT, ItemStack.EMPTY)
                                .forGetter(RECIPE::getItemOutputRaw),
                        FluidStack.CODEC
                                .optionalFieldOf(SerializationConstants.FLUID_OUTPUT, FluidStack.EMPTY)
                                .forGetter(RECIPE::getFluidOutputRaw),
                        ChemicalStack.CODEC
                                .optionalFieldOf(SerializationConstants.CHEMICAL_OUTPUT, ChemicalStack.EMPTY)
                                .forGetter(RECIPE::getChemicalOutputRaw),
                        Codec.LONG
                                .optionalFieldOf(SerializationConstants.ENERGY_REQUIRED, 0L)
                                .forGetter(RECIPE::getEnergyRequired))
                        .apply(instance, factory)),
                MekUtStreamCodec.composite08(
                        IngredientCreatorAccess.item().streamCodec().apply(ByteBufCodecs.list(maxItemInputs)),
                        RECIPE::getItemInputs,
                        IngredientCreatorAccess.item().streamCodec().apply(ByteBufCodecs::optional),
                        RECIPE::getCatalystAsOptional,
                        IngredientCreatorAccess.fluid().streamCodec().apply(ByteBufCodecs::optional),
                        RECIPE::getFluidInputAsOptional,
                        IngredientCreatorAccess.chemicalStack().streamCodec().apply(ByteBufCodecs::optional),
                        RECIPE::getChemicalInputAsOptional,
                        ItemStack.OPTIONAL_STREAM_CODEC,
                        RECIPE::getItemOutputRaw,
                        FluidStack.OPTIONAL_STREAM_CODEC,
                        RECIPE::getFluidOutputRaw,
                        ChemicalStack.OPTIONAL_STREAM_CODEC,
                        RECIPE::getChemicalOutputRaw,
                        ByteBufCodecs.VAR_LONG,
                        RECIPE::getEnergyRequired,
                        factory));
    }
}
