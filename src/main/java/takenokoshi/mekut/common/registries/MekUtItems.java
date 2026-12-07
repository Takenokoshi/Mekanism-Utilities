package takenokoshi.mekut.common.registries;

import java.util.EnumMap;

import mekanism.api.text.EnumColor;
import mekanism.common.registration.impl.ItemDeferredRegister;
import mekanism.common.registration.impl.ItemRegistryObject;
import net.minecraft.world.item.Item;
import takenokoshi.mekut.common.MekUt;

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

    public static final ItemRegistryObject<Item> ENRICHED_GLOWSTONE = ITEMS.register("enriched_glowstone");
    public static final ItemRegistryObject<Item> ENRICHED_EMERALD = ITEMS.register("enriched_emerald");

    /** Where is my naming sence?? */
    // TODO rename alloys
    public static final ItemRegistryObject<Item> PINK_ALLOY = ITEMS.register("pink_alloy", EnumColor.PINK);
    public static final ItemRegistryObject<Item> GREEN_ALLOY = ITEMS.register("green_alloy", EnumColor.BRIGHT_GREEN);
    public static final ItemRegistryObject<Item> ORANGE_ALLOY = ITEMS.register("orange_alloy", EnumColor.ORANGE);

    public static final ItemRegistryObject<Item> CALCIUM_CARBIDE_DUST = ITEMS.register("calcium_carbide_dust");
    public static final ItemRegistryObject<Item> CALCIUM_HYDROXIDE_DUST = ITEMS.register("calcium_hydroxide_dust");

    public static final ItemRegistryObject<Item> NONWOVEN_FABRIC = ITEMS.register("nonwoven_fabric");

    public static final ItemRegistryObject<Item> RAW_DIAMOND = ITEMS.register("raw_diamond");

    public static final ItemRegistryObject<Item> NETHERITE_CRYSTAL = ITEMS.register("netherite_crystal");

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

}
