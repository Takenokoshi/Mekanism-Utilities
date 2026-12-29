package takenokoshi.mekut.datagen.recipe;

import java.util.concurrent.CompletableFuture;

import mekanism.api.datagen.recipe.builder.ChemicalToChemicalRecipeBuilder;
import mekanism.api.datagen.recipe.builder.ItemStackToItemStackRecipeBuilder;
import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.Tags;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.registries.MekUtChemicals;
import takenokoshi.mekut.common.registries.MekUtItems;
import takenokoshi.mekut.datagen.recipe.builder.MekUtItemStackToItemStackRecipeBuilder;

public class MekUtRecipeProvider extends RecipeProvider {

    public MekUtRecipeProvider(PackOutput output, CompletableFuture<Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        ChemicalConversionRecipeProvider.buildRecipes(recipeOutput);
        ChemicalExtractingRecipeProvider.buildRecipes(recipeOutput);
        ControlCircuitRecipeProvider.buildRecipes(recipeOutput, RecipeProvider::has);
        CraftingRecipeProvider.buildRecipes(recipeOutput, RecipeProvider::has);
        FabricationRecipeProvider.buildRecipes(recipeOutput);
        FreezingRecipeProvider.buildRecipes(recipeOutput);
        MetallurgicInfusingRecipeProvider.buildRecipes(recipeOutput);
        MobItemRecipeProvider.buildRecipes(recipeOutput);
        NeutronIrradiationRecipeProvider.buildRecipes(recipeOutput);
        ProcessingRecipeProvider.buildRecipes(recipeOutput);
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
        ChemicalToChemicalRecipeBuilder
                .activating(
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekUtChemicals.THORIUM, 10L),
                        MekUtChemicals.URANIUM_233.asStack(1L))
                .build(recipeOutput, MekUt.rl("activating/uranium-233"));
        MekUtItemStackToItemStackRecipeBuilder
                .charging(
                        IngredientCreatorAccess.item().from(MekUtItems.INACTIVE_MAGNET, 1),
                        MekUtItems.MAGNET.asStack(1))
                .build(recipeOutput, MekUt.rl("charging/magnet"));

    }

}
