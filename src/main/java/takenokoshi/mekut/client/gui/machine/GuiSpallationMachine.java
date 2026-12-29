package takenokoshi.mekut.client.gui.machine;

import java.util.List;

import org.jetbrains.annotations.NotNull;

import mekanism.api.recipes.cache.CachedRecipe.OperationTracker.RecipeError;
import mekanism.client.gui.GuiConfigurableTile;
import mekanism.client.gui.element.GuiInnerScreen;
import mekanism.client.gui.element.bar.GuiChemicalBar;
import mekanism.client.gui.element.bar.GuiHorizontalPowerBar;
import mekanism.client.gui.element.gauge.GaugeType;
import mekanism.client.gui.element.gauge.GuiChemicalGauge;
import mekanism.client.gui.element.progress.GuiProgress;
import mekanism.client.gui.element.progress.ProgressType;
import mekanism.client.gui.element.tab.GuiEnergyTab;
import mekanism.common.inventory.warning.WarningTracker.WarningType;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import takenokoshi.mekal.common.inventory.container.MekALDynamicSizedContainer;
import takenokoshi.mekut.common.MekUtLang;
import takenokoshi.mekut.common.tile.machine.TileEntitySpallationMachine;

public class GuiSpallationMachine
        extends
        GuiConfigurableTile<TileEntitySpallationMachine, MekALDynamicSizedContainer<TileEntitySpallationMachine>> {

    public GuiSpallationMachine(MekALDynamicSizedContainer<TileEntitySpallationMachine> container, Inventory inv,
            Component title) {
        super(container, inv, title);
        dynamicSlots = true;
        dynamicSlots = true;
        titleLabelY = 4;
        imageWidth += tile.getExtraWidth();
        inventoryLabelX += tile.getExtraWidth() / 2;
        imageHeight += tile.getExtraHeight();
        inventoryLabelY += tile.getExtraHeight() + 2;
    }

    @Override
    protected void addGuiElements() {
        super.addGuiElements();
        addRenderableWidget(new GuiChemicalGauge(tile::getInputTank, () -> tile.getChemicalTanks(null),
                GaugeType.STANDARD, this, 135, 13));
        for (int i = 0; i < 9; i++) {
            addRenderableWidget(new GuiChemicalBar(this,
                    GuiChemicalBar.getProvider(tile.getOutputTanks().get(i), tile.getChemicalTanks(null)),
                    196 + 18 * (i % 3), 17 + 18 * (i / 3), 16, 16, false));
        }
        addRenderableWidget(new GuiProgress(tile::getActive, ProgressType.RIGHT, this, 160, 39))
                .recipeViewerCategory(tile);
        addRenderableWidget(new GuiHorizontalPowerBar(this, tile.getEnergyContainer(), 195, 75))
                .warning(WarningType.NOT_ENOUGH_ENERGY,
                        tile.getWarningCheck(RecipeError.NOT_ENOUGH_ENERGY))
                .warning(WarningType.NOT_ENOUGH_ENERGY_REDUCED_RATE,
                        tile.getWarningCheck(RecipeError.NOT_ENOUGH_ENERGY_REDUCED_RATE));
        addRenderableWidget(new GuiEnergyTab(this, tile.getEnergyContainer(), tile::getEnergyUsed));
        addRenderableWidget(new GuiInnerScreen(this, 4, 13, 128, 60, this::getInnerScreenTexts))
                .padding(3)
                .clearSpacing();
    }

    @Override
    protected void drawForegroundText(@NotNull GuiGraphics guiGraphics, int mouseX, int mouseY) {
        renderTitleText(guiGraphics);
        renderInventoryText(guiGraphics);
        super.drawForegroundText(guiGraphics, mouseX, mouseY);
    }

    private List<Component> getInnerScreenTexts() {
        return List.of(new Component[] {
                MekUtLang.BEAM_PROTON.translate(),
                MekUtLang.BEAM_POWER.translate(tile.getUsingProtonThisTick()),
                MekUtLang.BEAM_NEUTRON.translate(),
                MekUtLang.BEAM_POWER.translate(tile.getFiredNeutronThisTick()),
        });
    }

}
