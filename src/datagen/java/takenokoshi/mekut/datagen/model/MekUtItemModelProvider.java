package takenokoshi.mekut.datagen.model;

import java.util.List;

import mekanism.common.registration.impl.ItemRegistryObject;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.registries.MekUtItems;

public class MekUtItemModelProvider extends ItemModelProvider {

    private static final String LAYER0 = "layer0";

    public MekUtItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, MekUt.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {

        List.of(new ItemRegistryObject[] {
                MekUtItems.PINK_ALLOY,
                MekUtItems.GREEN_ALLOY,
                MekUtItems.ORANGE_ALLOY,
                MekUtItems.INACTIVE_MAGNET,
                MekUtItems.MAGNET,
                MekUtItems.BORAX,
                MekUtItems.RARE_EARTH_DUST,
                MekUtItems.STANDARD_CONTROL_CIRCUIT,
                MekUtItems.EXTENDED_CONTROL_CIRCUIT,
                MekUtItems.PRECISION_CONTROL_CIRCUIT,
                MekUtItems.MULTILAYER_CONTROL_CIRCUIT,
                MekUtItems.BASIC_STANDARD_TIER_INSTALLER,
                MekUtItems.ADVANCED_EXTENDED_TIER_INSTALLER,
                MekUtItems.ELITE_PRECISION_TIER_INSTALLER,
                MekUtItems.ULTIMATE_MULTILAYER_TIER_INSTALLER,
                MekUtItems.ULTIMATE_MULTILAYER_DIRECT_INSTALLER,
                MekUtItems.ENRICHED_GLOWSTONE,
                MekUtItems.ENRICHED_EMERALD,
                MekUtItems.CALCIUM_CARBIDE_DUST,
                MekUtItems.CALCIUM_HYDROXIDE_DUST,
                MekUtItems.NONWOVEN_FABRIC,
                MekUtItems.SALTPETER,
                MekUtItems.RAW_DIAMOND,
                MekUtItems.QUARTZ_CLUSTER,
                MekUtItems.NETHERITE_CRYSTAL,
                MekUtItems.NETHERITE_FRAGMENT,
                MekUtItems.NETHERITE_PELLET,
                MekUtItems.PRECISION_UPGRADE,
        }).forEach(this::basicItem);

        MekUtItems.METAL_CRYSTALS.forEach((type, item) -> {
            basicItem(item);
        });
        MekUtItems.METAL_SHARDS.forEach((type, item) -> {
            basicItem(item);
        });
        MekUtItems.METAL_CLUMPS.forEach((type, item) -> {
            basicItem(item);
        });
        MekUtItems.METAL_DIRTY_DUSTS.forEach((type, item) -> {
            basicItem(item);
        });

        List.of(new ItemRegistryObject[] {
                MekUtItems.CHICKEN,
                MekUtItems.BABY_CHICKEN,
                MekUtItems.PIG,
                MekUtItems.BABY_PIG,
                MekUtItems.COW,
                MekUtItems.BABY_COW,
                MekUtItems.RABBIT,
                MekUtItems.BABY_RABBIT,
                MekUtItems.HOGLIN,
                MekUtItems.BABY_HOGLIN,
                MekUtItems.MOOSHROOM,
                MekUtItems.BABY_MOOSHROOM,
                MekUtItems.BROWN_MOOSHROOM,
                MekUtItems.BABY_BROWN_MOOSHROOM,
                MekUtItems.SNOW_GOLEM,
                MekUtItems.CREEPER,
                MekUtItems.BABY_CREEPER,
                MekUtItems.CHARGED_CREEPER,
                MekUtItems.CHARGED_BABY_CREEPER,
                MekUtItems.ENDERMAN,
                MekUtItems.BABY_ENDERMAN,
                MekUtItems.SHULKER,
                MekUtItems.ZOMBIFIED_PIGLIN,
                MekUtItems.BABY_ZOMBIFIED_PIGLIN,
                MekUtItems.ELDER_GUARDIAN,
                MekUtItems.GUARDIAN,
                MekUtItems.ZOMBIE,
                MekUtItems.BABY_ZOMBIE,
                MekUtItems.SKELETON,
                MekUtItems.BABY_SKELETON,
                MekUtItems.WITHER_SKELETON,
                MekUtItems.BABY_WITHER_SKELETON,
                MekUtItems.BLAZE,
                MekUtItems.WITHER,
        }).forEach(this::mobItem);
        MekUtItems.SHEEPS.values().forEach(this::mobItem);
        MekUtItems.BABY_SHEEPS.values().forEach(this::mobItem);
        MekUtItems.SHEARED_SHEEPS.values().forEach(this::mobItem);
    }

    public ItemModelBuilder simpleItem(Item item) {
        return getBuilder(BuiltInRegistries.ITEM.getKey(item).toString())
                .parent(new ModelFile.UncheckedModelFile("item/generated"));
    }

    private void basicItem(ItemRegistryObject<?> item) {
        simpleItem(item.value()).texture(LAYER0, "item/" + item.getId().getPath());
    }

    private void mobItem(ItemRegistryObject<?> item) {
        getBuilder(item.getId().getPath())
                .parent(new ModelFile.UncheckedModelFile(
                        mcLoc("builtin/entity")));
    }

}
