package takenokoshi.mekal.mixin.mekanism_empowered;

import java.util.function.Function;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import dev.lapis256.mekanism_empowered.common.tile.component.TileComponentInserter;
import dev.lapis256.mekanism_empowered.core.common.util.WrappedCapabilityCache;
import mekanism.api.RelativeSide;
import mekanism.common.lib.transmitter.TransmissionType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import takenokoshi.mekal.common.RelativeOffset;
import takenokoshi.mekal.common.tile.component.IComponentInserterExtension;

@Mixin(targets = {
        "dev.lapis256.mekanism_empowered.common.tile.component.TileComponentInserter$getCapability$cache$1",
}, remap = false)
public abstract class TileComponentInserterCacheMixin {

    @Shadow
    @Final
    private TileComponentInserter this$0;

    @WrapOperation(method = "invoke(Lnet/minecraft/core/Direction;)Ldev/lapis256/mekanism_empowered/core/common/util/WrappedCapabilityCache;", at = @At(value = "INVOKE", target = "Ldev/lapis256/mekanism_empowered/core/common/util/WrappedCapabilityCache$Companion;createFromTransmissionType(Lmekanism/common/lib/transmitter/TransmissionType;Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/Direction;)Ldev/lapis256/mekanism_empowered/core/common/util/WrappedCapabilityCache;"))
    private WrappedCapabilityCache<?, ?> mekut$modifySourcePosition(
            WrappedCapabilityCache.Companion instance,
            TransmissionType type,
            ServerLevel level,
            BlockPos pos,
            Direction side,
            Operation<WrappedCapabilityCache<?, ?>> original) {
        IComponentInserterExtension inserterExtension = (IComponentInserterExtension) (Object) this$0;
        Function<RelativeSide, RelativeOffset> offsetFunction = inserterExtension.mekal$getOffSetFunction();
        if (offsetFunction == null) {
            return original.call(
                    instance,
                    type,
                    level,
                    pos,
                    side);
        }
        Direction front = inserterExtension.makal$getTileDirection();
        return original.call(
                instance,
                type,
                level,
                offsetFunction.apply(RelativeSide.fromDirections(front, side.getOpposite())).getPos(pos, front),
                side);
    }
}
