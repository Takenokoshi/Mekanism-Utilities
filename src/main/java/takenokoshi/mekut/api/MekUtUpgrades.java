package takenokoshi.mekut.api;

import java.util.function.Supplier;

import dev.lapis256.mekanism_empowered.core.api.upgrade.AdditionalUpgrade;
import dev.lapis256.mekanism_empowered.core.api.upgrade.IAdditionalUpgrades;
import mekanism.api.Upgrade;
import mekanism.api.text.EnumColor;
import takenokoshi.mekut.common.MekUtLang;

/**
 * MekUtUpgrades
 */
public class MekUtUpgrades implements IAdditionalUpgrades {
    public static final Supplier<Upgrade> PRECISION = AdditionalUpgrade.register(
            "MEKUT$PRECISION", "precision",
            MekUtLang.UPGRADE_PRECISION, MekUtLang.UPGRADE_PRECISION_DESCRIPTION,
            1, EnumColor.BRIGHT_GREEN);
}
