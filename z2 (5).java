package com.vungle.ads.internal.model;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.tiktok.open.sdk.auth.constants.Keys;
import defpackage.h05;
import defpackage.hq0;
import defpackage.hya;
import defpackage.j18;
import defpackage.j2b;
import defpackage.jl1;
import defpackage.kl1;
import defpackage.mq5;
import defpackage.sq3;
import defpackage.uy9;
import defpackage.v06;
import defpackage.w64;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class z2 implements w64 {
    public static final z2 a;
    public static final /* synthetic */ j18 b;

    static {
        z2 z2Var = new z2();
        a = z2Var;
        j18 j18Var = new j18("com.vungle.ads.internal.model.DeviceNode.VungleExt", z2Var, 23);
        j18Var.j("is_google_play_services_available", true);
        j18Var.j("app_set_id", true);
        j18Var.j("app_set_id_scope", true);
        j18Var.j("battery_level", true);
        j18Var.j("battery_state", true);
        j18Var.j("battery_saver_enabled", true);
        j18Var.j("connection_type", true);
        j18Var.j("connection_type_detail", true);
        j18Var.j("locale", true);
        j18Var.j(Keys.Auth.LANGUAGE, true);
        j18Var.j("time_zone", true);
        j18Var.j("volume_level", true);
        j18Var.j("sound_enabled", true);
        j18Var.j("is_tv", true);
        j18Var.j("sd_card_available", true);
        j18Var.j("is_sideload_enabled", true);
        j18Var.j("gaid", true);
        j18Var.j("amazon_advertising_id", true);
        j18Var.j("sit", true);
        j18Var.j("oit", true);
        j18Var.j("ort", true);
        j18Var.j("obt", true);
        j18Var.j("gp_version", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        uy9 uy9Var = uy9.a;
        KSerializer kSerializerE = mq5.E(uy9Var);
        h05 h05Var = h05.a;
        KSerializer kSerializerE2 = mq5.E(h05Var);
        KSerializer kSerializerE3 = mq5.E(uy9Var);
        KSerializer kSerializerE4 = mq5.E(uy9Var);
        KSerializer kSerializerE5 = mq5.E(uy9Var);
        KSerializer kSerializerE6 = mq5.E(uy9Var);
        KSerializer kSerializerE7 = mq5.E(uy9Var);
        KSerializer kSerializerE8 = mq5.E(uy9Var);
        KSerializer kSerializerE9 = mq5.E(uy9Var);
        KSerializer kSerializerE10 = mq5.E(uy9Var);
        v06 v06Var = v06.a;
        KSerializer kSerializerE11 = mq5.E(v06Var);
        KSerializer kSerializerE12 = mq5.E(v06Var);
        KSerializer kSerializerE13 = mq5.E(v06Var);
        KSerializer kSerializerE14 = mq5.E(v06Var);
        KSerializer kSerializerE15 = mq5.E(uy9Var);
        hq0 hq0Var = hq0.a;
        sq3 sq3Var = sq3.a;
        return new KSerializer[]{hq0Var, kSerializerE, kSerializerE2, sq3Var, kSerializerE3, h05Var, kSerializerE4, kSerializerE5, kSerializerE6, kSerializerE7, kSerializerE8, sq3Var, h05Var, hq0Var, h05Var, hq0Var, kSerializerE9, kSerializerE10, kSerializerE11, kSerializerE12, kSerializerE13, kSerializerE14, kSerializerE15};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        Object obj;
        int i2;
        int i3;
        decoder.getClass();
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        float fW = 0.0f;
        float f = 0.0f;
        Object objB = null;
        Object objB2 = null;
        Object objB3 = null;
        Object objB4 = null;
        Object objB5 = null;
        Object objB6 = null;
        Object obj2 = null;
        Object objB7 = null;
        Object objB8 = null;
        Object obj3 = null;
        Object objB9 = null;
        Object objB10 = null;
        Object objB11 = null;
        Object objB12 = null;
        boolean z = true;
        int i4 = 0;
        boolean zY = false;
        int iH = 0;
        int iH2 = 0;
        boolean zY2 = false;
        int iH3 = 0;
        boolean zY3 = false;
        Object objB13 = null;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            Object objB14 = obj3;
            switch (iT) {
                case -1:
                    z = false;
                    objB4 = objB4;
                    obj3 = objB14;
                    objB = objB;
                    objB2 = objB2;
                    break;
                case 0:
                    obj = objB14;
                    zY = jl1VarB.y(j18Var, 0);
                    i2 = 1;
                    objB2 = objB2;
                    objB14 = obj;
                    i4 |= i2;
                    objB4 = objB4;
                    objB = objB;
                    obj3 = objB14;
                    break;
                case 1:
                    obj = objB14;
                    objB13 = jl1VarB.B(j18Var, 1, uy9.a, objB13);
                    objB2 = objB2;
                    i2 = 2;
                    objB14 = obj;
                    i4 |= i2;
                    objB4 = objB4;
                    objB = objB;
                    obj3 = objB14;
                    break;
                case 2:
                    objB = objB;
                    objB2 = objB2;
                    i2 = 4;
                    objB14 = jl1VarB.B(j18Var, 2, h05.a, objB14);
                    i4 |= i2;
                    objB4 = objB4;
                    objB = objB;
                    obj3 = objB14;
                    break;
                case 3:
                    objB = objB;
                    objB4 = objB4;
                    i2 = 8;
                    fW = jl1VarB.w(j18Var, 3);
                    i4 |= i2;
                    objB4 = objB4;
                    objB = objB;
                    obj3 = objB14;
                    break;
                case 4:
                    objB = objB;
                    objB4 = jl1VarB.B(j18Var, 4, uy9.a, objB4);
                    i2 = 16;
                    i4 |= i2;
                    objB4 = objB4;
                    objB = objB;
                    obj3 = objB14;
                    break;
                case 5:
                    i3 = 32;
                    iH = jl1VarB.h(j18Var, 5);
                    i2 = i3;
                    objB = objB;
                    i4 |= i2;
                    objB4 = objB4;
                    objB = objB;
                    obj3 = objB14;
                    break;
                case 6:
                    objB = jl1VarB.B(j18Var, 6, uy9.a, objB);
                    i3 = 64;
                    i2 = i3;
                    objB = objB;
                    i4 |= i2;
                    objB4 = objB4;
                    objB = objB;
                    obj3 = objB14;
                    break;
                case 7:
                    objB2 = jl1VarB.B(j18Var, 7, uy9.a, objB2);
                    i3 = 128;
                    i2 = i3;
                    objB = objB;
                    i4 |= i2;
                    objB4 = objB4;
                    objB = objB;
                    obj3 = objB14;
                    break;
                case 8:
                    objB3 = jl1VarB.B(j18Var, 8, uy9.a, objB3);
                    i3 = 256;
                    i2 = i3;
                    objB = objB;
                    i4 |= i2;
                    objB4 = objB4;
                    objB = objB;
                    obj3 = objB14;
                    break;
                case 9:
                    i3 = 512;
                    objB12 = jl1VarB.B(j18Var, 9, uy9.a, objB12);
                    i2 = i3;
                    objB = objB;
                    i4 |= i2;
                    objB4 = objB4;
                    objB = objB;
                    obj3 = objB14;
                    break;
                case 10:
                    i3 = 1024;
                    objB11 = jl1VarB.B(j18Var, 10, uy9.a, objB11);
                    i2 = i3;
                    objB = objB;
                    i4 |= i2;
                    objB4 = objB4;
                    objB = objB;
                    obj3 = objB14;
                    break;
                case 11:
                    float fW2 = jl1VarB.w(j18Var, 11);
                    i3 = VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
                    f = fW2;
                    i2 = i3;
                    objB = objB;
                    i4 |= i2;
                    objB4 = objB4;
                    objB = objB;
                    obj3 = objB14;
                    break;
                case 12:
                    i3 = 4096;
                    iH2 = jl1VarB.h(j18Var, 12);
                    i2 = i3;
                    objB = objB;
                    i4 |= i2;
                    objB4 = objB4;
                    objB = objB;
                    obj3 = objB14;
                    break;
                case 13:
                    i3 = 8192;
                    zY2 = jl1VarB.y(j18Var, 13);
                    i2 = i3;
                    objB = objB;
                    i4 |= i2;
                    objB4 = objB4;
                    objB = objB;
                    obj3 = objB14;
                    break;
                case 14:
                    i3 = 16384;
                    iH3 = jl1VarB.h(j18Var, 14);
                    i2 = i3;
                    objB = objB;
                    i4 |= i2;
                    objB4 = objB4;
                    objB = objB;
                    obj3 = objB14;
                    break;
                case 15:
                    i3 = 32768;
                    zY3 = jl1VarB.y(j18Var, 15);
                    i2 = i3;
                    objB = objB;
                    i4 |= i2;
                    objB4 = objB4;
                    objB = objB;
                    obj3 = objB14;
                    break;
                case 16:
                    i3 = 65536;
                    objB10 = jl1VarB.B(j18Var, 16, uy9.a, objB10);
                    i2 = i3;
                    objB = objB;
                    i4 |= i2;
                    objB4 = objB4;
                    objB = objB;
                    obj3 = objB14;
                    break;
                case 17:
                    i3 = 131072;
                    objB9 = jl1VarB.B(j18Var, 17, uy9.a, objB9);
                    i2 = i3;
                    objB = objB;
                    i4 |= i2;
                    objB4 = objB4;
                    objB = objB;
                    obj3 = objB14;
                    break;
                case 18:
                    i3 = 262144;
                    objB8 = jl1VarB.B(j18Var, 18, v06.a, objB8);
                    i2 = i3;
                    objB = objB;
                    i4 |= i2;
                    objB4 = objB4;
                    objB = objB;
                    obj3 = objB14;
                    break;
                case 19:
                    i3 = 524288;
                    objB7 = jl1VarB.B(j18Var, 19, v06.a, objB7);
                    i2 = i3;
                    objB = objB;
                    i4 |= i2;
                    objB4 = objB4;
                    objB = objB;
                    obj3 = objB14;
                    break;
                case 20:
                    Object objB15 = jl1VarB.B(j18Var, 20, v06.a, obj2);
                    i3 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    obj2 = objB15;
                    i2 = i3;
                    objB = objB;
                    i4 |= i2;
                    objB4 = objB4;
                    objB = objB;
                    obj3 = objB14;
                    break;
                case 21:
                    i3 = 2097152;
                    objB6 = jl1VarB.B(j18Var, 21, v06.a, objB6);
                    i2 = i3;
                    objB = objB;
                    i4 |= i2;
                    objB4 = objB4;
                    objB = objB;
                    obj3 = objB14;
                    break;
                case 22:
                    objB5 = jl1VarB.B(j18Var, 22, uy9.a, objB5);
                    i4 |= 4194304;
                    objB4 = objB4;
                    obj3 = objB14;
                    break;
                default:
                    j2b.d(iT);
                    return null;
            }
        }
        Object obj4 = objB2;
        Object obj5 = obj3;
        jl1VarB.c(j18Var);
        return new b3(i4, zY, (String) objB13, (Integer) obj5, fW, (String) objB4, iH, (String) objB, (String) obj4, (String) objB3, (String) objB12, (String) objB11, f, iH2, zY2, iH3, zY3, (String) objB10, (String) objB9, (Long) objB8, (Long) objB7, (Long) obj2, (Long) objB6, (String) objB5);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        b3 b3Var = (b3) obj;
        encoder.getClass();
        b3Var.getClass();
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        b3.a(b3Var, kl1VarB, j18Var);
        kl1VarB.c(j18Var);
    }

    @Override // defpackage.w64
    public final KSerializer[] typeParametersSerializers() {
        return hya.g;
    }
}
