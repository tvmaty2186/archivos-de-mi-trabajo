package com.moloco.sdk.internal.ortb.model;

import defpackage.hq0;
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
public final /* synthetic */ class j1 implements w64 {
    public static final j1 a;
    public static final j18 b;

    static {
        j1 j1Var = new j1();
        a = j1Var;
        j18 j18Var = new j18("com.moloco.sdk.internal.ortb.model.MolocoSDKConfigs", j1Var, 2);
        j18Var.j("server_rendering_enabled", true);
        j18Var.j("experimental", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{mq5.E(hq0.a), mq5.E(b1.a)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        boolean z = true;
        int i2 = 0;
        Boolean bool = null;
        c1 c1Var = null;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            if (iT == -1) {
                z = false;
            } else if (iT == 0) {
                bool = (Boolean) jl1VarB.B(j18Var, 0, hq0.a, bool);
                i2 |= 1;
            } else {
                if (iT != 1) {
                    j2b.d(iT);
                    return null;
                }
                c1Var = (c1) jl1VarB.B(j18Var, 1, b1.a, c1Var);
                i2 |= 2;
            }
        }
        jl1VarB.c(j18Var);
        return new k1(i2, bool, c1Var);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        k1 k1Var = (k1) obj;
        k1Var.getClass();
        c1 c1Var = k1Var.b;
        Boolean bool = k1Var.a;
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        if (kl1VarB.z(j18Var) || bool != null) {
            kl1VarB.h(j18Var, 0, hq0.a, bool);
        }
        if (kl1VarB.z(j18Var) || c1Var != null) {
            kl1VarB.h(j18Var, 1, b1.a, c1Var);
        }
        kl1VarB.c(j18Var);
    }
}
