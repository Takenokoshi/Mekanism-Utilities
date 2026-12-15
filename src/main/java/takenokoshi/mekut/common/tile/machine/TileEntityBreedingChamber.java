package takenokoshi.mekut.common.tile.machine;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import mekanism.api.recipes.cache.CachedRecipe;
import mekanism.client.recipe_viewer.type.IRecipeViewerRecipeType;
import mekanism.common.recipe.IMekanismRecipeTypeProvider;
import mekanism.common.recipe.lookup.cache.InputRecipeCache.DoubleItem;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import takenokoshi.mekal.api.recipes.ItemStackItemStackToItemStackRecipe;
import takenokoshi.mekal.api.recipes.cache.MekALTwoInputCachedRecipe;
import takenokoshi.mekal.api.recipes.inputs.CatalystHandler;
import takenokoshi.mekal.common.tile.machine.TileEntityItemStackItemStackToItemStackMachine;
import takenokoshi.mekut.client.recipe_viewer.type.MekUtRVRecipeType;
import takenokoshi.mekut.common.recipe.MekUtRecipeType;

public class TileEntityBreedingChamber extends TileEntityItemStackItemStackToItemStackMachine {

    private final CatalystHandler<ItemStack> catalystHandler;

    public TileEntityBreedingChamber(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        super(blockProvider, pos, state);
        this.catalystHandler = new CatalystHandler<>(inputHandler);
    }

    @Override
    public @NotNull CachedRecipe<ItemStackItemStackToItemStackRecipe> createNewCachedRecipe(
            @NotNull ItemStackItemStackToItemStackRecipe recipe, int arg1) {
        return MekALTwoInputCachedRecipe
                .itemItemToItem(recipe, recheckAllRecipeErrors, catalystHandler, extraInputHandler, outputHandler)
                .setErrorsChanged(this::onErrorsChanged)
                .setCanHolderFunction(this::canFunction)
                .setActive(this::setActive)
                .setEnergyRequirements(energyContainer::getEnergyPerTick, energyContainer)
                .setRequiredTicks(this::getTicksRequired)
                .setOnFinish(this::markForSave)
                .setOperatingTicksChanged(this::setOperatingTicks)
                .setBaselineMaxOperations(this::getOperationsPerTick);
    }

    @Override
    public @NotNull IMekanismRecipeTypeProvider<?, ItemStackItemStackToItemStackRecipe, DoubleItem<ItemStackItemStackToItemStackRecipe>> getRecipeType() {
        return MekUtRecipeType.BREEDING;
    }

    @Override
    public @Nullable IRecipeViewerRecipeType<ItemStackItemStackToItemStackRecipe> recipeViewerType() {
        return MekUtRVRecipeType.BREEDING;
    }

}
