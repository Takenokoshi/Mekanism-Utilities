package takenokoshi.mekal.client.gui.factory;

import org.jetbrains.annotations.NotNull;

import mekanism.api.recipes.cache.CachedRecipe.OperationTracker.RecipeError;
import mekanism.client.gui.GuiConfigurableTile;
import mekanism.client.gui.element.bar.GuiVerticalPowerBar;
import mekanism.client.gui.element.gauge.GaugeType;
import mekanism.client.gui.element.gauge.GuiFluidGauge;
import mekanism.client.gui.element.progress.GuiProgress;
import mekanism.client.gui.element.progress.ProgressType;
import mekanism.client.gui.element.tab.GuiEnergyTab;
import mekanism.common.inventory.warning.WarningTracker.WarningType;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import takenokoshi.mekal.client.gui.tab.GuiMekALFactorySortingTab;
import takenokoshi.mekal.common.inventory.container.MekALDynamicSizedContainer;
import takenokoshi.mekal.common.tile.factory.TileEntityFluidToItemStackFactory;

public class GuiFluidToItemStackFactory<TILE extends TileEntityFluidToItemStackFactory, CONTAINER extends MekALDynamicSizedContainer<TILE>>
        extends GuiConfigurableTile<TILE, CONTAINER> {

    public GuiFluidToItemStackFactory(CONTAINER container, Inventory inv, Component title) {
        super(container, inv, title);
        titleLabelY = 4;
        dynamicSlots = true;
        imageWidth += tile.getExtraWidth();
        inventoryLabelX += tile.getExtraWidth() / 2;
        imageHeight += tile.getExtraHeight();
        inventoryLabelY += tile.getExtraHeight() + 2;
    }

    @Override
    protected void addGuiElements() {
        super.addGuiElements();
        addRenderableWidget(new GuiMekALFactorySortingTab<>(this, tile));
        addRenderableWidget(new GuiVerticalPowerBar(this, tile.getEnergyContainer(), imageWidth - 12, 16, 62));
        addRenderableWidget(new GuiEnergyTab(this, tile.getEnergyContainer(), tile::getLastUsage));
        for (int i = 0; i < tile.processes; i++) {
            int index = i;
            addRenderableWidget(new GuiFluidGauge(() -> tile.getInputTank(index), () -> tile.getFluidTanks(null),
                    GaugeType.SMALL, this, tile.getXpos(index) - 1, 12))
                    .warning(WarningType.NO_MATCHING_RECIPE, tile.getWarningCheck(RecipeError.NOT_ENOUGH_INPUT, index));
            addRenderableWidget(new GuiProgress(() -> tile.getScaledProgress(1, index),
                    ProgressType.DOWN, this, tile.getXpos(index) + 4, 43))
                    .recipeViewerCategory(tile)
                    .warning(WarningType.INPUT_DOESNT_PRODUCE_OUTPUT,
                            tile.getWarningCheck(RecipeError.INPUT_DOESNT_PRODUCE_OUTPUT, index));
        }
    }

    @Override
    protected void drawForegroundText(@NotNull GuiGraphics guiGraphics, int mouseX, int mouseY) {
        renderTitleText(guiGraphics);
        renderInventoryText(guiGraphics, getXSize());
        super.drawForegroundText(guiGraphics, mouseX, mouseY);
    }

}
