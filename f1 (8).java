package com.moloco.sdk.internal.ortb.model;

import defpackage.h05;
import defpackage.hq0;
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
public final /* synthetic */ class f1 implements w64 {
    public static final f1 a;
    public static final j18 b;

    static {
        f1 f1Var = new f1();
        a = f1Var;
        j18 j18Var = new j18("com.moloco.sdk.internal.ortb.model.InlineTextButton", f1Var, 7);
        j18Var.j("text", true);
        j18Var.j("use_icon", true);
        j18Var.j("text_position", true);
        j18Var.j("foreground_color", true);
        j18Var.j("background_color", true);
        j18Var.j("font_size", true);
        j18Var.j("icon_size", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        uy9 uy9Var = uy9.a;
        KSerializer kSerializerE = mq5.E(uy9Var);
        KSerializer kSerializerE2 = mq5.E(hq0.a);
        KSerializer kSerializerE3 = mq5.E(uy9Var);
        g0 g0Var = g0.a;
        KSerializer kSerializerE4 = mq5.E(g0Var);
        KSerializer kSerializerE5 = mq5.E(g0Var);
        h05 h05Var = h05.a;
        return new KSerializer[]{kSerializerE, kSerializerE2, kSerializerE3, kSerializerE4, kSerializerE5, mq5.E(h05Var), mq5.E(h05Var)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        boolean z = true;
        int i2 = 0;
        String str = null;
        Boolean bool = null;
        String str2 = null;
        kd1 kd1Var = null;
        kd1 kd1Var2 = null;
        Integer num = null;
        Integer num2 = null;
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
                    bool = (Boolean) jl1VarB.B(j18Var, 1, hq0.a, bool);
                    i2 |= 2;
                    break;
                case 2:
                    str2 = (String) jl1VarB.B(j18Var, 2, uy9.a, str2);
                    i2 |= 4;
                    break;
                case 3:
                    kd1Var = (kd1) jl1VarB.B(j18Var, 3, g0.a, kd1Var);
                    i2 |= 8;
                    break;
                case 4:
                    kd1Var2 = (kd1) jl1VarB.B(j18Var, 4, g0.a, kd1Var2);
                    i2 |= 16;
                    break;
                case 5:
                    num = (Integer) jl1VarB.B(j18Var, 5, h05.a, num);
                    i2 |= 32;
                    break;
                case 6:
                    num2 = (Integer) jl1VarB.B(j18Var, 6, h05.a, num2);
                    i2 |= 64;
                    break;
                default:
                    j2b.d(iT);
                    return null;
            }
        }
        jl1VarB.c(j18Var);
        return new g1(i2, str, bool, str2, kd1Var, kd1Var2, num, num2);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        g1 g1Var = (g1) obj;
        g1Var.getClass();
        Integer num = g1Var.g;
        Integer num2 = g1Var.f;
        kd1 kd1Var = g1Var.e;
        kd1 kd1Var2 = g1Var.d;
        String str = g1Var.c;
        Boolean bool = g1Var.b;
        String str2 = g1Var.a;
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        if (kl1VarB.z(j18Var) || str2 != null) {
            kl1VarB.h(j18Var, 0, uy9.a, str2);
        }
        if (kl1VarB.z(j18Var) || bool != null) {
            kl1VarB.h(j18Var, 1, hq0.a, bool);
        }
        if (kl1VarB.z(j18Var) || str != null) {
            kl1VarB.h(j18Var, 2, uy9.a, str);
        }
        if (kl1VarB.z(j18Var) || kd1Var2 != null) {
            kl1VarB.h(j18Var, 3, g0.a, kd1Var2);
        }
        if (kl1VarB.z(j18Var) || kd1Var != null) {
            kl1VarB.h(j18Var, 4, g0.a, kd1Var);
        }
        if (kl1VarB.z(j18Var) || num2 != null) {
            kl1VarB.h(j18Var, 5, h05.a, num2);
        }
        if (kl1VarB.z(j18Var) || num != null) {
            kl1VarB.h(j18Var, 6, h05.a, num);
        }
        kl1VarB.c(j18Var);
    }
}
