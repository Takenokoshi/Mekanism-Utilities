package takenokoshi.mekut.api.recipes.outputs;

import mekanism.api.chemical.ChemicalStack;
import mekanism.api.chemical.IChemicalTank;
import mekanism.api.fluid.IExtendedFluidTank;
import mekanism.api.inventory.IInventorySlot;
import mekanism.api.recipes.cache.CachedRecipe.OperationTracker;
import mekanism.api.recipes.cache.CachedRecipe.OperationTracker.RecipeError;
import mekanism.api.recipes.outputs.IOutputHandler;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.fluids.FluidStack;
import takenokoshi.mekal.api.recipes.outputs.MekALOutputHelper;

public class UniversalOutputHandler implements IOutputHandler<UniversalOutput> {

    private final IInventorySlot itemSlot;
    private final RecipeError itemNotEnoughSpaceError;
    private final IExtendedFluidTank fluidTank;
    private final RecipeError fluidNotEnoughSpaceError;
    private final IChemicalTank chemicalTank;
    private final RecipeError chemicalNotEnoughSpaceError;

    public UniversalOutputHandler(
            IInventorySlot itemSlot, RecipeError itemNotEnoughSpaceError,
            IExtendedFluidTank fluidTank, RecipeError fluidNotEnoughSpaceError,
            IChemicalTank chemicalTank, RecipeError chemicalNotEnoughSpaceError) {
        this.itemSlot = itemSlot;
        this.itemNotEnoughSpaceError = itemNotEnoughSpaceError;
        this.fluidTank = fluidTank;
        this.fluidNotEnoughSpaceError = fluidNotEnoughSpaceError;
        this.chemicalTank = chemicalTank;
        this.chemicalNotEnoughSpaceError = chemicalNotEnoughSpaceError;
    }

    @Override
    public void calculateOperationsCanSupport(OperationTracker tracker, UniversalOutput toOutput) {
        ItemStack itemStack = toOutput.itemStack();
        if (!itemStack.isEmpty()) {
            MekALOutputHelper
                    .calculateOperationsCanSupport(tracker, itemNotEnoughSpaceError, itemSlot, itemStack);
        }
        FluidStack fluidStack = toOutput.fluidStack();
        if (!fluidStack.isEmpty()) {
            MekALOutputHelper
                    .calculateOperationsCanSupport(tracker, fluidNotEnoughSpaceError, fluidTank, fluidStack);
        }
        ChemicalStack chemicalStack = toOutput.chemicalStack();
        if (!chemicalStack.isEmpty()) {
            MekALOutputHelper
                    .calculateOperationsCanSupport(tracker, chemicalNotEnoughSpaceError, chemicalTank, chemicalStack);
        }
    }

    @Override
    public void handleOutput(UniversalOutput toOutput, int operations) {
        ItemStack itemStack = toOutput.itemStack();
        if (!itemStack.isEmpty()) {
            MekALOutputHelper.handleOutput(itemSlot, itemStack, operations);
        }
        FluidStack fluidStack = toOutput.fluidStack();
        if (!fluidStack.isEmpty()) {
            MekALOutputHelper.handleOutput(fluidTank, fluidStack, operations);
        }
        ChemicalStack chemicalStack = toOutput.chemicalStack();
        if (!chemicalStack.isEmpty()) {
            MekALOutputHelper.handleOutput(chemicalTank, chemicalStack, operations);
        }
    }
}
