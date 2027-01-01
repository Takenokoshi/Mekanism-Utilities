package takenokoshi.mekut.datagen.tag;

import java.util.concurrent.CompletableFuture;

import org.jetbrains.annotations.Nullable;

import mekanism.api.datagen.tag.ChemicalTagsProvider;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.registries.MekUtChemicals;
import takenokoshi.mekut.common.tags.MekUtTags;

public class MekUtChemicalTagProvider extends ChemicalTagsProvider {

    public MekUtChemicalTagProvider(PackOutput packOutput, CompletableFuture<Provider> lookupProvider,
            @Nullable ExistingFileHelper existingFileHelper) {
        super(packOutput, lookupProvider, MekUt.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(Provider provider) {
        tag(MekUtTags.Chemicals.HELIUM)
                .add(MekUtChemicals.HELIUM.value())
                .addOptional(ResourceLocation.fromNamespaceAndPath("mekanismelements", "helium"));
        tag(MekUtTags.Chemicals.BERYLLIUM)
                .add(MekUtChemicals.BERYLLIUM.value())
                .addOptional(ResourceLocation.fromNamespaceAndPath("mekanismelements", "beryllium"));
        tag(MekUtTags.Chemicals.BORON)
                .add(MekUtChemicals.BORON.value());
        tag(MekUtTags.Chemicals.THORIUM)
                .add(MekUtChemicals.THORIUM.value());

        tag(MekUtTags.Chemicals.NITRIC_ACID)
                .add(MekUtChemicals.NITRIC_ACID.value())
                .addOptional(ResourceLocation.fromNamespaceAndPath("mekanismelements", "nitric_acid"));
        tag(MekUtTags.Chemicals.AQUA_REGIA)
                .add(MekUtChemicals.AQUA_REGIA.value())
                .addOptional(ResourceLocation.fromNamespaceAndPath("mekanismelements", "aqua_regia"));
    }

}
