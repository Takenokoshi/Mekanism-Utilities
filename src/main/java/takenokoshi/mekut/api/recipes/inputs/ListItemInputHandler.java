package takenokoshi.mekut.api.recipes.inputs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;

import org.jetbrains.annotations.NotNull;

import mekanism.api.Action;
import mekanism.api.inventory.IInventorySlot;
import mekanism.api.recipes.cache.CachedRecipe.OperationTracker;
import mekanism.api.recipes.cache.CachedRecipe.OperationTracker.RecipeError;
import mekanism.api.recipes.ingredients.InputIngredient;
import net.minecraft.world.item.ItemStack;

public class ListItemInputHandler {

    private final List<? extends IInventorySlot> slots;
    private final RecipeError notEnoughError;

    public ListItemInputHandler(List<? extends IInventorySlot> slots, RecipeError notEnoughError) {
        this.slots = slots;
        this.notEnoughError = notEnoughError;
    }

    public List<ItemStack> getOtherSlotInput(int slotIndex) {
        List<ItemStack> result = new ArrayList<>();
        for (int i = 0; i < slots.size(); i++) {
            if (i == slotIndex) {
                continue;
            } else if (!slots.get(i).isEmpty()) {
                result.add(slots.get(i).getStack());
            }
        }
        return Collections.unmodifiableList(result);
    }

    public List<ItemStack> getInput() {
        List<ItemStack> result = new ArrayList<>();
        for (int i = 0; i < slots.size(); i++) {
            if (!slots.get(i).isEmpty()) {
                result.add(slots.get(i).getStack());
            }
        }
        return Collections.unmodifiableList(result);
    }

    public List<ItemStack> getRecipeInput(List<? extends InputIngredient<ItemStack>> ingredients,
            Consumer<int[]> slotIndexCacheSaver) {
        if (ingredients.size() > slots.size()) {
            slotIndexCacheSaver.accept(new int[0]);
            return null;
        }
        List<ItemStack> list = new ArrayList<>();
        int[] slotIndexCache = new int[ingredients.size()];
        boolean[] usedSlots = new boolean[slots.size()];
        for (int i = 0; i < ingredients.size(); i++) {
            InputIngredient<ItemStack> ingredient = ingredients.get(i);
            for (int j = 0; j < slots.size(); j++) {
                if (!usedSlots[j]) {
                    IInventorySlot slot = slots.get(j);
                    if (slot.isEmpty()) {
                        usedSlots[j] = true;
                        continue;
                    }
                    ItemStack stack = slot.getStack();
                    if (ingredient.test(stack)) {
                        usedSlots[j] = true;
                        slotIndexCache[i] = j;
                        list.add(ingredient.getMatchingInstance(stack));
                        break;
                    }
                }
            }
        }
        if (list.size() != ingredients.size()) {
            slotIndexCacheSaver.accept(new int[0]);
            return null;
        }
        slotIndexCacheSaver.accept(slotIndexCache);
        return Collections.unmodifiableList(list);
    }

    public void calculateOperationsCanSupport(OperationTracker tracker, List<ItemStack> inputStacks,
            @NotNull int[] slotIndexCache) {
        if (inputStacks.size() != slotIndexCache.length || slots.size() < slotIndexCache.length) {
            tracker.resetProgress(RecipeError.INPUT_DOESNT_PRODUCE_OUTPUT);
            return;
        }
        for (int i = 0; i < slotIndexCache.length; i++) {
            int operations = slots.get(slotIndexCache[i]).getCount() / inputStacks.get(i).getCount();
            if (operations < 1) {
                tracker.resetProgress(notEnoughError);
            } else {
                tracker.updateOperations(operations);
            }
        }
    }

    public void use(List<ItemStack> inputStacks,
            @NotNull int[] slotIndexCache, int operations) {
        if (inputStacks.size() != slotIndexCache.length || slots.size() < slotIndexCache.length) {
            return;
        }
        for (int i = 0; i < slotIndexCache.length; i++) {
            slots.get(slotIndexCache[i]).shrinkStack(inputStacks.get(i).getCount() * operations, Action.EXECUTE);
        }
    }
}
