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
                MekUtItems.STANDARD_CONTROL_CIRCUIT,
                MekUtItems.EXTENDED_CONTROL_CIRCUIT,
                MekUtItems.PRECISION_CONTROL_CIRCUIT,
                MekUtItems.MULTILAYER_CONTROL_CIRCUIT,
                MekUtItems.ENRICHED_GLOWSTONE,
                MekUtItems.CALCIUM_CARBIDE_DUST,
                MekUtItems.CALCIUM_HYDROXIDE_DUST,
                MekUtItems.NONWOVEN_FABRIC,
                MekUtItems.RAW_DIAMOND,
                MekUtItems.NETHERITE_CRYSTAL,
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
    }

    public ItemModelBuilder simpleItem(Item item) {
        return getBuilder(BuiltInRegistries.ITEM.getKey(item).toString())
                .parent(new ModelFile.UncheckedModelFile("item/generated"));
    }

    private void basicItem(ItemRegistryObject<?> item) {
        simpleItem(item.value()).texture(LAYER0, "item/" + item.getId().getPath());
    }

}
