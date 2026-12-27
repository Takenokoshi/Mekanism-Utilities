package takenokoshi.mekut.api.recipes;

import java.util.List;

import org.jetbrains.annotations.NotNull;

import mekanism.api.chemical.ChemicalStack;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.fluids.FluidStack;
import takenokoshi.mekut.api.recipes.outputs.UniversalOutput;

public abstract class CompositeInputToUniversalOutputRecipe extends CompositeInputRecipe<UniversalOutput> {

    @Override
    public abstract UniversalOutput getOutput(List<ItemStack> itemInputs, ItemStack catalyst, FluidStack fluidInput,
            ChemicalStack chemicalInput);

    @Override
    public abstract List<@NotNull UniversalOutput> getOutputDefinition();
}
