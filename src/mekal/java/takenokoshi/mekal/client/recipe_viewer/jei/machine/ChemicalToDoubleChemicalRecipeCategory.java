package takenokoshi.mekal.client.recipe_viewer.jei.machine;

import mekanism.client.gui.element.gauge.GaugeType;
import mekanism.client.gui.element.gauge.GuiChemicalGauge;
import mekanism.client.gui.element.gauge.GuiGauge;
import mekanism.client.gui.element.progress.ProgressType;
import mekanism.client.gui.element.slot.SlotType;
import mekanism.client.recipe_viewer.jei.HolderRecipeCategory;
import mekanism.client.recipe_viewer.type.IRecipeViewerRecipeType;
import mekanism.common.inventory.container.slot.SlotOverlay;
import mekanism.common.tile.component.config.DataType;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import net.minecraft.world.item.crafting.RecipeHolder;
import takenokoshi.mekal.api.recipes.ChemicalToDoubleChemicalRecipe;
import takenokoshi.mekal.api.recipes.outputs.DoubleChemicalRecipeOutput;

public class ChemicalToDoubleChemicalRecipeCategory extends HolderRecipeCategory<ChemicalToDoubleChemicalRecipe> {

    private final GuiGauge<?> input, mainOutput, secondaryOutput;

    public ChemicalToDoubleChemicalRecipeCategory(IGuiHelper helper,
            IRecipeViewerRecipeType<ChemicalToDoubleChemicalRecipe> recipeType) {
        super(helper, recipeType);
        input = addElement(GuiChemicalGauge.getDummy(
                GaugeType.STANDARD.with(DataType.INPUT), this, 7, 13));
        mainOutput = addElement(GuiChemicalGauge.getDummy(
                GaugeType.STANDARD.with(DataType.OUTPUT_1), this, 110, 13));
        secondaryOutput = addElement(GuiChemicalGauge.getDummy(
                GaugeType.STANDARD.with(DataType.OUTPUT_2), this, 131, 13));
        addSlot(SlotType.POWER, 152, 14).with(SlotOverlay.POWER);
        addSlot(SlotType.INPUT, 28, 36).with(SlotOverlay.PLUS);
        addSlot(SlotType.OUTPUT, 152, 36).with(SlotOverlay.MINUS);
        addSlot(SlotType.OUTPUT_2, 152, 56).with(SlotOverlay.MINUS);
        addConstantProgress(ProgressType.LARGE_RIGHT, 43, 39);
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, RecipeHolder<ChemicalToDoubleChemicalRecipe> recipeHolder,
            IFocusGroup focusGroup) {
        ChemicalToDoubleChemicalRecipe recipe = recipeHolder.value();
        initChemical(builder, RecipeIngredientRole.INPUT, input, recipe.getInput().getRepresentations());
        initChemical(builder, RecipeIngredientRole.OUTPUT, mainOutput,
                recipe.getOutputDefinition().stream().map(DoubleChemicalRecipeOutput::main).toList());
        initChemical(builder, RecipeIngredientRole.OUTPUT, secondaryOutput,
                recipe.getOutputDefinition().stream().map(DoubleChemicalRecipeOutput::secondary).toList());
    }

}
