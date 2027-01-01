package com.vungle.ads.internal.model;

import com.mbridge.msdk.MBridgeConstans;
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
public final class r0 implements w64 {
    public static final r0 a;
    public static final /* synthetic */ j18 b;

    static {
        r0 r0Var = new r0();
        a = r0Var;
        j18 j18Var = new j18("com.vungle.ads.internal.model.CommonRequestBody", r0Var, 5);
        j18Var.j("device", false);
        j18Var.j(MBridgeConstans.DYNAMIC_VIEW_WX_APP, true);
        j18Var.j("user", true);
        j18Var.j("ext", true);
        j18Var.j("request", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{x2.a, mq5.E(k0.a), mq5.E(r1.a), mq5.E(l1.a), mq5.E(o1.a)};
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
        Object objB3 = null;
        Object objB4 = null;
        Object objD = null;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            if (iT == -1) {
                z = false;
            } else if (iT == 0) {
                objD = jl1VarB.D(j18Var, 0, x2.a, objD);
                i2 |= 1;
            } else if (iT == 1) {
                objB4 = jl1VarB.B(j18Var, 1, k0.a, objB4);
                i2 |= 2;
            } else if (iT == 2) {
                objB3 = jl1VarB.B(j18Var, 2, r1.a, objB3);
                i2 |= 4;
            } else if (iT == 3) {
                objB2 = jl1VarB.B(j18Var, 3, l1.a, objB2);
                i2 |= 8;
            } else {
                if (iT != 4) {
                    j2b.d(iT);
                    return null;
                }
                objB = jl1VarB.B(j18Var, 4, o1.a, objB);
                i2 |= 16;
            }
        }
        jl1VarB.c(j18Var);
        return new u1(i2, (c3) objD, (m0) objB4, (t1) objB3, (n1) objB2, (q1) objB);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        u1 u1Var = (u1) obj;
        encoder.getClass();
        u1Var.getClass();
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        u1.a(u1Var, kl1VarB, j18Var);
        kl1VarB.c(j18Var);
    }

    @Override // defpackage.w64
    public final KSerializer[] typeParametersSerializers() {
        return hya.g;
    }
}
