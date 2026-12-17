package takenokoshi.mekut.datagen.recipe;

import java.util.concurrent.CompletableFuture;

import mekanism.api.datagen.recipe.builder.ItemStackToItemStackRecipeBuilder;
import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import mekanism.common.registries.MekanismChemicals;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.Tags;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.registries.MekUtItems;
import takenokoshi.mekut.datagen.recipe.builder.MekUtItemStackToItemStackRecipeBuilder;
import takenokoshi.mekut.datagen.recipe.builder.SpallationRecipeBuilder;

public class MekUtRecipeProvider extends RecipeProvider {

    public MekUtRecipeProvider(PackOutput output, CompletableFuture<Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        ChemicalConversionRecipeProvider.buildRecipes(recipeOutput);
        ControlCircuitRecipeProvider.buildRecipes(recipeOutput, RecipeProvider::has);
        CraftingRecipeProvider.buildRecipes(recipeOutput, RecipeProvider::has);
        FreezingRecipeProvider.buildRecipes(recipeOutput);
        MetallurgicInfusingRecipeProvider.buildRecipes(recipeOutput);
        MobItemRecipeProvider.buildRecipes(recipeOutput);
        ProcessingRecipeProvider.buildRecipes(recipeOutput);
        SqueezingRecipeProvider.buildRecipes(recipeOutput);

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

        SpallationRecipeBuilder
                .spallation(
                        IngredientCreatorAccess.chemicalStack().fromHolder(MekanismChemicals.SPENT_NUCLEAR_WASTE, 10))
                .proton(1.0D)
                .neutron(1.0D)
                .addOutput(MekanismChemicals.GOLD.asStack(10L))
                .build(recipeOutput, MekUt.rl("spallation/test"));
    }

}
