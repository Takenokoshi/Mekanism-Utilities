package takenokoshi.mekal.client.gui.factory;

import mekanism.client.SpecialColors;
import mekanism.client.gui.element.GuiDownArrow;
import mekanism.client.gui.element.GuiDumpButton;
import mekanism.client.gui.element.GuiSideHolder;
import mekanism.client.gui.element.bar.GuiFluidBar;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import takenokoshi.mekal.common.inventory.container.MekALDynamicSizedContainer;
import takenokoshi.mekal.common.tile.factory.TileEntityItemStackFluidToItemStackFactory;

public class GuiItemStackFluidToItemStackFactory<TILE extends TileEntityItemStackFluidToItemStackFactory, CONTAINER extends MekALDynamicSizedContainer<TILE>>
        extends GuiMekALFactory<TILE, CONTAINER> {

    public GuiItemStackFluidToItemStackFactory(CONTAINER container, Inventory inv, Component title) {
        super(container, inv, title);
    }

    @Override
    protected void addGuiElements() {
        addRenderableWidget(
                GuiSideHolder.create(this, imageWidth, 66, 57, false, true, SpecialColors.TAB_CHEMICAL_WASHER));
        super.addGuiElements();
        addRenderableWidget(new GuiDownArrow(this, imageWidth + 8, 90));
        addRenderableWidget(new GuiFluidBar(this,
                GuiFluidBar.getProvider(tile.getFluidTank(), tile.getFluidTanks(null)),
                7, 76, imageWidth - 38, 4, true));
        addRenderableWidget(new GuiDumpButton<>(this, tile, imageWidth - 28, 82));
    }

}
