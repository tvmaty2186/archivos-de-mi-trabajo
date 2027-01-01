package com.vungle.ads.internal.signals;

import defpackage.h05;
import defpackage.hya;
import defpackage.j18;
import defpackage.j2b;
import defpackage.jl1;
import defpackage.kl1;
import defpackage.mq5;
import defpackage.uy9;
import defpackage.v06;
import defpackage.w64;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class k implements w64 {
    public static final k a;
    public static final /* synthetic */ j18 b;

    static {
        k kVar = new k();
        a = kVar;
        j18 j18Var = new j18("com.vungle.ads.internal.signals.SignaledAd", kVar, 5);
        j18Var.j("500", true);
        j18Var.j("109", false);
        j18Var.j("107", true);
        j18Var.j("110", true);
        j18Var.j("108", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        uy9 uy9Var = uy9.a;
        KSerializer kSerializerE = mq5.E(uy9Var);
        KSerializer kSerializerE2 = mq5.E(uy9Var);
        v06 v06Var = v06.a;
        return new KSerializer[]{kSerializerE, v06Var, kSerializerE2, v06Var, h05.a};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        decoder.getClass();
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        int i2 = 0;
        int iH = 0;
        Object objB = null;
        long jF = 0;
        long jF2 = 0;
        boolean z = true;
        Object objB2 = null;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            if (iT == -1) {
                z = false;
            } else if (iT == 0) {
                objB = jl1VarB.B(j18Var, 0, uy9.a, objB);
                i2 |= 1;
            } else if (iT == 1) {
                jF = jl1VarB.f(j18Var, 1);
                i2 |= 2;
            } else if (iT == 2) {
                objB2 = jl1VarB.B(j18Var, 2, uy9.a, objB2);
                i2 |= 4;
            } else if (iT == 3) {
                jF2 = jl1VarB.f(j18Var, 3);
                i2 |= 8;
            } else {
                if (iT != 4) {
                    j2b.d(iT);
                    return null;
                }
                iH = jl1VarB.h(j18Var, 4);
                i2 |= 16;
            }
        }
        jl1VarB.c(j18Var);
        return new m(i2, (String) objB, jF, (String) objB2, jF2, iH);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        m mVar = (m) obj;
        encoder.getClass();
        mVar.getClass();
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        m.a(mVar, kl1VarB, j18Var);
        kl1VarB.c(j18Var);
    }

    @Override // defpackage.w64
    public final KSerializer[] typeParametersSerializers() {
        return hya.g;
    }
}
