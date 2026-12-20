package takenokoshi.mekut.common.block.attribute;

public class MekUtBoundingHelper {

    public static boolean spalltionMachineBound(int x, int z, int y) {
        return x * (y - 1) * z == 0;
    }

    /**
     * 
     * @param frontDirOffset -13 ~ 1
     * @param laterialOffset -7 ~ 7
     * @param heightOffset   0 ~ 2
     */
    public static boolean protonAcceleratorBound(int frontDirOffset, int laterialOffset, int heightOffset) {
        if (heightOffset != 1) {
            if (frontDirOffset >= -4) {
                if (frontDirOffset == 0) {
                    return true;
                } else if (frontDirOffset == -1) {
                    return laterialOffset >= -3 && laterialOffset <= 3;
                } else if (frontDirOffset <= -3) {
                    return laterialOffset == -5 || laterialOffset == 5;
                } else if (frontDirOffset == 1) {
                    return laterialOffset >= -1 && laterialOffset <= 1;
                } else {
                    return laterialOffset == -4 || laterialOffset == 4;
                }
            } else if (frontDirOffset >= -9) {
                if (frontDirOffset >= -7) {
                    return laterialOffset == -6 || laterialOffset == 6;
                } else {
                    return laterialOffset == -5 || laterialOffset == 5;
                }
            } else if (frontDirOffset >= -11) {
                if (frontDirOffset == -10) {
                    return laterialOffset == -4 || laterialOffset == 4;
                } else {
                    return laterialOffset == -3 || laterialOffset == 3
                            || laterialOffset == -2 || laterialOffset == 2;
                }
            } else {
                return frontDirOffset == -12 && (laterialOffset >= -1 && laterialOffset <= 1);
            }
        } else {
            if (frontDirOffset >= -4) {
                if (frontDirOffset >= -1) {
                    return true;
                } else if (frontDirOffset == -2) {
                    return (laterialOffset >= -5 && laterialOffset <= -2)
                            || (laterialOffset >= 2 && laterialOffset <= 5);
                } else {
                    return (laterialOffset >= -6 && laterialOffset <= -4)
                            || (laterialOffset >= 4 && laterialOffset <= 6);
                }
            } else if (frontDirOffset >= -9) {
                if (frontDirOffset >= -7) {
                    return (laterialOffset >= -7 && laterialOffset <= -5)
                            || (laterialOffset >= 5 && laterialOffset <= 7);
                } else {
                    return (laterialOffset >= -6 && laterialOffset <= -4)
                            || (laterialOffset >= 4 && laterialOffset <= 6);
                }
            } else if (frontDirOffset >= -11) {
                if (frontDirOffset == -10) {
                    return (laterialOffset >= -5 && laterialOffset <= -2)
                            || (laterialOffset >= 2 && laterialOffset <= 5);
                } else {
                    return laterialOffset >= -4 && laterialOffset <= 4;
                }
            } else if (frontDirOffset == -12) {
                return laterialOffset >= -3 && laterialOffset <= 3;
            } else {
                return laterialOffset >= -1 && laterialOffset <= 1;
            }
        }
    }
}
