package takenokoshi.mekut.datagen.recipe.builder;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.mojang.datafixers.util.Function6;

import mekanism.api.datagen.recipe.MekanismRecipeBuilder;
import mekanism.api.recipes.ingredients.ChemicalStackIngredient;
import mekanism.api.recipes.ingredients.FluidStackIngredient;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import takenokoshi.mekut.api.recipes.basic.BasicFabricationRecipe;

public class CompositeInputToItemStackRecipeBuilder
        extends MekanismRecipeBuilder<CompositeInputToItemStackRecipeBuilder> {
    protected final Function6<List<ItemStackIngredient>, Optional<ItemStackIngredient>, Optional<FluidStackIngredient>, Optional<ChemicalStackIngredient>, ItemStack, Long, Recipe<?>> factory;
    protected final List<ItemStackIngredient> itemInputs;

    protected ItemStackIngredient catalyst;
    protected FluidStackIngredient fluidInput;
    protected ChemicalStackIngredient chemicalInput;

    protected final ItemStack output;

    protected long energyRequired;

    public CompositeInputToItemStackRecipeBuilder(
            Function6<List<ItemStackIngredient>, Optional<ItemStackIngredient>, Optional<FluidStackIngredient>, Optional<ChemicalStackIngredient>, ItemStack, Long, Recipe<?>> factory,
            ItemStack output) {
        this.factory = factory;
        this.itemInputs = new ArrayList<>();
        this.output = output;
    }

    public static CompositeInputToItemStackRecipeBuilder fabrication(ItemStack output) {
        return new CompositeInputToItemStackRecipeBuilder(BasicFabricationRecipe::new, output);
    }

    public CompositeInputToItemStackRecipeBuilder addItemInput(ItemStackIngredient itemInput) {
        itemInputs.add(itemInput);
        return this;
    }

    public CompositeInputToItemStackRecipeBuilder setCatalyst(ItemStackIngredient catalyst) {
        this.catalyst = catalyst;
        return this;
    }

    public CompositeInputToItemStackRecipeBuilder setFluidInput(FluidStackIngredient fluidInput) {
        this.fluidInput = fluidInput;
        return this;
    }

    public CompositeInputToItemStackRecipeBuilder setChemicalInput(ChemicalStackIngredient chemicalInput) {
        this.chemicalInput = chemicalInput;
        return this;
    }

    public CompositeInputToItemStackRecipeBuilder setEnergyRequired(long energyRequired) {
        this.energyRequired = energyRequired;
        return this;
    }

    @Override
    protected Recipe<?> asRecipe() {
        return factory.apply(
                itemInputs,
                Optional.ofNullable(catalyst),
                Optional.ofNullable(fluidInput),
                Optional.ofNullable(chemicalInput),
                output,
                energyRequired);
    }

}
