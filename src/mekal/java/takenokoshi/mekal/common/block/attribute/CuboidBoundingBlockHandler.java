package takenokoshi.mekal.common.block.attribute;

import mekanism.common.block.attribute.Attribute;
import mekanism.common.block.attribute.AttributeHasBounding;
import mekanism.common.block.attribute.AttributeHasBounding.TriBooleanFunction;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import takenokoshi.mekal.common.MekAL;
import takenokoshi.mekal.common.RelativeOffset;

/**
 * オーバーフローの対策をしてないが、
 * そもそも現代にこのクラスの演算がオーバーフローするほどの範囲を読み込める
 * コンピューターはほとんどないので無視する
 * 
 * 水平方向に関してはオーバーフローの前にワールドボーダーに引っかかる
 */
public class CuboidBoundingBlockHandler implements AttributeHasBounding.HandleBoundingBlock {

    public final int front, back, left, right, above, below;

    public CuboidBoundingBlockHandler(int front, int back, int left, int right, int above, int below) {
        if (front < 0 || back < 0 || left < 0 || right < 0 || above < 0 || below < 0) {
            throw new IllegalArgumentException("Coordinates must not be negative.");
        }
        if (front == 0 && back == 0 && left == 0 && right == 0 && above == 0 && below == 0) {
            MekAL.LOGGER.warn("Created a CuboidBoundingBlockHandler with no bounding blocks.");
        }
        this.front = front;
        this.back = back;
        this.left = left;
        this.right = right;
        this.above = above;
        this.below = below;
    }

    public static CuboidBoundingBlockHandler likeModificationStation(int left, int right, int above) {
        return new CuboidBoundingBlockHandler(0, 0, left, right, above, 0);
    }

    public static CuboidBoundingBlockHandler likeDigitalMiner(int size, int above) {
        return new CuboidBoundingBlockHandler(size, size, size, size, above, 0);
    }

    public static CuboidBoundingBlockHandler aboveOnly(int above) {
        return new CuboidBoundingBlockHandler(0, 0, 0, 0, above, 0);
    }

    public static CuboidBoundingBlockHandler likeMekMMLargeMachine(int size) {
        return new CuboidBoundingBlockHandler(size, size, size, size, size * 2, 0);
    }

    @Override
    public <DATA> boolean handle(Level level, BlockPos pos, BlockState state, DATA data,
            TriBooleanFunction<Level, BlockPos, DATA> predicate) {
        Direction frontDir = Attribute.getFacing(state);
        if (frontDir == null) {
            frontDir = Direction.NORTH;
        }
        for (int y = -below; y <= above; y++) {
            for (int f = -back; f <= front; f++) {
                for (int r = -left; r <= right; r++) {
                    if (y == 0 && f == 0 && r == 0) {
                        continue;
                    }
                    BlockPos targetPos = new RelativeOffset(f, r, y).getPos(pos, frontDir);
                    if (!predicate.accept(level, targetPos, data)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public AttributeHasBounding attribute() {
        return new AttributeHasBounding(this);
    }
}
