package com.moloco.sdk.internal.ortb.model;

import defpackage.j18;
import defpackage.j2b;
import defpackage.jl1;
import defpackage.kl1;
import defpackage.mq5;
import defpackage.w64;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class h1 implements w64 {
    public static final h1 a;
    public static final j18 b;

    static {
        h1 h1Var = new h1();
        a = h1Var;
        j18 j18Var = new j18("com.moloco.sdk.internal.ortb.model.MolocoSDKClickMetaData", h1Var, 1);
        j18Var.j("banner", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{mq5.E(v.a)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        boolean z = true;
        int i2 = 0;
        x xVar = null;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            if (iT == -1) {
                z = false;
            } else {
                if (iT != 0) {
                    j2b.d(iT);
                    return null;
                }
                xVar = (x) jl1VarB.B(j18Var, 0, v.a, xVar);
                i2 = 1;
            }
        }
        jl1VarB.c(j18Var);
        return new i1(i2, xVar);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        i1 i1Var = (i1) obj;
        i1Var.getClass();
        x xVar = i1Var.a;
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        if (kl1VarB.z(j18Var) || xVar != null) {
            kl1VarB.h(j18Var, 0, v.a, xVar);
        }
        kl1VarB.c(j18Var);
    }
}
