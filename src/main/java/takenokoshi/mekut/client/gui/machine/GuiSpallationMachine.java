package takenokoshi.mekut.client.gui.machine;

import org.jetbrains.annotations.NotNull;

import mekanism.client.gui.GuiConfigurableTile;
import mekanism.client.gui.element.bar.GuiChemicalBar;
import mekanism.client.gui.element.gauge.GaugeType;
import mekanism.client.gui.element.gauge.GuiChemicalGauge;
import mekanism.client.gui.element.progress.GuiProgress;
import mekanism.client.gui.element.progress.ProgressType;
import mekanism.common.inventory.container.tile.MekanismTileContainer;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import takenokoshi.mekut.common.tile.machine.TileEntitySpallationMachine;

public class GuiSpallationMachine
        extends GuiConfigurableTile<TileEntitySpallationMachine, MekanismTileContainer<TileEntitySpallationMachine>> {

    public GuiSpallationMachine(MekanismTileContainer<TileEntitySpallationMachine> container, Inventory inv,
            Component title) {
        super(container, inv, title);
        dynamicSlots = true;
    }

    @Override
    protected void addGuiElements() {
        super.addGuiElements();
        addRenderableWidget(new GuiChemicalGauge(tile::getInputTank, () -> tile.getChemicalTanks(null),
                GaugeType.STANDARD, this, 55, 13));
        for (int i = 0; i < 9; i++) {
            addRenderableWidget(new GuiChemicalBar(this,
                    GuiChemicalBar.getProvider(tile.getOutputTanks().get(i), tile.getChemicalTanks(null)),
                    116 + 18 * (i % 3), 17 + 18 * (i / 3), 16, 16, false));
        }
        addRenderableWidget(new GuiProgress(tile::getActive, ProgressType.RIGHT, this, 80, 39));
    }

    @Override
    protected void drawForegroundText(@NotNull GuiGraphics guiGraphics, int mouseX, int mouseY) {
        renderTitleText(guiGraphics);
        renderInventoryText(guiGraphics);
        super.drawForegroundText(guiGraphics, mouseX, mouseY);
    }

}
