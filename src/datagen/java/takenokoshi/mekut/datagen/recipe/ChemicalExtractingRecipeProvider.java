package takenokoshi.mekut.datagen.recipe;

import mekanism.api.chemical.ChemicalStack;
import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import mekanism.common.registries.MekanismChemicals;
import mekanism.common.resource.PrimaryResource;
import net.minecraft.data.recipes.RecipeOutput;
import net.neoforged.neoforge.common.Tags;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.registries.MekUtChemicals;
import takenokoshi.mekut.common.registries.MekUtMetalType;
import takenokoshi.mekut.datagen.recipe.builder.MekUtRecipeBuilder;

class ChemicalExtractingRecipeProvider {

    static void buildRecipes(RecipeOutput recipeOutput) {
        MekUtRecipeBuilder
                .chemicalExtracting(
                        IngredientCreatorAccess.fluid().from(Tags.Fluids.WATER, 1000),
                        IngredientCreatorAccess.chemicalStack().fromHolder(
                                MekanismChemicals.PROCESSED_RESOURCES.get(PrimaryResource.IRON).getDelegate(),
                                200L),
                        new ChemicalStack(
                                MekanismChemicals.PROCESSED_RESOURCES.get(PrimaryResource.IRON).getCleanSlurry(),
                                200L),
                        MekUtChemicals.METAL_CLEAN_SLURRIES.get(MekUtMetalType.NICKEL).asStack(40L))
                .build(recipeOutput, MekUt.rl("chemical_extracting/clean_iron_slurry"));
        MekUtRecipeBuilder
                .chemicalExtracting(
                        IngredientCreatorAccess.fluid().from(Tags.Fluids.WATER, 1000),
                        IngredientCreatorAccess.chemicalStack()
                                .fromHolder(MekUtChemicals.METAL_DIRTY_SLURRIES.get(MekUtMetalType.NICKEL), 200L),
                        MekUtChemicals.METAL_CLEAN_SLURRIES.get(MekUtMetalType.NICKEL).asStack(200L),
                        MekUtChemicals.METAL_CLEAN_SLURRIES.get(MekUtMetalType.PLATINUM).asStack(40L))
                .build(recipeOutput, MekUt.rl("chemical_extracting/clean_nickel_slurry"));
        MekUtRecipeBuilder
                .chemicalExtracting(
                        IngredientCreatorAccess.fluid().from(Tags.Fluids.WATER, 1000),
                        IngredientCreatorAccess.chemicalStack().fromHolder(
                                MekanismChemicals.PROCESSED_RESOURCES.get(PrimaryResource.OSMIUM).getDelegate(),
                                200L),
                        new ChemicalStack(
                                MekanismChemicals.PROCESSED_RESOURCES.get(PrimaryResource.OSMIUM).getCleanSlurry(),
                                200L),
                        MekUtChemicals.METAL_CLEAN_SLURRIES.get(MekUtMetalType.IRIDIUM).asStack(40L))
                .build(recipeOutput, MekUt.rl("chemical_extracting/clean_osmium_slurry"));
        MekUtRecipeBuilder
                .chemicalExtracting(
                        IngredientCreatorAccess.fluid().from(Tags.Fluids.WATER, 1000),
                        IngredientCreatorAccess.chemicalStack()
                                .fromHolder(MekUtChemicals.METAL_DIRTY_SLURRIES.get(MekUtMetalType.IRIDIUM), 200L),
                        MekUtChemicals.METAL_CLEAN_SLURRIES.get(MekUtMetalType.IRIDIUM).asStack(200L),
                        new ChemicalStack(
                                MekanismChemicals.PROCESSED_RESOURCES.get(PrimaryResource.OSMIUM).getCleanSlurry(),
                                40L))
                .build(recipeOutput, MekUt.rl("chemical_extracting/clean_iridium_slurry"));
        MekUtRecipeBuilder
                .chemicalExtracting(
                        IngredientCreatorAccess.fluid().from(Tags.Fluids.WATER, 1000),
                        IngredientCreatorAccess.chemicalStack().fromHolder(
                                MekanismChemicals.PROCESSED_RESOURCES.get(PrimaryResource.URANIUM).getDelegate(),
                                200L),
                        new ChemicalStack(
                                MekanismChemicals.PROCESSED_RESOURCES.get(PrimaryResource.URANIUM).getCleanSlurry(),
                                200L),
                        new ChemicalStack(
                                MekanismChemicals.PROCESSED_RESOURCES.get(PrimaryResource.LEAD).getCleanSlurry(),
                                40L))
                .build(recipeOutput, MekUt.rl("chemical_extracting/clean_uranium_slurry"));
        MekUtRecipeBuilder
                .chemicalExtracting(
                        IngredientCreatorAccess.fluid().from(Tags.Fluids.WATER, 1000),
                        IngredientCreatorAccess.chemicalStack().fromHolder(
                                MekanismChemicals.PROCESSED_RESOURCES.get(PrimaryResource.TIN).getDelegate(),
                                200L),
                        new ChemicalStack(
                                MekanismChemicals.PROCESSED_RESOURCES.get(PrimaryResource.TIN).getCleanSlurry(),
                                200L),
                        MekUtChemicals.METAL_CLEAN_SLURRIES.get(MekUtMetalType.ZINC).asStack(40L))
                .build(recipeOutput, MekUt.rl("chemical_extracting/clean_tin_slurry"));
        MekUtRecipeBuilder
                .chemicalExtracting(
                        IngredientCreatorAccess.fluid().from(Tags.Fluids.WATER, 1000),
                        IngredientCreatorAccess.chemicalStack()
                                .fromHolder(MekUtChemicals.METAL_DIRTY_SLURRIES.get(MekUtMetalType.PLATINUM), 200L),
                        MekUtChemicals.METAL_CLEAN_SLURRIES.get(MekUtMetalType.PLATINUM).asStack(200L),
                        new ChemicalStack(
                                MekanismChemicals.PROCESSED_RESOURCES.get(PrimaryResource.GOLD).getCleanSlurry(),
                                40L))
                .build(recipeOutput, MekUt.rl("chemical_extracting/clean_platinum_slurry"));
        MekUtRecipeBuilder
                .chemicalExtracting(
                        IngredientCreatorAccess.fluid().from(Tags.Fluids.WATER, 1000),
                        IngredientCreatorAccess.chemicalStack()
                                .fromHolder(MekUtChemicals.METAL_DIRTY_SLURRIES.get(MekUtMetalType.TUNGSTEN), 200L),
                        MekUtChemicals.METAL_CLEAN_SLURRIES.get(MekUtMetalType.TUNGSTEN).asStack(200L),
                        new ChemicalStack(
                                MekanismChemicals.PROCESSED_RESOURCES.get(PrimaryResource.TIN).getCleanSlurry(),
                                40L))
                .build(recipeOutput, MekUt.rl("chemical_extracting/clean_tungsten_slurry"));
        MekUtRecipeBuilder
                .chemicalExtracting(
                        IngredientCreatorAccess.fluid().from(Tags.Fluids.WATER, 1000),
                        IngredientCreatorAccess.chemicalStack()
                                .fromHolder(MekUtChemicals.METAL_DIRTY_SLURRIES.get(MekUtMetalType.ALUMINUM), 200L),
                        MekUtChemicals.METAL_CLEAN_SLURRIES.get(MekUtMetalType.ALUMINUM).asStack(200L),
                        MekUtChemicals.METAL_CLEAN_SLURRIES.get(MekUtMetalType.TITANIUM).asStack(40L))
                .build(recipeOutput, MekUt.rl("chemical_extracting/clean_aluminum_slurry"));
        MekUtRecipeBuilder
                .chemicalExtracting(
                        IngredientCreatorAccess.fluid().from(Tags.Fluids.WATER, 1000),
                        IngredientCreatorAccess.chemicalStack()
                                .fromHolder(MekUtChemicals.METAL_DIRTY_SLURRIES.get(MekUtMetalType.COBALT), 200L),
                        MekUtChemicals.METAL_CLEAN_SLURRIES.get(MekUtMetalType.COBALT).asStack(200L),
                        MekUtChemicals.METAL_CLEAN_SLURRIES.get(MekUtMetalType.NICKEL).asStack(40L))
                .build(recipeOutput, MekUt.rl("chemical_extracting/clean_cobalt_slurry"));
        MekUtRecipeBuilder
                .chemicalExtracting(
                        IngredientCreatorAccess.fluid().from(Tags.Fluids.WATER, 1000),
                        IngredientCreatorAccess.chemicalStack()
                                .fromHolder(MekUtChemicals.METAL_DIRTY_SLURRIES.get(MekUtMetalType.TITANIUM), 200L),
                        MekUtChemicals.METAL_CLEAN_SLURRIES.get(MekUtMetalType.TITANIUM).asStack(200L),
                        new ChemicalStack(
                                MekanismChemicals.PROCESSED_RESOURCES.get(PrimaryResource.IRON).getCleanSlurry(),
                                40L))
                .build(recipeOutput, MekUt.rl("chemical_extracting/clean_titanium_slurry"));
        MekUtRecipeBuilder
                .chemicalExtracting(
                        IngredientCreatorAccess.fluid().from(Tags.Fluids.WATER, 1000),
                        IngredientCreatorAccess.chemicalStack()
                                .fromHolder(MekUtChemicals.METAL_DIRTY_SLURRIES.get(MekUtMetalType.CHROMIUM), 200L),
                        MekUtChemicals.METAL_CLEAN_SLURRIES.get(MekUtMetalType.CHROMIUM).asStack(200L),
                        new ChemicalStack(
                                MekanismChemicals.PROCESSED_RESOURCES.get(PrimaryResource.IRON).getCleanSlurry(),
                                40L))
                .build(recipeOutput, MekUt.rl("chemical_extracting/clean_chromium_slurry"));
        MekUtRecipeBuilder
                .chemicalExtracting(
                        IngredientCreatorAccess.fluid().from(Tags.Fluids.WATER, 1000),
                        IngredientCreatorAccess.chemicalStack()
                                .fromHolder(MekUtChemicals.METAL_DIRTY_SLURRIES.get(MekUtMetalType.ZINC), 200L),
                        MekUtChemicals.METAL_CLEAN_SLURRIES.get(MekUtMetalType.ZINC).asStack(200L),
                        new ChemicalStack(
                                MekanismChemicals.PROCESSED_RESOURCES.get(PrimaryResource.LEAD).getCleanSlurry(),
                                40L))
                .build(recipeOutput, MekUt.rl("chemical_extracting/clean_zinc_slurry"));
        MekUtRecipeBuilder
                .chemicalExtracting(
                        IngredientCreatorAccess.fluid().from(Tags.Fluids.WATER, 1000),
                        IngredientCreatorAccess.chemicalStack()
                                .fromHolder(MekUtChemicals.METAL_DIRTY_SLURRIES.get(MekUtMetalType.REDSTONE), 200L),
                        MekUtChemicals.METAL_CLEAN_SLURRIES.get(MekUtMetalType.REDSTONE).asStack(200L),
                        new ChemicalStack(
                                MekanismChemicals.PROCESSED_RESOURCES.get(PrimaryResource.COPPER).getCleanSlurry(),
                                40L))
                .build(recipeOutput, MekUt.rl("chemical_extracting/clean_redstone_slurry"));
        MekUtRecipeBuilder
                .chemicalExtracting(
                        IngredientCreatorAccess.fluid().from(Tags.Fluids.WATER, 40),
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.URANIUM_HEXAFLUORIDE, 20L),
                        MekanismChemicals.FISSILE_FUEL.asStack(20L),
                        MekUtChemicals.DEPLETED_URANIUM.asStack(20L))
                .build(recipeOutput, MekUt.rl("chemical_extracting/fissile_fuel"));
        MekUtRecipeBuilder
                .chemicalExtracting(
                        IngredientCreatorAccess.fluid().from(Tags.Fluids.LAVA, 1),
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekUtChemicals.I_II_DICHLOROETHANE, 100L),
                        MekUtChemicals.CHLOROETHYLENE.asStack(100L),
                        MekanismChemicals.HYDROGEN_CHLORIDE.asStack(100L))
                .build(recipeOutput, MekUt.rl("chemical_extracting/chloroethylene"));
        MekUtRecipeBuilder
                .chemicalExtracting(
                        IngredientCreatorAccess.fluid().from(Tags.Fluids.WATER, 40),
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekUtChemicals.DECAYED_NUCLEAR_WASTE, 200L),
                        MekUtChemicals.RARE_EARTHS.asStack(200L),
                        MekanismChemicals.TIN.asStack(200L))
                .build(recipeOutput, MekUt.rl("chemical_extracting/rare_earths"));
    }
}
