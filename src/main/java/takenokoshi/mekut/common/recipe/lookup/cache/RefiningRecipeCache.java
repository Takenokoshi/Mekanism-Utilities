package takenokoshi.mekut.common.recipe.lookup.cache;

import java.util.List;

import org.jetbrains.annotations.Nullable;

import mekanism.api.chemical.ChemicalStack;
import mekanism.common.recipe.MekanismRecipeType;
import mekanism.common.recipe.lookup.cache.AbstractInputRecipeCache;
import mekanism.common.recipe.lookup.cache.type.ChemicalInputCache;
import mekanism.common.recipe.lookup.cache.type.ItemInputCache;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import takenokoshi.mekut.api.recipes.RefiningRecipe;

public class RefiningRecipeCache extends AbstractInputRecipeCache<RefiningRecipe> {

    private final ItemInputCache<RefiningRecipe> cacheItem, cacheCatalyst;
    private final ChemicalInputCache<RefiningRecipe> cacheFirstChemical, cacheSecondChemical;

    public RefiningRecipeCache(MekanismRecipeType<?, RefiningRecipe, ?> recipeType) {
        super(recipeType);
        this.cacheItem = new ItemInputCache<>();
        this.cacheCatalyst = new ItemInputCache<>();
        this.cacheFirstChemical = new ChemicalInputCache<>();
        this.cacheSecondChemical = new ChemicalInputCache<>();
    }

    @Override
    protected void initCache(List<RecipeHolder<RefiningRecipe>> recipes) {
        for (RecipeHolder<RefiningRecipe> recipeHolder : recipes) {
            RefiningRecipe recipe = recipeHolder.value();
            cacheItem.mapInputs(recipe, recipe.getItemInput());
            cacheCatalyst.mapInputs(recipe, recipe.getCatalyst());
            cacheFirstChemical.mapInputs(recipe, recipe.getFirstChemicalInput());
            cacheSecondChemical.mapInputs(recipe, recipe.getSecondChemicalInput());
        }
    }

    @Override
    public void clear() {
        super.clear();
        cacheItem.clear();
        cacheCatalyst.clear();
        cacheFirstChemical.clear();
        cacheSecondChemical.clear();
    }

    public boolean containsItem(@Nullable Level world, ItemStack input) {
        if (input.isEmpty()) {
            return false;
        }
        initCacheIfNeeded(world);
        return cacheItem.contains(input);
    }

    public boolean containsCatalyst(@Nullable Level world, ItemStack catalyst) {
        if (catalyst.isEmpty()) {
            return false;
        }
        initCacheIfNeeded(world);
        return cacheCatalyst.contains(catalyst);
    }

    public boolean containsFirstChemical(@Nullable Level world, ChemicalStack input) {
        if (input.isEmpty()) {
            return false;
        }
        initCacheIfNeeded(world);
        return cacheFirstChemical.contains(input);
    }

    public boolean containsSecondChemical(@Nullable Level world, ChemicalStack input) {
        if (input.isEmpty()) {
            return false;
        }
        initCacheIfNeeded(world);
        return cacheSecondChemical.contains(input);
    }

    public boolean containsItemWithOther(@Nullable Level world,
            ItemStack itemInput,
            ItemStack catalyst,
            ChemicalStack firstChemicalInput,
            ChemicalStack secondChemicalInput) {
        if (itemInput.isEmpty()) {
            return false;
        }
        initCacheIfNeeded(world);
        return cacheItem.contains(itemInput,
                recipe -> recipe.testForInput(itemInput, catalyst, firstChemicalInput, secondChemicalInput));
    }

    public boolean containsCatalystWithOther(@Nullable Level world,
            ItemStack itemInput,
            ItemStack catalyst,
            ChemicalStack firstChemicalInput,
            ChemicalStack secondChemicalInput) {
        if (catalyst.isEmpty()) {
            return false;
        }
        initCacheIfNeeded(world);
        return cacheCatalyst.contains(catalyst,
                recipe -> recipe.testForInput(itemInput, catalyst, firstChemicalInput, secondChemicalInput));
    }

    public boolean containsFirstChemicalWithOther(@Nullable Level world,
            ItemStack itemInput,
            ItemStack catalyst,
            ChemicalStack firstChemicalInput,
            ChemicalStack secondChemicalInput) {
        if (firstChemicalInput.isEmpty()) {
            return false;
        }
        initCacheIfNeeded(world);
        return cacheFirstChemical.contains(firstChemicalInput,
                recipe -> recipe.testForInput(itemInput, catalyst, firstChemicalInput, secondChemicalInput));
    }

    public boolean containsSecondChemicalWithOther(@Nullable Level world,
            ItemStack itemInput,
            ItemStack catalyst,
            ChemicalStack firstChemicalInput,
            ChemicalStack secondChemicalInput) {
        if (secondChemicalInput.isEmpty()) {
            return false;
        }
        initCacheIfNeeded(world);
        return cacheSecondChemical.contains(secondChemicalInput,
                recipe -> recipe.testForInput(itemInput, catalyst, firstChemicalInput, secondChemicalInput));
    }

    public RefiningRecipe findFirstRecipe(@Nullable Level world,
            ItemStack itemInput,
            ItemStack catalyst,
            ChemicalStack firstChemicalInput,
            ChemicalStack secondChemicalInput) {
        if (itemInput.isEmpty() || catalyst.isEmpty() || firstChemicalInput.isEmpty()
                || secondChemicalInput.isEmpty()) {
            return null;
        }
        initCacheIfNeeded(world);
        return cacheItem.findFirstRecipe(itemInput,
                recipe -> recipe.test(itemInput, catalyst, firstChemicalInput, secondChemicalInput));
    }

}
