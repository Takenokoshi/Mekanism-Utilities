package takenokoshi.mekut.client.recipe_viewer.jei;

import mekanism.client.gui.element.bar.GuiBar;
import mekanism.client.gui.element.bar.GuiEmptyBar;
import mekanism.client.gui.element.bar.GuiVerticalPowerBar;
import mekanism.client.gui.element.progress.ProgressType;
import mekanism.client.gui.element.slot.GuiSlot;
import mekanism.client.gui.element.slot.SlotType;
import mekanism.client.recipe_viewer.RecipeViewerUtils;
import mekanism.client.recipe_viewer.jei.HolderRecipeCategory;
import mekanism.client.recipe_viewer.type.IRecipeViewerRecipeType;
import mekanism.common.inventory.container.slot.SlotOverlay;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import net.minecraft.world.item.crafting.RecipeHolder;
import takenokoshi.mekut.api.recipes.RefiningRecipe;

class RefiningRecipeCategory extends HolderRecipeCategory<RefiningRecipe> {

    private final GuiSlot itemInput, catalyst, output;
    private final GuiBar<?> firstChemicalInput, secondChemicalInput;

    RefiningRecipeCategory(IGuiHelper helper, IRecipeViewerRecipeType<RefiningRecipe> recipeType) {
        super(helper, recipeType);
        itemInput = addSlot(SlotType.INPUT, 51, 43);
        catalyst = addSlot(SlotType.EXTRA, 23, 35);
        firstChemicalInput = addElement(new GuiEmptyBar(this, 7, 15, 4, 52));
        secondChemicalInput = addElement(new GuiEmptyBar(this, 13, 15, 4, 52));
        addSlot(SlotType.POWER, 143, 35).with(SlotOverlay.POWER);
        addElement(new GuiVerticalPowerBar(this, RecipeViewerUtils.FULL_BAR, 164, 15));
        addSimpleProgress(ProgressType.RIGHT, 72, 47);
        output = addSlot(SlotType.OUTPUT, 109, 43);
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, RecipeHolder<RefiningRecipe> recipeHolder,
            IFocusGroup focusGroup) {
        RefiningRecipe recipe = recipeHolder.value();
        initItem(builder, RecipeIngredientRole.INPUT, itemInput, recipe.getItemInput().getRepresentations());
        initItem(builder, RecipeIngredientRole.CATALYST, catalyst, recipe.getCatalyst().getRepresentations());
        initChemical(builder, RecipeIngredientRole.INPUT, firstChemicalInput,
                recipe.getFirstChemicalInput().getRepresentations());
        initChemical(builder, RecipeIngredientRole.INPUT, secondChemicalInput,
                recipe.getSecondChemicalInput().getRepresentations());
        initItem(builder, RecipeIngredientRole.OUTPUT, output, recipe.getOutputDefinition());
    }

}
