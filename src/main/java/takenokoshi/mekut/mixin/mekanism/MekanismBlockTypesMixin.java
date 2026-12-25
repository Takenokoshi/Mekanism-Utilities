package takenokoshi.mekut.mixin.mekanism;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import mekanism.api.Upgrade;
import mekanism.common.content.blocktype.FactoryType;
import mekanism.common.registries.MekanismBlockTypes;
import mekanism.common.tier.FactoryTier;
import mekanism.common.util.EnumUtils;
import takenokoshi.mekal.common.util.MekALUpgradeUtils;
import takenokoshi.mekut.api.MekUtUpgrades;

@Mixin(value = { MekanismBlockTypes.class }, remap = false)
public class MekanismBlockTypesMixin {

    @Inject(method = { "<clinit>" }, at = { @At("RETURN") })
    private static void mekut$supportMekUtUpgrades(CallbackInfo ci) {
        MekALUpgradeUtils.addSupportedUpgrades(MekanismBlockTypes.CHEMICAL_DISSOLUTION_CHAMBER, new Upgrade[] {
                MekUtUpgrades.PRECISION.get(),
        });
        MekALUpgradeUtils.addSupportedUpgrades(MekanismBlockTypes.CHEMICAL_INJECTION_CHAMBER, new Upgrade[] {
                MekUtUpgrades.PRECISION.get(),
        });
        MekALUpgradeUtils.addSupportedUpgrades(MekanismBlockTypes.PURIFICATION_CHAMBER, new Upgrade[] {
                MekUtUpgrades.PRECISION.get(),
        });
        for (FactoryTier factoryTier : EnumUtils.FACTORY_TIERS) {
            MekALUpgradeUtils.addSupportedUpgrades(MekanismBlockTypes.getFactory(factoryTier, FactoryType.INJECTING),
                    new Upgrade[] {
                            MekUtUpgrades.PRECISION.get(),
                    });
            MekALUpgradeUtils.addSupportedUpgrades(MekanismBlockTypes.getFactory(factoryTier, FactoryType.PURIFYING),
                    new Upgrade[] {
                            MekUtUpgrades.PRECISION.get(),
                    });
        }
    }
}
