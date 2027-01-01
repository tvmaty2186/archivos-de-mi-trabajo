package com.vungle.ads.internal.model;

import defpackage.hq0;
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
public final class j2 implements w64 {
    public static final j2 a;
    public static final /* synthetic */ j18 b;

    static {
        j2 j2Var = new j2();
        a = j2Var;
        j18 j18Var = new j18("com.vungle.ads.internal.model.ConfigPayload.GDPRSettings", j2Var, 6);
        j18Var.j("is_country_data_protected", true);
        j18Var.j("consent_title", true);
        j18Var.j("consent_message", true);
        j18Var.j("consent_message_version", true);
        j18Var.j("button_accept", true);
        j18Var.j("button_deny", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        KSerializer kSerializerE = mq5.E(hq0.a);
        uy9 uy9Var = uy9.a;
        return new KSerializer[]{kSerializerE, mq5.E(uy9Var), mq5.E(uy9Var), mq5.E(uy9Var), mq5.E(uy9Var), mq5.E(uy9Var)};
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
        Object objB6 = null;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            switch (iT) {
                case -1:
                    z = false;
                    break;
                case 0:
                    objB6 = jl1VarB.B(j18Var, 0, hq0.a, objB6);
                    i2 |= 1;
                    break;
                case 1:
                    objB5 = jl1VarB.B(j18Var, 1, uy9.a, objB5);
                    i2 |= 2;
                    break;
                case 2:
                    objB4 = jl1VarB.B(j18Var, 2, uy9.a, objB4);
                    i2 |= 4;
                    break;
                case 3:
                    objB3 = jl1VarB.B(j18Var, 3, uy9.a, objB3);
                    i2 |= 8;
                    break;
                case 4:
                    objB2 = jl1VarB.B(j18Var, 4, uy9.a, objB2);
                    i2 |= 16;
                    break;
                case 5:
                    objB = jl1VarB.B(j18Var, 5, uy9.a, objB);
                    i2 |= 32;
                    break;
                default:
                    j2b.d(iT);
                    return null;
            }
        }
        jl1VarB.c(j18Var);
        return new l2(i2, (Boolean) objB6, (String) objB5, (String) objB4, (String) objB3, (String) objB2, (String) objB);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        l2 l2Var = (l2) obj;
        encoder.getClass();
        l2Var.getClass();
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        l2.a(l2Var, kl1VarB, j18Var);
        kl1VarB.c(j18Var);
    }

    @Override // defpackage.w64
    public final KSerializer[] typeParametersSerializers() {
        return hya.g;
    }
}
