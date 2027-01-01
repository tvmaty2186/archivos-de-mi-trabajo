package com.vungle.ads.internal.model;

import defpackage.h05;
import defpackage.hya;
import defpackage.j18;
import defpackage.j2b;
import defpackage.jl1;
import defpackage.kl1;
import defpackage.w64;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class s0 implements w64 {
    public static final s0 a;
    public static final /* synthetic */ j18 b;

    static {
        s0 s0Var = new s0();
        a = s0Var;
        j18 j18Var = new j18("com.vungle.ads.internal.model.CommonRequestBody.AdSizeParam", s0Var, 2);
        j18Var.j("w", false);
        j18Var.j("h", false);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        h05 h05Var = h05.a;
        return new KSerializer[]{h05Var, h05Var};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        decoder.getClass();
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        boolean z = true;
        int i2 = 0;
        int iH = 0;
        int iH2 = 0;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            if (iT == -1) {
                z = false;
            } else if (iT == 0) {
                iH = jl1VarB.h(j18Var, 0);
                i2 |= 1;
            } else {
                if (iT != 1) {
                    j2b.d(iT);
                    return null;
                }
                iH2 = jl1VarB.h(j18Var, 1);
                i2 |= 2;
            }
        }
        jl1VarB.c(j18Var);
        return new u0(i2, iH, iH2);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        u0 u0Var = (u0) obj;
        encoder.getClass();
        u0Var.getClass();
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        u0.a(u0Var, kl1VarB, j18Var);
        kl1VarB.c(j18Var);
    }

    @Override // defpackage.w64
    public final KSerializer[] typeParametersSerializers() {
        return hya.g;
    }
}
