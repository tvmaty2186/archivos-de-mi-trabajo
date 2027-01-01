package com.moloco.sdk.internal.ortb.model;

import defpackage.dpa;
import defpackage.hpa;
import defpackage.j18;
import defpackage.j2b;
import defpackage.jl1;
import defpackage.kd1;
import defpackage.kl1;
import defpackage.mq5;
import defpackage.w64;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class l implements w64 {
    public static final l a;
    public static final j18 b;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final class b {
        @NotNull
        public final KSerializer serializer() {
            return j0.a;
        }
    }

    static {
        l lVar = new l();
        a = lVar;
        j18 j18Var = new j18("com.moloco.sdk.internal.ortb.model.SkipClose", lVar, 7);
        j18Var.j("delay_seconds", false);
        j18Var.j("padding", false);
        j18Var.j("control_size", false);
        j18Var.j("horizontal_alignment", false);
        j18Var.j("vertical_alignment", false);
        j18Var.j("foreground_color", false);
        j18Var.j("background_color", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArr = m.f1641h;
        KSerializer kSerializer = kSerializerArr[3];
        KSerializer kSerializer2 = kSerializerArr[4];
        g0 g0Var = g0.a;
        KSerializer kSerializerE = mq5.E(g0Var);
        hpa hpaVar = hpa.a;
        return new KSerializer[]{hpaVar, hpaVar, hpaVar, kSerializer, kSerializer2, g0Var, kSerializerE};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        KSerializer[] kSerializerArr = m.f1641h;
        Object obj = null;
        boolean z = true;
        int i2 = 0;
        dpa dpaVar = null;
        dpa dpaVar2 = null;
        dpa dpaVar3 = null;
        w wVar = null;
        H h2 = null;
        kd1 kd1Var = null;
        kd1 kd1Var2 = null;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            switch (iT) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    dpaVar = (dpa) jl1VarB.D(j18Var, 0, hpa.a, dpaVar);
                    i2 |= 1;
                    break;
                case 1:
                    dpaVar2 = (dpa) jl1VarB.D(j18Var, 1, hpa.a, dpaVar2);
                    i2 |= 2;
                    break;
                case 2:
                    dpaVar3 = (dpa) jl1VarB.D(j18Var, 2, hpa.a, dpaVar3);
                    i2 |= 4;
                    break;
                case 3:
                    wVar = (w) jl1VarB.D(j18Var, 3, kSerializerArr[3], wVar);
                    i2 |= 8;
                    break;
                case 4:
                    h2 = (H) jl1VarB.D(j18Var, 4, kSerializerArr[4], h2);
                    i2 |= 16;
                    break;
                case 5:
                    kd1Var = (kd1) jl1VarB.D(j18Var, 5, g0.a, kd1Var);
                    i2 |= 32;
                    break;
                case 6:
                    kd1Var2 = (kd1) jl1VarB.B(j18Var, 6, g0.a, kd1Var2);
                    i2 |= 64;
                    break;
                default:
                    j2b.d(iT);
                    return obj;
            }
            obj = null;
        }
        jl1VarB.c(j18Var);
        return new m(i2, dpaVar, dpaVar2, dpaVar3, wVar, h2, kd1Var, kd1Var2);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        m mVar = (m) obj;
        mVar.getClass();
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        KSerializer[] kSerializerArr = m.f1641h;
        hpa hpaVar = hpa.a;
        int i2 = mVar.a;
        kd1 kd1Var = mVar.g;
        kl1VarB.e(j18Var, 0, hpaVar, new dpa(i2));
        kl1VarB.e(j18Var, 1, hpaVar, new dpa(mVar.b));
        kl1VarB.e(j18Var, 2, hpaVar, new dpa(mVar.c));
        kl1VarB.e(j18Var, 3, kSerializerArr[3], mVar.d);
        kl1VarB.e(j18Var, 4, kSerializerArr[4], mVar.e);
        g0 g0Var = g0.a;
        kl1VarB.e(j18Var, 5, g0Var, new kd1(mVar.f));
        if (kl1VarB.z(j18Var) || kd1Var != null) {
            kl1VarB.h(j18Var, 6, g0Var, kd1Var);
        }
        kl1VarB.c(j18Var);
    }
}
