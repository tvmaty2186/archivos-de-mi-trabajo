package com.moloco.sdk.internal.ortb.model;

import com.mbridge.msdk.foundation.entity.CampaignEx;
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
public final /* synthetic */ class n0 implements w64 {
    public static final n0 a;
    public static final j18 b;

    static {
        n0 n0Var = new n0();
        a = n0Var;
        j18 j18Var = new j18("com.moloco.sdk.internal.ortb.model.DEC", n0Var, 9);
        j18Var.j("imp_link", true);
        j18Var.j("click_through", true);
        j18Var.j("click_tracking", true);
        j18Var.j("skip_event", true);
        j18Var.j("close", true);
        j18Var.j("cta", true);
        j18Var.j("app_icon", true);
        j18Var.j(CampaignEx.JSON_KEY_STAR, true);
        j18Var.j("app_name", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        uy9 uy9Var = uy9.a;
        return new KSerializer[]{mq5.E(uy9Var), mq5.E(uy9Var), mq5.E(uy9Var), mq5.E(uy9Var), mq5.E(z0.a), mq5.E(v0.a), mq5.E(p0.a), mq5.E(x0.a), mq5.E(r0.a)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        Object obj = null;
        boolean z = true;
        s0 s0Var = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        a1 a1Var = null;
        w0 w0Var = null;
        q0 q0Var = null;
        y0 y0Var = null;
        int i2 = 0;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            switch (iT) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str = (String) jl1VarB.B(j18Var, 0, uy9.a, str);
                    i2 |= 1;
                    break;
                case 1:
                    str2 = (String) jl1VarB.B(j18Var, 1, uy9.a, str2);
                    i2 |= 2;
                    break;
                case 2:
                    str3 = (String) jl1VarB.B(j18Var, 2, uy9.a, str3);
                    i2 |= 4;
                    break;
                case 3:
                    str4 = (String) jl1VarB.B(j18Var, 3, uy9.a, str4);
                    i2 |= 8;
                    break;
                case 4:
                    a1Var = (a1) jl1VarB.B(j18Var, 4, z0.a, a1Var);
                    i2 |= 16;
                    break;
                case 5:
                    w0Var = (w0) jl1VarB.B(j18Var, 5, v0.a, w0Var);
                    i2 |= 32;
                    break;
                case 6:
                    q0Var = (q0) jl1VarB.B(j18Var, 6, p0.a, q0Var);
                    i2 |= 64;
                    break;
                case 7:
                    y0Var = (y0) jl1VarB.B(j18Var, 7, x0.a, y0Var);
                    i2 |= 128;
                    break;
                case 8:
                    s0Var = (s0) jl1VarB.B(j18Var, 8, r0.a, s0Var);
                    i2 |= 256;
                    break;
                default:
                    j2b.d(iT);
                    return obj;
            }
            obj = null;
        }
        jl1VarB.c(j18Var);
        return new o0(i2, str, str2, str3, str4, a1Var, w0Var, q0Var, y0Var, s0Var);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        o0 o0Var = (o0) obj;
        o0Var.getClass();
        s0 s0Var = o0Var.f1643i;
        y0 y0Var = o0Var.f1642h;
        q0 q0Var = o0Var.g;
        w0 w0Var = o0Var.f;
        a1 a1Var = o0Var.e;
        String str = o0Var.d;
        String str2 = o0Var.c;
        String str3 = o0Var.b;
        String str4 = o0Var.a;
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        if (kl1VarB.z(j18Var) || str4 != null) {
            kl1VarB.h(j18Var, 0, uy9.a, str4);
        }
        if (kl1VarB.z(j18Var) || str3 != null) {
            kl1VarB.h(j18Var, 1, uy9.a, str3);
        }
        if (kl1VarB.z(j18Var) || str2 != null) {
            kl1VarB.h(j18Var, 2, uy9.a, str2);
        }
        if (kl1VarB.z(j18Var) || str != null) {
            kl1VarB.h(j18Var, 3, uy9.a, str);
        }
        if (kl1VarB.z(j18Var) || a1Var != null) {
            kl1VarB.h(j18Var, 4, z0.a, a1Var);
        }
        if (kl1VarB.z(j18Var) || w0Var != null) {
            kl1VarB.h(j18Var, 5, v0.a, w0Var);
        }
        if (kl1VarB.z(j18Var) || q0Var != null) {
            kl1VarB.h(j18Var, 6, p0.a, q0Var);
        }
        if (kl1VarB.z(j18Var) || y0Var != null) {
            kl1VarB.h(j18Var, 7, x0.a, y0Var);
        }
        if (kl1VarB.z(j18Var) || s0Var != null) {
            kl1VarB.h(j18Var, 8, r0.a, s0Var);
        }
        kl1VarB.c(j18Var);
    }
}
