package takenokoshi.mekal.mixin.mekanism;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import mekanism.common.tile.base.TileEntityMekanism;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import takenokoshi.mekal.common.upgrade.MekALUpgradeableAttributeManager;

@Mixin(value = TileEntityMekanism.class, remap = false)
public abstract class TileEntityMekanismMixin {

    @Shadow
    private boolean canBeUpgraded;

    @Inject(method = { "setSupportedTypes" }, at = { @At("TAIL") })
    private void mekal$setSupportedTypesInject(Holder<Block> block, CallbackInfo ci) {
        if (!canBeUpgraded) {
            canBeUpgraded = MekALUpgradeableAttributeManager.isBlockUpgradeable(block);
        }
    }
}
