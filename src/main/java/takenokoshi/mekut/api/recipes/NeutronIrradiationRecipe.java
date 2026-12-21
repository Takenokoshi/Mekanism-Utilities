package takenokoshi.mekut.api.recipes;

import mekanism.api.recipes.ChemicalToChemicalRecipe;
import net.minecraft.resources.ResourceLocation;

public abstract class NeutronIrradiationRecipe extends ChemicalToChemicalRecipe {
    public abstract ResourceLocation getReplacement();
}
