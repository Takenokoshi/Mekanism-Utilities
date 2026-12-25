package takenokoshi.mekut.common.tile.component.upgrade;

import java.util.function.BooleanSupplier;
import java.util.function.IntSupplier;
import java.util.function.LongSupplier;

import mekanism.api.recipes.cache.ItemStackConstantChemicalToObjectCachedRecipe.ChemicalUsageMultiplier;

public class PrecisionUsageMultiplier implements ChemicalUsageMultiplier {

    private final ChemicalUsageMultiplier delegate, constant;
    private final BooleanSupplier precisionInstalled;

    private PrecisionUsageMultiplier(
            ChemicalUsageMultiplier delegate,
            LongSupplier baseTotalUsage,
            IntSupplier ticksRequired,
            BooleanSupplier precisionInstalled) {
        this.delegate = delegate;
        this.constant = ChemicalUsageMultiplier.constantUse(baseTotalUsage, ticksRequired);
        this.precisionInstalled = precisionInstalled;
    }

    public static PrecisionUsageMultiplier create(
            ChemicalUsageMultiplier delegate,
            LongSupplier baseTotalUsage,
            IntSupplier ticksRequired,
            BooleanSupplier precisionInstalled) {
        return new PrecisionUsageMultiplier(delegate, baseTotalUsage, ticksRequired, precisionInstalled);
    }

    @Override
    public long getToUse(long usedSoFar, int operatingTicks) {
        if (precisionInstalled.getAsBoolean()) {
            return constant.getToUse(usedSoFar, operatingTicks);
        } else {
            return delegate.getToUse(usedSoFar, operatingTicks);
        }
    }
}
