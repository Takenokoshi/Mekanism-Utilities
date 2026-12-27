package takenokoshi.mekut.common.network.codec;

import java.util.function.Function;

import com.mojang.datafixers.util.Function8;

import net.minecraft.network.codec.StreamCodec;

public class MekUtStreamCodec {

    public static <B, C, T1, T2, T3, T4, T5, T6, T7, T8> StreamCodec<B, C> composite08(
            StreamCodec<? super B, T1> t1StreamCodec,
            Function<C, T1> t1getter,
            StreamCodec<? super B, T2> t2StreamCodec,
            Function<C, T2> t2getter,
            StreamCodec<? super B, T3> t3StreamCodec,
            Function<C, T3> t3getter,
            StreamCodec<? super B, T4> t4StreamCodec,
            Function<C, T4> t4getter,
            StreamCodec<? super B, T5> t5StreamCodec,
            Function<C, T5> t5getter,
            StreamCodec<? super B, T6> t6StreamCodec,
            Function<C, T6> t6getter,
            StreamCodec<? super B, T7> t7StreamCodec,
            Function<C, T7> t7getter,
            StreamCodec<? super B, T8> t8StreamCodec,
            Function<C, T8> t8getter,
            Function8<T1, T2, T3, T4, T5, T6, T7, T8, C> factory) {
        return new EightStreamCodec<>(
                t1StreamCodec,
                t1getter,
                t2StreamCodec,
                t2getter,
                t3StreamCodec,
                t3getter,
                t4StreamCodec,
                t4getter,
                t5StreamCodec,
                t5getter,
                t6StreamCodec,
                t6getter,
                t7StreamCodec,
                t7getter,
                t8StreamCodec,
                t8getter,
                factory);
    }

    public static class EightStreamCodec<B, C, T1, T2, T3, T4, T5, T6, T7, T8> implements StreamCodec<B, C> {

        private final StreamCodec<? super B, T1> t1StreamCodec;
        private final Function<C, T1> t1getter;
        private final StreamCodec<? super B, T2> t2StreamCodec;
        private final Function<C, T2> t2getter;
        private final StreamCodec<? super B, T3> t3StreamCodec;
        private final Function<C, T3> t3getter;
        private final StreamCodec<? super B, T4> t4StreamCodec;
        private final Function<C, T4> t4getter;
        private final StreamCodec<? super B, T5> t5StreamCodec;
        private final Function<C, T5> t5getter;
        private final StreamCodec<? super B, T6> t6StreamCodec;
        private final Function<C, T6> t6getter;
        private final StreamCodec<? super B, T7> t7StreamCodec;
        private final Function<C, T7> t7getter;
        private final StreamCodec<? super B, T8> t8StreamCodec;
        private final Function<C, T8> t8getter;
        private final Function8<T1, T2, T3, T4, T5, T6, T7, T8, C> factory;

        private EightStreamCodec(
                StreamCodec<? super B, T1> t1StreamCodec,
                Function<C, T1> t1getter,
                StreamCodec<? super B, T2> t2StreamCodec,
                Function<C, T2> t2getter,
                StreamCodec<? super B, T3> t3StreamCodec,
                Function<C, T3> t3getter,
                StreamCodec<? super B, T4> t4StreamCodec,
                Function<C, T4> t4getter,
                StreamCodec<? super B, T5> t5StreamCodec,
                Function<C, T5> t5getter,
                StreamCodec<? super B, T6> t6StreamCodec,
                Function<C, T6> t6getter,
                StreamCodec<? super B, T7> t7StreamCodec,
                Function<C, T7> t7getter,
                StreamCodec<? super B, T8> t8StreamCodec,
                Function<C, T8> t8getter,
                Function8<T1, T2, T3, T4, T5, T6, T7, T8, C> factory) {
            this.t1StreamCodec = t1StreamCodec;
            this.t1getter = t1getter;
            this.t2StreamCodec = t2StreamCodec;
            this.t2getter = t2getter;
            this.t3StreamCodec = t3StreamCodec;
            this.t3getter = t3getter;
            this.t4StreamCodec = t4StreamCodec;
            this.t4getter = t4getter;
            this.t5StreamCodec = t5StreamCodec;
            this.t5getter = t5getter;
            this.t6StreamCodec = t6StreamCodec;
            this.t6getter = t6getter;
            this.t7StreamCodec = t7StreamCodec;
            this.t7getter = t7getter;
            this.t8StreamCodec = t8StreamCodec;
            this.t8getter = t8getter;
            this.factory = factory;
        }

        @Override
        public C decode(B b) {
            return factory.apply(
                    t1StreamCodec.decode(b),
                    t2StreamCodec.decode(b),
                    t3StreamCodec.decode(b),
                    t4StreamCodec.decode(b),
                    t5StreamCodec.decode(b),
                    t6StreamCodec.decode(b),
                    t7StreamCodec.decode(b),
                    t8StreamCodec.decode(b));
        }

        @Override
        public void encode(B b, C c) {
            t1StreamCodec.encode(b, t1getter.apply(c));
            t2StreamCodec.encode(b, t2getter.apply(c));
            t3StreamCodec.encode(b, t3getter.apply(c));
            t4StreamCodec.encode(b, t4getter.apply(c));
            t5StreamCodec.encode(b, t5getter.apply(c));
            t6StreamCodec.encode(b, t6getter.apply(c));
            t7StreamCodec.encode(b, t7getter.apply(c));
            t8StreamCodec.encode(b, t8getter.apply(c));
        }

    }
}
