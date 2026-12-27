package takenokoshi.mekut.api.recipes;

import java.util.List;

import mekanism.api.chemical.ChemicalStack;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.fluids.FluidStack;

public abstract class CompositeInputToItemStackRecipe extends CompositeInputRecipe<ItemStack> {

    @Override
    public abstract List<ItemStack> getOutputDefinition();

    @Override
    public abstract ItemStack getOutput(List<ItemStack> itemInputs, ItemStack catalyst, FluidStack fluidInput,
            ChemicalStack chemicalInput);
}
