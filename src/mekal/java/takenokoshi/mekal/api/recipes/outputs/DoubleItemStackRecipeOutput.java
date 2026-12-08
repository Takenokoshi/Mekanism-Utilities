package takenokoshi.mekal.api.recipes.outputs;

import org.jetbrains.annotations.NotNull;

import net.minecraft.world.item.ItemStack;

public record DoubleItemStackRecipeOutput(@NotNull ItemStack main, @NotNull ItemStack secondary) {
    public boolean isEmpty() {
        return main.isEmpty() && secondary.isEmpty();
    }
}