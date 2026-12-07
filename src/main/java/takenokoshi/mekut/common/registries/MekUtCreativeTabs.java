package takenokoshi.mekut.common.registries;

import mekanism.common.registration.MekanismDeferredHolder;
import mekanism.common.registration.impl.CreativeTabDeferredRegister;
import net.minecraft.world.item.CreativeModeTab;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.MekUtLang;

public class MekUtCreativeTabs {
    public static final CreativeTabDeferredRegister CREATIVE_TABS = new CreativeTabDeferredRegister(MekUt.MODID);

    public static final MekanismDeferredHolder<CreativeModeTab, CreativeModeTab> MEKUT = CREATIVE_TABS.registerMain(
            MekUtLang.MEKUT,
            MekUtItems.STANDARD_CONTROL_CIRCUIT, MekUtCreativeTabs::operateMain);

    private static CreativeModeTab.Builder operateMain(CreativeModeTab.Builder builder) {
        builder.displayItems(MekUtItems.ITEMS.getEntries());
        builder.displayItems(MekUtMachines.MACHINES.blockRegister.getSecondaryEntries());
        builder.displayItems(MekUtBlocks.BLOCKS.getSecondaryEntries());
        return builder;
    }
}
