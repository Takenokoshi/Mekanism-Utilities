package takenokoshi.mekal.common.util;

import java.util.function.LongSupplier;

import mekanism.api.math.MathUtils;

public class MekALMathUtils {
    public static LongSupplier createMultiplied(LongSupplier base, long multiplier) {
        return () -> MathUtils.multiplyClamped(base.getAsLong(), multiplier);
    }
}
