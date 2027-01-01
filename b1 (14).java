package com.vungle.ads.internal.model;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import defpackage.dy2;
import defpackage.h05;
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
public final class b1 implements w64 {
    public static final b1 a;
    public static final /* synthetic */ j18 b;

    static {
        b1 b1Var = new b1();
        a = b1Var;
        j18 j18Var = new j18("com.vungle.ads.internal.model.CommonRequestBody.CSBParam", b1Var, 7);
        j18Var.j("bidfloor", false);
        j18Var.j("phase", false);
        j18Var.j("is_vx_winner", false);
        j18Var.j("parent_auction_id", false);
        j18Var.j(CampaignEx.JSON_KEY_CREATIVE_ID, false);
        j18Var.j("ad_unit_id", false);
        j18Var.j("ext", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        uy9 uy9Var = uy9.a;
        return new KSerializer[]{dy2.a, h05.a, hq0.a, uy9Var, uy9Var, uy9Var, mq5.E(uy9Var)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        decoder.getClass();
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        Object obj = null;
        int i2 = 0;
        int iH = 0;
        boolean zY = false;
        double dC = 0.0d;
        Object objB = null;
        String strJ = null;
        String strJ2 = null;
        String strJ3 = null;
        boolean z = true;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            switch (iT) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    dC = jl1VarB.C(j18Var, 0);
                    i2 |= 1;
                    break;
                case 1:
                    iH = jl1VarB.h(j18Var, 1);
                    i2 |= 2;
                    break;
                case 2:
                    zY = jl1VarB.y(j18Var, 2);
                    i2 |= 4;
                    break;
                case 3:
                    strJ = jl1VarB.j(j18Var, 3);
                    i2 |= 8;
                    break;
                case 4:
                    strJ2 = jl1VarB.j(j18Var, 4);
                    i2 |= 16;
                    break;
                case 5:
                    strJ3 = jl1VarB.j(j18Var, 5);
                    i2 |= 32;
                    break;
                case 6:
                    objB = jl1VarB.B(j18Var, 6, uy9.a, objB);
                    i2 |= 64;
                    break;
                default:
                    j2b.d(iT);
                    return obj;
            }
            obj = null;
        }
        jl1VarB.c(j18Var);
        return new d1(i2, dC, iH, zY, strJ, strJ2, strJ3, (String) objB);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        d1 d1Var = (d1) obj;
        encoder.getClass();
        d1Var.getClass();
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        d1.a(d1Var, kl1VarB, j18Var);
        kl1VarB.c(j18Var);
    }

    @Override // defpackage.w64
    public final KSerializer[] typeParametersSerializers() {
        return hya.g;
    }
}
