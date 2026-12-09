package takenokoshi.mekal.common.util;

import mekanism.api.MekanismAPI;
import mekanism.api.chemical.Chemical;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.material.Fluid;

public class TagUtils {

    public static TagKey<Chemical> chamical(ResourceLocation name) {
        return TagKey.create(MekanismAPI.CHEMICAL_REGISTRY_NAME, name);
    }

    public static TagKey<Chemical> commonChemical(String path) {
        return chamical(ResourceLocation.fromNamespaceAndPath("c", path));
    }

    public static TagKey<Fluid> commonFluid(String path) {
        return FluidTags.create(ResourceLocation.fromNamespaceAndPath("c", path));
    }

    public static TagKey<Item> commonItem(String path) {
        return ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", path));
    }
}
