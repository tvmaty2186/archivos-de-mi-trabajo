package com.moloco.sdk.internal.ortb.model;

import defpackage.dpa;
import defpackage.hpa;
import defpackage.j18;
import defpackage.j2b;
import defpackage.jl1;
import defpackage.kd1;
import defpackage.kl1;
import defpackage.w64;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class e implements w64 {
    public static final e a;
    public static final j18 b;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final class b {
        @NotNull
        public final KSerializer serializer() {
            return y.a;
        }
    }

    static {
        e eVar = new e();
        a = eVar;
        j18 j18Var = new j18("com.moloco.sdk.internal.ortb.model.ProgressBar", eVar, 4);
        j18Var.j("padding", false);
        j18Var.j("horizontal_alignment", false);
        j18Var.j("vertical_alignment", false);
        j18Var.j("foreground_color", false);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArr = f.e;
        return new KSerializer[]{hpa.a, kSerializerArr[1], kSerializerArr[2], g0.a};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        KSerializer[] kSerializerArr = f.e;
        boolean z = true;
        int i2 = 0;
        dpa dpaVar = null;
        w wVar = null;
        H h2 = null;
        kd1 kd1Var = null;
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
            } else if (iT == 2) {
                h2 = (H) jl1VarB.D(j18Var, 2, kSerializerArr[2], h2);
                i2 |= 4;
            } else {
                if (iT != 3) {
                    j2b.d(iT);
                    return null;
                }
                kd1Var = (kd1) jl1VarB.D(j18Var, 3, g0.a, kd1Var);
                i2 |= 8;
            }
        }
        jl1VarB.c(j18Var);
        return new f(i2, dpaVar, wVar, h2, kd1Var);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        f fVar = (f) obj;
        fVar.getClass();
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        KSerializer[] kSerializerArr = f.e;
        kl1VarB.e(j18Var, 0, hpa.a, new dpa(fVar.a));
        kl1VarB.e(j18Var, 1, kSerializerArr[1], fVar.b);
        kl1VarB.e(j18Var, 2, kSerializerArr[2], fVar.c);
        kl1VarB.e(j18Var, 3, g0.a, new kd1(fVar.d));
        kl1VarB.c(j18Var);
    }
}
