package takenokoshi.mekal.mixin.mekanism;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import mekanism.api.RelativeSide;
import mekanism.common.capabilities.Capabilities;
import mekanism.common.capabilities.IMultiTypeCapability;
import mekanism.common.capabilities.MultiTypeCapability;
import mekanism.common.integration.energy.BlockEnergyCapabilityCache;
import mekanism.common.tile.base.TileEntityMekanism;
import mekanism.common.tile.component.TileComponentEjector;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.neoforged.neoforge.capabilities.BlockCapabilityCache;
import net.neoforged.neoforge.items.IItemHandler;
import takenokoshi.mekal.common.RelativeOffset;
import takenokoshi.mekal.common.tile.component.IComponentEjectorExtension;

/** Ejectorの搬出先を差し替えて、BoundingTileでもEjectorによる搬出が使えるようにする */
@Mixin(value = { TileComponentEjector.class }, remap = false)
public abstract class TileComponentEjectorMixin implements IComponentEjectorExtension {

    @Unique
    @Nullable
    private Function<RelativeSide, RelativeOffset> mekal$offSetFunction;

    @Shadow
    @Final
    private TileEntityMekanism tile;

    @Override
    public void mekal$registerBoundingSideConfig(Function<RelativeSide, RelativeOffset> offSetFunction) {
        this.mekal$offSetFunction = offSetFunction;
    }

    // Capabilityの取得元を差し替えて、BoundingOffsetに応じた値まで飛ばす
    // 液体・化学物質用
    @WrapOperation(method = {
            "eject"
    }, at = {
            @At(value = "INVOKE", target = "Lmekanism/common/tile/component/TileComponentEjector;getCapabilityCaches(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Ljava/util/Map;Ljava/util/Set;Lmekanism/common/capabilities/IMultiTypeCapability;)Ljava/util/List;")
    })
    private <HANDLER> List<BlockCapabilityCache<HANDLER, @Nullable Direction>> mekal$modifyCapabilityPos(
            ServerLevel level, BlockPos pos,
            Map<Direction, BlockCapabilityCache<?, @Nullable Direction>> typeCapabilityCaches, Set<Direction> sides,
            IMultiTypeCapability<HANDLER, ?> capability,
            Operation<List<BlockCapabilityCache<HANDLER, @Nullable Direction>>> original) {
        if (mekal$offSetFunction != null && (capability == Capabilities.FLUID || capability == Capabilities.CHEMICAL)) {
            return mekal$getOffsetCapabilityCache(level, pos, typeCapabilityCaches, sides, capability,
                    tile.getDirection(), mekal$offSetFunction);
        }
        return original.call(level, pos, typeCapabilityCaches, sides, capability);
    }

    // アイテム用
    @WrapOperation(method = {
            "outputItems"
    }, at = {
            @At(value = "INVOKE", target = "Lmekanism/common/capabilities/MultiTypeCapability;createCache(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/Direction;)Lnet/neoforged/neoforge/capabilities/BlockCapabilityCache;")
    })
    private BlockCapabilityCache<IItemHandler, Direction> mekal$modifyItemCapabilityPos(
            MultiTypeCapability<IItemHandler> capability,
            ServerLevel level,
            BlockPos pos,
            Direction direction,
            Operation<BlockCapabilityCache<IItemHandler, Direction>> original) {
        if (mekal$offSetFunction != null) {
            pos = mekal$offSetFunction.apply(RelativeSide.fromDirections(tile.getDirection(), direction.getOpposite()))
                    .getPos(tile.getBlockPos(), tile.getDirection()).relative(direction.getOpposite());
        }
        return original.call(capability, level, pos, direction);
    }

    // エネルギー用
    @WrapOperation(method = {
            "eject"
    }, at = {
            @At(value = "INVOKE", target = "Lmekanism/common/integration/energy/BlockEnergyCapabilityCache;(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/Direction;)Lmekanism/common/integration/energy/BlockEnergyCapabilityCache;")

    })
    private BlockEnergyCapabilityCache mekal$modifyEnergyCapabilityPos(
            ServerLevel level,
            BlockPos pos,
            Direction direction,
            Operation<BlockEnergyCapabilityCache> original) {
        if (mekal$offSetFunction != null) {
            pos = mekal$offSetFunction.apply(RelativeSide.fromDirections(tile.getDirection(), direction.getOpposite()))
                    .getPos(tile.getBlockPos(), tile.getDirection()).relative(direction.getOpposite());
        }
        return original.call(level, pos, direction);
    }

    @SuppressWarnings("unchecked")
    @Unique
    private static <HANDLER> List<BlockCapabilityCache<HANDLER, @Nullable Direction>> mekal$getOffsetCapabilityCache(
            ServerLevel level,
            BlockPos pos,
            Map<Direction, BlockCapabilityCache<?, @Nullable Direction>> typeCapabilityCaches,
            Set<Direction> sides,
            IMultiTypeCapability<HANDLER, ?> capability,
            Direction frontDir,
            @NotNull Function<RelativeSide, RelativeOffset> offsetFunction) {
        List<BlockCapabilityCache<HANDLER, @Nullable Direction>> caches = new ArrayList<>(sides.size());
        for (Direction side : sides) {
            BlockCapabilityCache<HANDLER, @Nullable Direction> cache = (BlockCapabilityCache<HANDLER, @Nullable Direction>) typeCapabilityCaches
                    .get(side);
            BlockPos targetPos = offsetFunction.apply(RelativeSide.fromDirections(frontDir, side)).getPos(pos,
                    frontDir);
            if (cache == null) {
                cache = capability.createCache(level, targetPos.relative(side), side.getOpposite());
                typeCapabilityCaches.put(side, cache);
            }
            caches.add(cache);
        }
        return caches;
    }

}
