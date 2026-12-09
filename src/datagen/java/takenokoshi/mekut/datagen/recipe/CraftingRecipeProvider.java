package takenokoshi.mekut.datagen.recipe;

import java.util.function.Function;

import mekanism.common.registries.MekanismBlocks;
import mekanism.common.tags.MekanismTags;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.Tags;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.registries.MekUtItems;
import takenokoshi.mekut.common.registries.MekUtMachines;

public class CraftingRecipeProvider {

    static void buildRecipes(
            RecipeOutput recipeOutput,
            Function<ItemLike, Criterion<InventoryChangeTrigger.TriggerInstance>> has) {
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
    }
}
