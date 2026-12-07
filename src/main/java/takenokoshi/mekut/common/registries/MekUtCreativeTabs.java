package takenokoshi.mekut.common.registries;

import java.util.ArrayList;
import java.util.Collection;

import mekanism.common.registration.MekanismDeferredHolder;
import mekanism.common.registration.impl.CreativeTabDeferredRegister;
import net.minecraft.core.Holder;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.ItemLike;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.MekUtLang;

public class MekUtCreativeTabs {
    public static final CreativeTabDeferredRegister CREATIVE_TABS = new CreativeTabDeferredRegister(MekUt.MODID);

    public static final MekanismDeferredHolder<CreativeModeTab, CreativeModeTab> MEKUT = CREATIVE_TABS.registerMain(
            MekUtLang.MEKUT,
            MekUtItems.STANDARD_CONTROL_CIRCUIT, MekUtCreativeTabs::operateMain);

    private static CreativeModeTab.Builder operateMain(CreativeModeTab.Builder builder) {
        Collection<? extends Holder<? extends ItemLike>> collection = new ArrayList<>();
        collection.addAll(MekUtItems.ITEMS.getEntries());
        collection.addAll(MekUtMachines.MACHINES.blockRegister.getSecondaryEntries());
        collection.addAll(MekUtBlocks.BLOCKS.getSecondaryEntries());
        builder.displayItems(collection);
        return builder;
    }
}
