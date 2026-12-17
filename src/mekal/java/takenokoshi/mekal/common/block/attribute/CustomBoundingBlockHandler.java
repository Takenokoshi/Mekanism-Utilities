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
public class CustomBoundingBlockHandler implements AttributeHasBounding.HandleBoundingBlock {

    public final HandlingChecker handlingChecker;

    public final int front, back, left, right, above, below;

    public CustomBoundingBlockHandler(HandlingChecker handlingChecker, int front, int back, int left, int right,
            int above, int below) {
        if (front < 0 || back < 0 || left < 0 || right < 0 || above < 0 || below < 0) {
            throw new IllegalArgumentException("Coordinates must not be negative.");
        }
        if (handlingChecker == null) {
            throw new IllegalArgumentException("handlingChecker must not be null.");
        }
        if (front == 0 && back == 0 && left == 0 && right == 0 && above == 0 && below == 0) {
            MekAL.LOGGER.warn("Created a CustomBoundingBlockHandler with no bounding blocks.");
        }
        this.handlingChecker = handlingChecker;
        this.front = front;
        this.back = back;
        this.left = left;
        this.right = right;
        this.above = above;
        this.below = below;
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
                    // 対象外の座標はスキップする
                    if (y == 0 && f == 0 && r == 0 || !handlingChecker.shouldHandle(f, r, y)) {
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

    @FunctionalInterface
    public static interface HandlingChecker {
        boolean shouldHandle(int frontDirOffset, int laterialOffset, int heightOffset);
    }
}
