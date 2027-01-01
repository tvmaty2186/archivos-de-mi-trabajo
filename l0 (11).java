package com.moloco.sdk.internal.ortb.model;

import defpackage.j18;
import defpackage.j2b;
import defpackage.jl1;
import defpackage.kl1;
import defpackage.mq5;
import defpackage.uy9;
import defpackage.w64;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class l0 implements w64 {
    public static final l0 a;
    public static final j18 b;

    static {
        l0 l0Var = new l0();
        a = l0Var;
        j18 j18Var = new j18("com.moloco.sdk.internal.ortb.model.CreativeRenderingCheckEvent", l0Var, 2);
        j18Var.j("event_link", true);
        j18Var.j("config", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{mq5.E(uy9.a), mq5.E(j0.a)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        boolean z = true;
        int i2 = 0;
        String str = null;
        k0 k0Var = null;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            if (iT == -1) {
                z = false;
            } else if (iT == 0) {
                str = (String) jl1VarB.B(j18Var, 0, uy9.a, str);
                i2 |= 1;
            } else {
                if (iT != 1) {
                    j2b.d(iT);
                    return null;
                }
                k0Var = (k0) jl1VarB.B(j18Var, 1, j0.a, k0Var);
                i2 |= 2;
            }
        }
        jl1VarB.c(j18Var);
        return new m0(i2, str, k0Var);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        m0 m0Var = (m0) obj;
        m0Var.getClass();
        k0 k0Var = m0Var.b;
        String str = m0Var.a;
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        if (kl1VarB.z(j18Var) || str != null) {
            kl1VarB.h(j18Var, 0, uy9.a, str);
        }
        if (kl1VarB.z(j18Var) || k0Var != null) {
            kl1VarB.h(j18Var, 1, j0.a, k0Var);
        }
        kl1VarB.c(j18Var);
    }
}
