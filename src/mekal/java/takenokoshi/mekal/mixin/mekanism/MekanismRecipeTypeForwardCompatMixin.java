package takenokoshi.mekal.mixin.mekanism;

import java.util.Optional;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import mekanism.common.recipe.MekanismRecipeType;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;

@Mixin(value = { MekanismRecipeType.class }, remap = false)
public abstract class MekanismRecipeTypeForwardCompatMixin {


    @Shadow
    abstract boolean checkMyIncompleteRecipes(RecipeManager recipeManager, RegistryAccess registryAccess);

    /**
     * メソッドの中身が変更されたので結果が等しくなるように追従させる
     * この実装だとMekanism本体のMekanismRecipeTypeが2重に走査されるが、
     * 結果の正しさと他のMixinとの整合性を優先する
     */
    @Inject(method = {
            "Lmekanism/common/recipe/MekanismRecipeType;checkIncompleteRecipes(Lnet/minecraft/world/item/crafting/RecipeManager;Lnet/minecraft/core/RegistryAccess;)Z" }, at = @At("RETURN"), cancellable = true)
    private static void mekal$checkIncompleteRecipesInject(RecipeManager recipeManager, RegistryAccess registryAccess,
            CallbackInfoReturnable<Boolean> cir) {
        Optional<Registry<RecipeType<?>>> recipeRegistry = registryAccess.registry(Registries.RECIPE_TYPE);
        if (recipeRegistry.isEmpty()) {
            return;
        }
        boolean foundIncompleteRecipes = cir.getReturnValueZ();
        for (RecipeType<?> recipeType : recipeRegistry.get()) {
            if (recipeType instanceof MekanismRecipeType<?, ?, ?> mekanismRecipeType) {
                foundIncompleteRecipes |= ((MekanismRecipeTypeForwardCompatMixin) (Object) mekanismRecipeType)
                        .checkMyIncompleteRecipes(recipeManager, registryAccess);
            }
        }
        cir.setReturnValue(foundIncompleteRecipes);
    }
}
