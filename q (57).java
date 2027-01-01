package com.vungle.ads.internal.model;

import defpackage.hya;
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
/* JADX INFO: loaded from: classes8.dex */
public final class q implements w64 {
    public static final q a;
    public static final /* synthetic */ j18 b;

    static {
        q qVar = new q();
        a = qVar;
        j18 j18Var = new j18("com.vungle.ads.internal.model.AdPayload.PlacementAdUnit", qVar, 3);
        j18Var.j("placement_reference_id", true);
        j18Var.j("ad_markup", true);
        j18Var.j("csb", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{mq5.E(uy9.a), mq5.E(g.a), mq5.E(j.a)};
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
        while (z) {
            int iT = jl1VarB.t(j18Var);
            if (iT == -1) {
                z = false;
            } else if (iT == 0) {
                objB3 = jl1VarB.B(j18Var, 0, uy9.a, objB3);
                i2 |= 1;
            } else if (iT == 1) {
                objB2 = jl1VarB.B(j18Var, 1, g.a, objB2);
                i2 |= 2;
            } else {
                if (iT != 2) {
                    j2b.d(iT);
                    return null;
                }
                objB = jl1VarB.B(j18Var, 2, j.a, objB);
                i2 |= 4;
            }
        }
        jl1VarB.c(j18Var);
        return new s(i2, (String) objB3, (i) objB2, (l) objB);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        s sVar = (s) obj;
        encoder.getClass();
        sVar.getClass();
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        s.a(sVar, kl1VarB, j18Var);
        kl1VarB.c(j18Var);
    }

    @Override // defpackage.w64
    public final KSerializer[] typeParametersSerializers() {
        return hya.g;
    }
}
