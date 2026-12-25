package takenokoshi.mekal.common.util;

import java.util.EnumSet;
import java.util.Set;

import mekanism.api.Upgrade;
import mekanism.common.block.attribute.AttributeUpgradeSupport;
import mekanism.common.content.blocktype.BlockType;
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
     * Optional Empowered & Extras compat calculation.
     * 
     * @param baseProcesses 1~Integer.MAX_VALUE
     * @return
     */
    public static int calculateExpScaledProcesses(IUpgradeTile upgradeTile, int baseProcesses) {
        TileComponentUpgrade componentUpgrade = upgradeTile.getComponent();
        int speedUpgrades = componentUpgrade.getUpgrades(Upgrade.SPEED);
        int result = speedUpgrades >= 31 ? Integer.MAX_VALUE : (1 << speedUpgrades);
        if (ModList.get().isLoaded("mekanism_empowered") && speedUpgrades >= 8) {
            try {
                Upgrade empoweredSpeed = Upgrade.valueOf("EMPOWERED_SPEED");
                int empoweredSpeedUpgrades = componentUpgrade.getUpgrades(empoweredSpeed);
                if (empoweredSpeedUpgrades > 0) {
                    result += 2 << empoweredSpeedUpgrades;
                }
            } catch (Exception e) {
                MekAL.LOGGER.warn(
                        "Failed to calculate Mekanism: Empowered compatibility on MekALUpgradeUtils. Calculation fallback to default.");
                // 失敗した場合、Empowered Speed Upgradeを取得しない演算にフォールバックする
            }
        }
        if (ModList.get().isLoaded("mekanism_extras")) {
            try {
                Upgrade stack = Upgrade.valueOf("STACK");
                int stackUpgrades = componentUpgrade.getUpgrades(stack);
                if (stackUpgrades > 0) {
                    result = result << stackUpgrades;
                }
            } catch (Exception e) {
                MekAL.LOGGER.warn(
                        "Failed to calculate Mekanism Extras compatibility on MekALUpgradeUtils. Calculation fallback to default.");
                // 失敗した場合、Stack Upgradeを取得しない演算にフォールバックする
            }
        }
        if (result < 1) {
            MekAL.LOGGER.warn(
                    "It is presumed that an overflow occurred on MekALUpgradeUtils. Therefore, the calculation result is adjusted to Integer.MAX_VALUE.");
            result = Integer.MAX_VALUE;
            // resultが1を下回った場合、オーバーフローが発生したと判断してInteger.MAX_VALUEを返す。
        }
        return result;
    }

    public static int calculateExpScaledProcesses(IUpgradeTile upgradeTile) {
        return calculateExpScaledProcesses(upgradeTile, 1);
    }

    public static void addSupportedUpgrades(BlockType blocktype, Upgrade... upgrades) {
        AttributeUpgradeSupport attr = blocktype.get(AttributeUpgradeSupport.class);
        Set<Upgrade> val = attr == null ? EnumSet.noneOf(Upgrade.class) : EnumSet.copyOf(attr.supportedUpgrades());
        if (attr == null) {
            blocktype.remove(AttributeUpgradeSupport.class);
        }
        for (Upgrade upgrade : upgrades) {
            val.add(upgrade);
        }
        blocktype.add(new AttributeUpgradeSupport(val));
    }

}
