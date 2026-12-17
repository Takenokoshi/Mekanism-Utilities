package takenokoshi.mekal.common.tile.interfaces;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;

import mekanism.api.RelativeSide;
import mekanism.common.lib.transmitter.TransmissionType;
import mekanism.common.tile.component.TileComponentConfig;
import mekanism.common.tile.component.TileComponentEjector;
import mekanism.common.tile.interfaces.IBoundingBlock;
import mekanism.common.tile.interfaces.ISideConfiguration;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.capabilities.BlockCapability;
import takenokoshi.mekal.common.RelativeOffset;
import takenokoshi.mekal.common.tile.component.IComponentEjectorExtension;

public interface IBoundingSideConfig extends IBoundingBlock, ISideConfiguration {
    /**
     * Gets the relative offset for the specified side.
     * The returned offset must remain constant for the same side.
     */
    RelativeOffset getRelativeOffset(RelativeSide side);

    BlockPos getBlockPos();

    Level getLevel();

    @Override
    default boolean isOffsetCapabilityDisabled(@NotNull BlockCapability<?, @Nullable Direction> capability,
            Direction side, @NotNull Vec3i offset) {
        Direction frontDir = getDirection();
        if (side != null && getRelativeOffset(RelativeSide.fromDirections(frontDir, side))
                .equals(RelativeOffset.fromVec(offset, frontDir))) {
            return false;
        } else {
            return IBoundingBlock.super.isOffsetCapabilityDisabled(capability, side, offset);
        }
    }

    /** TileEntityのコンストラクタ中で一度のみ実行すること */
    default void initializeBoundingConfig() {
        TileComponentConfig configComponent = getConfig();
        for (TransmissionType type : TransmissionType.values()) {
            configComponent.addConfigChangeListener(type, this::invalidateCapabilitesByDirection);
        }
        TileComponentEjector ejectorComponent = getEjector();
        if (ejectorComponent instanceof IComponentEjectorExtension ejectorExtension) {
            ejectorExtension.mekal$registerBoundingSideConfig(this::getRelativeOffset);
        }
    }

    @Internal
    default void invalidateCapabilitesByDirection(Direction dir) {
        Level level = getLevel();
        if (level == null) {
            return;
        }
        Direction frontDir = getDirection();
        BlockPos bound = getRelativeOffset(RelativeSide.fromDirections(frontDir, dir)).getPos(getBlockPos(),
                frontDir);
        level.invalidateCapabilities(bound);
    }
}
