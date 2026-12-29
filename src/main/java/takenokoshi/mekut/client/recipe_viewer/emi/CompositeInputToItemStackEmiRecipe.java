package takenokoshi.mekut.client.recipe_viewer.emi;

import dev.emi.emi.api.widget.WidgetHolder;
import mekanism.api.recipes.ingredients.ChemicalStackIngredient;
import mekanism.api.recipes.ingredients.FluidStackIngredient;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import mekanism.client.gui.element.bar.GuiVerticalPowerBar;
import mekanism.client.gui.element.gauge.GaugeType;
import mekanism.client.gui.element.gauge.GuiChemicalGauge;
import mekanism.client.gui.element.gauge.GuiFluidGauge;
import mekanism.client.gui.element.progress.ProgressType;
import mekanism.client.gui.element.slot.SlotType;
import mekanism.client.recipe_viewer.RecipeViewerUtils;
import mekanism.client.recipe_viewer.emi.MekanismEmiRecipeCategory;
import mekanism.client.recipe_viewer.emi.recipe.MekanismEmiHolderRecipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import takenokoshi.mekut.api.recipes.CompositeInputToItemStackRecipe;
import takenokoshi.mekut.common.tile.machine.TileEntityCompositeInputToItemStackMachine;

public class CompositeInputToItemStackEmiRecipe extends MekanismEmiHolderRecipe<CompositeInputToItemStackRecipe> {

    protected final int inputSlotColumns, inputSlotRows;
    protected int catalystIndex = -1;
    protected int fluidIndex = -1;
    protected int chemicalIndex = -1;

    public CompositeInputToItemStackEmiRecipe(MekanismEmiRecipeCategory category,
            RecipeHolder<CompositeInputToItemStackRecipe> recipeHolder,
            int inputSlotColumns,
            int inputSlotRows) {
        super(category, recipeHolder);
        this.inputSlotColumns = inputSlotColumns;
        this.inputSlotRows = inputSlotRows;
        int index = 0;
        for (ItemStackIngredient itemInput : recipe.getItemInputs()) {
            addInputDefinition(itemInput);
            index++;
        }
        ItemStackIngredient catalyst = recipe.getCatalyst();
        if (catalyst != null) {
            getCatalysts().add(ingredient(catalyst));
            catalystIndex = 0;
        }
        FluidStackIngredient fluidInput = recipe.getFluidInput();
        if (fluidInput != null) {
            addInputDefinition(fluidInput);
            fluidIndex = index;
            index++;
        }
        ChemicalStackIngredient chemicalInput = recipe.getChemicalInput();
        if (chemicalInput != null) {
            addInputDefinition(chemicalInput);
            chemicalIndex = index;
        }
        addItemOutputDefinition(recipe.getOutputDefinition());
    }

    @Override
    public void addWidgets(WidgetHolder widgetHolder) {
        int recipeInputSize = recipe.getItemInputs().size();
        for (int y = 0; y < inputSlotRows; y++) {
            for (int x = 0; x < inputSlotColumns; x++) {
                int i = y * inputSlotColumns + x;
                if (recipeInputSize > i) {
                    addSlot(widgetHolder, SlotType.INPUT, 18 * x + 45, 18 * y + 17, input(i));
                } else {
                    addSlot(widgetHolder, SlotType.INPUT, 18 * x + 45, 18 * y + 17);
                }
            }
        }
        if (catalystIndex == -1) {
            addSlot(widgetHolder, SlotType.EXTRA, 5, 17);
        } else {
            addSlot(widgetHolder, SlotType.EXTRA, 5, 17, catalyst(0));
        }
        if (fluidIndex == -1) {
            addElement(widgetHolder, GuiFluidGauge.getDummy(GaugeType.SMALL, this, 4,
                    40 + Math.max(0, this.inputSlotRows * 18 - 54)));
        } else {
            initTank(widgetHolder, GuiFluidGauge.getDummy(GaugeType.SMALL, this, 4,
                    40 + Math.max(0, this.inputSlotRows * 18 - 54)), input(fluidIndex));
        }
        if (chemicalIndex == -1) {
            addElement(widgetHolder, GuiChemicalGauge.getDummy(GaugeType.SMALL, this, 24,
                    40 + Math.max(0, this.inputSlotRows * 18 - 54)));
        } else {
            initTank(widgetHolder, GuiChemicalGauge.getDummy(GaugeType.SMALL, this, 24,
                    40 + Math.max(0, this.inputSlotRows * 18 - 54)), input(chemicalIndex));
        }
        addSlot(widgetHolder, SlotType.OUTPUT, 18 * this.inputSlotColumns + 89, 9 * this.inputSlotRows + 8, output(0));
        addSlot(widgetHolder, SlotType.POWER, 25, 17);
        addSimpleProgress(widgetHolder, ProgressType.RIGHT, this.inputSlotColumns * 18 + 49,
                this.inputSlotRows * 9 + 11, TileEntityCompositeInputToItemStackMachine.BASE_TICKS_REQUIRED);
        addElement(widgetHolder, new GuiVerticalPowerBar(this, RecipeViewerUtils.FULL_BAR,
                169 + Math.max(0, this.inputSlotColumns * 18 - 55), 21));
    }

}
