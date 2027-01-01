package io.ktor.util.date;

import defpackage.ff2;
import defpackage.h05;
import defpackage.j18;
import defpackage.j2b;
import defpackage.jl1;
import defpackage.kl1;
import defpackage.v06;
import defpackage.w64;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"io/ktor/util/date/GMTDate.$serializer", "Lw64;", "Lio/ktor/util/date/GMTDate;", "<init>", "()V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "ktor-utils"}, k = 1, mv = {2, 1, 0}, xi = 48)
@ff2
public /* synthetic */ class GMTDate$$serializer implements w64 {
    public static final GMTDate$$serializer a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        GMTDate$$serializer gMTDate$$serializer = new GMTDate$$serializer();
        a = gMTDate$$serializer;
        j18 j18Var = new j18("io.ktor.util.date.GMTDate", gMTDate$$serializer, 9);
        j18Var.j("seconds", false);
        j18Var.j("minutes", false);
        j18Var.j("hours", false);
        j18Var.j("dayOfWeek", false);
        j18Var.j("dayOfMonth", false);
        j18Var.j("dayOfYear", false);
        j18Var.j("month", false);
        j18Var.j("year", false);
        j18Var.j("timestamp", false);
        descriptor = j18Var;
    }

    private GMTDate$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = GMTDate.j;
        h05 h05Var = h05.a;
        return new KSerializer[]{h05Var, h05Var, h05Var, lazyArr[3].getValue(), h05Var, h05Var, lazyArr[6].getValue(), h05Var, v06.a};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        jl1 jl1VarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = GMTDate.j;
        Object obj = null;
        int i2 = 0;
        int iH = 0;
        int iH2 = 0;
        int iH3 = 0;
        int iH4 = 0;
        int iH5 = 0;
        int iH6 = 0;
        WeekDay weekDay = null;
        long jF = 0;
        boolean z = true;
        Month month = null;
        while (z) {
            int iT = jl1VarB.t(serialDescriptor);
            switch (iT) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    iH = jl1VarB.h(serialDescriptor, 0);
                    i2 |= 1;
                    break;
                case 1:
                    iH2 = jl1VarB.h(serialDescriptor, 1);
                    i2 |= 2;
                    break;
                case 2:
                    iH3 = jl1VarB.h(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    weekDay = (WeekDay) jl1VarB.D(serialDescriptor, 3, (KSerializer) lazyArr[3].getValue(), weekDay);
                    i2 |= 8;
                    break;
                case 4:
                    iH4 = jl1VarB.h(serialDescriptor, 4);
                    i2 |= 16;
                    break;
                case 5:
                    iH5 = jl1VarB.h(serialDescriptor, 5);
                    i2 |= 32;
                    break;
                case 6:
                    month = (Month) jl1VarB.D(serialDescriptor, 6, (KSerializer) lazyArr[6].getValue(), month);
                    i2 |= 64;
                    break;
                case 7:
                    iH6 = jl1VarB.h(serialDescriptor, 7);
                    i2 |= 128;
                    continue;
                case 8:
                    jF = jl1VarB.f(serialDescriptor, 8);
                    i2 |= 256;
                    continue;
                default:
                    j2b.d(iT);
                    return obj;
            }
            obj = null;
        }
        jl1VarB.c(serialDescriptor);
        return new GMTDate(i2, iH, iH2, iH3, weekDay, iH4, iH5, month, iH6, jF);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        GMTDate gMTDate = (GMTDate) obj;
        gMTDate.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kl1 kl1VarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = GMTDate.j;
        kl1VarB.C(0, gMTDate.a, serialDescriptor);
        kl1VarB.C(1, gMTDate.b, serialDescriptor);
        kl1VarB.C(2, gMTDate.c, serialDescriptor);
        kl1VarB.e(serialDescriptor, 3, (KSerializer) lazyArr[3].getValue(), gMTDate.d);
        kl1VarB.C(4, gMTDate.e, serialDescriptor);
        kl1VarB.C(5, gMTDate.f, serialDescriptor);
        kl1VarB.e(serialDescriptor, 6, (KSerializer) lazyArr[6].getValue(), gMTDate.g);
        kl1VarB.C(7, gMTDate.f3306h, serialDescriptor);
        kl1VarB.s(serialDescriptor, 8, gMTDate.f3307i);
        kl1VarB.c(serialDescriptor);
    }
}
