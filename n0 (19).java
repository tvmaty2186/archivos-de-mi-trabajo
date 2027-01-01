package com.vungle.ads.internal.model;

import defpackage.h05;
import defpackage.hya;
import defpackage.j18;
import defpackage.j2b;
import defpackage.jl1;
import defpackage.kl1;
import defpackage.ly;
import defpackage.mq5;
import defpackage.uy9;
import defpackage.w64;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class n0 implements w64 {
    public static final n0 a;
    public static final /* synthetic */ j18 b;

    static {
        n0 n0Var = new n0();
        a = n0Var;
        j18 j18Var = new j18("com.vungle.ads.internal.model.BidPayload", n0Var, 4);
        j18Var.j("version", true);
        j18Var.j("adunit", true);
        j18Var.j("impression", true);
        j18Var.j("ad", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        KSerializer kSerializerE = mq5.E(h05.a);
        uy9 uy9Var = uy9.a;
        return new KSerializer[]{kSerializerE, mq5.E(uy9Var), mq5.E(new ly(uy9Var, 0)), mq5.E(c.a)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        decoder.getClass();
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        boolean z = true;
        int i2 = 0;
        Object objB = null;
        Object objB2 = null;
        Object objB3 = null;
        Object objB4 = null;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            if (iT == -1) {
                z = false;
            } else if (iT == 0) {
                objB4 = jl1VarB.B(j18Var, 0, h05.a, objB4);
                i2 |= 1;
            } else if (iT == 1) {
                objB3 = jl1VarB.B(j18Var, 1, uy9.a, objB3);
                i2 |= 2;
            } else if (iT == 2) {
                objB2 = jl1VarB.B(j18Var, 2, new ly(uy9.a, 0), objB2);
                i2 |= 4;
            } else {
                if (iT != 3) {
                    j2b.d(iT);
                    return null;
                }
                objB = jl1VarB.B(j18Var, 3, c.a, objB);
                i2 |= 8;
            }
        }
        jl1VarB.c(j18Var);
        return new q0(i2, (Integer) objB4, (String) objB3, (List) objB2, (i0) objB);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        q0 q0Var = (q0) obj;
        encoder.getClass();
        q0Var.getClass();
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        q0.a(q0Var, kl1VarB, j18Var);
        kl1VarB.c(j18Var);
    }

    @Override // defpackage.w64
    public final KSerializer[] typeParametersSerializers() {
        return hya.g;
    }
}
