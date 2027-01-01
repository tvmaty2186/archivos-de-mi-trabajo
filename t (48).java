package com.vungle.ads.internal.model;

import defpackage.hya;
import defpackage.ih4;
import defpackage.j18;
import defpackage.j2b;
import defpackage.jl1;
import defpackage.kl1;
import defpackage.mq5;
import defpackage.uy9;
import defpackage.w64;
import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class t implements w64 {
    public static final t a;
    public static final /* synthetic */ j18 b;

    static {
        t tVar = new t();
        a = tVar;
        j18 j18Var = new j18("com.vungle.ads.internal.model.AdPayload.TemplateSettings", tVar, 2);
        j18Var.j("normal_replacements", true);
        j18Var.j("cacheable_replacements", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        uy9 uy9Var = uy9.a;
        return new KSerializer[]{mq5.E(new ih4(uy9Var, uy9Var, 1)), mq5.E(new ih4(uy9Var, m.a, 1))};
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
        while (z) {
            int iT = jl1VarB.t(j18Var);
            if (iT == -1) {
                z = false;
            } else if (iT == 0) {
                uy9 uy9Var = uy9.a;
                objB2 = jl1VarB.B(j18Var, 0, new ih4(uy9Var, uy9Var, 1), objB2);
                i2 |= 1;
            } else {
                if (iT != 1) {
                    j2b.d(iT);
                    return null;
                }
                objB = jl1VarB.B(j18Var, 1, new ih4(uy9.a, m.a, 1), objB);
                i2 |= 2;
            }
        }
        jl1VarB.c(j18Var);
        return new v(i2, (Map) objB2, (Map) objB);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        v vVar = (v) obj;
        encoder.getClass();
        vVar.getClass();
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        v.a(vVar, kl1VarB, j18Var);
        kl1VarB.c(j18Var);
    }

    @Override // defpackage.w64
    public final KSerializer[] typeParametersSerializers() {
        return hya.g;
    }
}
