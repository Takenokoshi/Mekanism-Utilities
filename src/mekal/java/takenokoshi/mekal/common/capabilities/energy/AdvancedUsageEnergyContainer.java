package takenokoshi.mekal.common.capabilities.energy;

import java.util.function.Predicate;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import mekanism.api.AutomationType;
import mekanism.api.IContentsListener;
import mekanism.api.functions.ConstantPredicates;
import mekanism.common.block.attribute.AttributeEnergy;
import mekanism.common.capabilities.energy.MachineEnergyContainer;
import mekanism.common.tile.base.TileEntityMekanism;

/**
 * Similar to PRCEnergyContainer
 * AdvancedUsageEnergyContainer
 */
public class AdvancedUsageEnergyContainer<TILE extends TileEntityMekanism> extends MachineEnergyContainer<TILE> {

    protected long additionalEnergyRequired;

    protected AdvancedUsageEnergyContainer(long maxEnergy, long energyPerTick,
            Predicate<@NotNull AutomationType> canExtract,
            Predicate<@NotNull AutomationType> canInsert, TILE tile, @Nullable IContentsListener listener) {
        super(maxEnergy, energyPerTick, canExtract, canInsert, tile, listener);
    }

    public static <TILE extends TileEntityMekanism> AdvancedUsageEnergyContainer<TILE> input(
            TILE tile, @Nullable IContentsListener listener) {
        AttributeEnergy electricBlock = validateBlock(tile);
        return new AdvancedUsageEnergyContainer<>(electricBlock.getStorage(), electricBlock.getUsage(), notExternal,
                ConstantPredicates.alwaysTrue(), tile, listener);
    }

    public void setAdditionalEnergyRequired(long additionalEnergyRequired) {
        this.additionalEnergyRequired = additionalEnergyRequired;
    }

    @Override
    public long getBaseEnergyPerTick() {
        return super.getBaseEnergyPerTick() + additionalEnergyRequired;
    }

}
