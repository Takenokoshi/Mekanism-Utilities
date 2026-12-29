package takenokoshi.mekut.api.recipes.outputs;

import java.util.List;

import mekanism.api.chemical.ChemicalStack;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.fluids.FluidStack;

public record UniversalOutput(ItemStack itemStack, FluidStack fluidStack, ChemicalStack chemicalStack) {

    /**
     * @param itemStacks     Must be modifyable list.
     * @param fluidStacks    Must be modifyable list.
     * @param chemicalStacks Must be modifyable list.
     */
    public void storeToLists(List<ItemStack> itemStacks, List<FluidStack> fluidStacks,
            List<ChemicalStack> chemicalStacks) {
        if (!itemStack.isEmpty()) {
            itemStacks.add(itemStack);
        }
        if (!fluidStack.isEmpty()) {
            fluidStacks.add(fluidStack);
        }
        if (!chemicalStack.isEmpty()) {
            chemicalStacks.add(chemicalStack);
        }
    }
}
