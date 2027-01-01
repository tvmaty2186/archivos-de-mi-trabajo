package com.vungle.ads.internal.signals;

import com.bykv.vk.openvk.preload.falconx.statistic.StatisticData;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.vungle.ads.internal.model.q3;
import defpackage.h05;
import defpackage.hya;
import defpackage.j18;
import defpackage.j2b;
import defpackage.jl1;
import defpackage.kl1;
import defpackage.ly;
import defpackage.uy9;
import defpackage.v06;
import defpackage.w64;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a implements w64 {
    public static final a a;
    public static final /* synthetic */ j18 b;

    static {
        a aVar = new a();
        a = aVar;
        j18 j18Var = new j18("com.vungle.ads.internal.signals.SessionData", aVar, 12);
        j18Var.j("103", false);
        j18Var.j(StatisticData.ERROR_CODE_IO_ERROR, true);
        j18Var.j(StatisticData.ERROR_CODE_NOT_FOUND, true);
        j18Var.j("106", true);
        j18Var.j("102", true);
        j18Var.j("104", true);
        j18Var.j("105", true);
        j18Var.j("112", true);
        j18Var.j("113", true);
        j18Var.j("114", true);
        j18Var.j("115", true);
        j18Var.j("116", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        ly lyVar = new ly(k.a, 0);
        ly lyVar2 = new ly(q3.a, 0);
        h05 h05Var = h05.a;
        v06 v06Var = v06.a;
        return new KSerializer[]{h05Var, uy9.a, v06Var, lyVar, v06Var, h05Var, lyVar2, h05Var, h05Var, h05Var, h05Var, h05Var};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        decoder.getClass();
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        Object obj = null;
        int i2 = 0;
        int iH = 0;
        int iH2 = 0;
        int iH3 = 0;
        int iH4 = 0;
        int iH5 = 0;
        int iH6 = 0;
        int iH7 = 0;
        Object objD = null;
        String strJ = null;
        long jF = 0;
        long jF2 = 0;
        boolean z = true;
        Object objD2 = null;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            switch (iT) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    iH = jl1VarB.h(j18Var, 0);
                    i2 |= 1;
                    break;
                case 1:
                    strJ = jl1VarB.j(j18Var, 1);
                    i2 |= 2;
                    break;
                case 2:
                    jF = jl1VarB.f(j18Var, 2);
                    i2 |= 4;
                    break;
                case 3:
                    objD = jl1VarB.D(j18Var, 3, new ly(k.a, 0), objD);
                    i2 |= 8;
                    break;
                case 4:
                    jF2 = jl1VarB.f(j18Var, 4);
                    i2 |= 16;
                    break;
                case 5:
                    iH2 = jl1VarB.h(j18Var, 5);
                    i2 |= 32;
                    break;
                case 6:
                    objD2 = jl1VarB.D(j18Var, 6, new ly(q3.a, 0), objD2);
                    i2 |= 64;
                    break;
                case 7:
                    iH3 = jl1VarB.h(j18Var, 7);
                    i2 |= 128;
                    continue;
                case 8:
                    iH4 = jl1VarB.h(j18Var, 8);
                    i2 |= 256;
                    continue;
                case 9:
                    iH5 = jl1VarB.h(j18Var, 9);
                    i2 |= 512;
                    continue;
                case 10:
                    iH6 = jl1VarB.h(j18Var, 10);
                    i2 |= 1024;
                    continue;
                case 11:
                    iH7 = jl1VarB.h(j18Var, 11);
                    i2 |= VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
                    continue;
                default:
                    j2b.d(iT);
                    return obj;
            }
            obj = null;
        }
        jl1VarB.c(j18Var);
        return new c(i2, iH, strJ, jF, (List) objD, jF2, iH2, (List) objD2, iH3, iH4, iH5, iH6, iH7);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        c cVar = (c) obj;
        encoder.getClass();
        cVar.getClass();
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        c.a(cVar, kl1VarB, j18Var);
        kl1VarB.c(j18Var);
    }

    @Override // defpackage.w64
    public final KSerializer[] typeParametersSerializers() {
        return hya.g;
    }
}
