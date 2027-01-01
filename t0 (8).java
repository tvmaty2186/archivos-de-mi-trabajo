package com.moloco.sdk.internal.ortb.model;

import defpackage.h05;
import defpackage.j18;
import defpackage.j2b;
import defpackage.jl1;
import defpackage.kl1;
import defpackage.mq5;
import defpackage.w64;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class t0 implements w64 {
    public static final t0 a;
    public static final j18 b;

    static {
        t0 t0Var = new t0();
        a = t0Var;
        j18 j18Var = new j18("com.moloco.sdk.internal.ortb.model.DECBorderSerializable", t0Var, 2);
        j18Var.j("border_width", true);
        j18Var.j("gradient", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{mq5.E(h05.a), mq5.E(u0.c[1])};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        KSerializer[] kSerializerArr = u0.c;
        boolean z = true;
        int i2 = 0;
        Integer num = null;
        List list = null;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            if (iT == -1) {
                z = false;
            } else if (iT == 0) {
                num = (Integer) jl1VarB.B(j18Var, 0, h05.a, num);
                i2 |= 1;
            } else {
                if (iT != 1) {
                    j2b.d(iT);
                    return null;
                }
                list = (List) jl1VarB.B(j18Var, 1, kSerializerArr[1], list);
                i2 |= 2;
            }
        }
        jl1VarB.c(j18Var);
        return new u0(i2, num, list);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        u0 u0Var = (u0) obj;
        u0Var.getClass();
        List list = u0Var.b;
        Integer num = u0Var.a;
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        KSerializer[] kSerializerArr = u0.c;
        if (kl1VarB.z(j18Var) || num != null) {
            kl1VarB.h(j18Var, 0, h05.a, num);
        }
        if (kl1VarB.z(j18Var) || list != null) {
            kl1VarB.h(j18Var, 1, kSerializerArr[1], list);
        }
        kl1VarB.c(j18Var);
    }
}
