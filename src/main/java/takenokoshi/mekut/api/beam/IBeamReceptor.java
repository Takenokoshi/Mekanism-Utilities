package takenokoshi.mekut.api.beam;

import net.minecraft.core.Direction;

public interface IBeamReceptor {
    void receiveBeam(BeamType type, double power, Direction from);
}
