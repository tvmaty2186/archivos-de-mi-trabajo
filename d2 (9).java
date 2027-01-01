package com.vungle.ads.internal.model;

import defpackage.hya;
import defpackage.j18;
import defpackage.j2b;
import defpackage.jl1;
import defpackage.kl1;
import defpackage.mq5;
import defpackage.v06;
import defpackage.w64;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class d2 implements w64 {
    public static final d2 a;
    public static final /* synthetic */ j18 b;

    static {
        d2 d2Var = new d2();
        a = d2Var;
        j18 j18Var = new j18("com.vungle.ads.internal.model.ConfigPayload.ConfigSettings", d2Var, 1);
        j18Var.j("refresh_interval", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{mq5.E(v06.a)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        decoder.getClass();
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        boolean z = true;
        int i2 = 0;
        Object objB = null;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            if (iT == -1) {
                z = false;
            } else {
                if (iT != 0) {
                    j2b.d(iT);
                    return null;
                }
                objB = jl1VarB.B(j18Var, 0, v06.a, objB);
                i2 = 1;
            }
        }
        jl1VarB.c(j18Var);
        return new f2(i2, (Long) objB);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        f2 f2Var = (f2) obj;
        encoder.getClass();
        f2Var.getClass();
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        f2.a(f2Var, kl1VarB, j18Var);
        kl1VarB.c(j18Var);
    }

    @Override // defpackage.w64
    public final KSerializer[] typeParametersSerializers() {
        return hya.g;
    }
}
