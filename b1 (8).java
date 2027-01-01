package com.moloco.sdk.internal.ortb.model;

import defpackage.hq0;
import defpackage.j18;
import defpackage.j2b;
import defpackage.jl1;
import defpackage.kl1;
import defpackage.mq5;
import defpackage.sq3;
import defpackage.w64;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class b1 implements w64 {
    public static final b1 a;
    public static final j18 b;

    static {
        b1 b1Var = new b1();
        a = b1Var;
        j18 j18Var = new j18("com.moloco.sdk.internal.ortb.model.ExperimentalConfigs", b1Var, 5);
        j18Var.j("server_rendering_ignore_net_err_failed", true);
        j18Var.j("compose_removal_enabled", true);
        j18Var.j("adaptive_banner_blur_bg_enabled", true);
        j18Var.j("adaptive_banner_blur_gap_threshold", true);
        j18Var.j("banner_non_html_adm_check_enabled", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        hq0 hq0Var = hq0.a;
        return new KSerializer[]{mq5.E(hq0Var), mq5.E(hq0Var), mq5.E(hq0Var), mq5.E(sq3.a), mq5.E(hq0Var)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        boolean z = true;
        int i2 = 0;
        Boolean bool = null;
        Boolean bool2 = null;
        Boolean bool3 = null;
        Float f = null;
        Boolean bool4 = null;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            if (iT == -1) {
                z = false;
            } else if (iT == 0) {
                bool = (Boolean) jl1VarB.B(j18Var, 0, hq0.a, bool);
                i2 |= 1;
            } else if (iT == 1) {
                bool2 = (Boolean) jl1VarB.B(j18Var, 1, hq0.a, bool2);
                i2 |= 2;
            } else if (iT == 2) {
                bool3 = (Boolean) jl1VarB.B(j18Var, 2, hq0.a, bool3);
                i2 |= 4;
            } else if (iT == 3) {
                f = (Float) jl1VarB.B(j18Var, 3, sq3.a, f);
                i2 |= 8;
            } else {
                if (iT != 4) {
                    j2b.d(iT);
                    return null;
                }
                bool4 = (Boolean) jl1VarB.B(j18Var, 4, hq0.a, bool4);
                i2 |= 16;
            }
        }
        jl1VarB.c(j18Var);
        return new c1(i2, bool, bool2, bool3, f, bool4);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        c1 c1Var = (c1) obj;
        c1Var.getClass();
        Boolean bool = c1Var.e;
        Float f = c1Var.d;
        Boolean bool2 = c1Var.c;
        Boolean bool3 = c1Var.b;
        Boolean bool4 = c1Var.a;
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        if (kl1VarB.z(j18Var) || bool4 != null) {
            kl1VarB.h(j18Var, 0, hq0.a, bool4);
        }
        if (kl1VarB.z(j18Var) || bool3 != null) {
            kl1VarB.h(j18Var, 1, hq0.a, bool3);
        }
        if (kl1VarB.z(j18Var) || bool2 != null) {
            kl1VarB.h(j18Var, 2, hq0.a, bool2);
        }
        if (kl1VarB.z(j18Var) || f != null) {
            kl1VarB.h(j18Var, 3, sq3.a, f);
        }
        if (kl1VarB.z(j18Var) || bool != null) {
            kl1VarB.h(j18Var, 4, hq0.a, bool);
        }
        kl1VarB.c(j18Var);
    }
}
