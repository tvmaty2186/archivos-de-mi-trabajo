package com.moloco.sdk.internal.ortb.model;

import defpackage.j18;
import defpackage.j2b;
import defpackage.jl1;
import defpackage.kl1;
import defpackage.mq5;
import defpackage.sq3;
import defpackage.v06;
import defpackage.w64;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class j0 implements w64 {
    public static final j0 a;
    public static final j18 b;

    static {
        j0 j0Var = new j0();
        a = j0Var;
        j18 j18Var = new j18("com.moloco.sdk.internal.ortb.model.CreativeRenderingCheckConfig", j0Var, 2);
        j18Var.j("opacity_rate", true);
        j18Var.j("capture_delay_millis", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{mq5.E(sq3.a), mq5.E(v06.a)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        boolean z = true;
        int i2 = 0;
        Float f = null;
        Long l = null;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            if (iT == -1) {
                z = false;
            } else if (iT == 0) {
                f = (Float) jl1VarB.B(j18Var, 0, sq3.a, f);
                i2 |= 1;
            } else {
                if (iT != 1) {
                    j2b.d(iT);
                    return null;
                }
                l = (Long) jl1VarB.B(j18Var, 1, v06.a, l);
                i2 |= 2;
            }
        }
        jl1VarB.c(j18Var);
        return new k0(i2, f, l);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        k0 k0Var = (k0) obj;
        k0Var.getClass();
        Long l = k0Var.b;
        Float f = k0Var.a;
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        if (kl1VarB.z(j18Var) || f != null) {
            kl1VarB.h(j18Var, 0, sq3.a, f);
        }
        if (kl1VarB.z(j18Var) || l != null) {
            kl1VarB.h(j18Var, 1, v06.a, l);
        }
        kl1VarB.c(j18Var);
    }
}
