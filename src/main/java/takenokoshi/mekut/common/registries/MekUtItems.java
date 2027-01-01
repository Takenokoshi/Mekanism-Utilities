package takenokoshi.mekut.common.registries;

import java.util.EnumMap;

import mekanism.api.text.EnumColor;
import mekanism.common.item.ItemUpgrade;
import mekanism.common.registration.impl.ItemDeferredRegister;
import mekanism.common.registration.impl.ItemRegistryObject;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import takenokoshi.mekut.api.MekUtUpgrades;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.item.ItemMekUtTierInstaller;
import takenokoshi.mekut.common.tier.MekUtTier;

public class MekUtItems {
    public static final ItemDeferredRegister ITEMS = new ItemDeferredRegister(MekUt.MODID);

    public static final ItemRegistryObject<Item> STANDARD_CONTROL_CIRCUIT = ITEMS
            .register("standard_control_circuit", EnumColor.INDIGO);
    public static final ItemRegistryObject<Item> EXTENDED_CONTROL_CIRCUIT = ITEMS
            .register("extended_control_circuit", EnumColor.PINK);
    public static final ItemRegistryObject<Item> PRECISION_CONTROL_CIRCUIT = ITEMS
            .register("precision_control_circuit", EnumColor.BRIGHT_GREEN);
    public static final ItemRegistryObject<Item> MULTILAYER_CONTROL_CIRCUIT = ITEMS
            .register("multilayer_control_circuit", EnumColor.ORANGE);

    public static final ItemRegistryObject<ItemMekUtTierInstaller> BASIC_STANDARD_TIER_INSTALLER = ITEMS
            .registerItem(
                    "basic_standard_tier_installer",
                    props -> new ItemMekUtTierInstaller(props, null, MekUtTier.BASIC_STANDARD));
    public static final ItemRegistryObject<ItemMekUtTierInstaller> ADVANCED_EXTENDED_TIER_INSTALLER = ITEMS
            .registerItem(
                    "advanced_extended_tier_installer",
                    props -> new ItemMekUtTierInstaller(props, MekUtTier.BASIC_STANDARD, MekUtTier.ADVANCED_EXTENDED));
    public static final ItemRegistryObject<ItemMekUtTierInstaller> ELITE_PRECISION_TIER_INSTALLER = ITEMS
            .registerItem(
                    "elite_precision_tier_installer",
                    props -> new ItemMekUtTierInstaller(props, MekUtTier.ADVANCED_EXTENDED, MekUtTier.ELITE_PRECISION));
    public static final ItemRegistryObject<ItemMekUtTierInstaller> ULTIMATE_MULTILAYER_TIER_INSTALLER = ITEMS
            .registerItem(
                    "ultimate_multilayer_tier_installer",
                    props -> new ItemMekUtTierInstaller(props, MekUtTier.ELITE_PRECISION,
                            MekUtTier.ULTIMATE_MULTILAYER));
    public static final ItemRegistryObject<ItemMekUtTierInstaller> ULTIMATE_MULTILAYER_DIRECT_INSTALLER = ITEMS
            .registerItem(
                    "ultimate_multilayer_direct_installer",
                    props -> new ItemMekUtTierInstaller(props, null, MekUtTier.ULTIMATE_MULTILAYER));

    public static final ItemRegistryObject<?> PRECISION_UPGRADE = ITEMS
            .registerItem(
                    "precision_upgrade",
                    props -> new ItemUpgrade(MekUtUpgrades.PRECISION.get(), props));

    public static final ItemRegistryObject<Item> ENRICHED_GLOWSTONE = ITEMS.register("enriched_glowstone");
    public static final ItemRegistryObject<Item> ENRICHED_EMERALD = ITEMS.register("enriched_emerald");

    /** Where is my naming sence?? */
    // TODO rename alloys
    public static final ItemRegistryObject<Item> PINK_ALLOY = ITEMS.register("pink_alloy", EnumColor.PINK);
    public static final ItemRegistryObject<Item> GREEN_ALLOY = ITEMS.register("green_alloy", EnumColor.BRIGHT_GREEN);
    public static final ItemRegistryObject<Item> ORANGE_ALLOY = ITEMS.register("orange_alloy", EnumColor.ORANGE);

    public static final ItemRegistryObject<Item> INACTIVE_MAGNET = ITEMS.register("inactive_magnet");
    public static final ItemRegistryObject<Item> MAGNET = ITEMS.register("magnet");

    public static final ItemRegistryObject<Item> BORAX = ITEMS.register("borax");
    public static final ItemRegistryObject<Item> RARE_EARTH_DUST = ITEMS.register("rare_earth_dust");

    public static final ItemRegistryObject<Item> CALCIUM_CARBIDE_DUST = ITEMS.register("calcium_carbide_dust");
    public static final ItemRegistryObject<Item> CALCIUM_HYDROXIDE_DUST = ITEMS.register("calcium_hydroxide_dust");

    public static final ItemRegistryObject<Item> NONWOVEN_FABRIC = ITEMS.register("nonwoven_fabric");

    public static final ItemRegistryObject<Item> SALTPETER = ITEMS.register("saltpeter");
    public static final ItemRegistryObject<Item> RAW_DIAMOND = ITEMS.register("raw_diamond");
    public static final ItemRegistryObject<Item> QUARTZ_CLUSTER = ITEMS.register("quartz_cluster");
    public static final ItemRegistryObject<Item> NETHERITE_CRYSTAL = ITEMS.register("netherite_crystal");
    public static final ItemRegistryObject<Item> NETHERITE_FRAGMENT = ITEMS.register("netherite_fragment");
    public static final ItemRegistryObject<Item> NETHERITE_PELLET = ITEMS.register("netherite_pellet");

    public static final EnumMap<MekUtMetalType, ItemRegistryObject<Item>> METAL_CRYSTALS = new EnumMap<>(
            MekUtMetalType.class);
    public static final EnumMap<MekUtMetalType, ItemRegistryObject<Item>> METAL_SHARDS = new EnumMap<>(
            MekUtMetalType.class);
    public static final EnumMap<MekUtMetalType, ItemRegistryObject<Item>> METAL_CLUMPS = new EnumMap<>(
            MekUtMetalType.class);
    public static final EnumMap<MekUtMetalType, ItemRegistryObject<Item>> METAL_DIRTY_DUSTS = new EnumMap<>(
            MekUtMetalType.class);

    static {
        for (final MekUtMetalType metalType : MekUtMetalType.values()) {
            METAL_CRYSTALS.put(metalType, ITEMS.register(metalType.name + "_crystal"));
            METAL_SHARDS.put(metalType, ITEMS.register(metalType.name + "_shard"));
            METAL_CLUMPS.put(metalType, ITEMS.register(metalType.name + "_clump"));
            METAL_DIRTY_DUSTS.put(metalType, ITEMS.register("dirty_" + metalType.name + "_dust"));
        }
    }

    public static final ItemRegistryObject<Item> CHICKEN = ITEMS.register("chicken");
    public static final ItemRegistryObject<Item> BABY_CHICKEN = ITEMS.register("baby_chicken");
    public static final ItemRegistryObject<Item> PIG = ITEMS.register("pig");
    public static final ItemRegistryObject<Item> BABY_PIG = ITEMS.register("baby_pig");
    public static final ItemRegistryObject<Item> COW = ITEMS.register("cow");
    public static final ItemRegistryObject<Item> BABY_COW = ITEMS.register("baby_cow");
    public static final ItemRegistryObject<Item> RABBIT = ITEMS.register("rabbit");
    public static final ItemRegistryObject<Item> BABY_RABBIT = ITEMS.register("baby_rabbit");
    public static final ItemRegistryObject<Item> HOGLIN = ITEMS.register("hoglin");
    public static final ItemRegistryObject<Item> BABY_HOGLIN = ITEMS.register("baby_hoglin");
    public static final ItemRegistryObject<Item> MOOSHROOM = ITEMS.register("mooshroom");
    public static final ItemRegistryObject<Item> BABY_MOOSHROOM = ITEMS.register("baby_mooshroom");
    public static final ItemRegistryObject<Item> BROWN_MOOSHROOM = ITEMS.register("brown_mooshroom");
    public static final ItemRegistryObject<Item> BABY_BROWN_MOOSHROOM = ITEMS.register("baby_brown_mooshroom");
    public static final EnumMap<DyeColor, ItemRegistryObject<Item>> SHEEPS = new EnumMap<>(DyeColor.class);
    public static final EnumMap<DyeColor, ItemRegistryObject<Item>> BABY_SHEEPS = new EnumMap<>(DyeColor.class);
    public static final EnumMap<DyeColor, ItemRegistryObject<Item>> SHEARED_SHEEPS = new EnumMap<>(DyeColor.class);
    static {
        for (final DyeColor color : DyeColor.values()) {
            SHEEPS.put(color, ITEMS.register(color.getName() + "_sheep"));
            BABY_SHEEPS.put(color, ITEMS.register(color.getName() + "_baby_sheep"));
            SHEARED_SHEEPS.put(color, ITEMS.register("sheared_" + color.getName() + "_sheep"));
        }
    }
    public static final ItemRegistryObject<Item> SNOW_GOLEM = ITEMS.register("snow_golem");
    public static final ItemRegistryObject<Item> CREEPER = ITEMS.register("creeper");
    public static final ItemRegistryObject<Item> BABY_CREEPER = ITEMS.register("baby_creeper");
    public static final ItemRegistryObject<Item> CHARGED_CREEPER = ITEMS.register("charged_creeper");
    public static final ItemRegistryObject<Item> CHARGED_BABY_CREEPER = ITEMS.register("charged_baby_creeper");
    public static final ItemRegistryObject<Item> ENDERMAN = ITEMS.register("enderman");
    public static final ItemRegistryObject<Item> BABY_ENDERMAN = ITEMS.register("baby_enderman");
    public static final ItemRegistryObject<Item> SHULKER = ITEMS.register("shulker");
    public static final ItemRegistryObject<Item> ZOMBIFIED_PIGLIN = ITEMS.register("zombified_piglin");
    public static final ItemRegistryObject<Item> BABY_ZOMBIFIED_PIGLIN = ITEMS.register("baby_zombified_piglin");
    public static final ItemRegistryObject<Item> ELDER_GUARDIAN = ITEMS.register("elder_guardian");
    public static final ItemRegistryObject<Item> GUARDIAN = ITEMS.register("guardian");
    public static final ItemRegistryObject<Item> ZOMBIE = ITEMS.register("zombie");
    public static final ItemRegistryObject<Item> BABY_ZOMBIE = ITEMS.register("baby_zombie");
    public static final ItemRegistryObject<Item> SKELETON = ITEMS.register("skeleton");
    public static final ItemRegistryObject<Item> BABY_SKELETON = ITEMS.register("baby_skeleton");
    public static final ItemRegistryObject<Item> WITHER_SKELETON = ITEMS.register("wither_skeleton");
    public static final ItemRegistryObject<Item> BABY_WITHER_SKELETON = ITEMS.register("baby_wither_skeleton");
    public static final ItemRegistryObject<Item> BLAZE = ITEMS.register("blaze");
    public static final ItemRegistryObject<Item> WITHER = ITEMS.register("wither");

}
