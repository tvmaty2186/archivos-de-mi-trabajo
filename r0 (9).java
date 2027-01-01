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
public final /* synthetic */ class r0 implements w64 {
    public static final r0 a;
    public static final j18 b;

    static {
        r0 r0Var = new r0();
        a = r0Var;
        j18 j18Var = new j18("com.moloco.sdk.internal.ortb.model.DECAppNameSerializable", r0Var, 2);
        j18Var.j("text", true);
        j18Var.j("font_size", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{mq5.E(uy9.a), mq5.E(h05.a)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        boolean z = true;
        int i2 = 0;
        String str = null;
        Integer num = null;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            if (iT == -1) {
                z = false;
            } else if (iT == 0) {
                str = (String) jl1VarB.B(j18Var, 0, uy9.a, str);
                i2 |= 1;
            } else {
                if (iT != 1) {
                    j2b.d(iT);
                    return null;
                }
                num = (Integer) jl1VarB.B(j18Var, 1, h05.a, num);
                i2 |= 2;
            }
        }
        jl1VarB.c(j18Var);
        return new s0(i2, str, num);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        s0 s0Var = (s0) obj;
        s0Var.getClass();
        Integer num = s0Var.b;
        String str = s0Var.a;
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        if (kl1VarB.z(j18Var) || str != null) {
            kl1VarB.h(j18Var, 0, uy9.a, str);
        }
        if (kl1VarB.z(j18Var) || num != null) {
            kl1VarB.h(j18Var, 1, h05.a, num);
        }
        kl1VarB.c(j18Var);
    }
}
