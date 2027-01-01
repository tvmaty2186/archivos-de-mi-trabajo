package com.moloco.sdk.internal.ortb.model;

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
public final /* synthetic */ class a0 implements w64 {
    public static final a0 a;
    public static final j18 b;

    static {
        a0 a0Var = new a0();
        a = a0Var;
        j18 j18Var = new j18("com.moloco.sdk.internal.ortb.model.BidExt", a0Var, 5);
        j18Var.j("player", true);
        j18Var.j("mtid", true);
        j18Var.j("moloco_sdk_configs", true);
        j18Var.j("moloco_sdk_events", true);
        j18Var.j("moloco_sdk_click_metadata", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{mq5.E(c.a), mq5.E(uy9.a), mq5.E(j1.a), mq5.E(g.a), mq5.E(h1.a)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        boolean z = true;
        int i2 = 0;
        d dVar = null;
        String str = null;
        k1 k1Var = null;
        i iVar = null;
        i1 i1Var = null;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            if (iT == -1) {
                z = false;
            } else if (iT == 0) {
                dVar = (d) jl1VarB.B(j18Var, 0, c.a, dVar);
                i2 |= 1;
            } else if (iT == 1) {
                str = (String) jl1VarB.B(j18Var, 1, uy9.a, str);
                i2 |= 2;
            } else if (iT == 2) {
                k1Var = (k1) jl1VarB.B(j18Var, 2, j1.a, k1Var);
                i2 |= 4;
            } else if (iT == 3) {
                iVar = (i) jl1VarB.B(j18Var, 3, g.a, iVar);
                i2 |= 8;
            } else {
                if (iT != 4) {
                    j2b.d(iT);
                    return null;
                }
                i1Var = (i1) jl1VarB.B(j18Var, 4, h1.a, i1Var);
                i2 |= 16;
            }
        }
        jl1VarB.c(j18Var);
        return new b0(i2, dVar, str, k1Var, iVar, i1Var);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        b0 b0Var = (b0) obj;
        b0Var.getClass();
        i1 i1Var = b0Var.e;
        i iVar = b0Var.d;
        k1 k1Var = b0Var.c;
        String str = b0Var.b;
        d dVar = b0Var.a;
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        if (kl1VarB.z(j18Var) || dVar != null) {
            kl1VarB.h(j18Var, 0, c.a, dVar);
        }
        if (kl1VarB.z(j18Var) || str != null) {
            kl1VarB.h(j18Var, 1, uy9.a, str);
        }
        if (kl1VarB.z(j18Var) || k1Var != null) {
            kl1VarB.h(j18Var, 2, j1.a, k1Var);
        }
        if (kl1VarB.z(j18Var) || iVar != null) {
            kl1VarB.h(j18Var, 3, g.a, iVar);
        }
        if (kl1VarB.z(j18Var) || i1Var != null) {
            kl1VarB.h(j18Var, 4, h1.a, i1Var);
        }
        kl1VarB.c(j18Var);
    }
}
