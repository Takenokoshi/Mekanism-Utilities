package takenokoshi.mekut.common.attachments.component;

import java.util.EnumMap;
import java.util.Map;

import mekanism.api.RelativeSide;
import mekanism.common.attachments.component.AttachedSideConfig;
import mekanism.common.attachments.component.AttachedSideConfig.LightConfigInfo;
import mekanism.common.lib.transmitter.TransmissionType;
import mekanism.common.tile.component.config.DataType;

public class MekUtAttachedSideConfig {
    public static final AttachedSideConfig COMPOSITE_INPUT_TO_ITEM_MACHINE = createCompositeInputToItemStackMachine();
    public static final AttachedSideConfig COMPOSITE_INPUT_TO_UNIVERSAL_OUTPUT_MACHINE = createCompositeInputToUniversalOutputMachine();
    public static final AttachedSideConfig SUBMATERIAL_CONVERTER = createSubMaterialConverter();
    public static final AttachedSideConfig PROTON_BEAM_GENERATOR = createProtonBeamGenerator();
    public static final AttachedSideConfig REFINER = createRefiner();
    public static final AttachedSideConfig SPALLATION_MACHINE = createSpallationMachine();
    public static final AttachedSideConfig RATIO_DESTRIBUTION_DEVICE = createRatioDistributionDevice();

    private static AttachedSideConfig createCompositeInputToItemStackMachine() {
        Map<TransmissionType, LightConfigInfo> configInfo = new EnumMap<>(TransmissionType.class);
        configInfo.put(TransmissionType.ITEM, AttachedSideConfig.LightConfigInfo.EXTRA_MACHINE);
        configInfo.put(TransmissionType.FLUID, AttachedSideConfig.LightConfigInfo.INPUT_ONLY);
        configInfo.put(TransmissionType.CHEMICAL, AttachedSideConfig.LightConfigInfo.INPUT_ONLY);
        configInfo.put(TransmissionType.ENERGY, AttachedSideConfig.LightConfigInfo.INPUT_ONLY);
        return new AttachedSideConfig(configInfo);
    }

    private static AttachedSideConfig createCompositeInputToUniversalOutputMachine() {
        Map<TransmissionType, LightConfigInfo> configInfo = new EnumMap<>(TransmissionType.class);
        configInfo.put(TransmissionType.ITEM, AttachedSideConfig.LightConfigInfo.EXTRA_MACHINE);
        configInfo.put(TransmissionType.FLUID, AttachedSideConfig.LightConfigInfo.OUT_EJECT);
        configInfo.put(TransmissionType.CHEMICAL, AttachedSideConfig.LightConfigInfo.OUT_EJECT);
        configInfo.put(TransmissionType.ENERGY, AttachedSideConfig.LightConfigInfo.INPUT_ONLY);
        return new AttachedSideConfig(configInfo);
    }

    private static AttachedSideConfig createSubMaterialConverter() {
        Map<TransmissionType, LightConfigInfo> configInfo = new EnumMap<>(TransmissionType.class);
        configInfo.put(TransmissionType.ITEM, AttachedSideConfig.LightConfigInfo.INPUT_ONLY);
        configInfo.put(TransmissionType.CHEMICAL, AttachedSideConfig.LightConfigInfo.OUT_EJECT);
        return new AttachedSideConfig(configInfo);
    }

    private static AttachedSideConfig createProtonBeamGenerator() {
        Map<TransmissionType, LightConfigInfo> configInfo = new EnumMap<>(TransmissionType.class);
        configInfo.put(TransmissionType.CHEMICAL, AttachedSideConfig.LightConfigInfo.INPUT_ONLY);
        configInfo.put(TransmissionType.ENERGY, AttachedSideConfig.LightConfigInfo.INPUT_ONLY);
        return new AttachedSideConfig(configInfo);
    }

    private static AttachedSideConfig createRefiner() {
        Map<TransmissionType, LightConfigInfo> configInfo = new EnumMap<>(TransmissionType.class);
        configInfo.put(TransmissionType.ITEM, AttachedSideConfig.LightConfigInfo.EXTRA_MACHINE);
        Map<RelativeSide, DataType> sideConfig = new EnumMap<>(RelativeSide.class);
        for (RelativeSide side : RelativeSide.values()) {
            if (side == RelativeSide.BOTTOM) {
                sideConfig.put(side, DataType.INPUT_2);
            } else {
                sideConfig.put(side, DataType.INPUT_1);
            }
        }
        configInfo.put(TransmissionType.CHEMICAL, new LightConfigInfo(sideConfig, false));
        configInfo.put(TransmissionType.ENERGY, AttachedSideConfig.LightConfigInfo.INPUT_ONLY);
        return new AttachedSideConfig(configInfo);
    }

    private static AttachedSideConfig createSpallationMachine() {
        Map<TransmissionType, LightConfigInfo> configInfo = new EnumMap<>(TransmissionType.class);
        configInfo.put(TransmissionType.CHEMICAL, AttachedSideConfig.LightConfigInfo.OUT_EJECT);
        configInfo.put(TransmissionType.ENERGY, AttachedSideConfig.LightConfigInfo.INPUT_ONLY);
        return new AttachedSideConfig(configInfo);
    }

    private static AttachedSideConfig createRatioDistributionDevice() {
        Map<RelativeSide, DataType> sideConfig = new EnumMap<>(RelativeSide.class);
        for (RelativeSide side : RelativeSide.values()) {
            if (side == RelativeSide.RIGHT) {
                sideConfig.put(side, DataType.OUTPUT_1);
            } else if (side == RelativeSide.BOTTOM) {
                sideConfig.put(side, DataType.OUTPUT_2);
            } else {
                sideConfig.put(side, DataType.INPUT);
            }
        }
        Map<TransmissionType, LightConfigInfo> configInfo = new EnumMap<>(TransmissionType.class);
        configInfo.put(TransmissionType.ITEM, new LightConfigInfo(sideConfig, false));
        LightConfigInfo lightConfigInfo = new LightConfigInfo(sideConfig, true);
        configInfo.put(TransmissionType.FLUID, lightConfigInfo);
        configInfo.put(TransmissionType.CHEMICAL, lightConfigInfo);
        return new AttachedSideConfig(configInfo);
    }
}
