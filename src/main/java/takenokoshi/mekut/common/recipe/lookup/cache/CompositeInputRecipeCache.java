package takenokoshi.mekut.common.recipe.lookup.cache;

import java.util.ArrayList;
import java.util.List;

import org.jetbrains.annotations.Nullable;

import mekanism.api.chemical.ChemicalStack;
import mekanism.common.recipe.MekanismRecipeType;
import mekanism.common.recipe.lookup.cache.AbstractInputRecipeCache;
import mekanism.common.recipe.lookup.cache.type.ChemicalInputCache;
import mekanism.common.recipe.lookup.cache.type.FluidInputCache;
import mekanism.common.recipe.lookup.cache.type.ItemInputCache;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.fluids.FluidStack;
import takenokoshi.mekut.api.recipes.CompositeInputRecipe;

public class CompositeInputRecipeCache<RECIPE extends CompositeInputRecipe<?>>
        extends AbstractInputRecipeCache<RECIPE> {

    protected final ItemInputCache<RECIPE> cacheItems;
    protected final ItemInputCache<RECIPE> cacheCatalyst;
    protected final FluidInputCache<RECIPE> cacheFluid;
    protected final ChemicalInputCache<RECIPE> cacheChemical;

    public CompositeInputRecipeCache(MekanismRecipeType<?, RECIPE, ?> recipeType) {
        super(recipeType);
        this.cacheItems = new ItemInputCache<>();
        this.cacheCatalyst = new ItemInputCache<>();
        this.cacheFluid = new FluidInputCache<>();
        this.cacheChemical = new ChemicalInputCache<>();
    }

    @Override
    protected void initCache(List<RecipeHolder<RECIPE>> recipes) {
        for (RecipeHolder<RECIPE> recipeHolder : recipes) {
            RECIPE recipe = recipeHolder.value();
            recipe.getItemInputs().forEach(v -> cacheItems.mapInputs(recipe, v));
            recipe.getCatalystAsOptional().ifPresent(v -> cacheCatalyst.mapInputs(recipe, v));
            recipe.getFluidInputAsOptional().ifPresent(v -> cacheFluid.mapInputs(recipe, v));
            recipe.getChemicalInputAsOptional().ifPresent(v -> cacheChemical.mapInputs(recipe, v));
        }
    }

    @Override
    public void clear() {
        super.clear();
        cacheItems.clear();
        cacheCatalyst.clear();
        cacheFluid.clear();
        cacheChemical.clear();
    }

    public boolean containsItem(@Nullable Level world, ItemStack input) {
        if (input.isEmpty()) {
            return false;
        }
        initCacheIfNeeded(world);
        return cacheItems.contains(input);
    }

    public boolean containsCatalyst(@Nullable Level world, ItemStack catalyst) {
        if (catalyst.isEmpty()) {
            return false;
        }
        initCacheIfNeeded(world);
        return cacheCatalyst.contains(catalyst);
    }

    public boolean containsFluid(@Nullable Level world, FluidStack input) {
        if (input.isEmpty()) {
            return false;
        }
        initCacheIfNeeded(world);
        return cacheFluid.contains(input);
    }

    public boolean containsChemical(@Nullable Level world, ChemicalStack input) {
        if (input.isEmpty()) {
            return false;
        }
        initCacheIfNeeded(world);
        return cacheChemical.contains(input);
    }

    public boolean containsItemWithOther(@Nullable Level world, ItemStack itemInput, List<ItemStack> otherItemInputs,
            ItemStack catalyst, FluidStack fluidInput, ChemicalStack chemicalInput) {
        if (itemInput.isEmpty()) {
            return false;
        }
        for (ItemStack otherItemInput : otherItemInputs) {
            if (ItemStack.isSameItemSameComponents(itemInput, otherItemInput)) {
                return false;
            }
        }
        initCacheIfNeeded(world);
        return cacheItems.contains(itemInput, recipe -> {
            List<ItemStack> allItemInputs = new ArrayList<>();
            allItemInputs.add(itemInput);
            allItemInputs.addAll(otherItemInputs);
            return recipe.testForInput(allItemInputs, catalyst, fluidInput, chemicalInput);
        });
    }

    public boolean containsCatalystWithOther(@Nullable Level world, List<ItemStack> itemInputs,
            ItemStack catalyst, FluidStack fluidInput, ChemicalStack chemicalInput) {
        if (catalyst.isEmpty()) {
            return false;
        }
        initCacheIfNeeded(world);
        return cacheCatalyst.contains(catalyst, recipe -> {
            return recipe.testForInput(itemInputs, catalyst, fluidInput, chemicalInput);
        });
    }

    public boolean containsFluidWithOther(@Nullable Level world, List<ItemStack> itemInputs,
            ItemStack catalyst, FluidStack fluidInput, ChemicalStack chemicalInput) {
        if (fluidInput.isEmpty()) {
            return false;
        }
        initCacheIfNeeded(world);
        return cacheFluid.contains(fluidInput, recipe -> {
            return recipe.testForInput(itemInputs, catalyst, fluidInput, chemicalInput);
        });
    }

    public boolean containsChemicalWithOther(@Nullable Level world, List<ItemStack> itemInputs,
            ItemStack catalyst, FluidStack fluidInput, ChemicalStack chemicalInput) {
        if (chemicalInput.isEmpty()) {
            return false;
        }
        initCacheIfNeeded(world);
        return cacheChemical.contains(chemicalInput, recipe -> {
            return recipe.testForInput(itemInputs, catalyst, fluidInput, chemicalInput);
        });
    }

    @Nullable
    public RECIPE findFirstRecipe(@Nullable Level world, List<ItemStack> itemInputs,
            ItemStack catalyst, FluidStack fluidInput, ChemicalStack chemicalInput) {
        // catalystのみのレシピを許容するべきか否か、とりあえず拒否している
        if (itemInputs.isEmpty() && fluidInput.isEmpty() && chemicalInput.isEmpty()) {
            return null;
        }
        initCacheIfNeeded(world);
        if (!itemInputs.isEmpty()) {
            return cacheItems.findFirstRecipe(itemInputs.get(0),
                    recipe -> recipe.test(itemInputs, catalyst, fluidInput, chemicalInput));
        } else if (!fluidInput.isEmpty()) {
            return cacheFluid.findFirstRecipe(fluidInput,
                    recipe -> recipe.test(itemInputs, catalyst, fluidInput, chemicalInput));
        } else if (!chemicalInput.isEmpty()) {
            return cacheChemical.findFirstRecipe(chemicalInput,
                    recipe -> recipe.test(itemInputs, catalyst, fluidInput, chemicalInput));
        } else {
            // ここには到達しないはずである。
            return null;
        }
    }

}
