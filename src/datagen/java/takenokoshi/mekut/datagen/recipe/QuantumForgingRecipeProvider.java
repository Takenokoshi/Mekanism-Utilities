package takenokoshi.mekut.datagen.recipe;

import mekanism.api.chemical.ChemicalStack;
import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import mekanism.common.registries.MekanismChemicals;
import mekanism.common.registries.MekanismItems;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.fluids.FluidStack;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.registries.MekUtBlocks;
import takenokoshi.mekut.common.registries.MekUtChemicals;
import takenokoshi.mekut.common.registries.MekUtItems;
import takenokoshi.mekut.datagen.recipe.builder.CompositeInputToUniversalOutputRecipeBuilder;

class QuantumForgingRecipeProvider {
    static void buildRecipes(RecipeOutput recipeOutput) {
        CompositeInputToUniversalOutputRecipeBuilder
                .quantumForging(ItemStack.EMPTY, FluidStack.EMPTY,
                        MekUtChemicals.DECAYED_NUCLEAR_WASTE.asStack(200000L))
                .setCatalyst(IngredientCreatorAccess.item().from(MekanismItems.TELEPORTATION_CORE, 64))
                .setChemicalInput(IngredientCreatorAccess.chemicalStack()
                        .fromHolder(MekanismChemicals.SPENT_NUCLEAR_WASTE, 200000L))
                .build(recipeOutput, MekUt.rl("quantum_forging/decayed_nuclear_waste"));
        CompositeInputToUniversalOutputRecipeBuilder
                .quantumForging(ItemStack.EMPTY, FluidStack.EMPTY, MekUtChemicals.LEAD_210.asStack(200000L))
                .setChemicalInput(
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekUtChemicals.RADIUM_226, 200000L))
                .setEnergyRequired(1_000_000_000L)
                .build(recipeOutput, MekUt.rl("quantum_forging/lead-210"));
        CompositeInputToUniversalOutputRecipeBuilder
                .quantumForging(ItemStack.EMPTY, FluidStack.EMPTY, MekanismChemicals.POLONIUM.asStack(200000L))
                .setChemicalInput(IngredientCreatorAccess.chemicalStack().fromHolder(MekUtChemicals.LEAD_210, 200000L))
                .setEnergyRequired(1_000_000_000L)
                .build(recipeOutput, MekUt.rl("quantum_forging/polonium"));
        CompositeInputToUniversalOutputRecipeBuilder
                .quantumForging(new ItemStack(MekUtBlocks.NETHER_REACTOR_CORE, 1), FluidStack.EMPTY,
                        ChemicalStack.EMPTY)
                .addItemInput(IngredientCreatorAccess.item().from(Tags.Items.NETHER_STARS, 1))
                .addItemInput(IngredientCreatorAccess.item().from(Tags.Items.GEMS_DIAMOND, 3))
                .addItemInput(IngredientCreatorAccess.item().from(Tags.Items.INGOTS_IRON, 6))
                .addItemInput(IngredientCreatorAccess.item().from(MekUtBlocks.GLOWING_OBSIDIAN, 4))
                .setFluidInput(IngredientCreatorAccess.fluid().from(Tags.Fluids.LAVA, 10000))
                .setChemicalInput(
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.SPENT_NUCLEAR_WASTE,
                                10000))
                .setEnergyRequired(1_000_000L)
                .build(recipeOutput, MekUt.rl("quantum_forging/nether_reactor_core"));
        CompositeInputToUniversalOutputRecipeBuilder
                .quantumForging(
                        new ItemStack(Items.NETHERRACK, 64),
                        new FluidStack(Fluids.LAVA, 40_000),
                        MekUtChemicals.GLOWSTONE.asStack(1_024_000L))
                .addItemInput(IngredientCreatorAccess.item().from(MekUtBlocks.NETHER_REACTOR_CORE, 1))
                .setCatalyst(IngredientCreatorAccess.item().from(Tags.Items.INGOTS_GOLD, 1))
                .setChemicalInput(
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.SPENT_NUCLEAR_WASTE, 100L))
                .build(recipeOutput, MekUt.rl("quantum_forging/netherrack"));
        CompositeInputToUniversalOutputRecipeBuilder
                .quantumForging(
                        new ItemStack(Items.BLACKSTONE, 64),
                        new FluidStack(Fluids.LAVA, 40_000),
                        MekanismChemicals.GOLD.asStack(1_024_000L))
                .addItemInput(IngredientCreatorAccess.item().from(MekUtBlocks.NETHER_REACTOR_CORE, 1))
                .setCatalyst(IngredientCreatorAccess.item().from(ItemTags.STONE_BRICKS, 1))
                .setChemicalInput(
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.SPENT_NUCLEAR_WASTE, 100L))
                .build(recipeOutput, MekUt.rl("quantum_forging/blackstone"));
        CompositeInputToUniversalOutputRecipeBuilder
                .quantumForging(
                        new ItemStack(Items.NETHER_QUARTZ_ORE, 64),
                        new FluidStack(Fluids.LAVA, 40_000),
                        ChemicalStack.EMPTY)
                .addItemInput(IngredientCreatorAccess.item().from(MekUtBlocks.NETHER_REACTOR_CORE, 1))
                .setCatalyst(IngredientCreatorAccess.item().from(Tags.Items.DUSTS_GLOWSTONE, 1))
                .setChemicalInput(
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.SPENT_NUCLEAR_WASTE, 100L))
                .build(recipeOutput, MekUt.rl("quantum_forging/nether_quartz_ore"));
        CompositeInputToUniversalOutputRecipeBuilder
                .quantumForging(
                        new ItemStack(Items.BLAZE_ROD, 64),
                        new FluidStack(Fluids.LAVA, 40_000),
                        ChemicalStack.EMPTY)
                .addItemInput(IngredientCreatorAccess.item().from(MekUtBlocks.NETHER_REACTOR_CORE, 1))
                .setCatalyst(IngredientCreatorAccess.item().from(MekUtItems.BLAZE, 1))
                .setChemicalInput(
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.SPENT_NUCLEAR_WASTE, 100L))
                .build(recipeOutput, MekUt.rl("quantum_forging/blaze_rod"));
        CompositeInputToUniversalOutputRecipeBuilder
                .quantumForging(
                        new ItemStack(Items.GLOWSTONE, 64),
                        new FluidStack(Fluids.LAVA, 40_000),
                        ChemicalStack.EMPTY)
                .addItemInput(IngredientCreatorAccess.item().from(MekUtBlocks.NETHER_REACTOR_CORE, 1))
                .setCatalyst(IngredientCreatorAccess.item().from(Tags.Items.DUSTS_REDSTONE, 1))
                .setChemicalInput(
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.SPENT_NUCLEAR_WASTE, 100L))
                .build(recipeOutput, MekUt.rl("quantum_forging/glowstone"));
        CompositeInputToUniversalOutputRecipeBuilder
                .quantumForging(
                        new ItemStack(Items.GHAST_TEAR, 64),
                        new FluidStack(Fluids.LAVA, 40_000),
                        ChemicalStack.EMPTY)
                .addItemInput(IngredientCreatorAccess.item().from(MekUtBlocks.NETHER_REACTOR_CORE, 1))
                .setCatalyst(IngredientCreatorAccess.item().from(Items.SNOWBALL, 1))
                .setChemicalInput(
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.SPENT_NUCLEAR_WASTE, 100L))
                .build(recipeOutput, MekUt.rl("quantum_forging/ghast_tear"));
        CompositeInputToUniversalOutputRecipeBuilder
                .quantumForging(
                        new ItemStack(Items.MAGMA_CREAM, 64),
                        new FluidStack(Fluids.LAVA, 40_000),
                        ChemicalStack.EMPTY)
                .addItemInput(IngredientCreatorAccess.item().from(MekUtBlocks.NETHER_REACTOR_CORE, 1))
                .setCatalyst(IngredientCreatorAccess.item().from(Tags.Items.SLIME_BALLS, 1))
                .setChemicalInput(
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.SPENT_NUCLEAR_WASTE, 100L))
                .build(recipeOutput, MekUt.rl("quantum_forging/magma_cream"));
        CompositeInputToUniversalOutputRecipeBuilder
                .quantumForging(
                        new ItemStack(Items.NETHER_WART, 64),
                        new FluidStack(Fluids.LAVA, 40_000),
                        ChemicalStack.EMPTY)
                .addItemInput(IngredientCreatorAccess.item().from(MekUtBlocks.NETHER_REACTOR_CORE, 1))
                .setCatalyst(IngredientCreatorAccess.item().from(Tags.Items.SEEDS, 1))
                .setChemicalInput(
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.SPENT_NUCLEAR_WASTE, 100L))
                .build(recipeOutput, MekUt.rl("quantum_forging/nether_wart"));
    }
}
