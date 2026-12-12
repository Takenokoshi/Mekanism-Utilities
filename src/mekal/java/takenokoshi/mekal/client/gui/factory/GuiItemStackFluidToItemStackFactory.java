package takenokoshi.mekal.client.gui.factory;

import org.jetbrains.annotations.NotNull;

import mekanism.api.recipes.cache.CachedRecipe.OperationTracker.RecipeError;
import mekanism.client.SpecialColors;
import mekanism.client.gui.GuiConfigurableTile;
import mekanism.client.gui.element.GuiDownArrow;
import mekanism.client.gui.element.GuiDumpButton;
import mekanism.client.gui.element.GuiSideHolder;
import mekanism.client.gui.element.bar.GuiFluidBar;
import mekanism.client.gui.element.bar.GuiVerticalPowerBar;
import mekanism.client.gui.element.progress.GuiProgress;
import mekanism.client.gui.element.progress.ProgressType;
import mekanism.client.gui.element.tab.GuiEnergyTab;
import mekanism.common.inventory.warning.WarningTracker.WarningType;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import takenokoshi.mekal.client.gui.tab.GuiMekALFactorySortingTab;
import takenokoshi.mekal.common.inventory.container.MekALDynamicSizedContainer;
import takenokoshi.mekal.common.tile.factory.TileEntityItemStackFluidToItemStackFactory;

public class GuiItemStackFluidToItemStackFactory<TILE extends TileEntityItemStackFluidToItemStackFactory, CONTAINER extends MekALDynamicSizedContainer<TILE>>
        extends GuiConfigurableTile<TILE, CONTAINER> {

    public GuiItemStackFluidToItemStackFactory(CONTAINER container, Inventory inv, Component title) {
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
        addRenderableWidget(
                GuiSideHolder.create(this, imageWidth, 46, 57, false, true, SpecialColors.TAB_CHEMICAL_WASHER));
        super.addGuiElements();
        addRenderableWidget(new GuiDownArrow(this, imageWidth + 8, 70));
        addRenderableWidget(new GuiMekALFactorySortingTab<>(this, tile));
        addRenderableWidget(new GuiVerticalPowerBar(this, tile.getEnergyContainer(), imageWidth - 12, 16, 63));
        addRenderableWidget(new GuiEnergyTab(this, tile.getEnergyContainer(), tile::getLastUsage));
        addRenderableWidget(new GuiFluidBar(this,
                GuiFluidBar.getProvider(tile.getFluidTank(), tile.getFluidTanks(null)),
                7, 76, imageWidth - 38, 4, true));
        for (int i = 0; i < tile.processes; i++) {
            int index = i;
            addRenderableWidget(new GuiProgress(() -> tile.getScaledProgress(1, index),
                    ProgressType.DOWN, this, tile.getXpos(index) + 4, 33))
                    .recipeViewerCategory(tile)
                    .warning(WarningType.INPUT_DOESNT_PRODUCE_OUTPUT,
                            tile.getWarningCheck(RecipeError.INPUT_DOESNT_PRODUCE_OUTPUT, i));
        }
        addRenderableWidget(new GuiDumpButton<>(this, tile, imageWidth - 28, 82));
    }

    @Override
    protected void drawForegroundText(@NotNull GuiGraphics guiGraphics, int mouseX, int mouseY) {
        renderTitleText(guiGraphics);
        renderInventoryText(guiGraphics, getXSize());
        super.drawForegroundText(guiGraphics, mouseX, mouseY);
    }

}
