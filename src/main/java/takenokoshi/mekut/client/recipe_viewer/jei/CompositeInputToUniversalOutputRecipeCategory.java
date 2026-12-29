package takenokoshi.mekut.client.recipe_viewer.jei;

import java.util.ArrayList;
import java.util.List;

import mekanism.api.chemical.ChemicalStack;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import mekanism.client.gui.element.bar.GuiVerticalPowerBar;
import mekanism.client.gui.element.gauge.GaugeType;
import mekanism.client.gui.element.gauge.GuiChemicalGauge;
import mekanism.client.gui.element.gauge.GuiFluidGauge;
import mekanism.client.gui.element.gauge.GuiGauge;
import mekanism.client.gui.element.progress.ProgressType;
import mekanism.client.gui.element.slot.GuiSlot;
import mekanism.client.gui.element.slot.SlotType;
import mekanism.client.recipe_viewer.RecipeViewerUtils;
import mekanism.client.recipe_viewer.jei.HolderRecipeCategory;
import mekanism.client.recipe_viewer.type.IRecipeViewerRecipeType;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.neoforged.neoforge.fluids.FluidStack;
import takenokoshi.mekut.api.recipes.CompositeInputToUniversalOutputRecipe;
import takenokoshi.mekut.api.recipes.outputs.UniversalOutput;

public class CompositeInputToUniversalOutputRecipeCategory
        extends HolderRecipeCategory<CompositeInputToUniversalOutputRecipe> {

    protected final int inputSlotColumns, inputSlotRows;

    protected final GuiSlot[] inputSlots;
    protected final GuiSlot catalystSlot;
    protected final GuiGauge<?> inputFluidTank, inputChemicalTank;
    protected final GuiSlot outputSlot;
    protected final GuiGauge<?> outputFluidTank, outputChemicalTank;

    public CompositeInputToUniversalOutputRecipeCategory(IGuiHelper helper,
            IRecipeViewerRecipeType<CompositeInputToUniversalOutputRecipe> recipeType,
            int inputSlotColumns, int inputSlotRows) {
        super(helper, recipeType);
        this.inputSlotColumns = inputSlotColumns;
        this.inputSlotRows = inputSlotRows;

        inputSlots = new GuiSlot[this.inputSlotColumns * this.inputSlotRows];
        for (int y = 0; y < this.inputSlotRows; y++) {
            for (int x = 0; x < this.inputSlotColumns; x++) {
                inputSlots[y * this.inputSlotColumns + x] = addSlot(SlotType.INPUT, 18 * x + 45, 18 * y + 17);
            }
        }
        catalystSlot = addSlot(SlotType.EXTRA, 5, 17);
        inputFluidTank = addElement(GuiFluidGauge.getDummy(GaugeType.SMALL, this, 4,
                40 + Math.max(0, this.inputSlotRows * 18 - 54)));
        inputChemicalTank = addElement(GuiChemicalGauge.getDummy(GaugeType.SMALL, this, 24,
                40 + Math.max(0, this.inputSlotRows * 18 - 54)));
        outputSlot = addSlot(SlotType.OUTPUT, 18 * this.inputSlotColumns + 89, 9 * this.inputSlotRows + 8);
        outputFluidTank = addElement(GuiFluidGauge.getDummy(GaugeType.SMALL_MED, this,
                this.inputSlotColumns * 18 + 108,
                22 + Math.max(0, this.inputSlotRows * 18 - 54)));
        outputChemicalTank = addElement(GuiChemicalGauge.getDummy(GaugeType.SMALL_MED, this,
                this.inputSlotColumns * 18 + 128,
                22 + Math.max(0, this.inputSlotRows * 18 - 54)));
        addSimpleProgress(ProgressType.RIGHT, this.inputSlotColumns * 18 + 49, this.inputSlotRows * 9 + 11);
        addSlot(SlotType.POWER, 25, 17);
        addElement(new GuiVerticalPowerBar(this, RecipeViewerUtils.FULL_BAR,
                169 + Math.max(0, this.inputSlotColumns * 18 - 15), 21));
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder,
            RecipeHolder<CompositeInputToUniversalOutputRecipe> recipeHolder,
            IFocusGroup focusGroup) {
        CompositeInputToUniversalOutputRecipe recipe = recipeHolder.value();
        List<ItemStackIngredient> itemInputs = recipe.getItemInputs();
        for (int i = 0; i < Math.min(inputSlots.length, itemInputs.size()); i++) {
            initItem(builder, RecipeIngredientRole.INPUT, inputSlots[i], itemInputs.get(i).getRepresentations());
        }
        recipe.getCatalystAsOptional().ifPresent(catalyst -> {
            initItem(builder, RecipeIngredientRole.CATALYST, catalystSlot, catalyst.getRepresentations());
        });
        recipe.getFluidInputAsOptional().ifPresent(inputFluid -> {
            initFluid(builder, RecipeIngredientRole.INPUT, inputFluidTank, inputFluid.getRepresentations());
        });
        recipe.getChemicalInputAsOptional().ifPresent(inputChemical -> {
            initChemical(builder, RecipeIngredientRole.INPUT, inputChemicalTank, inputChemical.getRepresentations());
        });
        List<ItemStack> itemOutputs = new ArrayList<>();
        List<FluidStack> fluidOutputs = new ArrayList<>();
        List<ChemicalStack> chemicalOutputs = new ArrayList<>();
        for (UniversalOutput output : recipe.getOutputDefinition()) {
            output.storeToLists(itemOutputs, fluidOutputs, chemicalOutputs);
        }
        if (!itemOutputs.isEmpty()) {
            initItem(builder, RecipeIngredientRole.OUTPUT, outputSlot, itemOutputs);
        }
        if (!fluidOutputs.isEmpty()) {
            initFluid(builder, RecipeIngredientRole.OUTPUT, outputFluidTank, fluidOutputs);
        }
        if (!chemicalOutputs.isEmpty()) {
            initChemical(builder, RecipeIngredientRole.OUTPUT, outputChemicalTank, chemicalOutputs);
        }
    }

}
