package com.moloco.sdk.internal.ortb.model;

import com.tapjoy.TJAdUnitConstants;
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
public final /* synthetic */ class p0 implements w64 {
    public static final p0 a;
    public static final j18 b;

    static {
        p0 p0Var = new p0();
        a = p0Var;
        j18 j18Var = new j18("com.moloco.sdk.internal.ortb.model.DECAppIconSerializable", p0Var, 3);
        j18Var.j(TJAdUnitConstants.String.SIZE, true);
        j18Var.j("app_icon_url", true);
        j18Var.j("border", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{mq5.E(h05.a), mq5.E(uy9.a), mq5.E(t0.a)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        boolean z = true;
        int i2 = 0;
        Integer num = null;
        String str = null;
        u0 u0Var = null;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            if (iT == -1) {
                z = false;
            } else if (iT == 0) {
                num = (Integer) jl1VarB.B(j18Var, 0, h05.a, num);
                i2 |= 1;
            } else if (iT == 1) {
                str = (String) jl1VarB.B(j18Var, 1, uy9.a, str);
                i2 |= 2;
            } else {
                if (iT != 2) {
                    j2b.d(iT);
                    return null;
                }
                u0Var = (u0) jl1VarB.B(j18Var, 2, t0.a, u0Var);
                i2 |= 4;
            }
        }
        jl1VarB.c(j18Var);
        return new q0(i2, num, str, u0Var);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        q0 q0Var = (q0) obj;
        q0Var.getClass();
        u0 u0Var = q0Var.c;
        String str = q0Var.b;
        Integer num = q0Var.a;
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        if (kl1VarB.z(j18Var) || num != null) {
            kl1VarB.h(j18Var, 0, h05.a, num);
        }
        if (kl1VarB.z(j18Var) || str != null) {
            kl1VarB.h(j18Var, 1, uy9.a, str);
        }
        if (kl1VarB.z(j18Var) || u0Var != null) {
            kl1VarB.h(j18Var, 2, t0.a, u0Var);
        }
        kl1VarB.c(j18Var);
    }
}
