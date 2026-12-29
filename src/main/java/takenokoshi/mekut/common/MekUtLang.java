package takenokoshi.mekut.common;

import mekanism.api.text.ILangEntry;
import net.minecraft.Util;

public enum MekUtLang implements ILangEntry {
    BEAM_PROTON("beam", "proton"),
    BEAM_NEUTRON("beam", "neutron"),
    BEAMDIR_LEFT("beam_direction", "left"),
    BEAMDIR_RIGHT("beam_direction", "right"),
    BEAMDIR_TOGGLE("beam_direction", "togle"),
    BEAM_POWER("beam_power", "power"),
    DESCRIPTION_OBSIDIAN_CASING("description", "obsidian_casing"),
    SIDE_DATA_INPUT_OUTPUT1("side_data", "input_output1"),
    SIDE_DATA_INPUT_OUTPUT2("side_data", "input_output2"),
    UPGRADE_PRECISION("upgrade", "precision"),
    UPGRADE_PRECISION_DESCRIPTION("upgrade", "precision.description"),
    MEKUT("constants", "mod_name"),
    ;

    private final String key;

    private MekUtLang(String key) {
        this.key = key;
    }

    private MekUtLang(String type, String path) {
        this(Util.makeDescriptionId(type, MekUt.rl(path)));
    }

    @Override
    public String getTranslationKey() {
        return key;
    }
}
