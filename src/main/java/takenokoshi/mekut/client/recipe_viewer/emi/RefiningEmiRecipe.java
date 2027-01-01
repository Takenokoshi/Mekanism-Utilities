package takenokoshi.mekut.client.recipe_viewer.emi;

import dev.emi.emi.api.widget.WidgetHolder;
import mekanism.client.gui.element.bar.GuiEmptyBar;
import mekanism.client.gui.element.bar.GuiVerticalPowerBar;
import mekanism.client.gui.element.progress.ProgressType;
import mekanism.client.gui.element.slot.SlotType;
import mekanism.client.recipe_viewer.RecipeViewerUtils;
import mekanism.client.recipe_viewer.emi.MekanismEmiRecipeCategory;
import mekanism.client.recipe_viewer.emi.recipe.MekanismEmiHolderRecipe;
import mekanism.common.inventory.container.slot.SlotOverlay;
import net.minecraft.world.item.crafting.RecipeHolder;
import takenokoshi.mekut.api.recipes.RefiningRecipe;

class RefiningEmiRecipe extends MekanismEmiHolderRecipe<RefiningRecipe> {

    public RefiningEmiRecipe(MekanismEmiRecipeCategory category, RecipeHolder<RefiningRecipe> recipeHolder) {
        super(category, recipeHolder);
        addInputDefinition(recipe.getItemInput());
        addInputDefinition(recipe.getFirstChemicalInput());
        addInputDefinition(recipe.getSecondChemicalInput());
        getCatalysts().add(ingredient(recipe.getCatalyst()));
        addItemOutputDefinition(recipe.getOutputDefinition());
    }

    @Override
    public void addWidgets(WidgetHolder widgetHolder) {
        addSlot(widgetHolder, SlotType.INPUT, 51, 43, input(0));
        addSlot(widgetHolder, SlotType.EXTRA, 23, 35, catalyst(0));
        initTank(widgetHolder, new GuiEmptyBar(this, 7, 15, 4, 52), input(1));
        initTank(widgetHolder, new GuiEmptyBar(this, 13, 15, 4, 52), input(2));
        addSlot(widgetHolder, SlotType.OUTPUT, 109, 43, output(0));

        addSlot(widgetHolder, SlotType.POWER, 143, 35).with(SlotOverlay.POWER);
        addElement(widgetHolder, new GuiVerticalPowerBar(this, RecipeViewerUtils.FULL_BAR, 164, 15));
        addSimpleProgress(widgetHolder, ProgressType.RIGHT, 72, 47, 200);
    }

}
