package com.moloco.sdk.internal.ortb.model;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import defpackage.dpa;
import defpackage.hpa;
import defpackage.hq0;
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
public final /* synthetic */ class a implements w64 {
    public static final a a;
    public static final j18 b;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final class b {
        @NotNull
        public final KSerializer serializer() {
            return p.a;
        }
    }

    static {
        a aVar = new a();
        a = aVar;
        j18 j18Var = new j18("com.moloco.sdk.internal.ortb.model.Mute", aVar, 7);
        j18Var.j(CampaignEx.JSON_NATIVE_VIDEO_MUTE, false);
        j18Var.j("padding", false);
        j18Var.j("horizontal_alignment", false);
        j18Var.j("vertical_alignment", false);
        j18Var.j("foreground_color", false);
        j18Var.j("control_size", true);
        j18Var.j("background_color", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArr = com.moloco.sdk.internal.ortb.model.b.f1633h;
        hpa hpaVar = hpa.a;
        KSerializer kSerializer = kSerializerArr[2];
        KSerializer kSerializer2 = kSerializerArr[3];
        g0 g0Var = g0.a;
        return new KSerializer[]{hq0.a, hpaVar, kSerializer, kSerializer2, g0Var, mq5.E(hpaVar), mq5.E(g0Var)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        KSerializer[] kSerializerArr = com.moloco.sdk.internal.ortb.model.b.f1633h;
        Object obj = null;
        boolean z = true;
        int i2 = 0;
        boolean zY = false;
        dpa dpaVar = null;
        w wVar = null;
        H h2 = null;
        kd1 kd1Var = null;
        dpa dpaVar2 = null;
        kd1 kd1Var2 = null;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            switch (iT) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    zY = jl1VarB.y(j18Var, 0);
                    i2 |= 1;
                    break;
                case 1:
                    dpaVar = (dpa) jl1VarB.D(j18Var, 1, hpa.a, dpaVar);
                    i2 |= 2;
                    break;
                case 2:
                    wVar = (w) jl1VarB.D(j18Var, 2, kSerializerArr[2], wVar);
                    i2 |= 4;
                    break;
                case 3:
                    h2 = (H) jl1VarB.D(j18Var, 3, kSerializerArr[3], h2);
                    i2 |= 8;
                    break;
                case 4:
                    kd1Var = (kd1) jl1VarB.D(j18Var, 4, g0.a, kd1Var);
                    i2 |= 16;
                    break;
                case 5:
                    dpaVar2 = (dpa) jl1VarB.B(j18Var, 5, hpa.a, dpaVar2);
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
        return new com.moloco.sdk.internal.ortb.model.b(i2, zY, dpaVar, wVar, h2, kd1Var, dpaVar2, kd1Var2);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        com.moloco.sdk.internal.ortb.model.b bVar = (com.moloco.sdk.internal.ortb.model.b) obj;
        bVar.getClass();
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        KSerializer[] kSerializerArr = com.moloco.sdk.internal.ortb.model.b.f1633h;
        boolean z = bVar.a;
        kd1 kd1Var = bVar.g;
        dpa dpaVar = bVar.f;
        kl1VarB.n(j18Var, 0, z);
        hpa hpaVar = hpa.a;
        kl1VarB.e(j18Var, 1, hpaVar, new dpa(bVar.b));
        kl1VarB.e(j18Var, 2, kSerializerArr[2], bVar.c);
        kl1VarB.e(j18Var, 3, kSerializerArr[3], bVar.d);
        g0 g0Var = g0.a;
        kl1VarB.e(j18Var, 4, g0Var, new kd1(bVar.e));
        if (kl1VarB.z(j18Var) || dpaVar != null) {
            kl1VarB.h(j18Var, 5, hpaVar, dpaVar);
        }
        if (kl1VarB.z(j18Var) || kd1Var != null) {
            kl1VarB.h(j18Var, 6, g0Var, kd1Var);
        }
        kl1VarB.c(j18Var);
    }
}
