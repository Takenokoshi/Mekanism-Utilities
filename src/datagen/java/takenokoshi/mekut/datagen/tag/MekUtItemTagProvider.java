package takenokoshi.mekut.datagen.tag;

import java.util.concurrent.CompletableFuture;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.registries.MekUtItems;
import takenokoshi.mekut.common.registries.MekUtMetalType;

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
    }

}
