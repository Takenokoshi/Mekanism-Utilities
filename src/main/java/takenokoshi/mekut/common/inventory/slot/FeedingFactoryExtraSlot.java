package takenokoshi.mekut.common.inventory.slot;

import java.util.function.Predicate;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import mekanism.api.IContentsListener;
import mekanism.common.inventory.slot.InputInventorySlot;
import net.minecraft.world.item.ItemStack;

public class FeedingFactoryExtraSlot extends InputInventorySlot {

    private final int processes;

    public FeedingFactoryExtraSlot(Predicate<@NotNull ItemStack> isItemValid, @Nullable IContentsListener listener,
            int x, int y, int processes) {
        super(isItemValid, isItemValid, listener, x, y);
        this.processes = processes;
    }

    @Override
    public int getLimit(ItemStack stack) {
        int result = super.getLimit(stack) * processes;
        return (result < 1 || result > 0x3fffffff) ? 0x3fffffff : result;
    }

}
