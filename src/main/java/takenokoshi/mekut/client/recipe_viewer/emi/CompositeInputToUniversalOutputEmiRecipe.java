package takenokoshi.mekut.client.recipe_viewer.emi;

import java.util.ArrayList;
import java.util.List;

import dev.emi.emi.api.widget.WidgetHolder;
import mekanism.api.chemical.ChemicalStack;
import mekanism.api.recipes.ingredients.ChemicalStackIngredient;
import mekanism.api.recipes.ingredients.FluidStackIngredient;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import mekanism.client.gui.element.gauge.GaugeType;
import mekanism.client.gui.element.gauge.GuiChemicalGauge;
import mekanism.client.gui.element.gauge.GuiFluidGauge;
import mekanism.client.gui.element.slot.SlotType;
import mekanism.client.recipe_viewer.emi.MekanismEmiRecipeCategory;
import mekanism.client.recipe_viewer.emi.recipe.MekanismEmiHolderRecipe;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.neoforged.neoforge.fluids.FluidStack;
import takenokoshi.mekut.api.recipes.CompositeInputToUniversalOutputRecipe;
import takenokoshi.mekut.api.recipes.outputs.UniversalOutput;

public class CompositeInputToUniversalOutputEmiRecipe
        extends MekanismEmiHolderRecipe<CompositeInputToUniversalOutputRecipe> {

    protected final int inputSlotColumns, inputSlotRows;
    protected int catalystIndex = -1;
    protected int fluidIndex = -1;
    protected int chemicalIndex = -1;

    protected int itemOutputIndex = -1;
    protected int fluidOutputIndex = -1;
    protected int chemicalOutputIndex = -1;

    public CompositeInputToUniversalOutputEmiRecipe(MekanismEmiRecipeCategory category,
            RecipeHolder<CompositeInputToUniversalOutputRecipe> recipeHolder,
            int inputSlotColumns, int inputSlotRows) {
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
        index = 0;
        List<ItemStack> itemOutputs = new ArrayList<>();
        List<FluidStack> fluidOutputs = new ArrayList<>();
        List<ChemicalStack> chemicalOutputs = new ArrayList<>();
        for (UniversalOutput output : recipe.getOutputDefinition()) {
            output.storeToLists(itemOutputs, fluidOutputs, chemicalOutputs);
        }
        if (!itemOutputs.isEmpty()) {
            itemOutputIndex = index;
            addItemOutputDefinition(itemOutputs);
            index++;
        }
        if (!fluidOutputs.isEmpty()) {
            fluidOutputIndex = index;
            addFluidOutputDefinition(fluidOutputs);
            index++;
        }
        if (!chemicalOutputs.isEmpty()) {
            chemicalOutputIndex = index;
            addChemicalOutputDefinition(chemicalOutputs);
        }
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
        if (itemOutputIndex == -1) {
            addSlot(widgetHolder, SlotType.OUTPUT, 18 * this.inputSlotColumns + 89, 9 * this.inputSlotRows + 8);
        } else {
            addSlot(widgetHolder, SlotType.OUTPUT, 18 * this.inputSlotColumns + 89, 9 * this.inputSlotRows + 8,
                    output(itemOutputIndex));
        }
        if (fluidOutputIndex == -1) {
            addElement(widgetHolder, GuiFluidGauge.getDummy(GaugeType.SMALL_MED, this,
                    this.inputSlotColumns * 18 + 108,
                    22 + Math.max(0, this.inputSlotRows * 18 - 54)));
        } else {
            initTank(widgetHolder, GuiFluidGauge.getDummy(GaugeType.SMALL_MED, this,
                    this.inputSlotColumns * 18 + 108,
                    22 + Math.max(0, this.inputSlotRows * 18 - 54)), output(fluidOutputIndex));
        }
        if (chemicalOutputIndex == -1) {
            addElement(widgetHolder, GuiChemicalGauge.getDummy(GaugeType.SMALL_MED, this,
                    this.inputSlotColumns * 18 + 128,
                    22 + Math.max(0, this.inputSlotRows * 18 - 54)));
        } else {
            initTank(widgetHolder, GuiChemicalGauge.getDummy(GaugeType.SMALL_MED, this,
                    this.inputSlotColumns * 18 + 128,
                    22 + Math.max(0, this.inputSlotRows * 18 - 54)), output(chemicalOutputIndex));
        }
    }

}
