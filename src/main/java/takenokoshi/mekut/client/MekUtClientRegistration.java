package takenokoshi.mekut.client;

import mekanism.client.ClientRegistrationUtil;
import mekanism.common.inventory.container.tile.MekanismTileContainer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import takenokoshi.mekal.client.gui.machine.GuiFluidToItemStackMachine;
import takenokoshi.mekal.client.gui.machine.GuiItemStackFluidToItemStackMachine;
import takenokoshi.mekal.client.gui.machine.GuiItemStackToFluidMachine;
import takenokoshi.mekut.client.gui.machine.GuiSubMaterialConverter;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.registries.MekUtMachines;
import takenokoshi.mekut.common.tile.machine.TileEntityFreezingMachine;
import takenokoshi.mekut.common.tile.machine.TileEntityHydraulicExtractor;
import takenokoshi.mekut.common.tile.machine.TileEntitySqueezer;

@EventBusSubscriber(modid = MekUt.MODID, value = Dist.CLIENT)
public class MekUtClientRegistration {

    @SubscribeEvent
    public static void registerScreens(RegisterMenuScreensEvent event) {
        ClientRegistrationUtil.registerScreen(event, MekUtMachines.FREEZING_MACHINE.getContainer(),
                GuiFluidToItemStackMachine<TileEntityFreezingMachine, MekanismTileContainer<TileEntityFreezingMachine>>::new);
        ClientRegistrationUtil.registerScreen(event, MekUtMachines.HYDRAULIC_EXTRACTOR.getContainer(),
                GuiItemStackFluidToItemStackMachine<TileEntityHydraulicExtractor, MekanismTileContainer<TileEntityHydraulicExtractor>>::new);
        ClientRegistrationUtil.registerElectricScreen(event, MekUtMachines.MINERAL_EXTRACTOR.getContainer());
        ClientRegistrationUtil.registerScreen(event, MekUtMachines.SQUEEZER.getContainer(),
                GuiItemStackToFluidMachine<TileEntitySqueezer,MekanismTileContainer<TileEntitySqueezer>>::new);
        ClientRegistrationUtil.registerScreen(event, MekUtMachines.SUBMATERIAL_CONVERTER.getContainer(),
                GuiSubMaterialConverter::new);
    }
}
