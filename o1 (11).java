package com.vungle.ads.internal.model;

import com.mbridge.msdk.MBridgeConstans;
import defpackage.hya;
import defpackage.j18;
import defpackage.j2b;
import defpackage.jl1;
import defpackage.kl1;
import defpackage.ly;
import defpackage.mq5;
import defpackage.uy9;
import defpackage.v06;
import defpackage.w64;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class o1 implements w64 {
    public static final o1 a;
    public static final /* synthetic */ j18 b;

    static {
        o1 o1Var = new o1();
        a = o1Var;
        j18 j18Var = new j18("com.vungle.ads.internal.model.CommonRequestBody.RequestParam", o1Var, 7);
        j18Var.j("placements", true);
        j18Var.j("ad_size", true);
        j18Var.j("ad_start_time", true);
        j18Var.j(MBridgeConstans.APP_ID, true);
        j18Var.j("placement_reference_id", true);
        j18Var.j("user", true);
        j18Var.j("csb", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        uy9 uy9Var = uy9.a;
        return new KSerializer[]{mq5.E(new ly(uy9Var, 0)), mq5.E(s0.a), mq5.E(v06.a), mq5.E(uy9Var), mq5.E(uy9Var), mq5.E(uy9Var), mq5.E(b1.a)};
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
        Object objB5 = null;
        Object objB6 = null;
        Object objB7 = null;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            switch (iT) {
                case -1:
                    z = false;
                    break;
                case 0:
                    objB7 = jl1VarB.B(j18Var, 0, new ly(uy9.a, 0), objB7);
                    i2 |= 1;
                    break;
                case 1:
                    objB6 = jl1VarB.B(j18Var, 1, s0.a, objB6);
                    i2 |= 2;
                    break;
                case 2:
                    objB5 = jl1VarB.B(j18Var, 2, v06.a, objB5);
                    i2 |= 4;
                    break;
                case 3:
                    objB4 = jl1VarB.B(j18Var, 3, uy9.a, objB4);
                    i2 |= 8;
                    break;
                case 4:
                    objB3 = jl1VarB.B(j18Var, 4, uy9.a, objB3);
                    i2 |= 16;
                    break;
                case 5:
                    objB2 = jl1VarB.B(j18Var, 5, uy9.a, objB2);
                    i2 |= 32;
                    break;
                case 6:
                    objB = jl1VarB.B(j18Var, 6, b1.a, objB);
                    i2 |= 64;
                    break;
                default:
                    j2b.d(iT);
                    return null;
            }
        }
        jl1VarB.c(j18Var);
        return new q1(i2, (List) objB7, (u0) objB6, (Long) objB5, (String) objB4, (String) objB3, (String) objB2, (d1) objB);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        q1 q1Var = (q1) obj;
        encoder.getClass();
        q1Var.getClass();
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        q1.a(q1Var, kl1VarB, j18Var);
        kl1VarB.c(j18Var);
    }

    @Override // defpackage.w64
    public final KSerializer[] typeParametersSerializers() {
        return hya.g;
    }
}
