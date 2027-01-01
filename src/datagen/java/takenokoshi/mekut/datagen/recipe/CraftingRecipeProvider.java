package takenokoshi.mekut.datagen.recipe;

import java.util.function.Function;

import mekanism.common.registries.MekanismBlocks;
import mekanism.common.resource.PrimaryResource;
import mekanism.common.resource.ResourceType;
import mekanism.common.tags.MekanismTags;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.Tags;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.recipe.ingredient.SpawnerCardbordBoxIngredient;
import takenokoshi.mekut.common.registries.MekUtBlocks;
import takenokoshi.mekut.common.registries.MekUtItems;
import takenokoshi.mekut.common.registries.MekUtMachines;

class CraftingRecipeProvider {

    static void buildRecipes(
            RecipeOutput recipeOutput,
            Function<ItemLike, Criterion<InventoryChangeTrigger.TriggerInstance>> has) {
        ShapedRecipeBuilder
                .shaped(RecipeCategory.REDSTONE, MekUtMachines.BREEDING_CHAMBER)
                .define('S', MekanismBlocks.STEEL_CASING)
                .define('C', MekUtItems.PRECISION_CONTROL_CIRCUIT)
                .define('A', MekanismTags.Items.INGOTS_REFINED_GLOWSTONE)
                .define('G', Items.GOLDEN_APPLE)
                .pattern("ACA")
                .pattern("GSG")
                .pattern("ACA")
                .unlockedBy("unlock", has.apply(MekUtItems.PRECISION_CONTROL_CIRCUIT))
                .save(recipeOutput, MekUt.rl("crafting/breeding_chamber"));
        ShapedRecipeBuilder
                .shaped(RecipeCategory.REDSTONE, MekUtMachines.BUTCHERING_MACHINE)
                .define('S', MekanismBlocks.STEEL_CASING)
                .define('C', MekUtItems.MULTILAYER_CONTROL_CIRCUIT)
                .define('T', Items.IRON_SWORD)
                .define('A', Tags.Items.NETHER_STARS)
                .pattern("ACA")
                .pattern("TST")
                .pattern("ACA")
                .unlockedBy("unlock", has.apply(MekUtItems.MULTILAYER_CONTROL_CIRCUIT))
                .save(recipeOutput, MekUt.rl("crafting/butchering_machine"));
        ShapedRecipeBuilder
                .shaped(RecipeCategory.REDSTONE, MekUtMachines.CHARGING_MACHINE)
                .define('S', MekanismBlocks.STEEL_CASING)
                .define('C', MekUtItems.EXTENDED_CONTROL_CIRCUIT)
                .define('A', MekUtItems.PINK_ALLOY)
                .define('T', Items.LIGHTNING_ROD)
                .pattern("ACA")
                .pattern("TST")
                .pattern("ACA")
                .unlockedBy("unlock", has.apply(MekUtItems.EXTENDED_CONTROL_CIRCUIT))
                .save(recipeOutput, MekUt.rl("crafting/charging_machine"));
        ShapedRecipeBuilder
                .shaped(RecipeCategory.REDSTONE, MekUtMachines.FABRICATION_MACHINE)
                .define('S', MekanismBlocks.STEEL_CASING)
                .define('C', MekUtItems.EXTENDED_CONTROL_CIRCUIT)
                .define('A', MekUtItems.PINK_ALLOY)
                .define('T', Items.CRAFTER)
                .pattern("ACA")
                .pattern("TST")
                .pattern("ACA")
                .unlockedBy("unlock", has.apply(MekUtItems.EXTENDED_CONTROL_CIRCUIT))
                .save(recipeOutput, MekUt.rl("crafting/fabrication_machine"));
        ShapedRecipeBuilder
                .shaped(RecipeCategory.REDSTONE, MekUtMachines.FEEDING_CHAMBER)
                .define('S', MekanismBlocks.STEEL_CASING)
                .define('C', MekUtItems.PRECISION_CONTROL_CIRCUIT)
                .define('A', MekanismTags.Items.INGOTS_BRONZE)
                .define('T', Items.GOLDEN_APPLE)
                .pattern("ACA")
                .pattern("TST")
                .pattern("ACA")
                .unlockedBy("unlock", has.apply(MekUtItems.PRECISION_CONTROL_CIRCUIT))
                .save(recipeOutput, MekUt.rl("crafting/feeding_chamber"));
        ShapedRecipeBuilder
                .shaped(RecipeCategory.REDSTONE, MekUtMachines.FREEZING_MACHINE)
                .define('S', MekanismBlocks.STEEL_CASING)
                .define('C', MekUtItems.STANDARD_CONTROL_CIRCUIT)
                .define('A', Tags.Items.INGOTS_IRON)
                .define('T', MekanismBlocks.BASIC_FLUID_TANK)
                .define('P', MekanismTags.Items.PERSONAL_STORAGE)
                .pattern("ACA")
                .pattern("TSP")
                .pattern("ACA")
                .unlockedBy("unlock", has.apply(MekUtItems.STANDARD_CONTROL_CIRCUIT))
                .save(recipeOutput, MekUt.rl("crafting/freezing_machine"));
        ShapedRecipeBuilder
                .shaped(RecipeCategory.REDSTONE, MekUtMachines.HYDRAULIC_EXTRACTOR)
                .define('S', MekanismBlocks.STEEL_CASING)
                .define('C', MekUtItems.EXTENDED_CONTROL_CIRCUIT)
                .define('A', MekUtItems.PINK_ALLOY)
                .define('B', Items.WATER_BUCKET)
                .pattern("ACA")
                .pattern("BSB")
                .pattern("ACA")
                .unlockedBy("unlock", has.apply(MekUtItems.EXTENDED_CONTROL_CIRCUIT))
                .save(recipeOutput, MekUt.rl("crafting/hydraulic_extractor"));
        ShapedRecipeBuilder
                .shaped(RecipeCategory.REDSTONE, MekUtMachines.LIFE_SYNTHESIZER)
                .define('S', MekanismBlocks.COMBINER)
                .define('C', MekUtItems.MULTILAYER_CONTROL_CIRCUIT)
                .define('A', MekUtItems.ORANGE_ALLOY)
                .define('B', Tags.Items.NETHER_STARS)
                .pattern("ACA")
                .pattern("BSB")
                .pattern("ACA")
                .unlockedBy("unlock", has.apply(MekUtItems.MULTILAYER_CONTROL_CIRCUIT))
                .save(recipeOutput, MekUt.rl("crafting/life_synthesizer"));
        ShapedRecipeBuilder
                .shaped(RecipeCategory.REDSTONE, MekUtMachines.MINERAL_EXTRACTOR)
                .define('S', MekanismBlocks.ENRICHMENT_CHAMBER)
                .define('C', MekUtItems.EXTENDED_CONTROL_CIRCUIT)
                .define('A', MekUtItems.PINK_ALLOY)
                .define('I', MekanismTags.Items.INGOTS_BRONZE)
                .pattern("ACA")
                .pattern("ISI")
                .pattern("ACA")
                .unlockedBy("unlock", has.apply(MekUtItems.EXTENDED_CONTROL_CIRCUIT))
                .save(recipeOutput, MekUt.rl("crafting/mineral_extractor"));
        ShapedRecipeBuilder
                .shaped(RecipeCategory.REDSTONE, MekUtMachines.SCULK_EXTRACTOR)
                .define('S', MekanismBlocks.STEEL_CASING)
                .define('C', MekUtItems.PRECISION_CONTROL_CIRCUIT)
                .define('A', MekanismTags.Items.INGOTS_REFINED_OBSIDIAN)
                .define('T', Items.SCULK_CATALYST)
                .pattern("ACA")
                .pattern("TST")
                .pattern("ACA")
                .unlockedBy("unlock", has.apply(MekUtItems.PRECISION_CONTROL_CIRCUIT))
                .save(recipeOutput, MekUt.rl("crafting/sculk_extractor"));
        ShapedRecipeBuilder
                .shaped(RecipeCategory.REDSTONE, MekUtMachines.SHEARING_MACHINE)
                .define('S', MekanismBlocks.STEEL_CASING)
                .define('C', MekUtItems.PRECISION_CONTROL_CIRCUIT)
                .define('A', Tags.Items.INGOTS_GOLD)
                .define('T', Items.SHEARS)
                .pattern("ACA")
                .pattern("TST")
                .pattern("ACA")
                .unlockedBy("unlock", has.apply(MekUtItems.PRECISION_CONTROL_CIRCUIT))
                .save(recipeOutput, MekUt.rl("crafting/shearing_machine"));
        ShapedRecipeBuilder
                .shaped(RecipeCategory.REDSTONE, MekUtMachines.SPAWNING_CHAMBER)
                .define('S', MekanismBlocks.STEEL_CASING)
                .define('C', MekUtItems.MULTILAYER_CONTROL_CIRCUIT)
                .define('A', MekanismTags.Items.INGOTS_REFINED_OBSIDIAN)
                .define('T', SpawnerCardbordBoxIngredient.INSTANCE.toVanilla())
                .pattern("ACA")
                .pattern("TST")
                .pattern("ACA")
                .unlockedBy("unlock", has.apply(MekUtItems.MULTILAYER_CONTROL_CIRCUIT))
                .save(recipeOutput, MekUt.rl("crafting/spawning_chamber"));
        ShapedRecipeBuilder
                .shaped(RecipeCategory.REDSTONE, MekUtMachines.SQUEEZER)
                .define('S', MekanismBlocks.STEEL_CASING)
                .define('C', MekUtItems.EXTENDED_CONTROL_CIRCUIT)
                .define('A', MekanismTags.Items.INGOTS_BRONZE)
                .define('P', Items.PISTON)
                .pattern("ACA")
                .pattern("PSP")
                .pattern("ACA")
                .unlockedBy("unlock", has.apply(MekUtItems.EXTENDED_CONTROL_CIRCUIT))
                .save(recipeOutput, MekUt.rl("crafting/squeezer"));
        ShapedRecipeBuilder
                .shaped(RecipeCategory.REDSTONE, MekUtMachines.SUBMATERIAL_CONVERTER)
                .define('S', MekanismBlocks.BASIC_CHEMICAL_TANK)
                .define('G', MekanismTags.Items.ENRICHED_GOLD)
                .define('A', MekUtItems.PINK_ALLOY)
                .define('T', MekanismTags.Items.ENRICHED_TIN)
                .pattern("AGA")
                .pattern("TST")
                .pattern("AGA")
                .unlockedBy("unlock", has.apply(MekUtItems.PINK_ALLOY))
                .save(recipeOutput, MekUt.rl("crafting/submaterial_converter"));
        ShapedRecipeBuilder
                .shaped(RecipeCategory.MISC, MekUtMachines.RATIO_DISTRIBUTION_DEVICE)
                .define('S', MekanismTags.Items.PERSONAL_STORAGE)
                .define('D', MekanismBlocks.DYNAMIC_VALVE)
                .define('C', MekUtItems.STANDARD_CONTROL_CIRCUIT)
                .pattern("DCD")
                .pattern("CSC")
                .pattern("DCD")
                .unlockedBy("unlock", has.apply(MekUtItems.STANDARD_CONTROL_CIRCUIT))
                .save(recipeOutput, MekUt.rl("crafting/ratio_distribution_device"));

        ShapedRecipeBuilder
                .shaped(RecipeCategory.REDSTONE, MekUtItems.BASIC_STANDARD_TIER_INSTALLER)
                .define('P', ItemTags.PLANKS)
                .define('I', Tags.Items.INGOTS_IRON)
                .define('C', MekanismTags.Items.CIRCUITS_BASIC)
                .define('A', MekanismTags.Items.ALLOYS_BASIC)
                .define('D', MekUtItems.STANDARD_CONTROL_CIRCUIT)
                .define('B', Tags.Items.DUSTS_REDSTONE)
                .pattern("ACA")
                .pattern("IPI")
                .pattern("BDB")
                .unlockedBy("unlock", has.apply(MekUtItems.STANDARD_CONTROL_CIRCUIT))
                .save(recipeOutput, MekUt.rl("tier_installer/basic_standard"));
        ShapedRecipeBuilder
                .shaped(RecipeCategory.REDSTONE, MekUtItems.ADVANCED_EXTENDED_TIER_INSTALLER)
                .define('P', ItemTags.PLANKS)
                .define('I', MekanismTags.Items.PROCESSED_RESOURCES.get(ResourceType.INGOT, PrimaryResource.OSMIUM))
                .define('C', MekanismTags.Items.CIRCUITS_ADVANCED)
                .define('A', MekanismTags.Items.ALLOYS_INFUSED)
                .define('D', MekUtItems.EXTENDED_CONTROL_CIRCUIT)
                .define('B', MekUtItems.PINK_ALLOY)
                .pattern("ACA")
                .pattern("IPI")
                .pattern("BDB")
                .unlockedBy("unlock", has.apply(MekUtItems.EXTENDED_CONTROL_CIRCUIT))
                .save(recipeOutput, MekUt.rl("tier_installer/advanced_extended"));
        ShapedRecipeBuilder
                .shaped(RecipeCategory.REDSTONE, MekUtItems.ELITE_PRECISION_TIER_INSTALLER)
                .define('P', ItemTags.PLANKS)
                .define('I', Tags.Items.INGOTS_GOLD)
                .define('C', MekanismTags.Items.CIRCUITS_ELITE)
                .define('A', MekanismTags.Items.ALLOYS_REINFORCED)
                .define('D', MekUtItems.PRECISION_CONTROL_CIRCUIT)
                .define('B', MekUtItems.GREEN_ALLOY)
                .pattern("ACA")
                .pattern("IPI")
                .pattern("BDB")
                .unlockedBy("unlock", has.apply(MekUtItems.PRECISION_CONTROL_CIRCUIT))
                .save(recipeOutput, MekUt.rl("tier_installer/elite_precision"));
        ShapedRecipeBuilder
                .shaped(RecipeCategory.REDSTONE, MekUtItems.ULTIMATE_MULTILAYER_TIER_INSTALLER)
                .define('P', ItemTags.PLANKS)
                .define('I', Tags.Items.GEMS_DIAMOND)
                .define('C', MekanismTags.Items.CIRCUITS_ULTIMATE)
                .define('A', MekanismTags.Items.ALLOYS_ATOMIC)
                .define('D', MekUtItems.MULTILAYER_CONTROL_CIRCUIT)
                .define('B', MekUtItems.ORANGE_ALLOY)
                .pattern("ACA")
                .pattern("IPI")
                .pattern("BDB")
                .unlockedBy("unlock", has.apply(MekUtItems.MULTILAYER_CONTROL_CIRCUIT))
                .save(recipeOutput, MekUt.rl("tier_installer/ultimate_multilayer"));
        ShapelessRecipeBuilder
                .shapeless(RecipeCategory.REDSTONE, MekUtItems.ULTIMATE_MULTILAYER_DIRECT_INSTALLER)
                .requires(MekUtItems.BASIC_STANDARD_TIER_INSTALLER)
                .requires(MekUtItems.ADVANCED_EXTENDED_TIER_INSTALLER)
                .requires(MekUtItems.ELITE_PRECISION_TIER_INSTALLER)
                .requires(MekUtItems.ULTIMATE_MULTILAYER_TIER_INSTALLER)
                .unlockedBy("unlock", has.apply(MekUtItems.ULTIMATE_MULTILAYER_TIER_INSTALLER))
                .save(recipeOutput, MekUt.rl("tier_installer/direct"));

        ShapedRecipeBuilder
                .shaped(RecipeCategory.REDSTONE, MekUtBlocks.BEAM_INTERFACE)
                .define('C', MekUtBlocks.OBSIDIAN_CASING)
                .define('D', MekUtItems.MULTILAYER_CONTROL_CIRCUIT)
                .pattern(" C ")
                .pattern("CDC")
                .pattern(" C ")
                .unlockedBy("unlock", has.apply(MekUtBlocks.OBSIDIAN_CASING))
                .save(recipeOutput, MekUt.rl("crafting/beam_interface"));
        ShapedRecipeBuilder
                .shaped(RecipeCategory.REDSTONE, MekUtBlocks.QUANTUM_PORT)
                .define('C', MekUtBlocks.QUANTUM_CASING)
                .define('D', MekUtItems.MULTILAYER_CONTROL_CIRCUIT)
                .pattern(" C ")
                .pattern("CDC")
                .pattern(" C ")
                .unlockedBy("unlock", has.apply(MekUtBlocks.QUANTUM_CASING))
                .save(recipeOutput, MekUt.rl("crafting/qfr_port"));
        ShapedRecipeBuilder
                .shaped(RecipeCategory.REDSTONE, MekUtItems.PRECISION_UPGRADE)
                .define('A', MekanismTags.Items.ALLOYS_INFUSED)
                .define('G', Tags.Items.GLASS_BLOCKS)
                .define('C', MekUtItems.PRECISION_CONTROL_CIRCUIT)
                .pattern(" G ")
                .pattern("ACA")
                .pattern(" G ")
                .unlockedBy("unlock", has.apply(MekUtItems.PRECISION_CONTROL_CIRCUIT))
                .save(recipeOutput, MekUt.rl("crafting/precision_upgrade"));
    }
}
