package takenokoshi.mekut.common.block.attribute;

public class MekUtBoundingHelper {

    public static boolean spalltionMachineBound(int x, int z, int y) {
        return x * (y - 1) * z == 0;
    }
}
