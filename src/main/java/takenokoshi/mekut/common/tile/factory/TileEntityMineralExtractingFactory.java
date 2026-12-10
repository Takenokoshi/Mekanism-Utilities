package takenokoshi.mekut.common.tile.factory;

import org.jetbrains.annotations.NotNull;

import mekanism.api.recipes.ItemStackToItemStackRecipe;
import mekanism.client.recipe_viewer.type.IRecipeViewerRecipeType;
import mekanism.common.block.attribute.Attribute;
import mekanism.common.recipe.IMekanismRecipeTypeProvider;
import mekanism.common.recipe.lookup.cache.InputRecipeCache.SingleItem;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import takenokoshi.mekal.common.tile.factory.TileEntityMekALItemStackToItemStackFactory;
import takenokoshi.mekut.client.recipe_viewer.type.MekUtRVRecipeType;
import takenokoshi.mekut.common.recipe.MekUtRecipeType;
import takenokoshi.mekut.common.tier.MekUtFactoryTier;

public class TileEntityMineralExtractingFactory extends TileEntityMekALItemStackToItemStackFactory {

    public TileEntityMineralExtractingFactory(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        super(blockProvider, pos, state);
    }

    @Override
    protected int getInitialProcesses() {
        return Attribute.get(getBlockHolder(), MekUtFactoryTier.AttributeMekUtFactoryTier.class).tier().processes;
    }

    @Override
    public @NotNull IMekanismRecipeTypeProvider<?, ItemStackToItemStackRecipe, SingleItem<ItemStackToItemStackRecipe>> getRecipeType() {
        return MekUtRecipeType.MINERAL_EXTRACTING;
    }

    @Override
    public IRecipeViewerRecipeType<ItemStackToItemStackRecipe> recipeViewerType() {
        return MekUtRVRecipeType.MINERAL_EXTRACTING;
    }

}
