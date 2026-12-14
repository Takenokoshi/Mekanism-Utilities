package takenokoshi.mekut.common.block.attribute;

import mekanism.common.block.attribute.Attribute;
import mekanism.common.block.attribute.AttributeHasBounding;
import mekanism.common.block.attribute.AttributeHasBounding.TriBooleanFunction;
import mekanism.common.util.MekanismUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import takenokoshi.mekal.common.MekAL;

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
        BlockPos.MutableBlockPos mutable = new BlockPos.MutableBlockPos();
        Direction frontDir = Attribute.getFacing(state);
        if (frontDir == null) {
            frontDir = Direction.NORTH;
        }
        Direction rightDir = MekanismUtils.getRight(frontDir);
        for (int y = -below; y <= above; y++) {
            // ループの始めに、座標を初期化する。y座標はループ内で変動無し
            mutable.setWithOffset(pos, 0, y, 0);
            // 前後方向のループ前に、前後方向の初期値を一番後ろにしておく
            mutable.move(frontDir.getOpposite(), back);
            for (int f = -back; f <= front; f++) {
                // 左右方向のループ前に、左右方向の初期値を一番左にしておく
                mutable.move(rightDir.getOpposite(), left);
                for (int r = -left; r <= right; r++) {
                    // メイン座標は確認を行わない、Mekanismの既存BoundingBlockに合わせた設計
                    if (y == 0 && f == 0 && r == 0) {
                        // 次のループが始まる前に、一つ右に座標を進める
                        mutable.move(rightDir, 1);
                        continue;
                    }
                    if (!predicate.accept(level, mutable, data)) {
                        return false;
                    }
                    // 次のループが始まる前に、一つ右に座標を進める
                    mutable.move(rightDir, 1);
                }
                // 次のループが始まる前に、一つ前に座標を進める
                mutable.move(frontDir, 1);
                // 次のループが始まる前に、左右方向の座標を戻しておく
                mutable.move(rightDir.getOpposite(), left + right + 1);
            }
        }
        return true;
    }

    public AttributeHasBounding attribute() {
        return new AttributeHasBounding(this);
    }
}
