package takenokoshi.mekut.common;

import mekanism.api.text.ILangEntry;
import net.minecraft.Util;

public enum MekUtLang implements ILangEntry {
    BEAM_PROTON("beam", "proton"),
    BEAM_NEUTRON("beam", "neutron"),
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
