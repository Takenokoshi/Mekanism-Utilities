package takenokoshi.mekut.datagen.tag;

import java.util.concurrent.CompletableFuture;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.registries.MekUtItems;
import takenokoshi.mekut.common.registries.MekUtMetalType;
import takenokoshi.mekut.common.tags.MekUtTags;

public class MekUtItemTagProvider extends ItemTagsProvider {

    public MekUtItemTagProvider(PackOutput output,
            CompletableFuture<Provider> lookupProvider,
            CompletableFuture<TagLookup<Item>> parentProvider,
            CompletableFuture<TagLookup<Block>> blockTags,
            @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, parentProvider, blockTags, MekUt.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(Provider provider) {
        for (final MekUtMetalType metalType : MekUtMetalType.values()) {
            tag(metalType.crystalTag).add(MekUtItems.METAL_CRYSTALS.get(metalType).value());
            tag(metalType.shardTag).add(MekUtItems.METAL_SHARDS.get(metalType).value());
            tag(metalType.clumpTag).add(MekUtItems.METAL_CLUMPS.get(metalType).value());
            tag(metalType.dirtyDustTag).add(MekUtItems.METAL_DIRTY_DUSTS.get(metalType).value());
        }
        tag(MekUtTags.Items.COWS).add(new Item[] {
                MekUtItems.COW.value(),
                MekUtItems.MOOSHROOM.value(),
                MekUtItems.BROWN_MOOSHROOM.value(),
        });
        tag(MekUtTags.Items.SHEEPS).add(MekUtItems.SHEEPS.values().stream().map(Holder::value).toArray(Item[]::new));
        tag(MekUtTags.Items.ENDERMAN_HOLDABLE).add(new Item[] {
                Items.ALLIUM,
                Items.AZURE_BLUET,
                Items.BLUE_ORCHID,
                Items.CORNFLOWER,
                Items.DANDELION,
                Items.LILY_OF_THE_VALLEY,
                Items.OXEYE_DAISY,
                Items.POPPY,
                Items.TORCHFLOWER,
                Items.ORANGE_TULIP,
                Items.PINK_TULIP,
                Items.RED_TULIP,
                Items.WHITE_TULIP,
                Items.WITHER_ROSE,
                Items.DIRT,
                Items.GRASS_BLOCK,
                Items.PODZOL,
                Items.COARSE_DIRT,
                Items.MYCELIUM,
                Items.ROOTED_DIRT,
                Items.MOSS_BLOCK,
                Items.MUD,
                Items.MUDDY_MANGROVE_ROOTS,
                Items.SAND,
                Items.RED_SAND,
                Items.GRAVEL,
                Items.RED_MUSHROOM,
                Items.BROWN_MUSHROOM,
                Items.TNT,
                Items.CACTUS,
                Items.CLAY,
                Items.PUMPKIN,
                Items.CARVED_PUMPKIN,
                Items.MELON,
                Items.CRIMSON_FUNGUS,
                Items.WARPED_FUNGUS,
                Items.CRIMSON_NYLIUM,
                Items.WARPED_NYLIUM,
                Items.CRIMSON_ROOTS,
                Items.WARPED_ROOTS,
        });
    }

}
