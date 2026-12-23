package takenokoshi.mekal.client.recipe_viewer.emi.recipe;

import dev.emi.emi.api.widget.WidgetHolder;
import mekanism.client.gui.element.gauge.GaugeType;
import mekanism.client.gui.element.gauge.GuiChemicalGauge;
import mekanism.client.gui.element.progress.ProgressType;
import mekanism.client.gui.element.slot.SlotType;
import mekanism.client.recipe_viewer.emi.MekanismEmiRecipeCategory;
import mekanism.client.recipe_viewer.emi.recipe.MekanismEmiHolderRecipe;
import mekanism.common.inventory.container.slot.SlotOverlay;
import mekanism.common.tile.component.config.DataType;
import net.minecraft.world.item.crafting.RecipeHolder;
import takenokoshi.mekal.api.recipes.ChemicalToDoubleChemicalRecipe;
import takenokoshi.mekal.api.recipes.outputs.DoubleChemicalRecipeOutput;

public class ChemicalToDoubleChemicalEmiRecipe extends MekanismEmiHolderRecipe<ChemicalToDoubleChemicalRecipe> {

    public ChemicalToDoubleChemicalEmiRecipe(MekanismEmiRecipeCategory category,
            RecipeHolder<ChemicalToDoubleChemicalRecipe> recipeHolder) {
        super(category, recipeHolder);
        addInputDefinition(recipe.getInput());
        addChemicalOutputDefinition(
                recipe.getOutputDefinition().stream().map(DoubleChemicalRecipeOutput::main).toList());
        addChemicalOutputDefinition(
                recipe.getOutputDefinition().stream().map(DoubleChemicalRecipeOutput::secondary).toList());
    }

    @Override
    public void addWidgets(WidgetHolder widgetHolder) {
        initTank(widgetHolder, GuiChemicalGauge.getDummy(GaugeType.STANDARD.with(DataType.INPUT), this, 7, 13),
                input(0));
        initTank(widgetHolder, GuiChemicalGauge.getDummy(GaugeType.STANDARD.with(DataType.OUTPUT_1), this, 110, 13),
                output(0));
        initTank(widgetHolder, GuiChemicalGauge.getDummy(GaugeType.STANDARD.with(DataType.OUTPUT_2), this, 131, 13),
                output(1));
        addSlot(widgetHolder, SlotType.POWER, 152, 14).with(SlotOverlay.POWER);
        addSlot(widgetHolder, SlotType.INPUT, 28, 36).with(SlotOverlay.PLUS);
        addSlot(widgetHolder, SlotType.OUTPUT, 152, 36).with(SlotOverlay.MINUS);
        addSlot(widgetHolder, SlotType.OUTPUT_2, 152, 56).with(SlotOverlay.MINUS);
        addConstantProgress(widgetHolder, ProgressType.LARGE_RIGHT, 43, 39);
    }

}
