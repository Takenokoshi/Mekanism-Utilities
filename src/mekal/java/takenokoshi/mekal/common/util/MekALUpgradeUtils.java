package takenokoshi.mekal.common.util;

import java.util.EnumSet;
import java.util.Set;

import mekanism.api.Upgrade;
import mekanism.common.tile.component.TileComponentUpgrade;
import mekanism.common.tile.interfaces.IUpgradeTile;
import net.neoforged.fml.ModList;
import takenokoshi.mekal.common.MekAL;

public class MekALUpgradeUtils {
    private static final Set<Upgrade> SPEED_UPGRADES = EnumSet.of(Upgrade.SPEED);
    private static final Set<Upgrade> ENERGY_UPGRADES = EnumSet.of(Upgrade.ENERGY);

    public static void registerSpeedModifier(Upgrade upgrade) {
        SPEED_UPGRADES.add(upgrade);
    }

    public static void registerEnergyModifier(Upgrade upgrade) {
        ENERGY_UPGRADES.add(upgrade);
    }

    public static boolean isSpeedModifier(Upgrade upgrade) {
        return SPEED_UPGRADES.contains(upgrade);
    }

    public static boolean isEnergyModifier(Upgrade upgrade) {
        return ENERGY_UPGRADES.contains(upgrade);
    }

    public static void registerCompats() {
        if (ModList.get().isLoaded("mekanism_empowered")) {
            try {
                registerSpeedModifier(Upgrade.valueOf("EMPOWERED_SPEED"));
                registerEnergyModifier(Upgrade.valueOf("EMPOWERED_SPEED"));
            } catch (Exception e) {
                MekAL.LOGGER.warn("Failed to register Mekanism: Empowered compatibility on MekALUpgradeUtils.");
            }
        }
        if (ModList.get().isLoaded("mekanism_extras")) {
            try {
                registerSpeedModifier(Upgrade.valueOf("STACK"));
            } catch (Exception e) {
                MekAL.LOGGER.warn("Failed to register Mekanism Extras compatibility on MekALUpgradeUtils.");
            }
        }
    }

    /**
     * Optional Empowered compat calculation.
     * 
     * @param upgradeTile
     * @return
     */
    public static int calculateExpScaledProcesses(IUpgradeTile upgradeTile) {
        TileComponentUpgrade componentUpgrade = upgradeTile.getComponent();
        int speedUpgrades = componentUpgrade.getUpgrades(Upgrade.SPEED);
        if (ModList.get().isLoaded("mekanism_empowered") && speedUpgrades >= 8) {
            try {
                Upgrade empoweredSpeed = Upgrade.valueOf("EMPOWERED_SPEED");
                int empoweredSpeedUpgrades = componentUpgrade.getUpgrades(empoweredSpeed);
                if (empoweredSpeedUpgrades > 0) {
                    int result = speedUpgrades >= 31 ? Integer.MAX_VALUE : (1 << speedUpgrades);
                    result += 2 << empoweredSpeedUpgrades;
                    return result < 1 ? Integer.MAX_VALUE : result;
                }
            } catch (Exception e) {
                MekAL.LOGGER.warn(
                        "Failed to calculate Mekanism: Empowered compatibility on MekALUpgradeUtils. Calculation fallback to default.");
                // 失敗した場合、Empowered Speed Upgradeを取得しない演算にフォールバックする
            }
        }
        return speedUpgrades >= 31 ? Integer.MAX_VALUE : (1 << speedUpgrades);
    }

}
