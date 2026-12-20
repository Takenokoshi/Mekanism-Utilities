package takenokoshi.mekut.common.block;

import java.util.ArrayList;
import java.util.List;

import mekanism.common.util.EnumUtils;
import mekanism.common.util.VoxelShapeUtils;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.shapes.VoxelShape;
import takenokoshi.mekut.common.block.attribute.MekUtBoundingHelper;

public final class MekUtBlockShapes {

    private static VoxelShape box(double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
        return Block.box(minX, minY, minZ, maxX, maxY, maxZ);
    }

    public static final VoxelShape[] SPALLATION_MACHINE = new VoxelShape[EnumUtils.HORIZONTAL_DIRECTIONS.length];
    public static final VoxelShape[] PROTON_ACCLERATOR = new VoxelShape[EnumUtils.HORIZONTAL_DIRECTIONS.length];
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

        List<VoxelShape> protonAcceleratorShape = new ArrayList<>();
        for (int x = -7; x <= 7; x++) {
            for (int y = 0; y <= 2; y++) {
                for (int z = -1; z <= 13; z++) {
                    if (MekUtBoundingHelper.protonAcceleratorBound(-z, x, y)) {
                        protonAcceleratorShape.add(box(x * 16, y * 16, z * 16, x * 16 + 16, y * 16 + 16, z * 16 + 16));
                    }
                }
            }
        }

        VoxelShapeUtils.setShape(VoxelShapeUtils.combine(protonAcceleratorShape), PROTON_ACCLERATOR);
    }
}
