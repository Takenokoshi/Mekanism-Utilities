package takenokoshi.mekut.mixin.mekanism.tile.machine;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import mekanism.api.Upgrade;
import mekanism.api.recipes.cache.ItemStackConstantChemicalToObjectCachedRecipe.ChemicalUsageMultiplier;
import mekanism.common.tile.interfaces.IUpgradeTile;
import mekanism.common.tile.machine.TileEntityChemicalDissolutionChamber;
import mekanism.common.util.MekanismUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import takenokoshi.mekut.api.MekUtUpgrades;
import takenokoshi.mekut.common.tile.component.upgrade.PrecisionUsageMultiplier;

@Mixin(value = { TileEntityChemicalDissolutionChamber.class }, remap = false)
public abstract class TileEntityChemicalDissolutionChamberMixin implements IUpgradeTile {

    @Unique
    private boolean mekut$precisionInstalled;
    @Unique
    private long mekut$baseTotalUsage;

    @Shadow
    @Final
    @Mutable
    private ChemicalUsageMultiplier injectUsageMultiplier;

    @Shadow
    protected int baseTicksRequired;

    @Shadow
    public abstract int getTicksRequired();

    @Inject(method = { "<init>" }, at = { @At("TAIL") })
    private void mekut$initUsageMultiplier(BlockPos pos, BlockState state, CallbackInfo ci) {
        mekut$baseTotalUsage = baseTicksRequired;
        injectUsageMultiplier = PrecisionUsageMultiplier.create(
                injectUsageMultiplier,
                () -> mekut$baseTotalUsage,
                this::getTicksRequired,
                () -> mekut$precisionInstalled);
    }

    @Inject(method = { "recalculateUpgrades" }, at = { @At("TAIL") })
    private void mekut$recalculateUpgrades(Upgrade upgrade, CallbackInfo ci) {
        if (upgrade == Upgrade.SPEED || upgrade == Upgrade.CHEMICAL) {
            mekut$baseTotalUsage = MekanismUtils.getBaseUsage(this, baseTicksRequired);
        } else if (MekUtUpgrades.PRECISION.get().equals(upgrade)) {
            mekut$precisionInstalled = getComponent().isUpgradeInstalled(upgrade);
        }
    }
}
