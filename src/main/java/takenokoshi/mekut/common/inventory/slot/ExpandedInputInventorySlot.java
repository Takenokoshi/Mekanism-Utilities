package takenokoshi.mekut.common.inventory.slot;

import java.util.function.Predicate;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import mekanism.api.IContentsListener;
import mekanism.common.inventory.slot.InputInventorySlot;
import net.minecraft.world.item.ItemStack;

public class ExpandedInputInventorySlot extends InputInventorySlot {

    protected ExpandedInputInventorySlot(Predicate<@NotNull ItemStack> insertPredicate,
            Predicate<@NotNull ItemStack> isItemValid, @Nullable IContentsListener listener, int x, int y) {
        super(insertPredicate, isItemValid, listener, x, y);
    }

    @Override
    public int getLimit(ItemStack stack) {
        return Math.max(super.getLimit(stack), 256);
    }

}
