package takenokoshi.mekal.common.tile.component.config;

import org.jetbrains.annotations.NotNull;

import mekanism.api.RelativeSide;
import mekanism.api.text.IHasTranslationKey;
import mekanism.common.util.MekanismUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;

/**
 * BoundingIOPort
 * 
 * @param relativeSide IO face at offset pos
 * @param frontOffset  front/back offset(back is negative value)
 * @param rightOffset  right/left offset(left is negative value)
 * @param aboveOffset  above/below offset(below is negative value)
 * 
 */
public record BoundingIOPort(RelativeSide relativeSide, int frontOffset, int rightOffset, int aboveOffset,
        int guiX, int guiY, String translationKey) implements IHasTranslationKey {

    public BlockPos getOffsetPos(BlockPos base, @NotNull Direction front) {
        Direction right = MekanismUtils.getRight(front);
        return base.relative(front, frontOffset).relative(right, rightOffset).above(aboveOffset);
    }

    @Override
    public String getTranslationKey() {
        return translationKey;
    }

    public boolean isOffsetMatches(BlockPos base, @NotNull Direction front, Direction side, Vec3i offset) {
        if (relativeSide.getDirection(front) != side || offset.getY() != aboveOffset) {
            return false;
        }
        return base.offset(offset).equals(base.relative(front, frontOffset)
                .relative(MekanismUtils.getRight(front), rightOffset).above(aboveOffset));
    }

    /**
     * Example : This value is similar works as Mekanism's single block tile's top
     * side config.
     * 
     * new BoundingIOPort(RelativeSide.TOP,0,0,0,
     * 1,0,RelativeSide.TOP.getTranslationKey());
     */
}
