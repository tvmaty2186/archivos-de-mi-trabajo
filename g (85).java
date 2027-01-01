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
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class g implements w64 {
    public static final g a;
    public static final j18 b;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final class b {
        @NotNull
        public final KSerializer serializer() {
            return c0.a;
        }
    }

    static {
        g gVar = new g();
        a = gVar;
        j18 j18Var = new j18("com.moloco.sdk.internal.ortb.model.SdkEvents", gVar, 11);
        j18Var.j("on_ad_load_start", true);
        j18Var.j("on_ad_load_failed", true);
        j18Var.j("on_ad_load_success", true);
        j18Var.j("on_ad_show_failed", true);
        j18Var.j("on_ad_show_success", true);
        j18Var.j("on_ad_clicked", true);
        j18Var.j("on_ad_hidden", true);
        j18Var.j("on_user_rewarded", true);
        j18Var.j("on_rewarded_video_started", true);
        j18Var.j("on_rewarded_video_completed", true);
        j18Var.j("on_creative_rendering_check", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        uy9 uy9Var = uy9.a;
        return new KSerializer[]{mq5.E(uy9Var), mq5.E(uy9Var), mq5.E(uy9Var), mq5.E(uy9Var), mq5.E(uy9Var), mq5.E(uy9Var), mq5.E(uy9Var), mq5.E(uy9Var), mq5.E(uy9Var), mq5.E(uy9Var), mq5.E(l0.a)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        m0 m0Var = null;
        String str = null;
        boolean z = true;
        String str2 = null;
        int i2 = 0;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            switch (iT) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    str3 = (String) jl1VarB.B(j18Var, 0, uy9.a, str3);
                    i2 |= 1;
                    break;
                case 1:
                    str4 = (String) jl1VarB.B(j18Var, 1, uy9.a, str4);
                    i2 |= 2;
                    break;
                case 2:
                    str5 = (String) jl1VarB.B(j18Var, 2, uy9.a, str5);
                    i2 |= 4;
                    break;
                case 3:
                    str6 = (String) jl1VarB.B(j18Var, 3, uy9.a, str6);
                    i2 |= 8;
                    break;
                case 4:
                    str7 = (String) jl1VarB.B(j18Var, 4, uy9.a, str7);
                    i2 |= 16;
                    break;
                case 5:
                    str8 = (String) jl1VarB.B(j18Var, 5, uy9.a, str8);
                    i2 |= 32;
                    break;
                case 6:
                    str9 = (String) jl1VarB.B(j18Var, 6, uy9.a, str9);
                    i2 |= 64;
                    break;
                case 7:
                    str10 = (String) jl1VarB.B(j18Var, 7, uy9.a, str10);
                    i2 |= 128;
                    break;
                case 8:
                    str2 = (String) jl1VarB.B(j18Var, 8, uy9.a, str2);
                    i2 |= 256;
                    break;
                case 9:
                    str = (String) jl1VarB.B(j18Var, 9, uy9.a, str);
                    i2 |= 512;
                    break;
                case 10:
                    m0Var = (m0) jl1VarB.B(j18Var, 10, l0.a, m0Var);
                    i2 |= 1024;
                    break;
                default:
                    j2b.d(iT);
                    return null;
            }
            z = z;
        }
        jl1VarB.c(j18Var);
        return new i(i2, str3, str4, str5, str6, str7, str8, str9, str10, str2, str, m0Var);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        i iVar = (i) obj;
        iVar.getClass();
        m0 m0Var = iVar.k;
        String str = iVar.j;
        String str2 = iVar.f1638i;
        String str3 = iVar.f1637h;
        String str4 = iVar.g;
        String str5 = iVar.f;
        String str6 = iVar.e;
        String str7 = iVar.d;
        String str8 = iVar.c;
        String str9 = iVar.b;
        String str10 = iVar.a;
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        if (kl1VarB.z(j18Var) || str10 != null) {
            kl1VarB.h(j18Var, 0, uy9.a, str10);
        }
        if (kl1VarB.z(j18Var) || str9 != null) {
            kl1VarB.h(j18Var, 1, uy9.a, str9);
        }
        if (kl1VarB.z(j18Var) || str8 != null) {
            kl1VarB.h(j18Var, 2, uy9.a, str8);
        }
        if (kl1VarB.z(j18Var) || str7 != null) {
            kl1VarB.h(j18Var, 3, uy9.a, str7);
        }
        if (kl1VarB.z(j18Var) || str6 != null) {
            kl1VarB.h(j18Var, 4, uy9.a, str6);
        }
        if (kl1VarB.z(j18Var) || str5 != null) {
            kl1VarB.h(j18Var, 5, uy9.a, str5);
        }
        if (kl1VarB.z(j18Var) || str4 != null) {
            kl1VarB.h(j18Var, 6, uy9.a, str4);
        }
        if (kl1VarB.z(j18Var) || str3 != null) {
            kl1VarB.h(j18Var, 7, uy9.a, str3);
        }
        if (kl1VarB.z(j18Var) || str2 != null) {
            kl1VarB.h(j18Var, 8, uy9.a, str2);
        }
        if (kl1VarB.z(j18Var) || str != null) {
            kl1VarB.h(j18Var, 9, uy9.a, str);
        }
        if (kl1VarB.z(j18Var) || m0Var != null) {
            kl1VarB.h(j18Var, 10, l0.a, m0Var);
        }
        kl1VarB.c(j18Var);
    }
}
