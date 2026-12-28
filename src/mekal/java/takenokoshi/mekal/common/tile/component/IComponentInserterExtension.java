package takenokoshi.mekal.common.tile.component;

import java.util.function.Function;

import org.jetbrains.annotations.Nullable;

import mekanism.api.RelativeSide;
import net.minecraft.core.Direction;
import takenokoshi.mekal.common.RelativeOffset;

/**
 * Mekanism: EmpoweredのTileComponentInserterとMekALのIBoundingSideConfigの連携境界
 * IComponentInserterExtension
 */
public interface IComponentInserterExtension {
    void mekal$registerBoundingSideConfig(Function<RelativeSide, RelativeOffset> offSetFunction);

    @Nullable
    Function<RelativeSide, RelativeOffset> mekal$getOffSetFunction();

    Direction makal$getTileDirection();
}
