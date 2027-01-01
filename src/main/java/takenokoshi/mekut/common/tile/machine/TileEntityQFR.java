package takenokoshi.mekut.common.tile.machine;

import java.util.EnumMap;
import java.util.Map;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import mekanism.api.RelativeSide;
import mekanism.client.recipe_viewer.type.IRecipeViewerRecipeType;
import mekanism.common.recipe.IMekanismRecipeTypeProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import takenokoshi.mekal.common.RelativeOffset;
import takenokoshi.mekal.common.tile.interfaces.IBoundingSideConfig;
import takenokoshi.mekut.api.recipes.CompositeInputToUniversalOutputRecipe;
import takenokoshi.mekut.client.recipe_viewer.type.MekUtRVRecipeType;
import takenokoshi.mekut.common.recipe.MekUtRecipeType;
import takenokoshi.mekut.common.recipe.lookup.cache.CompositeInputRecipeCache;

/**
 * QFR = Quantum Forging Reactor
 */
public class TileEntityQFR extends TileEntityCompositeInputToUniversalOutputMachine implements IBoundingSideConfig {

    public static final Map<RelativeSide, RelativeOffset> RELATIVE_OFFSETS = new EnumMap<>(RelativeSide.class);
    static {
        RELATIVE_OFFSETS.put(RelativeSide.FRONT, new RelativeOffset(1, 0, 1));
        RELATIVE_OFFSETS.put(RelativeSide.LEFT, new RelativeOffset(0, -2, 1));
        RELATIVE_OFFSETS.put(RelativeSide.RIGHT, new RelativeOffset(0, 2, 1));
        RELATIVE_OFFSETS.put(RelativeSide.BACK, new RelativeOffset(-1, 0, 1));
        RELATIVE_OFFSETS.put(RelativeSide.TOP, new RelativeOffset(0, 0, 2));
        RELATIVE_OFFSETS.put(RelativeSide.BOTTOM, new RelativeOffset(0, 0, 0));
    }

    public TileEntityQFR(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        super(blockProvider, pos, state);
        initializeBoundingConfig();
    }

    @Override
    public @NotNull IMekanismRecipeTypeProvider<?, CompositeInputToUniversalOutputRecipe, CompositeInputRecipeCache<CompositeInputToUniversalOutputRecipe>> getRecipeType() {
        return MekUtRecipeType.QUANTUM_FORGING;
    }

    @Override
    protected long getInitialChemicalTankCapacity() {
        return 1_000_000L;
    }

    @Override
    protected int getInitialFluidTankCapacity() {
        return 1_000_000;
    }

    @Override
    public int getInputSlotColumns() {
        return 5;
    }

    @Override
    public RelativeOffset getRelativeOffset(RelativeSide side) {
        return RELATIVE_OFFSETS.get(side);
    }

    @Override
    public @Nullable IRecipeViewerRecipeType<CompositeInputToUniversalOutputRecipe> recipeViewerType() {
        return MekUtRVRecipeType.QUANTUM_FORGING;
    }

}
