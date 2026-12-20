package takenokoshi.mekal.common.tile.component;

import java.util.function.Function;

import mekanism.api.RelativeSide;
import takenokoshi.mekal.common.RelativeOffset;

public interface IComponentEjectorExtension {
    void mekal$registerBoundingSideConfig(Function<RelativeSide, RelativeOffset> offSetFunction);
}
