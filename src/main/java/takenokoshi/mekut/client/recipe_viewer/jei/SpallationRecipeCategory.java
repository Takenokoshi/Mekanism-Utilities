package takenokoshi.mekut.client.recipe_viewer.jei;

import java.util.ArrayList;
import java.util.List;

import mekanism.api.chemical.ChemicalStack;
import mekanism.client.SpecialColors;
import mekanism.client.gui.element.GuiInnerScreen;
import mekanism.client.gui.element.bar.GuiBar;
import mekanism.client.gui.element.bar.GuiEmptyBar;
import mekanism.client.gui.element.gauge.GaugeType;
import mekanism.client.gui.element.gauge.GuiChemicalGauge;
import mekanism.client.gui.element.gauge.GuiGauge;
import mekanism.client.gui.element.progress.ProgressType;
import mekanism.client.recipe_viewer.jei.HolderRecipeCategory;
import mekanism.client.recipe_viewer.type.IRecipeViewerRecipeType;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.placement.HorizontalAlignment;
import mezz.jei.api.gui.placement.VerticalAlignment;
import mezz.jei.api.gui.widgets.IRecipeExtrasBuilder;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.crafting.RecipeHolder;
import takenokoshi.mekut.api.recipes.SpallationRecipe;
import takenokoshi.mekut.client.recipe_viewer.MekUtRVHelper;

public class SpallationRecipeCategory extends HolderRecipeCategory<SpallationRecipe> {

    protected final GuiInnerScreen innerScreen;
    protected final GuiGauge<?> input;
    protected final List<GuiBar<?>> outputs;

    public SpallationRecipeCategory(IGuiHelper helper, IRecipeViewerRecipeType<SpallationRecipe> recipeType) {
        super(helper, recipeType);
        innerScreen = addElement(new GuiInnerScreen(this, 4, 13, 128, 60));
        input = addElement(GuiChemicalGauge.getDummy(GaugeType.STANDARD, this, 135, 13));
        outputs = new ArrayList<>();
        for (int i = 0; i < 9; i++) {
            outputs.add(addElement(new GuiEmptyBar(this, 196 + 18 * (i % 3), 17 + 18 * (i / 3), 16, 16)));
        }
        addConstantProgress(ProgressType.RIGHT, 160, 39);
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, RecipeHolder<SpallationRecipe> recipeHolder,
            IFocusGroup focusGroup) {
        SpallationRecipe recipe = recipeHolder.value();
        initChemical(builder, RecipeIngredientRole.INPUT, input, recipe.getInput().getRepresentations());
        List<List<ChemicalStack>> recipeOutputs = recipe.getOutputDefinition();
        for (int i = 0; i < 9; i++) {
            int p = i;
            List<ChemicalStack> value = recipeOutputs.stream().filter(v -> v.size() > p).map(v -> v.get(p)).toList();
            if (value.isEmpty()) {
                break;
            }
            initChemical(builder, RecipeIngredientRole.OUTPUT, outputs.get(p), value);
        }
    }

    @Override
    public void createRecipeExtras(IRecipeExtrasBuilder builder, RecipeHolder<SpallationRecipe> recipe,
            IFocusGroup focuses) {
        super.createRecipeExtras(builder, recipe, focuses);
        List<Component> texts = MekUtRVHelper.getSpallationScreenTexts(recipe.value());
        for (int i = 0; i < 4; i++) {
            builder.addText(texts.get(i), 128, 10)
                    .setPosition(4, 10 * i + 13)
                    .setTextAlignment(HorizontalAlignment.LEFT)
                    .setTextAlignment(VerticalAlignment.CENTER)
                    .setColor(SpecialColors.TEXT_SCREEN.argb());
        }
    }

}
