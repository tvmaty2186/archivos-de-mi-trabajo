package com.moloco.sdk.internal.ortb.model;

import defpackage.dpa;
import defpackage.hpa;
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
public final /* synthetic */ class z0 implements w64 {
    public static final z0 a;
    public static final j18 b;

    static {
        z0 z0Var = new z0();
        a = z0Var;
        j18 j18Var = new j18("com.moloco.sdk.internal.ortb.model.DECSkipClose", z0Var, 1);
        j18Var.j("delay_seconds", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{mq5.E(hpa.a)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        boolean z = true;
        int i2 = 0;
        dpa dpaVar = null;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            if (iT == -1) {
                z = false;
            } else {
                if (iT != 0) {
                    j2b.d(iT);
                    return null;
                }
                dpaVar = (dpa) jl1VarB.B(j18Var, 0, hpa.a, dpaVar);
                i2 = 1;
            }
        }
        jl1VarB.c(j18Var);
        return new a1(i2, dpaVar);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        a1 a1Var = (a1) obj;
        a1Var.getClass();
        dpa dpaVar = a1Var.a;
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        if (kl1VarB.z(j18Var) || dpaVar != null) {
            kl1VarB.h(j18Var, 0, hpa.a, dpaVar);
        }
        kl1VarB.c(j18Var);
    }
}
