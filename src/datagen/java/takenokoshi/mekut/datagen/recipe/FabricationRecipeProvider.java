package takenokoshi.mekut.datagen.recipe;

import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import mekanism.common.registries.MekanismBlocks;
import mekanism.common.registries.MekanismChemicals;
import mekanism.common.tags.MekanismTags;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.Tags;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.registries.MekUtBlocks;
import takenokoshi.mekut.common.registries.MekUtChemicals;
import takenokoshi.mekut.common.registries.MekUtItems;
import takenokoshi.mekut.common.registries.MekUtMachines;
import takenokoshi.mekut.datagen.recipe.builder.CompositeInputToItemStackRecipeBuilder;

class FabricationRecipeProvider {
    static void buildRecipes(RecipeOutput recipeOutput) {
        CompositeInputToItemStackRecipeBuilder
                .fabrication(new ItemStack(MekUtMachines.CHEMICAL_EXTRACTOR, 1))
                .addItemInput(IngredientCreatorAccess.item().from(MekanismBlocks.CHEMICAL_WASHER, 1))
                .addItemInput(IngredientCreatorAccess.item().from(MekanismBlocks.ISOTOPIC_CENTRIFUGE, 1))
                .addItemInput(IngredientCreatorAccess.item().from(MekUtItems.MULTILAYER_CONTROL_CIRCUIT, 2))
                .addItemInput(IngredientCreatorAccess.item().from(MekUtItems.ORANGE_ALLOY, 4))
                .addItemInput(IngredientCreatorAccess.item().from(MekanismBlocks.DYNAMIC_TANK, 8))
                .setFluidInput(IngredientCreatorAccess.fluid().from(Tags.Fluids.LAVA, 1000))
                .setChemicalInput(IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.TIN, 1600L))
                .build(recipeOutput, MekUt.rl("fabrication/chemical_extractor"));
        CompositeInputToItemStackRecipeBuilder
                .fabrication(new ItemStack(MekUtMachines.SYNTHESIZING_CHAMBER, 1))
                .addItemInput(IngredientCreatorAccess.item().from(MekanismBlocks.PRESSURIZED_REACTION_CHAMBER, 1))
                .addItemInput(IngredientCreatorAccess.item().from(MekanismBlocks.METALLURGIC_INFUSER, 1))
                .addItemInput(IngredientCreatorAccess.item().from(MekUtItems.PRECISION_CONTROL_CIRCUIT, 2))
                .addItemInput(IngredientCreatorAccess.item().from(MekUtItems.GREEN_ALLOY, 4))
                .addItemInput(IngredientCreatorAccess.item().from(MekanismBlocks.DYNAMIC_TANK, 8))
                .setFluidInput(IngredientCreatorAccess.fluid().from(Tags.Fluids.WATER, 1000))
                .setChemicalInput(IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.GOLD, 1600L))
                .build(recipeOutput, MekUt.rl("fabrication/synthesizing_chamber"));
        CompositeInputToItemStackRecipeBuilder
                .fabrication(new ItemStack(MekUtMachines.PROTON_ACCLERATOR, 1))
                .addItemInput(IngredientCreatorAccess.item().from(MekUtBlocks.OBSIDIAN_CASING, 216))
                .addItemInput(IngredientCreatorAccess.item().from(MekUtBlocks.BEAM_INTERFACE, 2))
                .addItemInput(IngredientCreatorAccess.item().from(MekanismBlocks.ULTIMATE_INDUCTION_CELL, 1))
                .addItemInput(IngredientCreatorAccess.item().from(MekanismBlocks.ULTIMATE_INDUCTION_PROVIDER, 1))
                .addItemInput(IngredientCreatorAccess.item().from(MekUtItems.MULTILAYER_CONTROL_CIRCUIT, 8))
                .addItemInput(IngredientCreatorAccess.item().from(MekUtItems.MAGNET, 16))
                .setFluidInput(IngredientCreatorAccess.fluid().from(MekanismTags.Fluids.HEAVY_WATER, 1000))
                .setChemicalInput(IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.GOLD, 1600L))
                .build(recipeOutput, MekUt.rl("fabrication/proton_acclerator"));
        CompositeInputToItemStackRecipeBuilder
                .fabrication(new ItemStack(MekUtMachines.SPALLATION_MACHINE, 1))
                .addItemInput(IngredientCreatorAccess.item().from(MekUtBlocks.OBSIDIAN_CASING, 12))
                .addItemInput(IngredientCreatorAccess.item().from(MekUtBlocks.BEAM_INTERFACE, 6))
                .addItemInput(IngredientCreatorAccess.item().from(MekanismBlocks.DYNAMIC_TANK, 16))
                .addItemInput(IngredientCreatorAccess.item().from(MekUtItems.MULTILAYER_CONTROL_CIRCUIT, 4))
                .addItemInput(IngredientCreatorAccess.item().from(MekUtItems.MAGNET, 16))
                .addItemInput(IngredientCreatorAccess.item()
                        .from(ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", "ingots/lead")), 64))
                .setFluidInput(IngredientCreatorAccess.fluid().from(Tags.Fluids.WATER, 1000))
                .setChemicalInput(IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.REDSTONE, 1600L))
                .build(recipeOutput, MekUt.rl("fabrication/spallation_machine"));
        CompositeInputToItemStackRecipeBuilder
                .fabrication(new ItemStack(MekUtMachines.NEUTRON_IRRADIATOR, 1))
                .addItemInput(IngredientCreatorAccess.item().from(MekUtBlocks.OBSIDIAN_CASING, 12))
                .addItemInput(IngredientCreatorAccess.item().from(MekUtBlocks.BEAM_INTERFACE, 6))
                .addItemInput(IngredientCreatorAccess.item().from(MekanismBlocks.DYNAMIC_TANK, 8))
                .addItemInput(IngredientCreatorAccess.item().from(MekUtItems.MULTILAYER_CONTROL_CIRCUIT, 2))
                .addItemInput(IngredientCreatorAccess.item().from(MekUtItems.MAGNET, 4))
                .addItemInput(IngredientCreatorAccess.item().from(MekanismBlocks.SOLAR_NEUTRON_ACTIVATOR, 1))
                .setFluidInput(IngredientCreatorAccess.fluid().from(Tags.Fluids.WATER, 1000))
                .setChemicalInput(IngredientCreatorAccess.chemicalStack().fromHolder(MekUtChemicals.GLOWSTONE, 1600L))
                .build(recipeOutput, MekUt.rl("fabrication/neutron_irradiator"));

        CompositeInputToItemStackRecipeBuilder
                .fabrication(new ItemStack(MekUtBlocks.OBSIDIAN_CASING, 4))
                .addItemInput(IngredientCreatorAccess.item().from(MekanismBlocks.STEEL_CASING, 4))
                .addItemInput(IngredientCreatorAccess.item().from(MekUtBlocks.GLOWING_OBSIDIAN, 1))
                .addItemInput(IngredientCreatorAccess.item().from(MekUtItems.ORANGE_ALLOY, 4))
                .setFluidInput(IngredientCreatorAccess.fluid().from(Tags.Fluids.WATER, 100))
                .setChemicalInput(IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.OSMIUM, 1600L))
                .build(recipeOutput, MekUt.rl("fabrication/obsidian_casing"));
        CompositeInputToItemStackRecipeBuilder
                .fabrication(new ItemStack(MekUtBlocks.QUANTUM_CASING, 4))
                .addItemInput(IngredientCreatorAccess.item().from(MekUtBlocks.OBSIDIAN_CASING, 1))
                .addItemInput(IngredientCreatorAccess.item()
                        .from(ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", "ingots/lead")), 64))
                .addItemInput(IngredientCreatorAccess.item().from(MekanismTags.Items.PELLETS_PLUTONIUM, 16))
                .setFluidInput(IngredientCreatorAccess.fluid().from(Tags.Fluids.LAVA, 1000))
                .setChemicalInput(IngredientCreatorAccess.chemicalStack()
                        .fromHolder(MekanismChemicals.SPENT_NUCLEAR_WASTE, 1600L))
                .build(recipeOutput, MekUt.rl("fabrication/qfr_casing"));
    }
}
