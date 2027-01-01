package com.vungle.ads.internal.model;

import com.tapjoy.TapjoyConstants;
import com.vungle.ads.fpd.FirstPartyData;
import com.vungle.ads.fpd.FirstPartyData$$serializer;
import defpackage.hya;
import defpackage.j18;
import defpackage.j2b;
import defpackage.jl1;
import defpackage.kl1;
import defpackage.mq5;
import defpackage.w64;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class r1 implements w64 {
    public static final r1 a;
    public static final /* synthetic */ j18 b;

    static {
        r1 r1Var = new r1();
        a = r1Var;
        j18 j18Var = new j18("com.vungle.ads.internal.model.CommonRequestBody.User", r1Var, 5);
        j18Var.j(TapjoyConstants.PREF_SUBJECT_TO_GDPR, true);
        j18Var.j("ccpa", true);
        j18Var.j("coppa", true);
        j18Var.j("fpd", true);
        j18Var.j("iab", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{mq5.E(f1.a), mq5.E(v0.a), mq5.E(y0.a), mq5.E(FirstPartyData$$serializer.INSTANCE), mq5.E(i1.a)};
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
        Object objB5 = null;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            if (iT == -1) {
                z = false;
            } else if (iT == 0) {
                objB5 = jl1VarB.B(j18Var, 0, f1.a, objB5);
                i2 |= 1;
            } else if (iT == 1) {
                objB4 = jl1VarB.B(j18Var, 1, v0.a, objB4);
                i2 |= 2;
            } else if (iT == 2) {
                objB3 = jl1VarB.B(j18Var, 2, y0.a, objB3);
                i2 |= 4;
            } else if (iT == 3) {
                objB2 = jl1VarB.B(j18Var, 3, FirstPartyData$$serializer.INSTANCE, objB2);
                i2 |= 8;
            } else {
                if (iT != 4) {
                    j2b.d(iT);
                    return null;
                }
                objB = jl1VarB.B(j18Var, 4, i1.a, objB);
                i2 |= 16;
            }
        }
        jl1VarB.c(j18Var);
        return new t1(i2, (h1) objB5, (x0) objB4, (a1) objB3, (FirstPartyData) objB2, (k1) objB);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        t1 t1Var = (t1) obj;
        encoder.getClass();
        t1Var.getClass();
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        t1.a(t1Var, kl1VarB, j18Var);
        kl1VarB.c(j18Var);
    }

    @Override // defpackage.w64
    public final KSerializer[] typeParametersSerializers() {
        return hya.g;
    }
}
