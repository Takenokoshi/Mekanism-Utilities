package takenokoshi.mekal.common;

import mekanism.api.RelativeSide;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;

public record RelativeOffset(int front, int right, int above) {

    public BlockPos getPos(BlockPos base, Direction frontDir) {
        Direction rightDir = RelativeSide.RIGHT.getDirection(frontDir);
        Direction aboveDir = RelativeSide.TOP.getDirection(frontDir);

        return base.offset(
                frontDir.getStepX() * front + rightDir.getStepX() * right + aboveDir.getStepX() * above,
                frontDir.getStepY() * front + rightDir.getStepY() * right + aboveDir.getStepY() * above,
                frontDir.getStepZ() * front + rightDir.getStepZ() * right + aboveDir.getStepZ() * above);
    }

    public Vec3i toVec(Direction frontDir) {
        Direction rightDir = RelativeSide.RIGHT.getDirection(frontDir);
        Direction aboveDir = RelativeSide.TOP.getDirection(frontDir);
        return new Vec3i(
                frontDir.getStepX() * front + rightDir.getStepX() * right + aboveDir.getStepX() * above,
                frontDir.getStepY() * front + rightDir.getStepY() * right + aboveDir.getStepY() * above,
                frontDir.getStepZ() * front + rightDir.getStepZ() * right + aboveDir.getStepZ() * above);
    }

    public static RelativeOffset fromPos(BlockPos pos, BlockPos base, Direction frontDir) {
        Direction rightDir = RelativeSide.RIGHT.getDirection(frontDir);
        Direction aboveDir = RelativeSide.TOP.getDirection(frontDir);

        int x = pos.getX() - base.getX();
        int y = pos.getY() - base.getY();
        int z = pos.getZ() - base.getZ();

        return new RelativeOffset(
                dot(frontDir, x, y, z),
                dot(rightDir, x, y, z),
                dot(aboveDir, x, y, z));
    }

    public static RelativeOffset fromVec(Vec3i vec, Direction frontDir) {
        Direction rightDir = RelativeSide.RIGHT.getDirection(frontDir);
        Direction aboveDir = RelativeSide.TOP.getDirection(frontDir);
        int x = vec.getX();
        int y = vec.getY();
        int z = vec.getZ();
        return new RelativeOffset(
                dot(frontDir, x, y, z),
                dot(rightDir, x, y, z),
                dot(aboveDir, x, y, z));
    }

    private static int dot(Direction direction, int x, int y, int z) {
        return direction.getStepX() * x
                + direction.getStepY() * y
                + direction.getStepZ() * z;
    }

    public static final RelativeOffset ZERO = new RelativeOffset(0, 0, 0);
}