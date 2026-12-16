package takenokoshi.mekal.common.tile.interfaces;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import mekanism.common.tile.interfaces.IBoundingBlock;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.neoforged.neoforge.capabilities.BlockCapability;
import takenokoshi.mekal.common.tile.component.BoundingTileComponentConfig;
import takenokoshi.mekal.common.tile.component.config.BoundingIOInfo;

public interface IBoundingSideConfiguration extends IBoundingBlock {
    BoundingTileComponentConfig getConfigComponent();

    @Override
    default boolean isOffsetCapabilityDisabled(@NotNull BlockCapability<?, @Nullable Direction> capability,
            Direction side, @NotNull Vec3i offset) {
        String portName = getConfigComponent().getPortNameIfPresent(side, offset);
        if (portName == null) {
            return true;
        }
        BoundingIOInfo<?> info = getConfigComponent().getInfoByCapability(capability, portName);
        if (info == null) {
            return true;
        }
        return !info.canInput() && !info.canOutput();
    }
}
