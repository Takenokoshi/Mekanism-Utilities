package takenokoshi.mekut.common.block;

import mekanism.common.util.EnumUtils;
import mekanism.common.util.VoxelShapeUtils;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class MekUtBlockShapes {

    private static VoxelShape box(double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
        return Block.box(minX, minY, minZ, maxX, maxY, maxZ);
    }

    public static final VoxelShape[] SPALLATION_MACHINE = new VoxelShape[EnumUtils.HORIZONTAL_DIRECTIONS.length];
    static {
        VoxelShapeUtils.setShape(VoxelShapeUtils.combine(
                new VoxelShape[] {
                        box(-16, 0, 0, 32, 48, 16),
                        box(0, 0, -16, 16, 48, 0),
                        box(0, 0, 16, 16, 48, 32),
                        box(-16, 16, -16, 0, 32, 0),
                        box(-16, 16, 16, 0, 32, 32),
                        box(16, 16, -16, 32, 32, 0),
                        box(16, 16, 16, 32, 32, 32),
                }), SPALLATION_MACHINE);
    }
}
