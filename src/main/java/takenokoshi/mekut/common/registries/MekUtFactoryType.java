package takenokoshi.mekut.common.registries;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import mekanism.common.inventory.container.tile.MekanismTileContainer;
import mekanism.common.tile.base.TileEntityMekanism;
import net.minecraft.world.level.ItemLike;
import takenokoshi.mekal.common.inventory.container.MekALDynamicSizedContainer;
import takenokoshi.mekal.common.registration.MachineRegistryObject;
import takenokoshi.mekut.common.tile.factory.*;

public class MekUtFactoryType<TILE extends TileEntityMekanism, CONTAINER extends MekanismTileContainer<TILE>> {

    private static int TYPES = 0;
    private static MekUtFactoryType<?, ?>[] VALUES;

    public static final MekUtFactoryType<TileEntityBreedingFactory, MekALDynamicSizedContainer<TileEntityBreedingFactory>> BREEDING = new MekUtFactoryType<>(
            "breeding",
            TileEntityBreedingFactory.class);
    public static final MekUtFactoryType<TileEntityButcheringFactory, MekALDynamicSizedContainer<TileEntityButcheringFactory>> BUTCHERING = new MekUtFactoryType<>(
            "butchering",
            TileEntityButcheringFactory.class);
    public static final MekUtFactoryType<TileEntityChargingFactory, MekALDynamicSizedContainer<TileEntityChargingFactory>> CHARGING = new MekUtFactoryType<>(
            "charging",
            TileEntityChargingFactory.class);
    public static final MekUtFactoryType<TileEntityFeedingFactory, MekALDynamicSizedContainer<TileEntityFeedingFactory>> FEEDING = new MekUtFactoryType<>(
            "feeding",
            TileEntityFeedingFactory.class);
    public static final MekUtFactoryType<TileEntityFreezingFactory, MekALDynamicSizedContainer<TileEntityFreezingFactory>> FREEZING = new MekUtFactoryType<>(
            "freezing",
            TileEntityFreezingFactory.class);
    public static final MekUtFactoryType<TileEntityHydraulicExtractionFactory, MekALDynamicSizedContainer<TileEntityHydraulicExtractionFactory>> HYDRAULIC_EXTRACTION = new MekUtFactoryType<>(
            "hydraulic_extraction",
            TileEntityHydraulicExtractionFactory.class);
    public static final MekUtFactoryType<TileEntityLifeSynthesisFactory, MekALDynamicSizedContainer<TileEntityLifeSynthesisFactory>> LIFE_SYNTHESIS = new MekUtFactoryType<>(
            "life_synthesis",
            TileEntityLifeSynthesisFactory.class);
    public static final MekUtFactoryType<TileEntityMineralExtractionFactory, MekALDynamicSizedContainer<TileEntityMineralExtractionFactory>> MINERAL_EXTRACTION = new MekUtFactoryType<>(
            "mineral_extraction",
            TileEntityMineralExtractionFactory.class);
    public static final MekUtFactoryType<TileEntityRefiningFactory, MekALDynamicSizedContainer<TileEntityRefiningFactory>> REFINING = new MekUtFactoryType<>(
            "refining",
            TileEntityRefiningFactory.class);
    public static final MekUtFactoryType<TileEntitySculkExtractionFactory, MekALDynamicSizedContainer<TileEntitySculkExtractionFactory>> SCULK_EXTRACTION = new MekUtFactoryType<>(
            "sculk_extraction",
            TileEntitySculkExtractionFactory.class);
    public static final MekUtFactoryType<TileEntityShearingFactory, MekALDynamicSizedContainer<TileEntityShearingFactory>> SHEARING = new MekUtFactoryType<>(
            "shearing",
            TileEntityShearingFactory.class);
    public static final MekUtFactoryType<TileEntitySpawningFactory, MekALDynamicSizedContainer<TileEntitySpawningFactory>> SPAWNING = new MekUtFactoryType<>(
            "spawning",
            TileEntitySpawningFactory.class);
    public static final MekUtFactoryType<TileEntitySqueezingFactory, MekALDynamicSizedContainer<TileEntitySqueezingFactory>> SQUEEZING = new MekUtFactoryType<>(
            "squeezing",
            TileEntitySqueezingFactory.class);

    public final String name;
    public final int ordinal;
    public final Class<TILE> tileClass;

    private MekUtFactoryType(String name, Class<TILE> tileClass) {
        this.name = name;
        this.ordinal = TYPES;
        this.tileClass = tileClass;
        if (TYPES == 0) {
            VALUES = new MekUtFactoryType[1];
        } else {
            VALUES = Arrays.copyOf(VALUES, TYPES + 1);
        }
        VALUES[TYPES] = this;
        TYPES++;
    }

    public static MekUtFactoryType<?, ?>[] values() {
        return VALUES;
    }

    public static class MekUtFactoryRegistryTable<KEY extends Enum<KEY>> {

        private final Class<KEY> keyClass;
        private final Int2ObjectMap<Map<KEY, MachineRegistryObject<?, ?, ?, ?, ?>>> internalTable;

        public MekUtFactoryRegistryTable(Class<KEY> keyClass) {
            this.keyClass = keyClass;
            this.internalTable = new Int2ObjectOpenHashMap<>();
        }

        public <TILE extends TileEntityMekanism, CONTAINER extends MekanismTileContainer<TILE>> void put(
                MekUtFactoryType<TILE, CONTAINER> factoryType, KEY key,
                MachineRegistryObject<TILE, ?, CONTAINER, ?, ?> value) {
            if (!internalTable.containsKey(factoryType.ordinal)) {
                internalTable.put(factoryType.ordinal, new EnumMap<>(keyClass));
            }
            internalTable.get(factoryType.ordinal).put(key, value);
        }

        @SuppressWarnings("unchecked")
        public <TILE extends TileEntityMekanism, CONTAINER extends MekanismTileContainer<TILE>> MachineRegistryObject<TILE, ?, CONTAINER, ?, ?> get(
                MekUtFactoryType<TILE, CONTAINER> factoryType, KEY key) {
            if (!internalTable.containsKey(factoryType.ordinal)) {
                return null;
            }
            return (MachineRegistryObject<TILE, ?, CONTAINER, ?, ?>) internalTable.get(factoryType.ordinal).get(key);
        }

        public Map<KEY, MachineRegistryObject<?, ?, ?, ?, ?>> getMap(
                MekUtFactoryType<?, ?> factoryType) {
            return internalTable.get(factoryType.ordinal);
        }

        public ItemLike[] getItemArray(MekUtFactoryType<?, ?> factoryType) {
            return getMap(factoryType).values().toArray(ItemLike[]::new);
        }

    }
}
