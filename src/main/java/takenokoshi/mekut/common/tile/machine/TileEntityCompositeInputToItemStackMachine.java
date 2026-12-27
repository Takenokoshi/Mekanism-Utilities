package takenokoshi.mekut.common.tile.machine;

import java.util.List;

import mekanism.api.chemical.IChemicalTank;
import mekanism.api.fluid.IExtendedFluidTank;
import mekanism.api.inventory.IInventorySlot;
import mekanism.api.recipes.cache.CachedRecipe.OperationTracker.RecipeError;
import mekanism.common.tile.prefab.TileEntityProgressMachine;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import takenokoshi.mekut.api.recipes.CompositeInputToItemStackRecipe;
import takenokoshi.mekut.common.recipe.lookup.CompositeInputRecipeLookupHandler;

public abstract class TileEntityCompositeInputToItemStackMachine
        extends TileEntityProgressMachine<CompositeInputToItemStackRecipe>
        implements CompositeInputRecipeLookupHandler<CompositeInputToItemStackRecipe> {

    public static final int BASE_TICKS_REQUIRED = 200;
    public static final List<RecipeError> TRACKED_ERROR_TYPES = List.of();
    
    protected IInventorySlot[] inputSlots;
    protected IInventorySlot catalystSlot;
    protected IExtendedFluidTank inputFluidTank;
    protected IChemicalTank inputChemicalTank;
    protected IInventorySlot outputSlot;

    protected TileEntityCompositeInputToItemStackMachine(Holder<Block> blockProvider, BlockPos pos, BlockState state,
            int baseTicksRequired) {
        super(blockProvider, pos, state, TRACKED_ERROR_TYPES, baseTicksRequired);
    }

    protected TileEntityCompositeInputToItemStackMachine(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        this(blockProvider, pos, state, BASE_TICKS_REQUIRED);
    }

}
