package takenokoshi.mekut.common.network;

import mekanism.common.lib.Version;
import mekanism.common.network.BasePacketHandler;
import net.neoforged.bus.api.IEventBus;
import takenokoshi.mekut.common.network.to_server.PacketGuiRatioDistributionDevice;

public class MekUtPacketHandler extends BasePacketHandler {

    public MekUtPacketHandler(IEventBus modEventBus, Version version) {
        super(modEventBus, version);
    }

    @Override
    protected void registerClientToServer(PacketRegistrar registrar) {
        registrar.play(PacketGuiRatioDistributionDevice.TYPE, PacketGuiRatioDistributionDevice.STREAM_CODEC);
    }

    @Override
    protected void registerServerToClient(PacketRegistrar registrar) {
    }

}
