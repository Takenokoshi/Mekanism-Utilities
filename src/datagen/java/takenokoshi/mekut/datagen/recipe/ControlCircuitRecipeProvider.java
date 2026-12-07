package takenokoshi.mekut.datagen.recipe;

import java.util.function.Function;

import mekanism.api.datagen.recipe.builder.ItemStackChemicalToItemStackRecipeBuilder;
import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import mekanism.common.registries.MekanismChemicals;
import mekanism.common.resource.PrimaryResource;
import mekanism.common.resource.ResourceType;
import mekanism.common.tags.MekanismTags;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.world.level.ItemLike;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.registries.MekUtChemicals;
import takenokoshi.mekut.common.registries.MekUtItems;

public class ControlCircuitRecipeProvider {
    static void buildRecipes(
            RecipeOutput recipeOutput,
            Function<ItemLike, Criterion<InventoryChangeTrigger.TriggerInstance>> has) {
        ItemStackChemicalToItemStackRecipeBuilder
                .metallurgicInfusing(
                        IngredientCreatorAccess.item().from(
                                MekanismTags.Items.PROCESSED_RESOURCES.get(ResourceType.INGOT, PrimaryResource.OSMIUM),
                                1),
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekUtChemicals.GLOWSTONE, 20),
                        MekUtItems.STANDARD_CONTROL_CIRCUIT.asStack(1),
                        false)
                .build(recipeOutput, MekUt.rl("control_circuit/standard"));
        ShapedRecipeBuilder
                .shaped(RecipeCategory.REDSTONE, MekUtItems.EXTENDED_CONTROL_CIRCUIT.asStack(1))
                .define('A', MekUtItems.PINK_ALLOY)
                .define('C', MekUtItems.STANDARD_CONTROL_CIRCUIT)
                .pattern("ACA")
                .unlockedBy("unlock", has.apply(MekUtItems.STANDARD_CONTROL_CIRCUIT))
                .save(recipeOutput, MekUt.rl("control_circuit/extended"));
        ShapedRecipeBuilder
                .shaped(RecipeCategory.REDSTONE, MekUtItems.PRECISION_CONTROL_CIRCUIT.asStack(1))
                .define('A', MekUtItems.GREEN_ALLOY)
                .define('C', MekUtItems.EXTENDED_CONTROL_CIRCUIT)
                .pattern("ACA")
                .unlockedBy("unlock", has.apply(MekUtItems.EXTENDED_CONTROL_CIRCUIT))
                .save(recipeOutput, MekUt.rl("control_circuit/precision"));
        ShapedRecipeBuilder
                .shaped(RecipeCategory.REDSTONE, MekUtItems.MULTILAYER_CONTROL_CIRCUIT.asStack(1))
                .define('A', MekUtItems.ORANGE_ALLOY)
                .define('C', MekUtItems.PRECISION_CONTROL_CIRCUIT)
                .pattern("ACA")
                .unlockedBy("unlock", has.apply(MekUtItems.PRECISION_CONTROL_CIRCUIT))
                .save(recipeOutput, MekUt.rl("control_circuit/multilayer"));
        ItemStackChemicalToItemStackRecipeBuilder
                .metallurgicInfusing(
                        IngredientCreatorAccess.item().from(MekUtItems.STANDARD_CONTROL_CIRCUIT, 1),
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.REDSTONE, 60),
                        MekUtItems.EXTENDED_CONTROL_CIRCUIT.asStack(1),
                        false)
                .build(recipeOutput, MekUt.rl("control_circuit/infused_extended"));
        ItemStackChemicalToItemStackRecipeBuilder
                .metallurgicInfusing(
                        IngredientCreatorAccess.item().from(MekUtItems.EXTENDED_CONTROL_CIRCUIT, 1),
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekUtChemicals.EMERALD, 120),
                        MekUtItems.PRECISION_CONTROL_CIRCUIT.asStack(1),
                        false)
                .build(recipeOutput, MekUt.rl("control_circuit/infused_precision"));
        ItemStackChemicalToItemStackRecipeBuilder
                .metallurgicInfusing(
                        IngredientCreatorAccess.item().from(MekUtItems.PRECISION_CONTROL_CIRCUIT, 1),
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.LITHIUM, 240),
                        MekUtItems.MULTILAYER_CONTROL_CIRCUIT.asStack(1),
                        false)
                .build(recipeOutput, MekUt.rl("control_circuit/infused_multilayer"));
    }
}
