package com.vungle.ads.internal.network;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJAdUnitConstants;
import defpackage.h05;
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
public final class b implements w64 {
    public static final b a;
    public static final /* synthetic */ j18 b;

    static {
        b bVar = new b();
        a = bVar;
        j18 j18Var = new j18("com.vungle.ads.internal.network.FailedTpat", bVar, 6);
        j18Var.j(TJAdUnitConstants.String.METHOD, true);
        j18Var.j("headers", true);
        j18Var.j(TtmlNode.TAG_BODY, true);
        j18Var.j("retryAttempt", true);
        j18Var.j("retryCount", false);
        j18Var.j("tpatKey", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        uy9 uy9Var = uy9.a;
        KSerializer kSerializerE = mq5.E(new ih4(uy9Var, uy9Var, 1));
        KSerializer kSerializerE2 = mq5.E(uy9Var);
        KSerializer kSerializerE3 = mq5.E(uy9Var);
        h05 h05Var = h05.a;
        return new KSerializer[]{e.a, kSerializerE, kSerializerE2, h05Var, h05Var, kSerializerE3};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        decoder.getClass();
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        boolean z = true;
        int i2 = 0;
        int iH = 0;
        int iH2 = 0;
        Object objB = null;
        Object objB2 = null;
        Object objB3 = null;
        Object objD = null;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            switch (iT) {
                case -1:
                    z = false;
                    break;
                case 0:
                    objD = jl1VarB.D(j18Var, 0, e.a, objD);
                    i2 |= 1;
                    break;
                case 1:
                    uy9 uy9Var = uy9.a;
                    objB3 = jl1VarB.B(j18Var, 1, new ih4(uy9Var, uy9Var, 1), objB3);
                    i2 |= 2;
                    break;
                case 2:
                    objB2 = jl1VarB.B(j18Var, 2, uy9.a, objB2);
                    i2 |= 4;
                    break;
                case 3:
                    iH = jl1VarB.h(j18Var, 3);
                    i2 |= 8;
                    break;
                case 4:
                    iH2 = jl1VarB.h(j18Var, 4);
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
        return new d(i2, (g) objD, (Map) objB3, (String) objB2, iH, iH2, (String) objB);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        d dVar = (d) obj;
        encoder.getClass();
        dVar.getClass();
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        d.a(dVar, kl1VarB, j18Var);
        kl1VarB.c(j18Var);
    }

    @Override // defpackage.w64
    public final KSerializer[] typeParametersSerializers() {
        return hya.g;
    }
}
