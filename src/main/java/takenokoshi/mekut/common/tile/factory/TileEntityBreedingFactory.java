package takenokoshi.mekut.common.tile.factory;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import mekanism.client.recipe_viewer.type.IRecipeViewerRecipeType;
import mekanism.common.block.attribute.Attribute;
import mekanism.common.recipe.IMekanismRecipeTypeProvider;
import mekanism.common.recipe.lookup.cache.InputRecipeCache.DoubleItem;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import takenokoshi.mekal.api.recipes.ItemStackItemStackToItemStackRecipe;
import takenokoshi.mekal.api.recipes.inputs.CatalystHandler;
import takenokoshi.mekal.common.tile.factory.TileEntityItemStackItemStackToItemStackFactory;
import takenokoshi.mekut.client.recipe_viewer.type.MekUtRVRecipeType;
import takenokoshi.mekut.common.recipe.MekUtRecipeType;
import takenokoshi.mekut.common.tier.MekUtTier;

public class TileEntityBreedingFactory extends TileEntityItemStackItemStackToItemStackFactory {

    public TileEntityBreedingFactory(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        super(blockProvider, pos, state);
        for (int i = 0; i < processes; i++) {
            mainInputHandlers[i] = new CatalystHandler<>(mainInputHandlers[i]);
        }
    }

    @Override
    protected int getInitialProcesses() {
        return Attribute.get(getBlockHolder(), MekUtTier.AttributeMekUtTier.class).tier().factoryProcesses;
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
