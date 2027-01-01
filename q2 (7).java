package com.vungle.ads.internal.model;

import defpackage.h05;
import defpackage.hq0;
import defpackage.hya;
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
/* JADX INFO: loaded from: classes8.dex */
public final class q2 implements w64 {
    public static final q2 a;
    public static final /* synthetic */ j18 b;

    static {
        q2 q2Var = new q2();
        a = q2Var;
        j18 j18Var = new j18("com.vungle.ads.internal.model.ConfigPayload.LogMetricsSettings", q2Var, 2);
        j18Var.j("error_log_level", true);
        j18Var.j("metrics_is_enabled", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{mq5.E(h05.a), mq5.E(hq0.a)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        decoder.getClass();
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        boolean z = true;
        int i2 = 0;
        Object objB = null;
        Object objB2 = null;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            if (iT == -1) {
                z = false;
            } else if (iT == 0) {
                objB2 = jl1VarB.B(j18Var, 0, h05.a, objB2);
                i2 |= 1;
            } else {
                if (iT != 1) {
                    j2b.d(iT);
                    return null;
                }
                objB = jl1VarB.B(j18Var, 1, hq0.a, objB);
                i2 |= 2;
            }
        }
        jl1VarB.c(j18Var);
        return new s2(i2, (Integer) objB2, (Boolean) objB);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        s2 s2Var = (s2) obj;
        encoder.getClass();
        s2Var.getClass();
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        s2.a(s2Var, kl1VarB, j18Var);
        kl1VarB.c(j18Var);
    }

    @Override // defpackage.w64
    public final KSerializer[] typeParametersSerializers() {
        return hya.g;
    }
}
