package takenokoshi.mekut.common.network.to_server;

import io.netty.buffer.ByteBuf;
import mekanism.common.network.IMekanismPacket;
import mekanism.common.util.WorldUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.tile.misc.TileEntityRatioDistributionDevice;

public record PacketGuiRatioDistributionDevice(BlockPos pos, int value, int index) implements IMekanismPacket {

    public static final CustomPacketPayload.Type<PacketGuiRatioDistributionDevice> TYPE = new CustomPacketPayload.Type<>(
            ResourceLocation.fromNamespaceAndPath(MekUt.MODID, "ratio_distribution_device"));

    public static final StreamCodec<ByteBuf, PacketGuiRatioDistributionDevice> STREAM_CODEC = StreamCodec
            .composite(
                    BlockPos.STREAM_CODEC,
                    PacketGuiRatioDistributionDevice::pos,
                    ByteBufCodecs.INT,
                    PacketGuiRatioDistributionDevice::value,
                    ByteBufCodecs.INT,
                    PacketGuiRatioDistributionDevice::index,
                    PacketGuiRatioDistributionDevice::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    @Override
    public void handle(IPayloadContext context) {
        if (WorldUtils.getTileEntity(context.player().level(),
                pos) instanceof TileEntityRatioDistributionDevice device) {
            device.acceptPacket(index, value);
        }
    }

}
