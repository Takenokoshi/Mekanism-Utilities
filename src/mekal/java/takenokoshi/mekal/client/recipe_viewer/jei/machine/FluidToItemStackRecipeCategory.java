package takenokoshi.mekal.client.recipe_viewer.jei.machine;

import mekanism.client.gui.element.gauge.GaugeType;
import mekanism.client.gui.element.gauge.GuiFluidGauge;
import mekanism.client.gui.element.gauge.GuiGauge;
import mekanism.client.gui.element.progress.ProgressType;
import mekanism.client.gui.element.slot.GuiSlot;
import mekanism.client.gui.element.slot.SlotType;
import mekanism.client.recipe_viewer.jei.HolderRecipeCategory;
import mekanism.client.recipe_viewer.type.IRecipeViewerRecipeType;
import mekanism.common.tile.component.config.DataType;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import net.minecraft.world.item.crafting.RecipeHolder;
import takenokoshi.mekal.api.recipes.FluidToItemStackRecipe;

public class FluidToItemStackRecipeCategory extends HolderRecipeCategory<FluidToItemStackRecipe> {

    private final GuiGauge<?> inputFluid;
    private final GuiSlot outputItem;

    public FluidToItemStackRecipeCategory(IGuiHelper helper,
            IRecipeViewerRecipeType<FluidToItemStackRecipe> recipeType) {
        super(helper, recipeType);
        inputFluid = addElement(GuiFluidGauge.getDummy(GaugeType.STANDARD.with(DataType.INPUT), this, 25, 13));
        outputItem = this.addSlot(SlotType.OUTPUT, 132, 36);
        addSimpleProgress(ProgressType.LARGE_RIGHT, 64, 40);
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, RecipeHolder<FluidToItemStackRecipe> recipeHolder,
            IFocusGroup focusGroup) {
        FluidToItemStackRecipe recipe = recipeHolder.value();
        initFluid(builder, RecipeIngredientRole.INPUT, inputFluid, recipe.getInput().getRepresentations());
        initItem(builder, RecipeIngredientRole.OUTPUT, outputItem, recipe.getOutputDefinition());
    }

}
