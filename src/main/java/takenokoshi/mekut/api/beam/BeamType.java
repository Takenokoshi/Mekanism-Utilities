package takenokoshi.mekut.api.beam;

import java.util.Locale;

import com.mojang.serialization.Codec;

import io.netty.buffer.ByteBuf;
import mekanism.api.text.IHasTranslationKey;
import mekanism.api.text.ILangEntry;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.StringRepresentable;
import takenokoshi.mekut.common.MekUtLang;

public enum BeamType implements IHasTranslationKey, StringRepresentable {
    PROTON(MekUtLang.BEAM_PROTON, 0xFF4545),
    NEUTRON(MekUtLang.BEAM_NEUTRON, 0xFFD54A),
    ;

    private final ILangEntry langEntry;
    public final int color;

    private BeamType(ILangEntry langEntry, int color) {
        this.langEntry = langEntry;
        this.color = color;
    }

    @Override
    public String getTranslationKey() {
        return langEntry.getTranslationKey();
    }

    public static BeamType byId(int id) {
        return values()[id];
    }

    @Override
    public String getSerializedName() {
        return name().toLowerCase(Locale.ROOT);
    }

    public static final Codec<BeamType> CODEC = StringRepresentable.fromValues(BeamType::values);
    public static final StreamCodec<ByteBuf, BeamType> STREAM_CODEC = ByteBufCodecs.idMapper(BeamType::byId,
            BeamType::ordinal);
}
