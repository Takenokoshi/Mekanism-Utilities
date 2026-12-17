package takenokoshi.mekut.common;

import org.jetbrains.annotations.NotNull;

import mekanism.common.lib.math.Pos3D;
import mekanism.common.util.WorldUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import takenokoshi.mekut.api.beam.BeamType;
import takenokoshi.mekut.api.beam.IBeamReceptor;
import takenokoshi.mekut.common.capabilities.MekUtCapabilities;
import takenokoshi.mekut.common.particle.BeamParticleData;

public class BeamHandler {

    public static void fire(@NotNull BlockEntity launcher, @NotNull BeamType type, @NotNull Direction direction,
            double power, int range, Vec3i startOffset) {
        Level level = launcher.getLevel();
        if (level == null || power <= 0.0D || range <= 0) {
            return;
        }
        Pos3D from = Pos3D.create(launcher).centre()
                .translate(startOffset.getX(), startOffset.getY(), startOffset.getZ()).translate(direction, 0.501);
        Pos3D to = from.translate(direction, range - 0.002);
        BlockHitResult result = level.clip(
                new ClipContext(from, to, ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, CollisionContext.empty()));
        if (result.getType() != HitResult.Type.MISS) {
            to = new Pos3D(result.getLocation());
            BlockPos hitPos = result.getBlockPos();
            Direction hitFace = result.getDirection();
            IBeamReceptor receptor = WorldUtils.getCapability(level, MekUtCapabilities.BEAM_RECEPTOR, hitPos, hitFace);
            if (receptor != null) {
                receptor.receiveBeam(type, power, hitFace);
            }
        }
        float powerScale = (float) Math.min(power / 10D, 0.6D);
        if (level instanceof ServerLevel serverWorld) {
            for (ServerPlayer player : serverWorld.players()) {
                serverWorld.sendParticles(player, new BeamParticleData(type, direction, to.distance(from), powerScale),
                        true, from.x, from.y, from.z, 1, 0, 0, 0, 0);
            }
        }
    }

}
