package takenokoshi.mekut.common.inventory.slot;

import org.jetbrains.annotations.Nullable;

import mekanism.api.IContentsListener;
import mekanism.api.functions.ConstantPredicates;
import mekanism.common.inventory.container.slot.ContainerSlotType;
import mekanism.common.inventory.slot.BasicInventorySlot;
import net.minecraft.world.item.ItemStack;

public class ExpandedOutputInventorySlot extends BasicInventorySlot {

    protected ExpandedOutputInventorySlot(
            @Nullable IContentsListener listener, int x, int y) {
        super(ConstantPredicates.alwaysTrueBi(), ConstantPredicates.internalOnly(), ConstantPredicates.alwaysTrue(), listener, x, y);
        setSlotType(ContainerSlotType.OUTPUT);
    }

    @Override
    public int getLimit(ItemStack stack) {
        return Math.max(super.getLimit(stack), 4096);
    }
    
}
