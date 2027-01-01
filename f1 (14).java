package com.vungle.ads.internal.model;

import defpackage.hya;
import defpackage.j18;
import defpackage.j2b;
import defpackage.jl1;
import defpackage.kl1;
import defpackage.uy9;
import defpackage.v06;
import defpackage.w64;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class f1 implements w64 {
    public static final f1 a;
    public static final /* synthetic */ j18 b;

    static {
        f1 f1Var = new f1();
        a = f1Var;
        j18 j18Var = new j18("com.vungle.ads.internal.model.CommonRequestBody.GDPR", f1Var, 4);
        j18Var.j("consent_status", false);
        j18Var.j("consent_source", false);
        j18Var.j("consent_timestamp", false);
        j18Var.j("consent_message_version", false);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        uy9 uy9Var = uy9.a;
        return new KSerializer[]{uy9Var, uy9Var, v06.a, uy9Var};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        decoder.getClass();
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        int i2 = 0;
        String strJ = null;
        String strJ2 = null;
        String strJ3 = null;
        long jF = 0;
        boolean z = true;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            if (iT == -1) {
                z = false;
            } else if (iT == 0) {
                strJ = jl1VarB.j(j18Var, 0);
                i2 |= 1;
            } else if (iT == 1) {
                strJ2 = jl1VarB.j(j18Var, 1);
                i2 |= 2;
            } else if (iT == 2) {
                jF = jl1VarB.f(j18Var, 2);
                i2 |= 4;
            } else {
                if (iT != 3) {
                    j2b.d(iT);
                    return null;
                }
                strJ3 = jl1VarB.j(j18Var, 3);
                i2 |= 8;
            }
        }
        jl1VarB.c(j18Var);
        return new h1(i2, strJ, strJ2, jF, strJ3);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        h1 h1Var = (h1) obj;
        encoder.getClass();
        h1Var.getClass();
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        h1.a(h1Var, kl1VarB, j18Var);
        kl1VarB.c(j18Var);
    }

    @Override // defpackage.w64
    public final KSerializer[] typeParametersSerializers() {
        return hya.g;
    }
}
