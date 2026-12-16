package takenokoshi.mekut.common.registries;

import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.particle.BeamParticleType;

public class MekUtParticleTypes {
    public static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES = DeferredRegister.create(Registries.PARTICLE_TYPE, MekUt.MODID);

    public static final DeferredHolder<ParticleType<?>,BeamParticleType> BEAM = PARTICLE_TYPES.register("beam", BeamParticleType::new);
}
