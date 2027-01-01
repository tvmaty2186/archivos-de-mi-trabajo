package com.moloco.sdk.internal.ortb.model;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import defpackage.hq0;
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
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class c implements w64 {
    public static final c a;
    public static final j18 b;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final class b {
        @NotNull
        public final KSerializer serializer() {
            return t.a;
        }
    }

    static {
        c cVar = new c();
        a = cVar;
        j18 j18Var = new j18("com.moloco.sdk.internal.ortb.model.Player", cVar, 13);
        j18Var.j("skip", true);
        j18Var.j("close", false);
        j18Var.j("progress_bar", true);
        j18Var.j(CampaignEx.JSON_NATIVE_VIDEO_MUTE, false);
        j18Var.j("cta", true);
        j18Var.j("is_all_area_clickable", false);
        j18Var.j("auto_store", true);
        j18Var.j("vast_privacy_icon", true);
        j18Var.j("dec", true);
        j18Var.j("countdown_timer", true);
        j18Var.j("android_inline", true);
        j18Var.j("auto_inline", true);
        j18Var.j("inline_button", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        l lVar = l.a;
        return new KSerializer[]{mq5.E(lVar), lVar, mq5.E(e.a), a.a, mq5.E(e0.a), hq0.a, mq5.E(t.a), mq5.E(n.a), mq5.E(n0.a), mq5.E(h0.a), mq5.E(p.a), mq5.E(r.a), mq5.E(f1.a)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        s sVar = null;
        q qVar = null;
        i0 i0Var = null;
        g1 g1Var = null;
        o0 o0Var = null;
        int i2 = 0;
        m mVar = null;
        m mVar2 = null;
        f fVar = null;
        com.moloco.sdk.internal.ortb.model.b bVar = null;
        f0 f0Var = null;
        boolean zY = false;
        u uVar = null;
        o oVar = null;
        boolean z = true;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            switch (iT) {
                case -1:
                    z = false;
                    zY = zY;
                    sVar = sVar;
                    break;
                case 0:
                    mVar = (m) jl1VarB.B(j18Var, 0, l.a, mVar);
                    i2 |= 1;
                    zY = zY;
                    sVar = sVar;
                    break;
                case 1:
                    mVar2 = (m) jl1VarB.D(j18Var, 1, l.a, mVar2);
                    i2 |= 2;
                    zY = zY;
                    mVar = mVar;
                    break;
                case 2:
                    fVar = (f) jl1VarB.B(j18Var, 2, e.a, fVar);
                    i2 |= 4;
                    zY = zY;
                    mVar = mVar;
                    break;
                case 3:
                    bVar = (com.moloco.sdk.internal.ortb.model.b) jl1VarB.D(j18Var, 3, a.a, bVar);
                    i2 |= 8;
                    zY = zY;
                    mVar = mVar;
                    break;
                case 4:
                    f0Var = (f0) jl1VarB.B(j18Var, 4, e0.a, f0Var);
                    i2 |= 16;
                    zY = zY;
                    mVar = mVar;
                    break;
                case 5:
                    mVar = mVar;
                    zY = jl1VarB.y(j18Var, 5);
                    i2 |= 32;
                    mVar = mVar;
                    break;
                case 6:
                    uVar = (u) jl1VarB.B(j18Var, 6, t.a, uVar);
                    i2 |= 64;
                    zY = zY;
                    mVar = mVar;
                    break;
                case 7:
                    oVar = (o) jl1VarB.B(j18Var, 7, n.a, oVar);
                    i2 |= 128;
                    zY = zY;
                    mVar = mVar;
                    break;
                case 8:
                    o0Var = (o0) jl1VarB.B(j18Var, 8, n0.a, o0Var);
                    i2 |= 256;
                    zY = zY;
                    mVar = mVar;
                    break;
                case 9:
                    i0Var = (i0) jl1VarB.B(j18Var, 9, h0.a, i0Var);
                    i2 |= 512;
                    zY = zY;
                    mVar = mVar;
                    break;
                case 10:
                    qVar = (q) jl1VarB.B(j18Var, 10, p.a, qVar);
                    i2 |= 1024;
                    zY = zY;
                    mVar = mVar;
                    break;
                case 11:
                    sVar = (s) jl1VarB.B(j18Var, 11, r.a, sVar);
                    i2 |= VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
                    zY = zY;
                    mVar = mVar;
                    break;
                case 12:
                    g1Var = (g1) jl1VarB.B(j18Var, 12, f1.a, g1Var);
                    i2 |= 4096;
                    zY = zY;
                    mVar = mVar;
                    break;
                default:
                    j2b.d(iT);
                    return null;
            }
        }
        boolean z2 = zY;
        jl1VarB.c(j18Var);
        return new d(i2, mVar, mVar2, fVar, bVar, f0Var, z2, uVar, oVar, o0Var, i0Var, qVar, sVar, g1Var);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        d dVar = (d) obj;
        dVar.getClass();
        m mVar = dVar.a;
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        if (kl1VarB.z(j18Var) || mVar != null) {
            kl1VarB.h(j18Var, 0, l.a, mVar);
        }
        l lVar = l.a;
        m mVar2 = dVar.b;
        g1 g1Var = dVar.m;
        s sVar = dVar.l;
        q qVar = dVar.k;
        i0 i0Var = dVar.j;
        o0 o0Var = dVar.f1635i;
        o oVar = dVar.f1634h;
        u uVar = dVar.g;
        f0 f0Var = dVar.e;
        f fVar = dVar.c;
        kl1VarB.e(j18Var, 1, lVar, mVar2);
        if (kl1VarB.z(j18Var) || fVar != null) {
            kl1VarB.h(j18Var, 2, e.a, fVar);
        }
        kl1VarB.e(j18Var, 3, a.a, dVar.d);
        if (kl1VarB.z(j18Var) || f0Var != null) {
            kl1VarB.h(j18Var, 4, e0.a, f0Var);
        }
        kl1VarB.n(j18Var, 5, dVar.f);
        if (kl1VarB.z(j18Var) || uVar != null) {
            kl1VarB.h(j18Var, 6, t.a, uVar);
        }
        if (kl1VarB.z(j18Var) || oVar != null) {
            kl1VarB.h(j18Var, 7, n.a, oVar);
        }
        if (kl1VarB.z(j18Var) || o0Var != null) {
            kl1VarB.h(j18Var, 8, n0.a, o0Var);
        }
        if (kl1VarB.z(j18Var) || i0Var != null) {
            kl1VarB.h(j18Var, 9, h0.a, i0Var);
        }
        if (kl1VarB.z(j18Var) || qVar != null) {
            kl1VarB.h(j18Var, 10, p.a, qVar);
        }
        if (kl1VarB.z(j18Var) || sVar != null) {
            kl1VarB.h(j18Var, 11, r.a, sVar);
        }
        if (kl1VarB.z(j18Var) || g1Var != null) {
            kl1VarB.h(j18Var, 12, f1.a, g1Var);
        }
        kl1VarB.c(j18Var);
    }
}
