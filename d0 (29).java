package com.vungle.ads.internal.model;

import defpackage.h05;
import defpackage.hq0;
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
public final class d0 implements w64 {
    public static final d0 a;
    public static final /* synthetic */ j18 b;

    static {
        d0 d0Var = new d0();
        a = d0Var;
        j18 j18Var = new j18("com.vungle.ads.internal.model.AdPayload.WebViewSettings", d0Var, 3);
        j18Var.j("allow_file_access_from_file_urls", true);
        j18Var.j("allow_universal_access_from_file_urls", true);
        j18Var.j("layer_type", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        hq0 hq0Var = hq0.a;
        return new KSerializer[]{mq5.E(hq0Var), mq5.E(hq0Var), mq5.E(h05.a)};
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
                objB3 = jl1VarB.B(j18Var, 0, hq0.a, objB3);
                i2 |= 1;
            } else if (iT == 1) {
                objB2 = jl1VarB.B(j18Var, 1, hq0.a, objB2);
                i2 |= 2;
            } else {
                if (iT != 2) {
                    j2b.d(iT);
                    return null;
                }
                objB = jl1VarB.B(j18Var, 2, h05.a, objB);
                i2 |= 4;
            }
        }
        jl1VarB.c(j18Var);
        return new f0(i2, (Boolean) objB3, (Boolean) objB2, (Integer) objB);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        f0 f0Var = (f0) obj;
        encoder.getClass();
        f0Var.getClass();
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        f0.a(f0Var, kl1VarB, j18Var);
        kl1VarB.c(j18Var);
    }

    @Override // defpackage.w64
    public final KSerializer[] typeParametersSerializers() {
        return hya.g;
    }
}
