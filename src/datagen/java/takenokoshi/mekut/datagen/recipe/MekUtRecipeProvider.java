package takenokoshi.mekut.datagen.recipe;

import java.util.concurrent.CompletableFuture;

import mekanism.api.datagen.recipe.builder.ChemicalCrystallizerRecipeBuilder;
import mekanism.api.datagen.recipe.builder.ChemicalDissolutionRecipeBuilder;
import mekanism.api.datagen.recipe.builder.ChemicalToChemicalRecipeBuilder;
import mekanism.api.datagen.recipe.builder.ItemStackChemicalToItemStackRecipeBuilder;
import mekanism.api.datagen.recipe.builder.ItemStackToItemStackRecipeBuilder;
import mekanism.api.datagen.recipe.builder.PressurizedReactionRecipeBuilder;
import mekanism.api.datagen.recipe.builder.RotaryRecipeBuilder;
import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import mekanism.common.registries.MekanismChemicals;
import mekanism.common.registries.MekanismItems;
import mekanism.common.tags.MekanismTags;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.Tags;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.registries.MekUtChemicals;
import takenokoshi.mekut.common.registries.MekUtFluids;
import takenokoshi.mekut.common.registries.MekUtItems;
import takenokoshi.mekut.common.tags.MekUtTags;
import takenokoshi.mekut.datagen.recipe.builder.MekUtItemStackToItemStackRecipeBuilder;

public class MekUtRecipeProvider extends RecipeProvider {

    public MekUtRecipeProvider(PackOutput output, CompletableFuture<Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        ChemicalConversionRecipeProvider.buildRecipes(recipeOutput);
        ChemicalExtractingRecipeProvider.buildRecipes(recipeOutput);
        ChemicalInfusingRecipeProvider.buildRecipes(recipeOutput);
        ControlCircuitRecipeProvider.buildRecipes(recipeOutput, RecipeProvider::has);
        CraftingRecipeProvider.buildRecipes(recipeOutput, RecipeProvider::has);
        FabricationRecipeProvider.buildRecipes(recipeOutput);
        FreezingRecipeProvider.buildRecipes(recipeOutput);
        MetallurgicInfusingRecipeProvider.buildRecipes(recipeOutput);
        MobItemRecipeProvider.buildRecipes(recipeOutput);
        NeutronIrradiationRecipeProvider.buildRecipes(recipeOutput);
        ProcessingRecipeProvider.buildRecipes(recipeOutput);
        QuantumForgingRecipeProvider.buildRecipes(recipeOutput);
        RefiningRecipeProvider.buildRecipes(recipeOutput);
        SpallationRecipeProvider.buildRecipes(recipeOutput);
        SqueezingRecipeProvider.buildRecipes(recipeOutput);
        SynthesizingRecipeProvider.buildRecipes(recipeOutput);

        ItemStackToItemStackRecipeBuilder
                .enriching(
                        IngredientCreatorAccess.item().from(Tags.Items.DUSTS_GLOWSTONE, 1),
                        MekUtItems.ENRICHED_GLOWSTONE.asStack(1))
                .build(recipeOutput, MekUt.rl("enriching/enriched_glowstone"));
        ItemStackToItemStackRecipeBuilder
                .enriching(
                        IngredientCreatorAccess.item().from(Tags.Items.GEMS_EMERALD, 1),
                        MekUtItems.ENRICHED_EMERALD.asStack(1))
                .build(recipeOutput, MekUt.rl("enriching/enriched_emerald"));
        MekUtItemStackToItemStackRecipeBuilder
                .mineralExtracting(
                        IngredientCreatorAccess.item().from(Tags.Items.GRAVELS, 1),
                        new ItemStack(Items.FLINT, 2))
                .build(recipeOutput, MekUt.rl("mineral_extracting/flint"));
        MekUtItemStackToItemStackRecipeBuilder
                .mineralExtracting(
                        IngredientCreatorAccess.item().from(Items.CLAY, 16),
                        MekUtItems.RARE_EARTH_DUST.asStack(1))
                .build(recipeOutput, MekUt.rl("mineral_extracting/rare_earth_dust"));
        MekUtItemStackToItemStackRecipeBuilder
                .mineralExtracting(
                        IngredientCreatorAccess.item().from(Items.SLIME_BLOCK, 16),
                        MekUtItems.BORAX.asStack(1))
                .build(recipeOutput, MekUt.rl("mineral_extracting/borax"));
        MekUtItemStackToItemStackRecipeBuilder
                .mineralExtracting(
                        IngredientCreatorAccess.item().from(Tags.Items.SANDS, 1),
                        MekUtItems.SALTPETER.asStack(1))
                .build(recipeOutput, MekUt.rl("mineral_extracting/saltpeter"));
        ChemicalToChemicalRecipeBuilder
                .activating(
                        IngredientCreatorAccess.chemicalStack().from(MekUtTags.Chemicals.THORIUM, 10L),
                        MekUtChemicals.URANIUM_233.asStack(1L))
                .build(recipeOutput, MekUt.rl("activating/uranium-233"));
        ChemicalToChemicalRecipeBuilder
                .activating(
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekUtChemicals.DEPLETED_URANIUM, 10L),
                        MekanismChemicals.PLUTONIUM.asStack(1L))
                .build(recipeOutput, MekUt.rl("activating/plutonium"));
        MekUtItemStackToItemStackRecipeBuilder
                .charging(
                        IngredientCreatorAccess.item().from(MekUtItems.INACTIVE_MAGNET, 1),
                        MekUtItems.MAGNET.asStack(1))
                .build(recipeOutput, MekUt.rl("charging/magnet"));
        RotaryRecipeBuilder
                .rotary(
                        IngredientCreatorAccess.fluid().fromHolder(MekUtFluids.SODIUM_HYDROXIDE, 1),
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekUtChemicals.SODIUM_HYDROXIDE, 1L),
                        MekUtChemicals.SODIUM_HYDROXIDE.asStack(1L),
                        MekUtFluids.SODIUM_HYDROXIDE.asStack(1))
                .build(recipeOutput, MekUt.rl("rotary/sodium_hydroxide"));
        ChemicalCrystallizerRecipeBuilder
                .crystallizing(
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekUtChemicals.POLYAMIDE_FIBER, 200L),
                        new ItemStack(Items.STRING, 1))
                .build(recipeOutput, MekUt.rl("crystallizing/string"));
        ChemicalCrystallizerRecipeBuilder
                .crystallizing(
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekUtChemicals.POLYPROPYLENE, 200L),
                        MekUtItems.NONWOVEN_FABRIC.asStack(1))
                .build(recipeOutput, MekUt.rl("crystallizing/nonwoven_fabric"));
        ItemStackChemicalToItemStackRecipeBuilder
                .metallurgicInfusing(
                        IngredientCreatorAccess.item().from(MekUtItems.NONWOVEN_FABRIC, 1),
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekUtChemicals.POLYVINYL_CHLORIDE, 200L),
                        new ItemStack(Items.LEATHER, 1),
                        false)
                .build(recipeOutput, MekUt.rl("metallurgic_infusing/leather"));
        PressurizedReactionRecipeBuilder
                .reaction(
                        IngredientCreatorAccess.item().from(MekanismItems.SUBSTRATE, 1),
                        IngredientCreatorAccess.fluid().from(MekanismTags.Fluids.OXYGEN, 20),
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekUtChemicals.PROPYLENE, 1000L),
                        100,
                        MekUtChemicals.POLYPROPYLENE.asStack(1000L))
                .build(recipeOutput, MekUt.rl("pressurized_reaction/polypropylene"));
        PressurizedReactionRecipeBuilder
                .reaction(
                        IngredientCreatorAccess.item().from(MekanismItems.SUBSTRATE, 1),
                        IngredientCreatorAccess.fluid().from(MekanismTags.Fluids.OXYGEN, 20),
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekUtChemicals.CHLOROETHYLENE, 1000L),
                        100,
                        MekUtChemicals.POLYVINYL_CHLORIDE.asStack(1000L))
                .build(recipeOutput, MekUt.rl("pressurized_reaction/polyvinyl_chloride"));
        ChemicalCrystallizerRecipeBuilder
                .crystallizing(
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekUtChemicals.RARE_EARTHS, 100L),
                        MekUtItems.RARE_EARTH_DUST.asStack(1))
                .build(recipeOutput, MekUt.rl("crystallizing/rare_earth_dust"));
        ChemicalDissolutionRecipeBuilder
                .dissolution(
                        IngredientCreatorAccess.item().from(MekUtTags.Items.GEMS_SALTPETER, 1),
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.SULFURIC_ACID, 1L),
                        MekUtChemicals.NITRIC_ACID.asStack(100L),
                        true)
                .build(recipeOutput, MekUt.rl("dissolution/nitric_acid"));

    }

}
