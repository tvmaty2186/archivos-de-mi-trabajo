package com.moloco.sdk.internal.ortb.model;

import defpackage.h05;
import defpackage.j18;
import defpackage.j2b;
import defpackage.jl1;
import defpackage.kl1;
import defpackage.mq5;
import defpackage.sq3;
import defpackage.uy9;
import defpackage.w64;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class x0 implements w64 {
    public static final x0 a;
    public static final j18 b;

    static {
        x0 x0Var = new x0();
        a = x0Var;
        j18 j18Var = new j18("com.moloco.sdk.internal.ortb.model.DECRatingSerializable", x0Var, 5);
        j18Var.j("rating_value", true);
        j18Var.j("foreground_color", true);
        j18Var.j("background_color", true);
        j18Var.j("rating_size", true);
        j18Var.j("font_size", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        KSerializer kSerializerE = mq5.E(sq3.a);
        uy9 uy9Var = uy9.a;
        KSerializer kSerializerE2 = mq5.E(uy9Var);
        KSerializer kSerializerE3 = mq5.E(uy9Var);
        h05 h05Var = h05.a;
        return new KSerializer[]{kSerializerE, kSerializerE2, kSerializerE3, mq5.E(h05Var), mq5.E(h05Var)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        boolean z = true;
        int i2 = 0;
        Float f = null;
        String str = null;
        String str2 = null;
        Integer num = null;
        Integer num2 = null;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            if (iT == -1) {
                z = false;
            } else if (iT == 0) {
                f = (Float) jl1VarB.B(j18Var, 0, sq3.a, f);
                i2 |= 1;
            } else if (iT == 1) {
                str = (String) jl1VarB.B(j18Var, 1, uy9.a, str);
                i2 |= 2;
            } else if (iT == 2) {
                str2 = (String) jl1VarB.B(j18Var, 2, uy9.a, str2);
                i2 |= 4;
            } else if (iT == 3) {
                num = (Integer) jl1VarB.B(j18Var, 3, h05.a, num);
                i2 |= 8;
            } else {
                if (iT != 4) {
                    j2b.d(iT);
                    return null;
                }
                num2 = (Integer) jl1VarB.B(j18Var, 4, h05.a, num2);
                i2 |= 16;
            }
        }
        jl1VarB.c(j18Var);
        return new y0(i2, f, str, str2, num, num2);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        y0 y0Var = (y0) obj;
        y0Var.getClass();
        Integer num = y0Var.e;
        Integer num2 = y0Var.d;
        String str = y0Var.c;
        String str2 = y0Var.b;
        Float f = y0Var.a;
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        if (kl1VarB.z(j18Var) || f != null) {
            kl1VarB.h(j18Var, 0, sq3.a, f);
        }
        if (kl1VarB.z(j18Var) || str2 != null) {
            kl1VarB.h(j18Var, 1, uy9.a, str2);
        }
        if (kl1VarB.z(j18Var) || str != null) {
            kl1VarB.h(j18Var, 2, uy9.a, str);
        }
        if (kl1VarB.z(j18Var) || num2 != null) {
            kl1VarB.h(j18Var, 3, h05.a, num2);
        }
        if (kl1VarB.z(j18Var) || num != null) {
            kl1VarB.h(j18Var, 4, h05.a, num);
        }
        kl1VarB.c(j18Var);
    }
}
