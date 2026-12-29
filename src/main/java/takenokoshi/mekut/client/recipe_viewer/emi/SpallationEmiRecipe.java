package takenokoshi.mekut.client.recipe_viewer.emi;

import java.util.List;

import dev.emi.emi.api.widget.WidgetHolder;
import mekanism.api.chemical.ChemicalStack;
import mekanism.client.gui.element.GuiInnerScreen;
import mekanism.client.gui.element.bar.GuiEmptyBar;
import mekanism.client.gui.element.gauge.GaugeType;
import mekanism.client.gui.element.gauge.GuiChemicalGauge;
import mekanism.client.recipe_viewer.emi.MekanismEmiRecipeCategory;
import mekanism.client.recipe_viewer.emi.recipe.MekanismEmiHolderRecipe;
import mekanism.common.tile.component.config.DataType;
import net.minecraft.world.item.crafting.RecipeHolder;
import takenokoshi.mekut.api.recipes.SpallationRecipe;
import takenokoshi.mekut.client.recipe_viewer.MekUtRVHelper;

public class SpallationEmiRecipe extends MekanismEmiHolderRecipe<SpallationRecipe> {

    private final int outputSize;

    public SpallationEmiRecipe(MekanismEmiRecipeCategory category, RecipeHolder<SpallationRecipe> recipeHolder) {
        super(category, recipeHolder);
        addInputDefinition(recipe.getInput());
        List<List<ChemicalStack>> recipeOutputs = recipe.getOutputDefinition();
        outputSize = recipeOutputs.stream().mapToInt(List::size).max().orElseGet(() -> 1);
        for (int i = 0; i < this.outputSize; i++) {
            int p = i;
            addChemicalOutputDefinition(recipeOutputs.stream().filter(v -> v.size() > p).map(v -> v.get(p)).toList());
        }
    }

    @Override
    public void addWidgets(WidgetHolder widgetHolder) {
        GaugeType type1 = GaugeType.STANDARD.with(DataType.INPUT);
        addElement(widgetHolder, new GuiInnerScreen(this, 4, 13, 128, 60,
                () -> MekUtRVHelper.getSpallationScreenTexts(recipe))
                .padding(3)
                .clearSpacing());
        initTank(widgetHolder, GuiChemicalGauge.getDummy(type1, this, 135, 13), input(0));
        for (int i = 0; i < 9; i++) {
            if (i < outputSize) {
                initTank(widgetHolder, new GuiEmptyBar(this, 196 + 18 * (i % 3), 17 + 18 * (i / 3), 16, 16), output(i));
            } else {
                addElement(widgetHolder, new GuiEmptyBar(this, 196 + 18 * (i % 3), 17 + 18 * (i / 3), 16, 16));
            }
        }
    }

}
