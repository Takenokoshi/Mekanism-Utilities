package takenokoshi.mekut.datagen.tag;

import java.util.concurrent.CompletableFuture;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredHolder;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.registries.MekUtBlocks;
import takenokoshi.mekut.common.registries.MekUtMachines;

public class MekUtBlockTagProvider extends BlockTagsProvider {

    public MekUtBlockTagProvider(PackOutput output, CompletableFuture<Provider> lookupProvider,
            @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, MekUt.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(Provider provider) {
        var pickaxe = tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(MekUtMachines.MACHINES.blockRegister.getPrimaryEntries().stream()
                        .filter(MekUtBlockTagProvider::isntEMekDependency)
                        .map(DeferredHolder::get)
                        .toArray(Block[]::new))
                .add(MekUtBlocks.BLOCKS.getPrimaryEntries().stream()
                        .map(Holder::value)
                        .toArray(Block[]::new));
        MekUtMachines.MACHINES.blockRegister.getPrimaryEntries().stream()
                .filter(MekUtBlockTagProvider::isEMekDependency)
                .map(DeferredHolder::getId)
                .toList()
                .forEach(pickaxe::addOptional);
    }

    private static boolean isntEMekDependency(DeferredHolder<Block, ? extends Block> holder) {
        String path = holder.getId().getPath();
        boolean result = !path.contains("overclocked");
        result &= !path.contains("quantum");
        result &= !path.contains("dense");
        result &= !path.contains("multiversal");
        result &= !path.contains("creative");
        return result;
    }

    private static boolean isEMekDependency(DeferredHolder<Block, ? extends Block> holder) {
        return !isntEMekDependency(holder);
    }

}
