package com.moloco.sdk.internal.ilrd;

import defpackage.h05;
import defpackage.j18;
import defpackage.j2b;
import defpackage.jl1;
import defpackage.kl1;
import defpackage.v06;
import defpackage.w64;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class b implements w64 {
    public static final b a;
    public static final j18 b;

    static {
        b bVar = new b();
        a = bVar;
        j18 j18Var = new j18("com.moloco.sdk.internal.ilrd.IlrdActiveSession.ImpressionCounts", bVar, 6);
        j18Var.j("lastEventReceivedTs", false);
        j18Var.j("banner", false);
        j18Var.j("mrec", false);
        j18Var.j("native", false);
        j18Var.j("interstitial", false);
        j18Var.j("rewarded", false);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        h05 h05Var = h05.a;
        return new KSerializer[]{v06.a, h05Var, h05Var, h05Var, h05Var, h05Var};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        int i2 = 0;
        int iH = 0;
        int iH2 = 0;
        int iH3 = 0;
        int iH4 = 0;
        int iH5 = 0;
        long jF = 0;
        boolean z = true;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            switch (iT) {
                case -1:
                    z = false;
                    break;
                case 0:
                    jF = jl1VarB.f(j18Var, 0);
                    i2 |= 1;
                    break;
                case 1:
                    iH = jl1VarB.h(j18Var, 1);
                    i2 |= 2;
                    break;
                case 2:
                    iH2 = jl1VarB.h(j18Var, 2);
                    i2 |= 4;
                    break;
                case 3:
                    iH3 = jl1VarB.h(j18Var, 3);
                    i2 |= 8;
                    break;
                case 4:
                    iH4 = jl1VarB.h(j18Var, 4);
                    i2 |= 16;
                    break;
                case 5:
                    iH5 = jl1VarB.h(j18Var, 5);
                    i2 |= 32;
                    break;
                default:
                    j2b.d(iT);
                    return null;
            }
        }
        jl1VarB.c(j18Var);
        return new c(i2, jF, iH, iH2, iH3, iH4, iH5);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        c cVar = (c) obj;
        cVar.getClass();
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        kl1VarB.s(j18Var, 0, cVar.a);
        kl1VarB.C(1, cVar.b, j18Var);
        kl1VarB.C(2, cVar.c, j18Var);
        kl1VarB.C(3, cVar.d, j18Var);
        kl1VarB.C(4, cVar.e, j18Var);
        kl1VarB.C(5, cVar.f, j18Var);
        kl1VarB.c(j18Var);
    }
}
