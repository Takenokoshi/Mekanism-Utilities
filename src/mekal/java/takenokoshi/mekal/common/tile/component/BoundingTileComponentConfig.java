package takenokoshi.mekal.common.tile.component;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.IntSupplier;
import java.util.function.LongSupplier;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import mekanism.api.SerializationConstants;
import mekanism.api.chemical.IChemicalHandler;
import mekanism.api.chemical.IChemicalTank;
import mekanism.api.energy.IEnergyContainer;
import mekanism.api.fluid.IExtendedFluidTank;
import mekanism.api.heat.IHeatCapacitor;
import mekanism.api.inventory.IInventorySlot;
import mekanism.api.text.EnumColor;
import mekanism.common.capabilities.Capabilities;
import mekanism.common.config.MekanismConfig;
import mekanism.common.content.network.transmitter.LogisticalTransporterBase;
import mekanism.common.integration.energy.BlockEnergyCapabilityCache;
import mekanism.common.inventory.container.MekanismContainer.ISpecificContainerTracker;
import mekanism.common.inventory.container.sync.ISyncableData;
import mekanism.common.inventory.container.sync.SyncableBoolean;
import mekanism.common.inventory.container.sync.SyncableByteArray;
import mekanism.common.inventory.container.sync.SyncableInt;
import mekanism.common.lib.inventory.HandlerTransitRequest;
import mekanism.common.lib.inventory.TransitRequest.TransitResponse;
import mekanism.common.lib.transmitter.TransmissionType;
import mekanism.common.tile.base.CapabilityTileEntity;
import mekanism.common.tile.base.TileEntityMekanism;
import mekanism.common.tile.component.ITileComponent;
import mekanism.common.util.CableUtils;
import mekanism.common.util.ChemicalUtil;
import mekanism.common.util.FluidUtils;
import mekanism.common.util.InventoryUtils;
import mekanism.common.util.NBTUtils;
import mekanism.common.util.TransporterUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.Vec3i;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import net.neoforged.neoforge.capabilities.BlockCapability;
import net.neoforged.neoforge.capabilities.BlockCapabilityCache;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.items.IItemHandler;
import takenokoshi.mekal.common.tile.component.config.BoundingIOInfo;
import takenokoshi.mekal.common.tile.component.config.BoundingIOPort;

public class BoundingTileComponentConfig implements ITileComponent, ISpecificContainerTracker {

    public static final String INFO_NONE = "none";

    private final TileEntityMekanism tile;

    private final Map<String, BoundingIOPort> ports;
    /** portName-> infoName */
    private final Map<TransmissionType, Map<String, String>> config;

    private final LinkedHashMap<String, BoundingIOInfo<IEnergyContainer>> energyInfos;
    private final LinkedHashMap<String, BoundingIOInfo<IExtendedFluidTank>> fluidInfos;
    private final LinkedHashMap<String, BoundingIOInfo<IChemicalTank>> chemicalInfos;
    private final LinkedHashMap<String, BoundingIOInfo<IInventorySlot>> itemInfos;
    private final LinkedHashMap<String, BoundingIOInfo<IHeatCapacitor>> heatInfos;

    private final Set<TransmissionType> ejectableTypes;
    private final Set<TransmissionType> ejectingTypes;

    // key is portName
    private final Map<String, BlockEnergyCapabilityCache> energyCapabilityCache;
    private final Map<String, BlockCapabilityCache<IFluidHandler, Direction>> fluidCapabilityCache;
    private final Map<String, BlockCapabilityCache<IChemicalHandler, Direction>> chemicalCapabilityCache;
    private final Map<String, BlockCapabilityCache<IItemHandler, Direction>> itemCapabilityCache;

    private LongSupplier energyEjectRate;
    private IntSupplier fluidEjectRate;
    private LongSupplier chemicalEjectRate;
    private IntSupplier itemEjectDelaySupplier;

    private int itemEjectOperatingTicks;

    @Nullable
    private BiPredicate<String, IEnergyContainer> canEnergyContainerEject;
    @Nullable
    private BiPredicate<String, IExtendedFluidTank> canFluidTankEject;
    @Nullable
    private BiPredicate<String, IChemicalTank> canChemicalTankEject;

    @Nullable
    private EnumColor outputColor;

    private final Function<LogisticalTransporterBase, EnumColor> outputColorFunction;

    /**
     * @param ports Key is name of port. Value is instance of BoundingIOPort.
     */
    public BoundingTileComponentConfig(TileEntityMekanism tile, Map<String, BoundingIOPort> ports) {
        this.tile = tile;
        this.ports = Map.copyOf(ports);
        this.config = new EnumMap<>(TransmissionType.class);
        for (TransmissionType type : TransmissionType.values()) {
            config.put(type, new LinkedHashMap<>());
        }
        this.energyInfos = new LinkedHashMap<>();
        this.energyInfos.put(INFO_NONE, BoundingIOInfo.ENERGY_NONE);
        this.fluidInfos = new LinkedHashMap<>();
        this.fluidInfos.put(INFO_NONE, BoundingIOInfo.FLUID_NONE);
        this.chemicalInfos = new LinkedHashMap<>();
        this.chemicalInfos.put(INFO_NONE, BoundingIOInfo.CHEMICAL_NONE);
        this.itemInfos = new LinkedHashMap<>();
        this.itemInfos.put(INFO_NONE, BoundingIOInfo.ITEM_NONE);
        this.heatInfos = new LinkedHashMap<>();
        this.heatInfos.put(INFO_NONE, BoundingIOInfo.HEAT_NONE);

        this.ejectableTypes = EnumSet.noneOf(TransmissionType.class);
        this.ejectingTypes = EnumSet.noneOf(TransmissionType.class);

        this.energyCapabilityCache = new LinkedHashMap<>();
        this.fluidCapabilityCache = new LinkedHashMap<>();
        this.chemicalCapabilityCache = new LinkedHashMap<>();
        this.itemCapabilityCache = new LinkedHashMap<>();

        this.energyEjectRate = () -> 10_000L;
        this.fluidEjectRate = MekanismConfig.general.fluidAutoEjectRate;
        this.chemicalEjectRate = MekanismConfig.general.chemicalAutoEjectRate;
        this.itemEjectDelaySupplier = () -> 10;

        this.outputColorFunction = transporter -> this.outputColor;
    }

    public BoundingTileComponentConfig addEnergyInfo(String infoName, BoundingIOInfo<IEnergyContainer> info) {
        energyInfos.put(infoName, info);
        return this;
    }

    public BoundingTileComponentConfig addFluidInfo(String infoName, BoundingIOInfo<IExtendedFluidTank> info) {
        fluidInfos.put(infoName, info);
        return this;
    }

    public BoundingTileComponentConfig addChemicalInfo(String infoName, BoundingIOInfo<IChemicalTank> info) {
        chemicalInfos.put(infoName, info);
        return this;
    }

    public BoundingTileComponentConfig addItemInfo(String infoName, BoundingIOInfo<IInventorySlot> info) {
        itemInfos.put(infoName, info);
        return this;
    }

    public BoundingTileComponentConfig addHeatInfo(String infoName, BoundingIOInfo<IHeatCapacitor> info) {
        heatInfos.put(infoName, info);
        return this;
    }

    public BoundingTileComponentConfig setEjectableTypes(TransmissionType... types) {
        ejectableTypes.clear();
        for (TransmissionType type : types) {
            ejectableTypes.add(type);
        }
        return this;
    }

    public BoundingTileComponentConfig setEjectingTypes(TransmissionType... types) {
        ejectingTypes.clear();
        for (TransmissionType type : types) {
            ejectingTypes.add(type);
        }
        return this;
    }

    public BoundingTileComponentConfig setEnergyEjectRate(LongSupplier energyEjectRate) {
        this.energyEjectRate = energyEjectRate;
        return this;
    }

    public BoundingTileComponentConfig setFluidEjectRate(IntSupplier fluidEjectRate) {
        this.fluidEjectRate = fluidEjectRate;
        return this;
    }

    public BoundingTileComponentConfig setChemicalEjectRate(LongSupplier chemicalEjectRate) {
        this.chemicalEjectRate = chemicalEjectRate;
        return this;
    }

    public BoundingTileComponentConfig setItemEjectDelaySupplier(IntSupplier itemEjectDelaySupplier) {
        this.itemEjectDelaySupplier = itemEjectDelaySupplier;
        return this;
    }

    public BoundingTileComponentConfig setCanEnergyContainerEject(
            BiPredicate<String, IEnergyContainer> canEnergyContainerEject) {
        this.canEnergyContainerEject = canEnergyContainerEject;
        return this;
    }

    public BoundingTileComponentConfig setCanFluidTankEject(BiPredicate<String, IExtendedFluidTank> canFluidTankEject) {
        this.canFluidTankEject = canFluidTankEject;
        return this;
    }

    public BoundingTileComponentConfig setCanChemicalTankEject(
            BiPredicate<String, IChemicalTank> canChemicalTankEject) {
        this.canChemicalTankEject = canChemicalTankEject;
        return this;
    }

    @Nullable
    public String getPortNameIfPresent(Direction side, @NotNull Vec3i offset) {
        Direction front = tile.getDirection();
        BlockPos pos = tile.getBlockPos();
        for (Entry<String, BoundingIOPort> entry : ports.entrySet()) {
            if (entry.getValue().isOffsetMatches(pos, front, side, offset)) {
                return entry.getKey();
            }
        }
        return null;
    }

    public void setOutputColor(EnumColor outputColor) {
        this.outputColor = outputColor;
    }

    public void setEjecting(TransmissionType type, boolean value) {
        if (value && ejectableTypes.contains(type)) {
            ejectableTypes.add(type);
        } else {
            ejectingTypes.remove(type);
        }
    }

    public boolean isEjecting(TransmissionType type) {
        return ejectingTypes.contains(type);
    }

    public void toggleEjecting(TransmissionType type) {
        if (!ejectableTypes.contains(type)) {
            return;
        }
        if (ejectingTypes.contains(type)) {
            ejectingTypes.remove(type);
        } else {
            ejectingTypes.add(type);
        }
    }

    public void setInfo(TransmissionType type, String portName, String infoName) {
        if (!ports.containsKey(portName) || !hasInfo(type, infoName)) {
            return;
        }
        config.get(type).put(portName, infoName);
    }

    public boolean hasInfo(TransmissionType type, String infoName) {
        switch (type) {
            case ENERGY:
                return energyInfos.containsKey(infoName);
            case FLUID:
                return fluidInfos.containsKey(infoName);
            case CHEMICAL:
                return chemicalInfos.containsKey(infoName);
            case ITEM:
                return itemInfos.containsKey(infoName);
            case HEAT:
                return heatInfos.containsKey(infoName);
            default:
                return false;
        }
    }

    public Set<String> getPortNames() {
        return ports.keySet();
    }

    public String getInfoName(TransmissionType type, String portName) {
        if (!ports.containsKey(portName)) {
            return INFO_NONE;
        }
        return config.get(type).getOrDefault(portName, INFO_NONE);
    }

    public BoundingIOInfo<IEnergyContainer> getEnergyInfo(String portName) {
        return energyInfos.getOrDefault(
                getInfoName(TransmissionType.ENERGY, portName),
                BoundingIOInfo.ENERGY_NONE);
    }

    public BoundingIOInfo<IExtendedFluidTank> getFluidInfo(String portName) {
        return fluidInfos.getOrDefault(
                getInfoName(TransmissionType.FLUID, portName),
                BoundingIOInfo.FLUID_NONE);
    }

    public BoundingIOInfo<IChemicalTank> getChemicalInfo(String portName) {
        return chemicalInfos.getOrDefault(
                getInfoName(TransmissionType.CHEMICAL, portName),
                BoundingIOInfo.CHEMICAL_NONE);
    }

    public BoundingIOInfo<IInventorySlot> getItemInfo(String portName) {
        return itemInfos.getOrDefault(
                getInfoName(TransmissionType.ITEM, portName),
                BoundingIOInfo.ITEM_NONE);
    }

    public BoundingIOInfo<IHeatCapacitor> getHeatInfo(String portName) {
        return heatInfos.getOrDefault(
                getInfoName(TransmissionType.HEAT, portName),
                BoundingIOInfo.HEAT_NONE);
    }

    public BoundingIOInfo<?> getInfoByCapability(BlockCapability<?, @Nullable Direction> capability, String portName) {
        if (capability == Capabilities.ENERGY.block()) {
            return getEnergyInfo(portName);
        } else if (capability == Capabilities.FLUID.block()) {
            return getFluidInfo(portName);
        } else if (capability == Capabilities.CHEMICAL.block()) {
            return getChemicalInfo(portName);
        } else if (capability == Capabilities.ITEM.block()) {
            return getItemInfo(portName);
        } else if (capability == Capabilities.HEAT) {
            return getHeatInfo(portName);
        } else {
            return null;
        }
    }

    /**
     * DO NOT CALL ON CLIENT!!!
     */
    public void tickServer() {
        if (isEjecting(TransmissionType.ENERGY)) {
            ejectEnergy();
        }
        if (isEjecting(TransmissionType.FLUID)) {
            ejectFluid();
        }
        if (isEjecting(TransmissionType.CHEMICAL)) {
            ejectChemical();
        }
        if (isEjecting(TransmissionType.ITEM)) {
            if (itemEjectOperatingTicks >= itemEjectDelaySupplier.getAsInt()) {
                itemEjectOperatingTicks = 0;
                ejectItem();
            } else {
                itemEjectOperatingTicks++;
            }
        }
    }

    private void ejectEnergy() {
        long max = energyEjectRate.getAsLong();
        if (max <= 0L) {
            return;
        }
        for (String portName : getPortNames()) {
            BoundingIOInfo<IEnergyContainer> info = getEnergyInfo(portName);
            if (!info.canOutput()) {
                continue;
            }
            String infoName = getInfoName(TransmissionType.ENERGY, portName);
            BlockEnergyCapabilityCache cache = energyCapabilityCache.get(portName);
            if (cache == null) {
                BlockPos pos = tile.getBlockPos();
                BoundingIOPort port = ports.get(portName);
                Direction front = tile.getDirection();
                Direction side = port.relativeSide().getDirection(front);
                pos = port.getOffsetPos(pos, front);
                cache = BlockEnergyCapabilityCache.create((ServerLevel) tile.getLevel(), pos.relative(side),
                        side.getOpposite());
                energyCapabilityCache.put(portName, cache);
            }
            if (cache == null) {
                continue;
            }
            List<BlockEnergyCapabilityCache> cacheList = Collections.singletonList(cache);
            for (IEnergyContainer container : info.containers()) {
                if (canEnergyContainerEject == null || canEnergyContainerEject.test(infoName, container)) {
                    CableUtils.emit(cacheList, container, max);
                }
            }
        }
    }

    private void ejectFluid() {
        int max = fluidEjectRate.getAsInt();
        if (max <= 0) {
            return;
        }
        for (String portName : getPortNames()) {
            BoundingIOInfo<IExtendedFluidTank> info = getFluidInfo(portName);
            String infoName = getInfoName(TransmissionType.FLUID, portName);
            if (!info.canOutput()) {
                continue;
            }
            BlockCapabilityCache<IFluidHandler, Direction> cache = fluidCapabilityCache.get(portName);
            if (cache == null) {
                BlockPos pos = tile.getBlockPos();
                BoundingIOPort port = ports.get(portName);
                Direction front = tile.getDirection();
                Direction side = port.relativeSide().getDirection(front);
                pos = port.getOffsetPos(pos, front);
                cache = Capabilities.FLUID.createCache((ServerLevel) tile.getLevel(), pos.relative(side),
                        side.getOpposite());
                fluidCapabilityCache.put(portName, cache);
            }
            if (cache == null) {
                continue;
            }
            List<BlockCapabilityCache<IFluidHandler, Direction>> cacheList = Collections.singletonList(cache);
            for (IExtendedFluidTank tank : info.containers()) {
                if (canFluidTankEject == null || canFluidTankEject.test(infoName, tank)) {
                    FluidUtils.emit(cacheList, tank, max);
                }
            }
        }
    }

    private void ejectChemical() {
        long max = chemicalEjectRate.getAsLong();
        if (max <= 0L) {
            return;
        }
        for (String portName : getPortNames()) {
            BoundingIOInfo<IChemicalTank> info = getChemicalInfo(portName);
            String infoName = getInfoName(TransmissionType.CHEMICAL, portName);
            if (!info.canOutput()) {
                continue;
            }
            BlockCapabilityCache<IChemicalHandler, Direction> cache = chemicalCapabilityCache.get(portName);
            if (cache == null) {
                BlockPos pos = tile.getBlockPos();
                BoundingIOPort port = ports.get(portName);
                Direction front = tile.getDirection();
                Direction side = port.relativeSide().getDirection(front);
                pos = port.getOffsetPos(pos, front);
                cache = Capabilities.CHEMICAL.createCache((ServerLevel) tile.getLevel(), pos.relative(side),
                        side.getOpposite());
                chemicalCapabilityCache.put(portName, cache);
            }
            if (cache == null) {
                continue;
            }
            List<BlockCapabilityCache<IChemicalHandler, Direction>> cacheList = Collections.singletonList(cache);
            for (IChemicalTank tank : info.containers()) {
                if (canChemicalTankEject == null || canChemicalTankEject.test(infoName, tank)) {
                    ChemicalUtil.emit(cacheList, tank, max);
                }
            }
        }
    }

    private void ejectItem() {
        for (String portName : getPortNames()) {
            BoundingIOInfo<IInventorySlot> info = getItemInfo(portName);
            if (!info.canOutput()) {
                continue;
            }
            BlockCapabilityCache<IItemHandler, Direction> cache = itemCapabilityCache.get(portName);
            if (cache == null) {
                BlockPos pos = tile.getBlockPos();
                BoundingIOPort port = ports.get(portName);
                Direction front = tile.getDirection();
                Direction side = port.relativeSide().getDirection(front);
                pos = port.getOffsetPos(pos, front);
                cache = Capabilities.ITEM.createCache((ServerLevel) tile.getLevel(), pos.relative(side),
                        side.getOpposite());
                itemCapabilityCache.put(portName, cache);
            }
            if (cache == null) {
                continue;
            }
            IItemHandler capability = cache.getCapability();
            if (capability == null) {
                continue;
            }
            IItemHandler handler = CapabilityTileEntity.ITEM_HANDLER_PROVIDER.getCapability(tile, null);
            EjectTransitRequest ejectMap = InventoryUtils.getEjectItemMap(new EjectTransitRequest(handler),
                    info.containers());
            if (ejectMap.isEmpty()) {
                continue;
            }
            TransitResponse response = ejectMap.eject(tile, capability, 0, this.outputColorFunction);
            if (!response.isEmpty()) {
                response.useAll();
            }
        }
    }

    public void clearCaches() {
        energyCapabilityCache.clear();
        fluidCapabilityCache.clear();
        chemicalCapabilityCache.clear();
        itemCapabilityCache.clear();
    }

    @Override
    public String getComponentKey() {
        return "mekal:bounding_tile_config_component";
    }

    @Override
    public void deserialize(CompoundTag componentTag, Provider provider) {
        for (TransmissionType type : TransmissionType.values()) {
            if (componentTag.contains(type.getTransmission(), Tag.TAG_COMPOUND) && config.containsKey(type)) {
                CompoundTag typeTag = componentTag.getCompound(type.getTransmission());
                Map<String, String> typeConfig = config.get(type);
                for (String port : getPortNames()) {
                    try {
                        String info = typeTag.getString(port);
                        if (hasInfo(type, info)) {
                            typeConfig.put(port, info);
                        } else {
                            typeConfig.put(port, INFO_NONE);
                        }
                    } catch (Exception e) {
                        typeConfig.put(port, INFO_NONE);
                    }
                }
            }
        }
        NBTUtils.setIntIfPresent(componentTag, SerializationConstants.PROGRESS, v -> itemEjectOperatingTicks = v);
        outputColor = NBTUtils.getEnum(componentTag, SerializationConstants.COLOR, EnumColor.BY_ID);
    }

    @Override
    public CompoundTag serialize(Provider provider) {
        CompoundTag tag = new CompoundTag();
        for (TransmissionType type : TransmissionType.values()) {
            if (config.containsKey(type)) {
                CompoundTag typeTag = new CompoundTag();
                Map<String, String> typeConfig = config.get(type);
                typeConfig.forEach(typeTag::putString);
                tag.put(type.getTransmission(), typeTag);
            }
        }
        tag.putInt(SerializationConstants.PROGRESS, itemEjectOperatingTicks);
        if (outputColor != null) {
            NBTUtils.writeEnum(tag, SerializationConstants.COLOR, outputColor);
        }
        return tag;
    }

    @Override
    public List<ISyncableData> getSpecificSyncableData() {
        List<ISyncableData> list = new ArrayList<>();
        for (TransmissionType transmissionType : TransmissionType.values()) {
            for (String portName : getPortNames()) {
                list.add(SyncableByteArray.create(
                        () -> config.get(transmissionType).get(portName).getBytes(StandardCharsets.UTF_8),
                        value -> config.get(transmissionType)
                                .put(portName, new String(value, StandardCharsets.UTF_8))));
            }
            list.add(SyncableBoolean.create(
                    () -> isEjecting(transmissionType),
                    value -> setEjecting(transmissionType, value)));
        }
        list.add(SyncableInt.create(() -> TransporterUtils.getColorIndex(outputColor),
                index -> outputColor = TransporterUtils.readColor(index)));
        return list;
    }

    /**
     * Copied from
     * https://github.com/mekanism/Mekanism/blob/1.21.x/src/main/java/mekanism/common/tile/component/TileComponentEjector.java#L558
     */
    private static class EjectTransitRequest extends HandlerTransitRequest {

        public IItemHandler handler;

        public EjectTransitRequest(IItemHandler handler) {
            super(handler);
            this.handler = handler;
        }

        @Override
        protected IItemHandler getHandler() {
            return handler;
        }
    }

}
