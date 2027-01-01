package takenokoshi.mekut.common.tags;

import mekanism.api.MekanismAPI;
import mekanism.api.chemical.Chemical;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import takenokoshi.mekut.common.MekUt;

public class MekUtTags {

    public static class Chemicals {

        public static TagKey<Chemical> createChemicalTag(ResourceLocation name) {
            return TagKey.create(MekanismAPI.CHEMICAL_REGISTRY_NAME, name);
        }

        public static final TagKey<Chemical> HELIUM = createChemicalTag(
                ResourceLocation.fromNamespaceAndPath("c", "helium"));
        public static final TagKey<Chemical> BERYLLIUM = createChemicalTag(
                ResourceLocation.fromNamespaceAndPath("c", "beryllium"));
        public static final TagKey<Chemical> BORON = createChemicalTag(
                ResourceLocation.fromNamespaceAndPath("c", "boron"));
        public static final TagKey<Chemical> NITROGEN = createChemicalTag(
                ResourceLocation.fromNamespaceAndPath("c", "nitrogen"));
        public static final TagKey<Chemical> THORIUM = createChemicalTag(
                ResourceLocation.fromNamespaceAndPath("c", "thorium"));

        public static final TagKey<Chemical> NITRIC_ACID = createChemicalTag(
                ResourceLocation.fromNamespaceAndPath("c", "nitric_acid"));
        public static final TagKey<Chemical> AQUA_REGIA = createChemicalTag(
                ResourceLocation.fromNamespaceAndPath("c", "aqua_regia"));

    }

    public static class Items {

        public static final TagKey<Item> ENDERMAN_HOLDABLE = ItemTags.create(MekUt.rl("enderman_holdable"));
        public static final TagKey<Item> SHEEPS = ItemTags.create(MekUt.rl("sheeps"));
        public static final TagKey<Item> BABY_SHEEPS = ItemTags.create(MekUt.rl("baby_sheeps"));
        public static final TagKey<Item> SHEARED_SHEEPS = ItemTags.create(MekUt.rl("sheared_sheeps"));
        public static final TagKey<Item> COWS = ItemTags.create(MekUt.rl("cows"));

        public static final TagKey<Item> GEMS_SALTPETER = ItemTags
                .create(ResourceLocation.fromNamespaceAndPath("c", "gems/saltpeter"));
        public static final TagKey<Item> CRYSTALS_NETHERITE = ItemTags
                .create(ResourceLocation.fromNamespaceAndPath("c", "crystals/netherite"));

    }
}
