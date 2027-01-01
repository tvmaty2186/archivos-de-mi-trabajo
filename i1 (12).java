package com.vungle.ads.internal.model;

import defpackage.hya;
import defpackage.j18;
import defpackage.j2b;
import defpackage.jl1;
import defpackage.kl1;
import defpackage.uy9;
import defpackage.w64;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class i1 implements w64 {
    public static final i1 a;
    public static final /* synthetic */ j18 b;

    static {
        i1 i1Var = new i1();
        a = i1Var;
        j18 j18Var = new j18("com.vungle.ads.internal.model.CommonRequestBody.IAB", i1Var, 1);
        j18Var.j("tcf", false);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{uy9.a};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        decoder.getClass();
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        boolean z = true;
        int i2 = 0;
        String strJ = null;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            if (iT == -1) {
                z = false;
            } else {
                if (iT != 0) {
                    j2b.d(iT);
                    return null;
                }
                strJ = jl1VarB.j(j18Var, 0);
                i2 = 1;
            }
        }
        jl1VarB.c(j18Var);
        return new k1(i2, strJ);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        k1 k1Var = (k1) obj;
        encoder.getClass();
        k1Var.getClass();
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        k1.a(k1Var, kl1VarB, j18Var);
        kl1VarB.c(j18Var);
    }

    @Override // defpackage.w64
    public final KSerializer[] typeParametersSerializers() {
        return hya.g;
    }
}
