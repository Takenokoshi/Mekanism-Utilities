package takenokoshi.mekut.mixin.minecraft;

import java.util.LinkedHashMap;
import java.util.Map;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import com.google.gson.JsonElement;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeManager;

@Mixin(value = { RecipeManager.class }, remap = true)
public class RecipeManagerMixin {

    @ModifyVariable(method = "apply", at = @At("HEAD"), argsOnly = true)
    private Map<ResourceLocation, JsonElement> mekut$removeRecipeById(
            Map<ResourceLocation, JsonElement> original) {
        LinkedHashMap<ResourceLocation, JsonElement> result = new LinkedHashMap<>(original);
        result.remove(ResourceLocation.fromNamespaceAndPath("mekanism", "processing/redstone/to_deepslate_ore"));
        result.remove(ResourceLocation.fromNamespaceAndPath("mekanism", "processing/redstone/to_ore"));
        return result;
    }
}
