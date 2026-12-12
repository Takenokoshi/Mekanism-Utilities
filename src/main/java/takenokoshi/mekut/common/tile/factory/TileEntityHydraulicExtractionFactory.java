package takenokoshi.mekut.common.tile.factory;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import mekanism.client.recipe_viewer.type.IRecipeViewerRecipeType;
import mekanism.common.block.attribute.Attribute;
import mekanism.common.recipe.IMekanismRecipeTypeProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import takenokoshi.mekal.api.recipes.ItemStackFluidToItemStackRecipe;
import takenokoshi.mekal.common.recipe.lookup.cache.MekALInputRecipeCache.ItemFluid;
import takenokoshi.mekal.common.tile.factory.TileEntityItemStackFluidToItemStackFactory;
import takenokoshi.mekut.client.recipe_viewer.type.MekUtRVRecipeType;
import takenokoshi.mekut.common.recipe.MekUtRecipeType;
import takenokoshi.mekut.common.tier.MekUtTier;

public class TileEntityHydraulicExtractionFactory extends TileEntityItemStackFluidToItemStackFactory {

    public TileEntityHydraulicExtractionFactory(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        super(blockProvider, pos, state);
    }

    @Override
    protected int getInitialProcesses() {
        return Attribute.get(getBlockHolder(), MekUtTier.AttributeMekUtTier.class).tier().factoryProcesses;
    }

    @Override
    public @NotNull IMekanismRecipeTypeProvider<?, ItemStackFluidToItemStackRecipe, ItemFluid<ItemStackFluidToItemStackRecipe>> getRecipeType() {
        return MekUtRecipeType.HYDRAULIC_EXTRACTING;
    }

    @Override
    public @Nullable IRecipeViewerRecipeType<ItemStackFluidToItemStackRecipe> recipeViewerType() {
        return MekUtRVRecipeType.HYDRAULIC_EXTRACTING;
    }

}
