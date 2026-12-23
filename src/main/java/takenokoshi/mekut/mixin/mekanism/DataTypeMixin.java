package takenokoshi.mekut.mixin.mekanism;

import java.util.Arrays;
import java.util.function.IntFunction;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.mojang.serialization.Codec;

import io.netty.buffer.ByteBuf;
import mekanism.api.text.EnumColor;
import mekanism.api.text.ILangEntry;
import mekanism.common.tile.component.config.DataType;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ByIdMap;
import net.minecraft.util.ByIdMap.OutOfBoundsStrategy;
import takenokoshi.mekut.common.MekUtLang;
import takenokoshi.mekut.common.tile.component.config.MekUtDataType;
import net.minecraft.util.StringRepresentable;

@Mixin(value = { DataType.class }, remap = false)
public abstract class DataTypeMixin {
    @Shadow
    @Final
    @Mutable
    @SuppressWarnings("target")
    static DataType[] $VALUES;

    @Shadow
    @Final
    @Mutable
    static Codec<DataType> CODEC;

    @Shadow
    @Final
    @Mutable
    static IntFunction<DataType> BY_ID;

    @Shadow
    @Final
    @Mutable
    static StreamCodec<ByteBuf, DataType> STREAM_CODEC;

    @Invoker("<init>")
    private static DataType mekut$invokeNew(String name, int num, ILangEntry langEntry, EnumColor enumColor) {
        return null;
    };

    @Unique
    private static DataType mekut$createNew(String name, ILangEntry langEntry, EnumColor enumColor) {
        int index = $VALUES.length;
        DataType result = mekut$invokeNew(name, index, langEntry, enumColor);
        DataType[] newValues = Arrays.copyOf($VALUES, index + 1);
        newValues[index] = result;
        $VALUES = newValues;
        return result;
    }

    @Inject(method = "<clinit>", at = @At("TAIL"))
    private static void mekut$initializeAdditionalValues(CallbackInfo ci) {

        MekUtDataType.INPUT_OUTPUT1.setValue(mekut$createNew(
                "MEKUT$INPUT_OUTPUT1",
                MekUtLang.SIDE_DATA_INPUT_OUTPUT1,
                EnumColor.PURPLE));
        MekUtDataType.INPUT_OUTPUT2.setValue(mekut$createNew(
                "MEKUT$INPUT_OUTPUT2",
                MekUtLang.SIDE_DATA_INPUT_OUTPUT2,
                EnumColor.ORANGE));

        // 値を追加したので、以下のフィールドも更新しておく。
        CODEC = StringRepresentable.fromEnum(DataType::values);
        BY_ID = ByIdMap.continuous(Enum::ordinal, DataType.values(), OutOfBoundsStrategy.WRAP);
        STREAM_CODEC = ByteBufCodecs.idMapper(BY_ID, Enum::ordinal);
    }

    @ModifyReturnValue(at = { @At("RETURN") }, method = { "canOutput" })
    private boolean mekut$modifyCanOutput(boolean original) {
        DataType self = (DataType) (Object) this;
        return original
                || MekUtDataType.INPUT_OUTPUT1.is(self)
                || MekUtDataType.INPUT_OUTPUT2.is(self);
    }
}
