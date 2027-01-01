package com.vungle.ads.internal.model;

import defpackage.c81;
import defpackage.hq0;
import defpackage.hya;
import defpackage.ih4;
import defpackage.j18;
import defpackage.j2b;
import defpackage.jl1;
import defpackage.kl1;
import defpackage.ly;
import defpackage.mq5;
import defpackage.uy9;
import defpackage.v06;
import defpackage.w64;
import defpackage.wq8;
import defpackage.zq1;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c implements w64 {
    public static final c a;
    public static final /* synthetic */ j18 b;

    static {
        c cVar = new c();
        a = cVar;
        j18 j18Var = new j18("com.vungle.ads.internal.model.AdPayload", cVar, 7);
        j18Var.j(com.mbridge.msdk.foundation.entity.b.JSON_KEY_ADS, true);
        j18Var.j("config", true);
        j18Var.j("expiryWindowStart", true);
        j18Var.j("mraidFiles", true);
        j18Var.j("incentivizedTextSettings", true);
        j18Var.j("assetsFullyDownloaded", true);
        j18Var.j("indexFilePath", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        KSerializer kSerializerE = mq5.E(new ly(q.a, 0));
        KSerializer kSerializerE2 = mq5.E(v1.a);
        KSerializer kSerializerE3 = mq5.E(v06.a);
        c81 c81VarA = wq8.a(ConcurrentHashMap.class);
        uy9 uy9Var = uy9.a;
        return new KSerializer[]{kSerializerE, kSerializerE2, kSerializerE3, new zq1(c81VarA, new KSerializer[]{uy9Var, uy9Var}), new ih4(uy9Var, uy9Var, 1), hq0.a, mq5.E(uy9Var)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        decoder.getClass();
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        boolean z = true;
        int i2 = 0;
        boolean zY = false;
        Object objB = null;
        Object objD = null;
        Object objD2 = null;
        Object objB2 = null;
        Object objB3 = null;
        Object objB4 = null;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            switch (iT) {
                case -1:
                    z = false;
                    break;
                case 0:
                    objB4 = jl1VarB.B(j18Var, 0, new ly(q.a, 0), objB4);
                    i2 |= 1;
                    break;
                case 1:
                    objB3 = jl1VarB.B(j18Var, 1, v1.a, objB3);
                    i2 |= 2;
                    break;
                case 2:
                    objB2 = jl1VarB.B(j18Var, 2, v06.a, objB2);
                    i2 |= 4;
                    break;
                case 3:
                    c81 c81VarA = wq8.a(ConcurrentHashMap.class);
                    uy9 uy9Var = uy9.a;
                    objD2 = jl1VarB.D(j18Var, 3, new zq1(c81VarA, new KSerializer[]{uy9Var, uy9Var}), objD2);
                    i2 |= 8;
                    break;
                case 4:
                    uy9 uy9Var2 = uy9.a;
                    objD = jl1VarB.D(j18Var, 4, new ih4(uy9Var2, uy9Var2, 1), objD);
                    i2 |= 16;
                    break;
                case 5:
                    zY = jl1VarB.y(j18Var, 5);
                    i2 |= 32;
                    break;
                case 6:
                    objB = jl1VarB.B(j18Var, 6, uy9.a, objB);
                    i2 |= 64;
                    break;
                default:
                    j2b.d(iT);
                    return null;
            }
        }
        jl1VarB.c(j18Var);
        return new i0(i2, (List) objB4, (w2) objB3, (Long) objB2, (ConcurrentHashMap) objD2, (Map) objD, zY, (String) objB);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        i0 i0Var = (i0) obj;
        encoder.getClass();
        i0Var.getClass();
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        i0.a(i0Var, kl1VarB, j18Var);
        kl1VarB.c(j18Var);
    }

    @Override // defpackage.w64
    public final KSerializer[] typeParametersSerializers() {
        return hya.g;
    }
}
