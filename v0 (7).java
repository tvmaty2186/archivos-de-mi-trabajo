package com.moloco.sdk.internal.ortb.model;

import defpackage.h05;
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
public final /* synthetic */ class v0 implements w64 {
    public static final v0 a;
    public static final j18 b;

    static {
        v0 v0Var = new v0();
        a = v0Var;
        j18 j18Var = new j18("com.moloco.sdk.internal.ortb.model.DECCtaSerializable", v0Var, 7);
        j18Var.j("vertical_spacing", true);
        j18Var.j("text", true);
        j18Var.j("button_width", true);
        j18Var.j("font_size", true);
        j18Var.j("border", true);
        j18Var.j("foreground_color", true);
        j18Var.j("background_color", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        h05 h05Var = h05.a;
        KSerializer kSerializerE = mq5.E(h05Var);
        uy9 uy9Var = uy9.a;
        return new KSerializer[]{kSerializerE, mq5.E(uy9Var), mq5.E(h05Var), mq5.E(h05Var), mq5.E(t0.a), mq5.E(uy9Var), mq5.E(uy9Var)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        boolean z = true;
        int i2 = 0;
        Integer num = null;
        String str = null;
        Integer num2 = null;
        Integer num3 = null;
        u0 u0Var = null;
        String str2 = null;
        String str3 = null;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            switch (iT) {
                case -1:
                    z = false;
                    break;
                case 0:
                    num = (Integer) jl1VarB.B(j18Var, 0, h05.a, num);
                    i2 |= 1;
                    break;
                case 1:
                    str = (String) jl1VarB.B(j18Var, 1, uy9.a, str);
                    i2 |= 2;
                    break;
                case 2:
                    num2 = (Integer) jl1VarB.B(j18Var, 2, h05.a, num2);
                    i2 |= 4;
                    break;
                case 3:
                    num3 = (Integer) jl1VarB.B(j18Var, 3, h05.a, num3);
                    i2 |= 8;
                    break;
                case 4:
                    u0Var = (u0) jl1VarB.B(j18Var, 4, t0.a, u0Var);
                    i2 |= 16;
                    break;
                case 5:
                    str2 = (String) jl1VarB.B(j18Var, 5, uy9.a, str2);
                    i2 |= 32;
                    break;
                case 6:
                    str3 = (String) jl1VarB.B(j18Var, 6, uy9.a, str3);
                    i2 |= 64;
                    break;
                default:
                    j2b.d(iT);
                    return null;
            }
        }
        jl1VarB.c(j18Var);
        return new w0(i2, num, str, num2, num3, u0Var, str2, str3);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        w0 w0Var = (w0) obj;
        w0Var.getClass();
        String str = w0Var.g;
        String str2 = w0Var.f;
        u0 u0Var = w0Var.e;
        Integer num = w0Var.d;
        Integer num2 = w0Var.c;
        String str3 = w0Var.b;
        Integer num3 = w0Var.a;
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        if (kl1VarB.z(j18Var) || num3 != null) {
            kl1VarB.h(j18Var, 0, h05.a, num3);
        }
        if (kl1VarB.z(j18Var) || str3 != null) {
            kl1VarB.h(j18Var, 1, uy9.a, str3);
        }
        if (kl1VarB.z(j18Var) || num2 != null) {
            kl1VarB.h(j18Var, 2, h05.a, num2);
        }
        if (kl1VarB.z(j18Var) || num != null) {
            kl1VarB.h(j18Var, 3, h05.a, num);
        }
        if (kl1VarB.z(j18Var) || u0Var != null) {
            kl1VarB.h(j18Var, 4, t0.a, u0Var);
        }
        if (kl1VarB.z(j18Var) || str2 != null) {
            kl1VarB.h(j18Var, 5, uy9.a, str2);
        }
        if (kl1VarB.z(j18Var) || str != null) {
            kl1VarB.h(j18Var, 6, uy9.a, str);
        }
        kl1VarB.c(j18Var);
    }
}
