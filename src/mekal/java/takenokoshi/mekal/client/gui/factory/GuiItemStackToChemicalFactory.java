package takenokoshi.mekal.client.gui.factory;

import mekanism.api.recipes.cache.CachedRecipe.OperationTracker.RecipeError;
import mekanism.client.gui.element.gauge.GaugeType;
import mekanism.client.gui.element.gauge.GuiChemicalGauge;
import mekanism.common.inventory.warning.WarningTracker.WarningType;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import takenokoshi.mekal.common.inventory.container.MekALDynamicSizedContainer;
import takenokoshi.mekal.common.tile.factory.TileEntityItemStackToChemicalFactory;

public class GuiItemStackToChemicalFactory<TILE extends TileEntityItemStackToChemicalFactory, CONTAINER extends MekALDynamicSizedContainer<TILE>>
        extends GuiMekALFactory<TILE, CONTAINER> {

    public GuiItemStackToChemicalFactory(CONTAINER container, Inventory inv, Component title) {
        super(container, inv, title);
    }

    @Override
    protected void addGuiElements() {
        super.addGuiElements();
        for (int i = 0; i < tile.processes; i++) {
            int index = i;
            addRenderableWidget(new GuiChemicalGauge(() -> tile.getOutputTank(index), () -> tile.getChemicalTanks(null),
                    GaugeType.SMALL, this, tile.getXpos(index) - 1, 56))
                    .warning(WarningType.NO_SPACE_IN_OUTPUT,
                            tile.getWarningCheck(RecipeError.NOT_ENOUGH_OUTPUT_SPACE, index));
        }
    }

}
