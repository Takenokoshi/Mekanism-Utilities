package takenokoshi.mekut.mixin.mekanism.tile.factry;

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
import mekanism.common.tile.factory.TileEntityItemStackChemicalToItemStackFactory;
import mekanism.common.tile.interfaces.IUpgradeTile;
import mekanism.common.util.MekanismUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import takenokoshi.mekut.api.MekUtUpgrades;
import takenokoshi.mekut.common.tile.component.upgrade.PrecisionUsageMultiplier;

@Mixin(value = { TileEntityItemStackChemicalToItemStackFactory.class }, remap = false)
public abstract class TileEntityItemStackChemicalToItemStackFactoryMixin implements IUpgradeTile {

    @Unique
    private boolean mekut$precisionInstalled;

    @Shadow
    @Final
    @Mutable
    private ChemicalUsageMultiplier chemicalUsageMultiplier;

    @Shadow
    private double gasPerTickMeanMultiplier;
    @Shadow
    private long baseTotalUsage;

    @Shadow
    protected int baseTicksRequired;

    @Shadow
    protected abstract boolean useStatisticalMechanics();

    @Shadow
    public abstract int getTicksRequired();

    @Inject(method = { "<init>" }, at = { @At("TAIL") })
    private void mekut$initUsageMultiplier(Holder<Block> blockProvider, BlockPos pos, BlockState state,
            int ticksRequired, CallbackInfo ci) {
        if (useStatisticalMechanics()) {
            chemicalUsageMultiplier = PrecisionUsageMultiplier.create(
                    chemicalUsageMultiplier,
                    () -> baseTotalUsage,
                    this::getTicksRequired,
                    () -> mekut$precisionInstalled);
        }
    }

    @Inject(method = { "recalculateUpgrades" }, at = { @At("TAIL") })
    private void mekut$recalculateUpgrades(Upgrade upgrade, CallbackInfo ci) {
        if (!useStatisticalMechanics()) {
            return;
        }
        if (upgrade == Upgrade.SPEED || (upgrade == Upgrade.CHEMICAL && supportsUpgrade(Upgrade.CHEMICAL))) {
            baseTotalUsage = MekanismUtils.getBaseUsage(this, baseTicksRequired);
        } else if (MekUtUpgrades.PRECISION.get().equals(upgrade)) {
            mekut$precisionInstalled = getComponent().isUpgradeInstalled(upgrade);
        }
    }
}
