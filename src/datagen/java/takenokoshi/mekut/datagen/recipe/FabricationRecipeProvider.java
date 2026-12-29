package takenokoshi.mekut.datagen.recipe;

import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import mekanism.common.registries.MekanismBlocks;
import mekanism.common.registries.MekanismChemicals;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.Tags;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.registries.MekUtBlocks;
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
                .build(recipeOutput, MekUt.rl("fabtication/chemical_extractor"));
        CompositeInputToItemStackRecipeBuilder
                .fabrication(new ItemStack(MekUtMachines.SYNTHESIZING_CHAMBER, 1))
                .addItemInput(IngredientCreatorAccess.item().from(MekanismBlocks.PRESSURIZED_REACTION_CHAMBER, 1))
                .addItemInput(IngredientCreatorAccess.item().from(MekanismBlocks.METALLURGIC_INFUSER, 1))
                .addItemInput(IngredientCreatorAccess.item().from(MekUtItems.PRECISION_CONTROL_CIRCUIT, 2))
                .addItemInput(IngredientCreatorAccess.item().from(MekUtItems.GREEN_ALLOY, 4))
                .addItemInput(IngredientCreatorAccess.item().from(MekanismBlocks.DYNAMIC_TANK, 8))
                .setFluidInput(IngredientCreatorAccess.fluid().from(Tags.Fluids.WATER, 1000))
                .setChemicalInput(IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.GOLD, 1600L))
                .build(recipeOutput, MekUt.rl("fabtication/synthesizing_chamber"));

        
        CompositeInputToItemStackRecipeBuilder
                .fabrication(new ItemStack(MekUtBlocks.OBSIDIAN_CASING, 4))
                .addItemInput(IngredientCreatorAccess.item().from(MekanismBlocks.STEEL_CASING, 4))
                .addItemInput(IngredientCreatorAccess.item().from(MekUtBlocks.GLOWING_OBSIDIAN, 1))
                .addItemInput(IngredientCreatorAccess.item().from(MekUtItems.ORANGE_ALLOY, 4))
                .setFluidInput(IngredientCreatorAccess.fluid().from(Tags.Fluids.WATER, 100))
                .setChemicalInput(IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.OSMIUM, 1600L))
                .build(recipeOutput, MekUt.rl("fabtication/obsidian_casing"));
    }
}
