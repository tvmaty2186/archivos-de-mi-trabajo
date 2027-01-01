package com.moloco.sdk.internal.ortb.model;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import defpackage.dpa;
import defpackage.hpa;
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
public final /* synthetic */ class e0 implements w64 {
    public static final e0 a;
    public static final j18 b;

    static {
        e0 e0Var = new e0();
        a = e0Var;
        j18 j18Var = new j18("com.moloco.sdk.internal.ortb.model.CTA", e0Var, 7);
        j18Var.j("text", false);
        j18Var.j(CampaignEx.JSON_KEY_IMAGE_URL, true);
        j18Var.j("padding", false);
        j18Var.j("horizontal_alignment", false);
        j18Var.j("vertical_alignment", false);
        j18Var.j("foreground_color", false);
        j18Var.j("background_color", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArr = f0.f1636h;
        uy9 uy9Var = uy9.a;
        KSerializer kSerializerE = mq5.E(uy9Var);
        KSerializer kSerializer = kSerializerArr[3];
        KSerializer kSerializer2 = kSerializerArr[4];
        g0 g0Var = g0.a;
        return new KSerializer[]{uy9Var, kSerializerE, hpa.a, kSerializer, kSerializer2, g0Var, mq5.E(g0Var)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        KSerializer[] kSerializerArr = f0.f1636h;
        Object obj = null;
        boolean z = true;
        int i2 = 0;
        String strJ = null;
        String str = null;
        dpa dpaVar = null;
        w wVar = null;
        H h2 = null;
        kd1 kd1Var = null;
        kd1 kd1Var2 = null;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            switch (iT) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    strJ = jl1VarB.j(j18Var, 0);
                    i2 |= 1;
                    break;
                case 1:
                    str = (String) jl1VarB.B(j18Var, 1, uy9.a, str);
                    i2 |= 2;
                    break;
                case 2:
                    dpaVar = (dpa) jl1VarB.D(j18Var, 2, hpa.a, dpaVar);
                    i2 |= 4;
                    break;
                case 3:
                    wVar = (w) jl1VarB.D(j18Var, 3, kSerializerArr[3], wVar);
                    i2 |= 8;
                    break;
                case 4:
                    h2 = (H) jl1VarB.D(j18Var, 4, kSerializerArr[4], h2);
                    i2 |= 16;
                    break;
                case 5:
                    kd1Var = (kd1) jl1VarB.D(j18Var, 5, g0.a, kd1Var);
                    i2 |= 32;
                    break;
                case 6:
                    kd1Var2 = (kd1) jl1VarB.B(j18Var, 6, g0.a, kd1Var2);
                    i2 |= 64;
                    break;
                default:
                    j2b.d(iT);
                    return obj;
            }
            obj = null;
        }
        jl1VarB.c(j18Var);
        return new f0(i2, strJ, str, dpaVar, wVar, h2, kd1Var, kd1Var2);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        f0 f0Var = (f0) obj;
        f0Var.getClass();
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        KSerializer[] kSerializerArr = f0.f1636h;
        String str = f0Var.a;
        kd1 kd1Var = f0Var.g;
        String str2 = f0Var.b;
        kl1VarB.o(j18Var, 0, str);
        if (kl1VarB.z(j18Var) || str2 != null) {
            kl1VarB.h(j18Var, 1, uy9.a, str2);
        }
        kl1VarB.e(j18Var, 2, hpa.a, new dpa(f0Var.c));
        kl1VarB.e(j18Var, 3, kSerializerArr[3], f0Var.d);
        kl1VarB.e(j18Var, 4, kSerializerArr[4], f0Var.e);
        g0 g0Var = g0.a;
        kl1VarB.e(j18Var, 5, g0Var, new kd1(f0Var.f));
        if (kl1VarB.z(j18Var) || kd1Var != null) {
            kl1VarB.h(j18Var, 6, g0Var, kd1Var);
        }
        kl1VarB.c(j18Var);
    }
}
