package takenokoshi.mekut.client.gui.beam;

import java.util.ArrayList;
import java.util.List;

import org.jetbrains.annotations.NotNull;

import mekanism.api.text.ILangEntry;
import mekanism.client.gui.GuiConfigurableTile;
import mekanism.client.gui.element.GuiElement;
import mekanism.client.gui.element.GuiInnerScreen;
import mekanism.client.gui.element.bar.GuiHorizontalPowerBar;
import mekanism.client.gui.element.button.ToggleButton;
import mekanism.client.gui.element.gauge.GaugeType;
import mekanism.client.gui.element.gauge.GuiChemicalGauge;
import mekanism.client.gui.element.tab.GuiEnergyTab;
import mekanism.common.MekanismLang;
import mekanism.common.inventory.container.tile.MekanismTileContainer;
import mekanism.common.network.PacketUtils;
import mekanism.common.network.to_server.PacketGuiInteract;
import mekanism.common.network.to_server.PacketGuiInteract.GuiInteraction;
import mekanism.common.util.text.EnergyDisplay;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import takenokoshi.mekut.common.MekUtLang;
import takenokoshi.mekut.common.tile.beam.TileEntityProtonAccelerator;

public class GuiProtonAccelerator
        extends GuiConfigurableTile<TileEntityProtonAccelerator, MekanismTileContainer<TileEntityProtonAccelerator>> {

    private GuiElement energyBar;

    public GuiProtonAccelerator(MekanismTileContainer<TileEntityProtonAccelerator> container, Inventory inv,
            Component title) {
        super(container, inv, title);
        dynamicSlots = true;
    }

    @Override
    protected void addGuiElements() {
        super.addGuiElements();
        addRenderableWidget(new GuiChemicalGauge(tile::getInputTank, () -> tile.getChemicalTanks(null),
                GaugeType.STANDARD, this, 25, 13));
        addRenderableWidget(new GuiEnergyTab(this, this::getEnergyComponents));
        energyBar = addRenderableWidget(new GuiHorizontalPowerBar(this, tile.getEnergyContainer(), 115, 75));
        addRenderableWidget(new ToggleButton(this, 4, 4, tile::isBeamDirLeft,
                this::onToogleButtonClick))
                .setTooltip(MekUtLang.BEAMDIR_TOGGLE);
        addRenderableWidget(new GuiInnerScreen(this, 64, 13, 100, 58, this::getScreenTexts)).padding(3).clearSpacing();
    }

    private List<Component> getEnergyComponents() {
        List<Component> result = new ArrayList<>();
        result.add(MekanismLang.USING.translate(new Object[] { EnergyDisplay.of(tile.getEnergyUsed()) }));
        result.add(MekanismLang.NEEDED
                .translate(new Object[] { EnergyDisplay.of(tile.getEnergyContainer().getNeeded()) }));
        return result;
    }

    private boolean onToogleButtonClick(GuiElement element, double mouseX, double mouseY) {
        return PacketUtils.sendToServer(new PacketGuiInteract(GuiInteraction.NEXT_MODE, tile));
    }

    private List<Component> getScreenTexts(){
        List<Component> result = new ArrayList<>();
        result.add(MekUtLang.BEAM_POWER.translate(tile.getLastPower()));
        return result;
    }


    @Override
    protected void drawForegroundText(@NotNull GuiGraphics guiGraphics, int mouseX, int mouseY) {
        renderTitleText(guiGraphics);
        ILangEntry modeLang = tile.isBeamDirLeft() ? MekUtLang.BEAMDIR_LEFT : MekUtLang.BEAMDIR_RIGHT;
        drawScrollingString(guiGraphics, modeLang.translate(), 4, imageHeight - 92, TextAlignment.LEFT,
                titleTextColor(), energyBar.getRelativeX() - 4, 2, false);
        super.drawForegroundText(guiGraphics, mouseX, mouseY);
    }

}
