package takenokoshi.mekut.common.capabilities;

import org.jetbrains.annotations.Nullable;

import mekanism.common.capabilities.Capabilities;
import mekanism.common.tile.TileEntityBoundingBlock;
import net.minecraft.core.Direction;
import net.neoforged.neoforge.capabilities.BlockCapability;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import takenokoshi.mekut.api.beam.IBeamReceptor;
import takenokoshi.mekut.common.MekUt;

public class MekUtCapabilities {
    public static final BlockCapability<IBeamReceptor, @Nullable Direction> BEAM_RECEPTOR = BlockCapability
            .createSided(MekUt.rl("beam_receptor"), IBeamReceptor.class);

    public static void registerProxyableCapabilities(RegisterCapabilitiesEvent event){
        event.setProxyable(BEAM_RECEPTOR);
    }

    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        TileEntityBoundingBlock.proxyCapability(event, BEAM_RECEPTOR);
        TileEntityBoundingBlock.proxyCapability(event, Capabilities.LASER_RECEPTOR);
    }
}
