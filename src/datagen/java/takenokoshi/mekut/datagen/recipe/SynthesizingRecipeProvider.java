package takenokoshi.mekut.datagen.recipe;

import mekanism.api.chemical.ChemicalStack;
import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import mekanism.common.registries.MekanismBlocks;
import mekanism.common.registries.MekanismChemicals;
import mekanism.common.tags.MekanismTags;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.fluids.FluidStack;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.registries.MekUtBlocks;
import takenokoshi.mekut.common.registries.MekUtChemicals;
import takenokoshi.mekut.common.registries.MekUtFluids;
import takenokoshi.mekut.common.registries.MekUtItems;
import takenokoshi.mekut.common.tags.MekUtTags;
import takenokoshi.mekut.datagen.recipe.builder.CompositeInputToUniversalOutputRecipeBuilder;

class SynthesizingRecipeProvider {
    static void buildRecipes(RecipeOutput recipeOutput) {
        CompositeInputToUniversalOutputRecipeBuilder
                .synthesizing(new ItemStack(MekUtBlocks.GLOWING_OBSIDIAN, 1), FluidStack.EMPTY, ChemicalStack.EMPTY)
                .addItemInput(IngredientCreatorAccess.item().from(MekanismBlocks.REFINED_OBSIDIAN_BLOCK, 1))
                .addItemInput(IngredientCreatorAccess.item().from(Tags.Items.DUSTS_REDSTONE, 4))
                .addItemInput(IngredientCreatorAccess.item().from(Tags.Items.DUSTS_GLOWSTONE, 4))
                .setFluidInput(IngredientCreatorAccess.fluid().from(Tags.Fluids.LAVA, 100))
                .setChemicalInput(IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.LITHIUM, 100L))
                .build(recipeOutput, MekUt.rl("synthesizing/glowing_obsidian"));
        CompositeInputToUniversalOutputRecipeBuilder
                .synthesizing(MekUtItems.INACTIVE_MAGNET.asStack(1), FluidStack.EMPTY, ChemicalStack.EMPTY)
                .addItemInput(IngredientCreatorAccess.item().from(MekUtItems.BORAX, 1))
                .addItemInput(IngredientCreatorAccess.item().from(Tags.Items.INGOTS_IRON, 8))
                .addItemInput(IngredientCreatorAccess.item().from(Tags.Items.DUSTS_REDSTONE, 1))
                .setFluidInput(IngredientCreatorAccess.fluid().from(Tags.Fluids.LAVA, 100))
                .setChemicalInput(IngredientCreatorAccess.chemicalStack().fromHolder(MekUtChemicals.RARE_EARTHS, 100L))
                .build(recipeOutput, MekUt.rl("synthesizing/inactive_magnet"));
        CompositeInputToUniversalOutputRecipeBuilder
                .synthesizing(MekUtItems.BORAX.asStack(1), FluidStack.EMPTY, ChemicalStack.EMPTY)
                .setCatalyst(IngredientCreatorAccess.item().from(MekanismTags.Items.GEMS_FLUORITE, 1))
                .setFluidInput(IngredientCreatorAccess.fluid().fromHolder(MekUtFluids.SODIUM_HYDROXIDE, 100))
                .setChemicalInput(IngredientCreatorAccess.chemicalStack().from(MekUtTags.Chemicals.BORON, 100L))
                .build(recipeOutput, MekUt.rl("synthesizing/borax"));
        CompositeInputToUniversalOutputRecipeBuilder
                .synthesizing(ItemStack.EMPTY, FluidStack.EMPTY, MekUtChemicals.PROPYLENE.asStack(200L))
                .setCatalyst(IngredientCreatorAccess.item().from(Tags.Items.DUSTS_GLOWSTONE, 1))
                .setFluidInput(IngredientCreatorAccess.fluid().from(Tags.Fluids.LAVA, 20))
                .setChemicalInput(IngredientCreatorAccess.chemicalStack().fromHolder(MekUtChemicals.METHANOL, 1000L))
                .build(recipeOutput, MekUt.rl("synthesizing/propylene"));
        CompositeInputToUniversalOutputRecipeBuilder
                .synthesizing(ItemStack.EMPTY, FluidStack.EMPTY, MekUtChemicals.BENZENE.asStack(100L))
                .setCatalyst(IngredientCreatorAccess.item().from(Tags.Items.INGOTS_IRON, 1))
                .setFluidInput(IngredientCreatorAccess.fluid().from(Tags.Fluids.LAVA, 20))
                .setChemicalInput(IngredientCreatorAccess.chemicalStack().fromHolder(MekUtChemicals.ACETYLENE, 300L))
                .build(recipeOutput, MekUt.rl("synthesizing/benzene"));
    }

}
