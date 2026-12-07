package takenokoshi.mekut.client;

import java.util.ArrayList;
import java.util.List;

import mekanism.client.ClientRegistrationUtil;
import mekanism.common.inventory.container.tile.MekanismTileContainer;
import net.minecraft.core.Holder;
import net.minecraft.world.item.Item;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import takenokoshi.mekal.client.gui.machine.GuiFluidToItemStackMachine;
import takenokoshi.mekal.client.gui.machine.GuiItemStackFluidToItemStackMachine;
import takenokoshi.mekal.client.gui.machine.GuiItemStackItemStackToItemStackMachine;
import takenokoshi.mekal.client.gui.machine.GuiItemStackToFluidMachine;
import takenokoshi.mekut.client.gui.machine.GuiSubMaterialConverter;
import takenokoshi.mekut.client.renderer.MobItemClientExtensions;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.registries.MekUtItems;
import takenokoshi.mekut.common.registries.MekUtMachines;
import takenokoshi.mekut.common.tile.machine.TileEntityFreezingMachine;
import takenokoshi.mekut.common.tile.machine.TileEntityHydraulicExtractor;
import takenokoshi.mekut.common.tile.machine.TileEntityLifeSynthesizer;
import takenokoshi.mekut.common.tile.machine.TileEntitySqueezer;

@EventBusSubscriber(modid = MekUt.MODID, value = Dist.CLIENT)
public class MekUtClientRegistration {

    @SubscribeEvent
    public static void registerScreens(RegisterMenuScreensEvent event) {
        ClientRegistrationUtil.registerScreen(event, MekUtMachines.FREEZING_MACHINE.getContainer(),
                GuiFluidToItemStackMachine<TileEntityFreezingMachine, MekanismTileContainer<TileEntityFreezingMachine>>::new);
        ClientRegistrationUtil.registerScreen(event, MekUtMachines.HYDRAULIC_EXTRACTOR.getContainer(),
                GuiItemStackFluidToItemStackMachine<TileEntityHydraulicExtractor, MekanismTileContainer<TileEntityHydraulicExtractor>>::new);
        ClientRegistrationUtil.registerScreen(event, MekUtMachines.LIFE_SYNTHESIZER.getContainer(),
                GuiItemStackItemStackToItemStackMachine<TileEntityLifeSynthesizer, MekanismTileContainer<TileEntityLifeSynthesizer>>::new);
        ClientRegistrationUtil.registerElectricScreen(event, MekUtMachines.MINERAL_EXTRACTOR.getContainer());
        ClientRegistrationUtil.registerScreen(event, MekUtMachines.SQUEEZER.getContainer(),
                GuiItemStackToFluidMachine<TileEntitySqueezer, MekanismTileContainer<TileEntitySqueezer>>::new);
        ClientRegistrationUtil.registerScreen(event, MekUtMachines.SUBMATERIAL_CONVERTER.getContainer(),
                GuiSubMaterialConverter::new);
    }

    @SubscribeEvent
    public static void registerClientExtensions(RegisterClientExtensionsEvent event) {
        event.registerItem(new MobItemClientExtensions(), getMobItems());
    }

    private static Item[] getMobItems() {
        List<Item> items = new ArrayList<>();
        items.add(MekUtItems.CHICKEN.value());
        items.add(MekUtItems.BABY_CHICKEN.value());
        items.add(MekUtItems.PIG.value());
        items.add(MekUtItems.BABY_PIG.value());
        items.add(MekUtItems.COW.value());
        items.add(MekUtItems.BABY_COW.value());
        items.add(MekUtItems.RABBIT.value());
        items.add(MekUtItems.BABY_RABBIT.value());
        items.add(MekUtItems.HOGLIN.value());
        items.add(MekUtItems.BABY_HOGLIN.value());
        items.add(MekUtItems.MOOSHROOM.value());
        items.add(MekUtItems.BABY_MOOSHROOM.value());
        items.add(MekUtItems.BROWN_MOOSHROOM.value());
        items.add(MekUtItems.BABY_BROWN_MOOSHROOM.value());
        items.addAll(MekUtItems.SHEEPS.values().stream().map(Holder::value).toList());
        items.addAll(MekUtItems.BABY_SHEEPS.values().stream().map(Holder::value).toList());
        items.addAll(MekUtItems.SHEARED_SHEEPS.values().stream().map(Holder::value).toList());
        return items.toArray(Item[]::new);
    }
}
