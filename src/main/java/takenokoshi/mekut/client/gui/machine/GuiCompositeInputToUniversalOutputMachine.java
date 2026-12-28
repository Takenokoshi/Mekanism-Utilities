package takenokoshi.mekut.client.gui.machine;

import org.jetbrains.annotations.NotNull;

import mekanism.api.recipes.cache.CachedRecipe.OperationTracker.RecipeError;
import mekanism.client.gui.GuiConfigurableTile;
import mekanism.client.gui.element.bar.GuiVerticalPowerBar;
import mekanism.client.gui.element.gauge.GaugeType;
import mekanism.client.gui.element.gauge.GuiChemicalGauge;
import mekanism.client.gui.element.gauge.GuiFluidGauge;
import mekanism.client.gui.element.progress.GuiProgress;
import mekanism.client.gui.element.progress.ProgressType;
import mekanism.client.gui.element.tab.GuiEnergyTab;
import mekanism.common.inventory.warning.WarningTracker.WarningType;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import takenokoshi.mekal.api.recipes.cache.MekALRecipeErrors;
import takenokoshi.mekal.common.inventory.container.MekALDynamicSizedContainer;
import takenokoshi.mekut.common.tile.machine.TileEntityCompositeInputToUniversalOutputMachine;

public class GuiCompositeInputToUniversalOutputMachine<TILE extends TileEntityCompositeInputToUniversalOutputMachine, CONTINER extends MekALDynamicSizedContainer<TILE>>
        extends GuiConfigurableTile<TILE, CONTINER> {

    public GuiCompositeInputToUniversalOutputMachine(CONTINER container, Inventory inv, Component title) {
        super(container, inv, title);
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
        addRenderableWidget(new GuiEnergyTab(this, tile.getEnergyContainer(), tile::getEnergyUsed));
        addRenderableWidget(new GuiFluidGauge(tile::getInputFluidTank, () -> tile.getFluidTanks(null),
                GaugeType.SMALL, this, 4, 40 + tile.getExtraHeight()))
                .warning(WarningType.NO_MATCHING_RECIPE,
                        tile.getWarningCheck(MekALRecipeErrors.NOT_ENOUGH_FLUID_INPUT));
        addRenderableWidget(new GuiChemicalGauge(tile::getInputChemicalTank, () -> tile.getChemicalTanks(null),
                GaugeType.SMALL, this, 24, 40 + tile.getExtraHeight()))
                .warning(WarningType.NO_MATCHING_RECIPE,
                        tile.getWarningCheck(MekALRecipeErrors.NOT_ENOUGH_CHEMICAL_INPUT));
        addRenderableWidget(new GuiVerticalPowerBar(this, tile.getEnergyContainer(), imageWidth - 9, 21))
                .warning(WarningType.NOT_ENOUGH_ENERGY,
                        tile.getWarningCheck(RecipeError.NOT_ENOUGH_ENERGY));
        addRenderableWidget(new GuiProgress(tile::getScaledProgress, ProgressType.RIGHT, this,
                tile.getInputSlotColumns() * 18 + 49, tile.getInputSlotRows() * 9 + 11))
                .recipeViewerCategory(tile)
                .warning(WarningType.INPUT_DOESNT_PRODUCE_OUTPUT,
                        tile.getWarningCheck(RecipeError.INPUT_DOESNT_PRODUCE_OUTPUT));

        addRenderableWidget(new GuiFluidGauge(tile::getOutputFluidTank, () -> tile.getFluidTanks(null),
                GaugeType.SMALL_MED, this, tile.getInputSlotColumns() * 18 + 108, 22 + tile.getExtraHeight()));
        addRenderableWidget(new GuiChemicalGauge(tile::getOutputChemicalTank, () -> tile.getChemicalTanks(null),
                GaugeType.SMALL_MED, this, tile.getInputSlotColumns() * 18 + 128, 22 + tile.getExtraHeight()));
    }

    @Override
    protected void drawForegroundText(@NotNull GuiGraphics guiGraphics, int mouseX, int mouseY) {
        renderTitleText(guiGraphics);
        renderInventoryText(guiGraphics);
        super.drawForegroundText(guiGraphics, mouseX, mouseY);
    }

}
