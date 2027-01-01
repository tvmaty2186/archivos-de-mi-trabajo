package com.vungle.ads.internal.model;

import defpackage.h05;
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
public final class z1 implements w64 {
    public static final z1 a;
    public static final /* synthetic */ j18 b;

    static {
        z1 z1Var = new z1();
        a = z1Var;
        j18 j18Var = new j18("com.vungle.ads.internal.model.ConfigPayload.CleverCache", z1Var, 2);
        j18Var.j("disk_size", true);
        j18Var.j("disk_percentage", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{mq5.E(v06.a), mq5.E(h05.a)};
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
                objB2 = jl1VarB.B(j18Var, 0, v06.a, objB2);
                i2 |= 1;
            } else {
                if (iT != 1) {
                    j2b.d(iT);
                    return null;
                }
                objB = jl1VarB.B(j18Var, 1, h05.a, objB);
                i2 |= 2;
            }
        }
        jl1VarB.c(j18Var);
        return new b2(i2, (Long) objB2, (Integer) objB);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        b2 b2Var = (b2) obj;
        encoder.getClass();
        b2Var.getClass();
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        b2.a(b2Var, kl1VarB, j18Var);
        kl1VarB.c(j18Var);
    }

    @Override // defpackage.w64
    public final KSerializer[] typeParametersSerializers() {
        return hya.g;
    }
}
