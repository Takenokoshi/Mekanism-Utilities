package takenokoshi.mekal.common.attachments.component;

import java.util.EnumMap;
import java.util.Map;

import mekanism.api.RelativeSide;
import mekanism.common.attachments.component.AttachedSideConfig;
import mekanism.common.attachments.component.AttachedSideConfig.LightConfigInfo;
import mekanism.common.lib.transmitter.TransmissionType;
import mekanism.common.tile.component.config.DataType;

public class MekALAttachedSideConfig {
    public static final AttachedSideConfig ITEM_FLUID_TO_ITEM_MACHINE = createItemFluidToItemMachine();
    public static final AttachedSideConfig ITEM_TO_FLUID_MACHINE = createItemToFluidMachine();
    public static final AttachedSideConfig FLUID_TO_ITEM_MACHINE = createFluidToItemMachine();
    public static final AttachedSideConfig FLUID_CHEMICAL_TO_DOUBLE_CHEMICAL_MACHINE = createFluidChemicalToDoubleChemicalMachine();

    private static AttachedSideConfig createItemFluidToItemMachine() {
        Map<TransmissionType, LightConfigInfo> configInfo = new EnumMap<>(TransmissionType.class);
        configInfo.put(TransmissionType.ITEM, LightConfigInfo.MACHINE);
        configInfo.put(TransmissionType.FLUID, LightConfigInfo.RIGHT_OUTPUT);
        configInfo.put(TransmissionType.ENERGY, LightConfigInfo.INPUT_ONLY);
        return new AttachedSideConfig(configInfo);
    }

    private static AttachedSideConfig createItemToFluidMachine() {
        Map<TransmissionType, LightConfigInfo> configInfo = new EnumMap<>(TransmissionType.class);
        configInfo.put(TransmissionType.ITEM, LightConfigInfo.EXTRA_MACHINE);
        configInfo.put(TransmissionType.FLUID, LightConfigInfo.OUT_EJECT);
        configInfo.put(TransmissionType.ENERGY, LightConfigInfo.INPUT_ONLY);
        return new AttachedSideConfig(configInfo);
    }

    private static AttachedSideConfig createFluidToItemMachine() {
        Map<TransmissionType, LightConfigInfo> configInfo = new EnumMap<>(TransmissionType.class);
        Map<RelativeSide, DataType> sideConfig = new EnumMap<>(RelativeSide.class);
        sideConfig.put(RelativeSide.RIGHT, DataType.OUTPUT);
        sideConfig.put(RelativeSide.BACK, DataType.ENERGY);
        configInfo.put(TransmissionType.ITEM, new LightConfigInfo(sideConfig, false));
        configInfo.put(TransmissionType.FLUID, LightConfigInfo.INPUT_ONLY);
        configInfo.put(TransmissionType.ENERGY, LightConfigInfo.INPUT_ONLY);
        return new AttachedSideConfig(configInfo);
    }

    private static AttachedSideConfig createFluidChemicalToDoubleChemicalMachine() {
        Map<TransmissionType, LightConfigInfo> configInfo = new EnumMap<>(TransmissionType.class);
        configInfo.put(TransmissionType.FLUID, LightConfigInfo.INPUT_ONLY);
        Map<RelativeSide, DataType> chemicalConfig = new EnumMap<>(RelativeSide.class);
        for (RelativeSide side : RelativeSide.values()) {
            if (side == RelativeSide.RIGHT) {
                chemicalConfig.put(side, DataType.OUTPUT_1);
            } else if (side == RelativeSide.BOTTOM) {
                chemicalConfig.put(side, DataType.OUTPUT_2);
            } else {
                chemicalConfig.put(side, DataType.INPUT);
            }
        }
        configInfo.put(TransmissionType.CHEMICAL, new LightConfigInfo(chemicalConfig, true));
        Map<RelativeSide, DataType> itemConfig = new EnumMap<>(RelativeSide.class);
        itemConfig.put(RelativeSide.FRONT, DataType.INPUT_1);
        itemConfig.put(RelativeSide.LEFT, DataType.INPUT_1);
        itemConfig.put(RelativeSide.TOP, DataType.INPUT_2);
        itemConfig.put(RelativeSide.BACK, DataType.ENERGY);
        itemConfig.put(RelativeSide.RIGHT, DataType.OUTPUT_1);
        itemConfig.put(RelativeSide.BOTTOM, DataType.OUTPUT_2);
        configInfo.put(TransmissionType.ITEM, new LightConfigInfo(itemConfig, false));
        configInfo.put(TransmissionType.ENERGY, LightConfigInfo.INPUT_ONLY);
        return new AttachedSideConfig(configInfo);
    }
}
