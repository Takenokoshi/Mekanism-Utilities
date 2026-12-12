package takenokoshi.mekal.common.recipe.lookup.monitor;

import java.util.function.IntUnaryOperator;

import org.jetbrains.annotations.NotNull;

import mekanism.api.recipes.cache.CachedRecipe;
import mekanism.common.recipe.lookup.IRecipeLookupHandler;
import mekanism.common.recipe.lookup.monitor.FactoryRecipeCacheLookupMonitor;
import takenokoshi.mekal.api.recipes.ItemStackFluidToObjectRecipe;
import takenokoshi.mekal.api.recipes.cache.ItemStackConstantFluidToObjectCachedRecipe;

public class ItemStackConstantFluidFactoryRecipeLookupMonitor<OUTPUT, RECIPE extends ItemStackFluidToObjectRecipe<OUTPUT>>
extends FactoryRecipeCacheLookupMonitor<RECIPE> {


    private final IntUnaryOperator getSavedUsedSoFar;

    public ItemStackConstantFluidFactoryRecipeLookupMonitor(IRecipeLookupHandler<RECIPE> handler, int cacheIndex,
            Runnable setSortingNeeded, IntUnaryOperator getSavedUsedSoFar) {
        super(handler, cacheIndex, setSortingNeeded);
        this.getSavedUsedSoFar = getSavedUsedSoFar;
    }

    @Override
    public void loadSavedData(@NotNull CachedRecipe<RECIPE> cached, int cacheIndex) {
        super.loadSavedData(cached, cacheIndex);
        if (cached instanceof ItemStackConstantFluidToObjectCachedRecipe<?, ?> c) {
            c.loadSavedUsedSoFar(getSavedUsedSoFar.applyAsInt(cacheIndex));
        }
    }
    
}
