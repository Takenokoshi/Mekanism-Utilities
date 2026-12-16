package takenokoshi.mekut.common.particle;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import io.netty.buffer.ByteBuf;
import mekanism.api.SerializationConstants;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import takenokoshi.mekut.api.beam.BeamType;
import takenokoshi.mekut.common.registries.MekUtParticleTypes;

public record BeamParticleData(BeamType type, Direction direction, double distance, float powerScale)
        implements ParticleOptions {
    public static final MapCodec<BeamParticleData> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            BeamType.CODEC.fieldOf("type").forGetter(BeamParticleData::type),
            Direction.CODEC.fieldOf(SerializationConstants.DIRECTION).forGetter(BeamParticleData::direction),
            Codec.DOUBLE.fieldOf(SerializationConstants.DISTANCE).forGetter(BeamParticleData::distance),
            Codec.FLOAT.fieldOf("power").forGetter(BeamParticleData::powerScale))
            .apply(instance, BeamParticleData::new));

    public static final StreamCodec<ByteBuf, BeamParticleData> STREAM_CODEC = StreamCodec.composite(
            BeamType.STREAM_CODEC,
            BeamParticleData::type,
            Direction.STREAM_CODEC,
            BeamParticleData::direction,
            ByteBufCodecs.DOUBLE,
            BeamParticleData::distance,
            ByteBufCodecs.FLOAT,
            BeamParticleData::powerScale,
            BeamParticleData::new);

    @Override
    public ParticleType<?> getType() {
        return MekUtParticleTypes.BEAM.value();
    }
}
