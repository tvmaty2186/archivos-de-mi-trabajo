package com.moloco.sdk.internal.ortb.model;

import com.tapjoy.TJAdUnitConstants;
import defpackage.h05;
import defpackage.j18;
import defpackage.j2b;
import defpackage.jl1;
import defpackage.kl1;
import defpackage.mq5;
import defpackage.sq3;
import defpackage.uy9;
import defpackage.w64;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class y implements w64 {
    public static final y a;
    public static final j18 b;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final class b {
        @NotNull
        public final KSerializer serializer() {
            return h1.a;
        }
    }

    static {
        y yVar = new y();
        a = yVar;
        j18 j18Var = new j18("com.moloco.sdk.internal.ortb.model.Bid", yVar, 8);
        j18Var.j("adm", false);
        j18Var.j("price", false);
        j18Var.j("burl", true);
        j18Var.j("ext", false);
        j18Var.j("crid", true);
        j18Var.j(TJAdUnitConstants.String.BUNDLE, true);
        j18Var.j("w", true);
        j18Var.j("h", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        uy9 uy9Var = uy9.a;
        KSerializer kSerializerE = mq5.E(uy9Var);
        KSerializer kSerializerE2 = mq5.E(uy9Var);
        KSerializer kSerializerE3 = mq5.E(uy9Var);
        h05 h05Var = h05.a;
        return new KSerializer[]{uy9Var, sq3.a, kSerializerE, a0.a, kSerializerE2, kSerializerE3, mq5.E(h05Var), mq5.E(h05Var)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        Object obj = null;
        int i2 = 0;
        String strJ = null;
        String str = null;
        b0 b0Var = null;
        String str2 = null;
        String str3 = null;
        Integer num = null;
        Integer num2 = null;
        float fW = 0.0f;
        boolean z = true;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            switch (iT) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    strJ = jl1VarB.j(j18Var, 0);
                    i2 |= 1;
                    break;
                case 1:
                    fW = jl1VarB.w(j18Var, 1);
                    i2 |= 2;
                    break;
                case 2:
                    str = (String) jl1VarB.B(j18Var, 2, uy9.a, str);
                    i2 |= 4;
                    break;
                case 3:
                    b0Var = (b0) jl1VarB.D(j18Var, 3, a0.a, b0Var);
                    i2 |= 8;
                    break;
                case 4:
                    str2 = (String) jl1VarB.B(j18Var, 4, uy9.a, str2);
                    i2 |= 16;
                    break;
                case 5:
                    str3 = (String) jl1VarB.B(j18Var, 5, uy9.a, str3);
                    i2 |= 32;
                    break;
                case 6:
                    num = (Integer) jl1VarB.B(j18Var, 6, h05.a, num);
                    i2 |= 64;
                    break;
                case 7:
                    num2 = (Integer) jl1VarB.B(j18Var, 7, h05.a, num2);
                    i2 |= 128;
                    break;
                default:
                    j2b.d(iT);
                    return obj;
            }
            obj = null;
        }
        jl1VarB.c(j18Var);
        return new z(i2, strJ, fW, str, b0Var, str2, str3, num, num2);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        z zVar = (z) obj;
        zVar.getClass();
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        String str = zVar.a;
        Integer num = zVar.f1645h;
        Integer num2 = zVar.g;
        String str2 = zVar.f;
        String str3 = zVar.e;
        String str4 = zVar.c;
        kl1VarB.o(j18Var, 0, str);
        kl1VarB.B(j18Var, 1, zVar.b);
        if (kl1VarB.z(j18Var) || str4 != null) {
            kl1VarB.h(j18Var, 2, uy9.a, str4);
        }
        kl1VarB.e(j18Var, 3, a0.a, zVar.d);
        if (kl1VarB.z(j18Var) || str3 != null) {
            kl1VarB.h(j18Var, 4, uy9.a, str3);
        }
        if (kl1VarB.z(j18Var) || str2 != null) {
            kl1VarB.h(j18Var, 5, uy9.a, str2);
        }
        if (kl1VarB.z(j18Var) || num2 != null) {
            kl1VarB.h(j18Var, 6, h05.a, num2);
        }
        if (kl1VarB.z(j18Var) || num != null) {
            kl1VarB.h(j18Var, 7, h05.a, num);
        }
        kl1VarB.c(j18Var);
    }
}
