package takenokoshi.mekut.client.gui.factory;

import mekanism.client.gui.element.bar.GuiChemicalBar;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import takenokoshi.mekal.client.gui.factory.GuiMekALFactory;
import takenokoshi.mekal.common.inventory.container.MekALDynamicSizedContainer;
import takenokoshi.mekut.common.tile.factory.TileEntityRefiningFactory;

public class GuiRefiningFactory
        extends GuiMekALFactory<TileEntityRefiningFactory, MekALDynamicSizedContainer<TileEntityRefiningFactory>> {

    public GuiRefiningFactory(MekALDynamicSizedContainer<TileEntityRefiningFactory> container, Inventory inv,
            Component title) {
        super(container, inv, title);
    }

    @Override
    protected void addGuiElements() {
        super.addGuiElements();
        addRenderableWidget(new GuiChemicalBar(this,
                GuiChemicalBar.getProvider(tile.getFirstChemicalTank(), tile.getChemicalTanks(null)),
                7, 76, imageWidth - 38, 4, true));
        addRenderableWidget(new GuiChemicalBar(this,
                GuiChemicalBar.getProvider(tile.getSecondChemicalTank(), tile.getChemicalTanks(null)),
                7, 84, imageWidth - 38, 4, true));
    }

}
