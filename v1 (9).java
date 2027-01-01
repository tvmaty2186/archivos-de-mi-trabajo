package com.vungle.ads.internal.model;

import com.cicada.player.utils.webVtt.VttCssStyle;
import defpackage.h05;
import defpackage.hq0;
import defpackage.hya;
import defpackage.ih4;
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
import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class v1 implements w64 {
    public static final v1 a;
    public static final /* synthetic */ j18 b;

    static {
        v1 v1Var = new v1();
        a = v1Var;
        j18 j18Var = new j18("com.vungle.ads.internal.model.ConfigPayload", v1Var, 20);
        j18Var.j("reuse_assets", true);
        j18Var.j("config", true);
        j18Var.j("endpoints", true);
        j18Var.j("log_metrics", true);
        j18Var.j("placements", true);
        j18Var.j("user", true);
        j18Var.j("config_extension", true);
        j18Var.j("disable_ad_id", true);
        j18Var.j("ri_enabled", true);
        j18Var.j("session_timeout", true);
        j18Var.j("wait_for_connectivity_for_tpat", true);
        j18Var.j("sdk_session_timeout", true);
        j18Var.j("signals_disabled", true);
        j18Var.j("fpd_enabled", true);
        j18Var.j("rta_debugging", true);
        j18Var.j("config_last_validated_ts", true);
        j18Var.j("auto_redirect", true);
        j18Var.j("enable_ot", true);
        j18Var.j("prewarm_webview", true);
        j18Var.j("vm_templates", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        KSerializer kSerializerE = mq5.E(z1.a);
        KSerializer kSerializerE2 = mq5.E(d2.a);
        KSerializer kSerializerE3 = mq5.E(g2.a);
        KSerializer kSerializerE4 = mq5.E(q2.a);
        KSerializer kSerializerE5 = mq5.E(new ly(h3.a, 0));
        KSerializer kSerializerE6 = mq5.E(t2.a);
        uy9 uy9Var = uy9.a;
        KSerializer kSerializerE7 = mq5.E(uy9Var);
        hq0 hq0Var = hq0.a;
        KSerializer kSerializerE8 = mq5.E(hq0Var);
        KSerializer kSerializerE9 = mq5.E(hq0Var);
        h05 h05Var = h05.a;
        return new KSerializer[]{kSerializerE, kSerializerE2, kSerializerE3, kSerializerE4, kSerializerE5, kSerializerE6, kSerializerE7, kSerializerE8, kSerializerE9, mq5.E(h05Var), mq5.E(hq0Var), mq5.E(h05Var), mq5.E(hq0Var), mq5.E(hq0Var), mq5.E(hq0Var), mq5.E(v06.a), mq5.E(w1.a), mq5.E(hq0Var), mq5.E(hq0Var), mq5.E(new ih4(uy9Var, h05Var, 1))};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        int i2;
        decoder.getClass();
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        Object obj = null;
        Object objB = null;
        boolean z = true;
        Object objB2 = null;
        Object objB3 = null;
        Object objB4 = null;
        Object objB5 = null;
        Object objB6 = null;
        Object objB7 = null;
        Object objB8 = null;
        Object objB9 = null;
        Object obj2 = null;
        Object objB10 = null;
        Object objB11 = null;
        Object objB12 = null;
        Object objB13 = null;
        Object objB14 = null;
        Object objB15 = null;
        Object objB16 = null;
        Object objB17 = null;
        Object objB18 = null;
        int i3 = 0;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            switch (iT) {
                case -1:
                    z = false;
                    obj = obj;
                    objB16 = objB16;
                    objB15 = objB15;
                    objB13 = objB13;
                    break;
                case 0:
                    objB18 = jl1VarB.B(j18Var, 0, z1.a, objB18);
                    objB17 = objB17;
                    i2 = 1;
                    objB16 = objB16;
                    objB15 = objB15;
                    objB13 = objB13;
                    i3 |= i2;
                    z = z;
                    obj = obj;
                    break;
                case 1:
                    objB17 = jl1VarB.B(j18Var, 1, d2.a, objB17);
                    objB16 = objB16;
                    i2 = 2;
                    objB15 = objB15;
                    objB13 = objB13;
                    i3 |= i2;
                    z = z;
                    obj = obj;
                    break;
                case 2:
                    obj = obj;
                    z = z;
                    objB16 = jl1VarB.B(j18Var, 2, g2.a, objB16);
                    objB15 = objB15;
                    objB13 = objB13;
                    i2 = 4;
                    i3 |= i2;
                    z = z;
                    obj = obj;
                    break;
                case 3:
                    obj = obj;
                    z = z;
                    objB15 = jl1VarB.B(j18Var, 3, q2.a, objB15);
                    i2 = 8;
                    i3 |= i2;
                    z = z;
                    obj = obj;
                    break;
                case 4:
                    obj = obj;
                    z = z;
                    objB14 = jl1VarB.B(j18Var, 4, new ly(h3.a, 0), objB14);
                    objB13 = objB13;
                    i2 = 16;
                    i3 |= i2;
                    z = z;
                    obj = obj;
                    break;
                case 5:
                    obj = obj;
                    i2 = 32;
                    objB13 = jl1VarB.B(j18Var, 5, t2.a, objB13);
                    i3 |= i2;
                    z = z;
                    obj = obj;
                    break;
                case 6:
                    obj = obj;
                    i2 = 64;
                    objB12 = jl1VarB.B(j18Var, 6, uy9.a, objB12);
                    i3 |= i2;
                    z = z;
                    obj = obj;
                    break;
                case 7:
                    obj = obj;
                    i2 = 128;
                    objB11 = jl1VarB.B(j18Var, 7, hq0.a, objB11);
                    i3 |= i2;
                    z = z;
                    obj = obj;
                    break;
                case 8:
                    Object objB19 = jl1VarB.B(j18Var, 8, hq0.a, obj);
                    i2 = 256;
                    obj = objB19;
                    i3 |= i2;
                    z = z;
                    obj = obj;
                    break;
                case 9:
                    obj = obj;
                    i2 = 512;
                    objB = jl1VarB.B(j18Var, 9, h05.a, objB);
                    i3 |= i2;
                    z = z;
                    obj = obj;
                    break;
                case 10:
                    obj = obj;
                    i2 = 1024;
                    objB10 = jl1VarB.B(j18Var, 10, hq0.a, objB10);
                    i3 |= i2;
                    z = z;
                    obj = obj;
                    break;
                case 11:
                    obj = obj;
                    Object objB20 = jl1VarB.B(j18Var, 11, h05.a, obj2);
                    i2 = VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
                    obj2 = objB20;
                    i3 |= i2;
                    z = z;
                    obj = obj;
                    break;
                case 12:
                    obj = obj;
                    i2 = 4096;
                    objB9 = jl1VarB.B(j18Var, 12, hq0.a, objB9);
                    i3 |= i2;
                    z = z;
                    obj = obj;
                    break;
                case 13:
                    obj = obj;
                    i2 = 8192;
                    objB8 = jl1VarB.B(j18Var, 13, hq0.a, objB8);
                    i3 |= i2;
                    z = z;
                    obj = obj;
                    break;
                case 14:
                    obj = obj;
                    i2 = 16384;
                    objB7 = jl1VarB.B(j18Var, 14, hq0.a, objB7);
                    i3 |= i2;
                    z = z;
                    obj = obj;
                    break;
                case 15:
                    obj = obj;
                    i2 = 32768;
                    objB6 = jl1VarB.B(j18Var, 15, v06.a, objB6);
                    i3 |= i2;
                    z = z;
                    obj = obj;
                    break;
                case 16:
                    obj = obj;
                    i2 = 65536;
                    objB5 = jl1VarB.B(j18Var, 16, w1.a, objB5);
                    i3 |= i2;
                    z = z;
                    obj = obj;
                    break;
                case 17:
                    obj = obj;
                    i2 = 131072;
                    objB4 = jl1VarB.B(j18Var, 17, hq0.a, objB4);
                    i3 |= i2;
                    z = z;
                    obj = obj;
                    break;
                case 18:
                    obj = obj;
                    i2 = 262144;
                    objB3 = jl1VarB.B(j18Var, 18, hq0.a, objB3);
                    i3 |= i2;
                    z = z;
                    obj = obj;
                    break;
                case 19:
                    objB2 = jl1VarB.B(j18Var, 19, new ih4(uy9.a, h05.a, 1), objB2);
                    i3 |= 524288;
                    z = z;
                    obj = obj;
                    objB = objB;
                    break;
                default:
                    j2b.d(iT);
                    return null;
            }
        }
        Object obj3 = obj;
        Object obj4 = objB13;
        Object obj5 = objB15;
        Object obj6 = objB16;
        jl1VarB.c(j18Var);
        return new w2(i3, (b2) objB18, (f2) objB17, (i2) obj6, (s2) obj5, (List) objB14, (v2) obj4, (String) objB12, (Boolean) objB11, (Boolean) obj3, (Integer) objB, (Boolean) objB10, (Integer) obj2, (Boolean) objB9, (Boolean) objB8, (Boolean) objB7, (Long) objB6, (y1) objB5, (Boolean) objB4, (Boolean) objB3, (Map) objB2);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        w2 w2Var = (w2) obj;
        encoder.getClass();
        w2Var.getClass();
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        w2.a(w2Var, kl1VarB, j18Var);
        kl1VarB.c(j18Var);
    }

    @Override // defpackage.w64
    public final KSerializer[] typeParametersSerializers() {
        return hya.g;
    }
}
