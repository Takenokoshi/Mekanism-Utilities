package takenokoshi.mekut.api.recipes.outputs;

import mekanism.api.chemical.ChemicalStack;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.fluids.FluidStack;

public record UniversalOutput(ItemStack itemStack, FluidStack fluidStack, ChemicalStack chemicalStack) {
}
