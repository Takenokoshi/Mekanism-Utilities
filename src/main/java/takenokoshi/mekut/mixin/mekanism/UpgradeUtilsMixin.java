package takenokoshi.mekut.mixin.mekanism;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import mekanism.api.Upgrade;
import mekanism.common.util.UpgradeUtils;
import net.minecraft.core.Holder;
import net.minecraft.world.item.Item;
import takenokoshi.mekut.api.MekUtUpgrades;
import takenokoshi.mekut.common.registries.MekUtItems;

@Mixin(value = { UpgradeUtils.class }, remap = false)
public class UpgradeUtilsMixin {

    @Inject(method = { "getItem" }, at = { @At("HEAD") }, cancellable = true)
    private static void mekut$getItem(Upgrade upgrade, CallbackInfoReturnable<Holder<Item>> cir) {
        if (MekUtUpgrades.PRECISION.get().equals(upgrade)) {
            cir.setReturnValue(MekUtItems.PRECISION_UPGRADE);
        }
    }
}
