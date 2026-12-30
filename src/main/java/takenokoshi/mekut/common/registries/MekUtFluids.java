package takenokoshi.mekut.common.registries;

import mekanism.common.registration.impl.FluidDeferredRegister;
import mekanism.common.registration.impl.FluidRegistryObject;
import net.minecraft.resources.ResourceLocation;
import takenokoshi.mekut.common.MekUt;

public class MekUtFluids {
    public static final FluidDeferredRegister FLUIDS = new FluidDeferredRegister(MekUt.MODID);

    public static final FluidRegistryObject<?, ?, ?, ?, ?> GLOWSTONE_SOLVENT = FLUIDS.register(
            "glowstone_solvent", props -> props.texture(
                    ResourceLocation.withDefaultNamespace("block/lava_still"),
                    ResourceLocation.withDefaultNamespace("block/lava_flow"))
                    .tint(0x80FFBC5E));

    public static final FluidRegistryObject<?, ?, ?, ?, ?> SODIUM_HYDROXIDE = FLUIDS.register(
            "sodium_hydroxide", props -> props.tint(0xFFDCE5E9));
}
