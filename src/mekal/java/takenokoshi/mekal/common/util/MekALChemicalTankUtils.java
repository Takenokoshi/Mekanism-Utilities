package takenokoshi.mekal.common.util;

import java.util.function.Predicate;

import org.jetbrains.annotations.Nullable;

import mekanism.api.IContentsListener;
import mekanism.api.chemical.BasicChemicalTank;
import mekanism.api.chemical.ChemicalStack;
import mekanism.api.chemical.IChemicalTank;
import mekanism.api.chemical.attribute.ChemicalAttributeValidator;
import mekanism.api.functions.ConstantPredicates;

public class MekALChemicalTankUtils {

    public static IChemicalTank createInputTankRedioactiveEnabled(long capacity,
            Predicate<ChemicalStack> canInsert, Predicate<ChemicalStack> validator,
            @Nullable IContentsListener listener) {
        return BasicChemicalTank.createModern(capacity,
                ConstantPredicates.notExternal(),
                (stack, automationType) -> canInsert.test(stack),
                validator,
                ChemicalAttributeValidator.ALWAYS_ALLOW, listener);
    }

    public static IChemicalTank createInputTankRedioactiveEnabled(long capacity, Predicate<ChemicalStack> validator,
            @Nullable IContentsListener listener) {
        return BasicChemicalTank.createModern(capacity, ConstantPredicates.notExternal(),
                ConstantPredicates.alwaysTrueBi(), validator,
                ChemicalAttributeValidator.ALWAYS_ALLOW, listener);
    }

    public static IChemicalTank createInputTank(
            boolean isRadioactiveInputEnabled,
            long capacity,
            Predicate<ChemicalStack> canInsert,
            Predicate<ChemicalStack> validator,
            @Nullable IContentsListener listener) {
        return isRadioactiveInputEnabled
                ? createInputTankRedioactiveEnabled(capacity, canInsert, validator, listener)
                : BasicChemicalTank.inputModern(capacity, canInsert, validator, listener);
    }

    public static IChemicalTank createInputTank(
            boolean isRadioactiveInputEnabled,
            long capacity,
            Predicate<ChemicalStack> validator,
            @Nullable IContentsListener listener) {
        return isRadioactiveInputEnabled
                ? createInputTankRedioactiveEnabled(capacity, validator, listener)
                : BasicChemicalTank.inputModern(capacity, validator, listener);
    }
}
