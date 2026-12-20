package takenokoshi.mekut.common.attachments.component;

import java.util.EnumMap;
import java.util.Map;

import mekanism.common.attachments.component.AttachedSideConfig;
import mekanism.common.attachments.component.AttachedSideConfig.LightConfigInfo;
import mekanism.common.lib.transmitter.TransmissionType;

public class MekUtAttachedSideConfig {
    public static final AttachedSideConfig SUBMATERIAL_CONVERTER = createSubMaterialConverter();
    public static final AttachedSideConfig PROTON_BEAM_GENERATOR = createProtonBeamGenerator();
    public static final AttachedSideConfig SPALLATION_MACHINE = createSpallationMachine();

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

    private static AttachedSideConfig createSpallationMachine() {
        Map<TransmissionType, LightConfigInfo> configInfo = new EnumMap<>(TransmissionType.class);
        configInfo.put(TransmissionType.CHEMICAL, AttachedSideConfig.LightConfigInfo.OUT_EJECT);
        configInfo.put(TransmissionType.ENERGY, AttachedSideConfig.LightConfigInfo.INPUT_ONLY);
        return new AttachedSideConfig(configInfo);
    }
}
