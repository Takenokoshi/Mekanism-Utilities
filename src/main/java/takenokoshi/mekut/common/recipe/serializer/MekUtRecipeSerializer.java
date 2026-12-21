package takenokoshi.mekut.common.recipe.serializer;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import mekanism.api.SerializationConstants;
import mekanism.api.chemical.ChemicalStack;
import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import mekanism.common.recipe.serializer.MekanismRecipeSerializer;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import takenokoshi.mekut.api.MekUtSerializationConstants;
import takenokoshi.mekut.api.recipes.basic.BasicNeutronIrradiationRecipe;
import takenokoshi.mekut.api.recipes.basic.BasicSpallationRecipe;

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
}
