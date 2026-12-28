package takenokoshi.mekal.mixin.mekanism_empowered;

import java.util.EnumMap;
import java.util.function.Function;

import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import dev.lapis256.mekanism_empowered.common.tile.component.TileComponentInserter;
import dev.lapis256.mekanism_empowered.core.common.util.WrappedCapabilityCache;
import mekanism.api.RelativeSide;
import mekanism.common.lib.transmitter.TransmissionType;
import mekanism.common.tile.prefab.TileEntityConfigurableMachine;
import net.minecraft.core.Direction;
import takenokoshi.mekal.common.RelativeOffset;
import takenokoshi.mekal.common.tile.component.IComponentInserterExtension;
import takenokoshi.mekal.common.tile.interfaces.IBoundingSideConfig;

@Mixin(value = { TileComponentInserter.class }, remap = false)
public abstract class TileComponentInserterMixin implements IComponentInserterExtension {

    @Shadow
    private TileEntityConfigurableMachine tile;

    @Shadow
    @Final
    private EnumMap<TransmissionType, EnumMap<Direction, WrappedCapabilityCache<?, ?>>> wrappedCapabilityCaches;

    @Unique
    @Nullable
    private Function<RelativeSide, RelativeOffset> mekal$offSetFunction;

    @Override
    public void mekal$registerBoundingSideConfig(Function<RelativeSide, RelativeOffset> offSetFunction) {
        this.mekal$offSetFunction = offSetFunction;
    }

    @Override
    @Nullable
    public Function<RelativeSide, RelativeOffset> mekal$getOffSetFunction() {
        return mekal$offSetFunction;
    }

    @Override
    public Direction makal$getTileDirection() {
        return tile.getDirection();
    }

    @Inject(method = { "<init>" }, at = { @At("TAIL") })
    private void mekal$registerBoundingSideConfigOnInit(TileEntityConfigurableMachine tile, CallbackInfo ci) {
        if (tile instanceof IBoundingSideConfig boundingSideConfig) {
            mekal$registerBoundingSideConfig(boundingSideConfig::getRelativeOffset);
        }
    }
}
