package takenokoshi.mekut.common.particle;

import com.mojang.serialization.MapCodec;

import net.minecraft.core.particles.ParticleType;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;

public class BeamParticleType extends ParticleType<BeamParticleData> {

    public  BeamParticleType() {
        super(false);
    }

    @Override
    public MapCodec<BeamParticleData> codec() {
        return BeamParticleData.MAP_CODEC;
    }

    @Override
    public StreamCodec<? super RegistryFriendlyByteBuf, BeamParticleData> streamCodec() {
        return BeamParticleData.STREAM_CODEC;
    }
    
}
