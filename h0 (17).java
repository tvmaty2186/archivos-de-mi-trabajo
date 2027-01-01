package com.moloco.sdk.internal.ortb.model;

import android.graphics.Color;
import defpackage.dpa;
import defpackage.h05;
import defpackage.hpa;
import defpackage.hq0;
import defpackage.in7;
import defpackage.j18;
import defpackage.j2b;
import defpackage.jl1;
import defpackage.kd1;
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
public final /* synthetic */ class h0 implements w64 {
    public static final h0 a;
    public static final j18 b;

    static {
        h0 h0Var = new h0();
        a = h0Var;
        j18 j18Var = new j18("com.moloco.sdk.internal.ortb.model.CountDownTimer", h0Var, 8);
        j18Var.j("custom_timer_desc", true);
        j18Var.j("is_default_timer", true);
        j18Var.j("control_size", true);
        j18Var.j("padding", true);
        j18Var.j("horizontal_alignment", true);
        j18Var.j("vertical_alignment", true);
        j18Var.j("foreground_color", true);
        j18Var.j("background_color", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArr = i0.f1639i;
        KSerializer kSerializerE = mq5.E(uy9.a);
        KSerializer kSerializerE2 = mq5.E(h05.a);
        KSerializer kSerializer = kSerializerArr[4];
        KSerializer kSerializer2 = kSerializerArr[5];
        g0 g0Var = g0.a;
        return new KSerializer[]{kSerializerE, hq0.a, hpa.a, kSerializerE2, kSerializer, kSerializer2, g0Var, g0Var};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        KSerializer[] kSerializerArr = i0.f1639i;
        Object obj = null;
        boolean z = true;
        kd1 kd1Var = null;
        String str = null;
        dpa dpaVar = null;
        Integer num = null;
        w wVar = null;
        H h2 = null;
        kd1 kd1Var2 = null;
        int i2 = 0;
        boolean zY = false;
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
                    zY = jl1VarB.y(j18Var, 1);
                    i2 |= 2;
                    break;
                case 2:
                    dpaVar = (dpa) jl1VarB.D(j18Var, 2, hpa.a, dpaVar);
                    i2 |= 4;
                    break;
                case 3:
                    num = (Integer) jl1VarB.B(j18Var, 3, h05.a, num);
                    i2 |= 8;
                    break;
                case 4:
                    wVar = (w) jl1VarB.D(j18Var, 4, kSerializerArr[4], wVar);
                    i2 |= 16;
                    break;
                case 5:
                    h2 = (H) jl1VarB.D(j18Var, 5, kSerializerArr[5], h2);
                    i2 |= 32;
                    break;
                case 6:
                    kd1Var2 = (kd1) jl1VarB.D(j18Var, 6, g0.a, kd1Var2);
                    i2 |= 64;
                    break;
                case 7:
                    kd1Var = (kd1) jl1VarB.D(j18Var, 7, g0.a, kd1Var);
                    i2 |= 128;
                    break;
                default:
                    j2b.d(iT);
                    return obj;
            }
            obj = null;
        }
        jl1VarB.c(j18Var);
        return new i0(i2, str, zY, dpaVar, num, wVar, h2, kd1Var2, kd1Var);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        i0 i0Var = (i0) obj;
        i0Var.getClass();
        long j = i0Var.f1640h;
        long j2 = i0Var.g;
        H h2 = i0Var.f;
        w wVar = i0Var.e;
        Integer num = i0Var.d;
        int i2 = i0Var.c;
        boolean z = i0Var.b;
        String str = i0Var.a;
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        KSerializer[] kSerializerArr = i0.f1639i;
        if (kl1VarB.z(j18Var) || str != null) {
            kl1VarB.h(j18Var, 0, uy9.a, str);
        }
        if (kl1VarB.z(j18Var) || !z) {
            kl1VarB.n(j18Var, 1, z);
        }
        if (kl1VarB.z(j18Var) || i2 != 30) {
            kl1VarB.e(j18Var, 2, hpa.a, new dpa(i2));
        }
        if (kl1VarB.z(j18Var) || num != null) {
            kl1VarB.h(j18Var, 3, h05.a, num);
        }
        if (kl1VarB.z(j18Var) || wVar != w.Right) {
            kl1VarB.e(j18Var, 4, kSerializerArr[4], wVar);
        }
        if (kl1VarB.z(j18Var) || h2 != H.Top) {
            kl1VarB.e(j18Var, 5, kSerializerArr[5], h2);
        }
        if (kl1VarB.z(j18Var) || !kd1.b(j2, in7.b(Color.parseColor("#FF4285f4")))) {
            kl1VarB.e(j18Var, 6, g0.a, new kd1(j2));
        }
        if (kl1VarB.z(j18Var) || !kd1.b(j, in7.b(Color.parseColor("#FFFFFFFF")))) {
            kl1VarB.e(j18Var, 7, g0.a, new kd1(j));
        }
        kl1VarB.c(j18Var);
    }
}
