package com.moloco.sdk.internal.ortb.model;

import defpackage.dpa;
import defpackage.hpa;
import defpackage.j18;
import defpackage.j2b;
import defpackage.jl1;
import defpackage.kl1;
import defpackage.w64;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class n implements w64 {
    public static final n a;
    public static final j18 b;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final class b {
        @NotNull
        public final KSerializer serializer() {
            return n0.a;
        }
    }

    static {
        n nVar = new n();
        a = nVar;
        j18 j18Var = new j18("com.moloco.sdk.internal.ortb.model.VastPrivacyIcon", nVar, 3);
        j18Var.j("padding", false);
        j18Var.j("horizontal_alignment", false);
        j18Var.j("vertical_alignment", false);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArr = o.d;
        return new KSerializer[]{hpa.a, kSerializerArr[1], kSerializerArr[2]};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        KSerializer[] kSerializerArr = o.d;
        boolean z = true;
        int i2 = 0;
        dpa dpaVar = null;
        w wVar = null;
        H h2 = null;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            if (iT == -1) {
                z = false;
            } else if (iT == 0) {
                dpaVar = (dpa) jl1VarB.D(j18Var, 0, hpa.a, dpaVar);
                i2 |= 1;
            } else if (iT == 1) {
                wVar = (w) jl1VarB.D(j18Var, 1, kSerializerArr[1], wVar);
                i2 |= 2;
            } else {
                if (iT != 2) {
                    j2b.d(iT);
                    return null;
                }
                h2 = (H) jl1VarB.D(j18Var, 2, kSerializerArr[2], h2);
                i2 |= 4;
            }
        }
        jl1VarB.c(j18Var);
        return new o(i2, dpaVar, wVar, h2);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        o oVar = (o) obj;
        oVar.getClass();
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        KSerializer[] kSerializerArr = o.d;
        kl1VarB.e(j18Var, 0, hpa.a, new dpa(oVar.a));
        kl1VarB.e(j18Var, 1, kSerializerArr[1], oVar.b);
        kl1VarB.e(j18Var, 2, kSerializerArr[2], oVar.c);
        kl1VarB.c(j18Var);
    }
}
