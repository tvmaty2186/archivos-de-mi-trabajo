package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.content.Context;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.service_locator.g;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidActivity;
import defpackage.abc;
import defpackage.apa;
import defpackage.b46;
import defpackage.bs3;
import defpackage.cv9;
import defpackage.dpa;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.uq1;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c0 implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.q {
    public final Context a;
    public final com.moloco.sdk.internal.services.events.a b;
    public final com.moloco.sdk.internal.ortb.model.z c;
    public final p0 d;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b e;
    public final com.moloco.sdk.acm.recorder.b f;
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final uq1 f1712h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p f1713i;
    public e j;
    public j k;
    public final com.facebook.l l;
    public final kotlinx.coroutines.flow.f0 m;
    public final kotlinx.coroutines.flow.f0 n;
    public final kotlinx.coroutines.flow.f0 o;
    public final kotlinx.coroutines.flow.f0 p;
    public final kotlinx.coroutines.flow.f0 q;
    public final kotlinx.coroutines.flow.f0 r;

    public c0(Context context, com.moloco.sdk.internal.services.events.a aVar, com.moloco.sdk.internal.ortb.model.z zVar, p0 p0Var, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b bVar, com.moloco.sdk.acm.recorder.b bVar2) {
        bVar2.getClass();
        this.a = context;
        this.b = aVar;
        this.c = zVar;
        this.d = p0Var;
        this.e = bVar;
        this.f = bVar2;
        this.g = null;
        pa2 pa2Var = ow2.a;
        this.f1712h = abc.b(b46.a);
        this.l = new com.facebook.l(20);
        Boolean bool = Boolean.FALSE;
        kotlinx.coroutines.flow.f0 f0VarD = abc.d(bool);
        this.m = f0VarD;
        this.n = f0VarD;
        kotlinx.coroutines.flow.f0 f0VarD2 = abc.d(bool);
        this.o = f0VarD2;
        this.p = f0VarD2;
        kotlinx.coroutines.flow.f0 f0VarD3 = abc.d(bool);
        this.q = f0VarD3;
        this.r = f0VarD3;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0061  */
    /* JADX WARN: Code duplicated, block: B:24:0x0065  */
    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    /* JADX WARN: Code duplicated, block: B:26:0x008e  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:34:0x0114  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public static final Object d(c0 c0Var, ContinuationImpl continuationImpl) throws Throwable {
        c$c c_c;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j jVar;
        com.moloco.sdk.internal.ortb.model.d dVar;
        boolean z;
        com.moloco.sdk.internal.ortb.model.b bVar;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.q qVarG;
        uq1 uq1Var;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.q qVarG2;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.q qVarG3;
        cv9 cv9VarK;
        cv9 cv9VarL;
        cv9 cv9VarIsLoaded;
        c0 c0Var2 = c0Var;
        c0Var2.getClass();
        if (continuationImpl instanceof c$c) {
            c_c = (c$c) continuationImpl;
            int i2 = c_c.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c_c.d = i2 - Integer.MIN_VALUE;
            } else {
                c_c = new c$c(c0Var2, continuationImpl);
            }
        } else {
            c_c = new c$c(c0Var2, continuationImpl);
        }
        Object objS = c_c.b;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c_c.d;
        if (i3 == 0) {
            kotlin.b.b(objS);
            jVar = c0Var2.g;
            if (jVar == null) {
                pa2 pa2Var = ow2.a;
                c$g c_g = new c$g(c0Var2, null);
                c_c.a = c0Var2;
                c_c.d = 1;
                objS = ki1.S(pa2Var, c_g, c_c);
                if (objS == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            switch (a0.a[jVar.ordinal()]) {
                case 1:
                    com.facebook.l lVar = c0Var2.l;
                    Context context = c0Var2.a;
                    com.moloco.sdk.internal.ortb.model.z zVar = c0Var2.c;
                    boolean z2 = g.b().b;
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b bVar2 = c0Var2.e;
                    com.moloco.sdk.acm.recorder.b bVar3 = c0Var2.f;
                    lVar.getClass();
                    bVar3.getClass();
                    c0Var2.f1713i = new p(context, zVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.p.b(context), com.moloco.sdk.service_locator.a.a(), g.b().b, bVar2, bVar3);
                    break;
                case 2:
                    com.facebook.l lVar2 = c0Var2.l;
                    Context context2 = c0Var2.a;
                    uq1 uq1Var2 = c0Var2.f1712h;
                    com.moloco.sdk.internal.ortb.model.z zVar2 = c0Var2.c;
                    p0 p0Var = c0Var2.d;
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b bVar4 = c0Var2.e;
                    kotlinx.coroutines.flow.f0 f0Var = c0Var2.o;
                    dVar = zVar2.d.a;
                    if (dVar != null || (bVar = dVar.d) == null) {
                        z = false;
                    } else {
                        z = bVar.a;
                    }
                    com.moloco.sdk.acm.recorder.b bVar5 = c0Var2.f;
                    lVar2.getClass();
                    uq1Var2.getClass();
                    f0Var.getClass();
                    bVar5.getClass();
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.i iVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.i(context2, uq1Var2, z);
                    q0 q0Var = new q0(context2, p0Var, iVar, f0Var, zVar2.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.r.Interstitial);
                    v.c cVar = new v.c(q0Var);
                    apa apaVar = dpa.b;
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.m mVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.m(cVar, uq1Var2, iVar.f, iVar.d);
                    t0 t0Var = new t0(uq1Var2, zVar2, com.moloco.sdk.service_locator.a.a(), new v.a(q0Var));
                    kotlinx.coroutines.flow.b0 b0Var = MraidActivity.D;
                    c0Var2.j = new e(context2, bVar4, t0Var, q0Var, mVar, zVar2.f, bVar5);
                    break;
                case 3:
                    com.facebook.l lVar3 = c0Var2.l;
                    Context context3 = c0Var2.a;
                    com.moloco.sdk.internal.services.events.a aVar = c0Var2.b;
                    String str = c0Var2.c.a;
                    p0 p0Var2 = c0Var2.d;
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b bVar6 = c0Var2.e;
                    com.moloco.sdk.acm.recorder.b bVar7 = c0Var2.f;
                    lVar3.getClass();
                    str.getClass();
                    bVar7.getClass();
                    c0Var2.k = new j(context3, aVar, str, p0Var2, bVar6, bVar7);
                    break;
                case 4:
                case 5:
                case 6:
                    MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                    c0Var2.getClass();
                    MolocoLogger.error$default(molocoLogger, "AggregatedFullscreenAd", "Template creative types should not be used with AggregatedFullscreenAd. Use TemplateFullscreenAd instead.", null, false, 12, null);
                    break;
                case 7:
                    MolocoLogger molocoLogger2 = MolocoLogger.INSTANCE;
                    c0Var2.getClass();
                    MolocoLogger.error$default(molocoLogger2, "AggregatedFullscreenAd", "Failed to resolve creative type for the ad. Please check the ad markup and ensure it follows the expected format.", null, false, 12, null);
                    break;
                default:
                    l2c.g();
                    return null;
            }
            qVarG = c0Var2.g();
            uq1Var = c0Var2.f1712h;
            if (qVarG != null && (cv9VarIsLoaded = qVarG.isLoaded()) != null) {
                kotlinx.coroutines.flow.e.o(new bs3(cv9VarIsLoaded, new c$d(c0Var2, null), 1), uq1Var);
            }
            qVarG2 = c0Var2.g();
            if (qVarG2 != null && (cv9VarL = qVarG2.l()) != null) {
                kotlinx.coroutines.flow.e.o(new bs3(cv9VarL, new c$e(c0Var2, null), 1), uq1Var);
            }
            qVarG3 = c0Var2.g();
            if (qVarG3 != null && (cv9VarK = qVarG3.k()) != null) {
                kotlinx.coroutines.flow.e.o(new bs3(cv9VarK, new c$f(c0Var2, null), 1), uq1Var);
            }
            return Unit.a;
        }
        if (i3 != 1) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        c0Var2 = (c0) c_c.a;
        kotlin.b.b(objS);
        jVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j) objS;
        switch (a0.a[jVar.ordinal()]) {
            case 1:
                com.facebook.l lVar4 = c0Var2.l;
                Context context4 = c0Var2.a;
                com.moloco.sdk.internal.ortb.model.z zVar3 = c0Var2.c;
                boolean z3 = g.b().b;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b bVar8 = c0Var2.e;
                com.moloco.sdk.acm.recorder.b bVar9 = c0Var2.f;
                lVar4.getClass();
                bVar9.getClass();
                c0Var2.f1713i = new p(context4, zVar3, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.p.b(context4), com.moloco.sdk.service_locator.a.a(), g.b().b, bVar8, bVar9);
                break;
            case 2:
                com.facebook.l lVar5 = c0Var2.l;
                Context context5 = c0Var2.a;
                uq1 uq1Var3 = c0Var2.f1712h;
                com.moloco.sdk.internal.ortb.model.z zVar4 = c0Var2.c;
                p0 p0Var3 = c0Var2.d;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b bVar10 = c0Var2.e;
                kotlinx.coroutines.flow.f0 f0Var2 = c0Var2.o;
                dVar = zVar4.d.a;
                if (dVar != null) {
                    z = false;
                } else {
                    z = false;
                }
                com.moloco.sdk.acm.recorder.b bVar11 = c0Var2.f;
                lVar5.getClass();
                uq1Var3.getClass();
                f0Var2.getClass();
                bVar11.getClass();
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.i iVar2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.i(context5, uq1Var3, z);
                q0 q0Var2 = new q0(context5, p0Var3, iVar2, f0Var2, zVar4.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.r.Interstitial);
                v.c cVar2 = new v.c(q0Var2);
                apa apaVar2 = dpa.b;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.m mVar2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.m(cVar2, uq1Var3, iVar2.f, iVar2.d);
                t0 t0Var2 = new t0(uq1Var3, zVar4, com.moloco.sdk.service_locator.a.a(), new v.a(q0Var2));
                kotlinx.coroutines.flow.b0 b0Var2 = MraidActivity.D;
                c0Var2.j = new e(context5, bVar10, t0Var2, q0Var2, mVar2, zVar4.f, bVar11);
                break;
            case 3:
                com.facebook.l lVar6 = c0Var2.l;
                Context context6 = c0Var2.a;
                com.moloco.sdk.internal.services.events.a aVar2 = c0Var2.b;
                String str2 = c0Var2.c.a;
                p0 p0Var4 = c0Var2.d;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b bVar12 = c0Var2.e;
                com.moloco.sdk.acm.recorder.b bVar13 = c0Var2.f;
                lVar6.getClass();
                str2.getClass();
                bVar13.getClass();
                c0Var2.k = new j(context6, aVar2, str2, p0Var4, bVar12, bVar13);
                break;
            case 4:
            case 5:
            case 6:
                MolocoLogger molocoLogger3 = MolocoLogger.INSTANCE;
                c0Var2.getClass();
                MolocoLogger.error$default(molocoLogger3, "AggregatedFullscreenAd", "Template creative types should not be used with AggregatedFullscreenAd. Use TemplateFullscreenAd instead.", null, false, 12, null);
                break;
            case 7:
                MolocoLogger molocoLogger4 = MolocoLogger.INSTANCE;
                c0Var2.getClass();
                MolocoLogger.error$default(molocoLogger4, "AggregatedFullscreenAd", "Failed to resolve creative type for the ad. Please check the ad markup and ensure it follows the expected format.", null, false, 12, null);
                break;
            default:
                l2c.g();
                return null;
        }
        qVarG = c0Var2.g();
        uq1Var = c0Var2.f1712h;
        if (qVarG != null) {
            kotlinx.coroutines.flow.e.o(new bs3(cv9VarIsLoaded, new c$d(c0Var2, null), 1), uq1Var);
        }
        qVarG2 = c0Var2.g();
        if (qVarG2 != null) {
            kotlinx.coroutines.flow.e.o(new bs3(cv9VarL, new c$e(c0Var2, null), 1), uq1Var);
        }
        qVarG3 = c0Var2.g();
        if (qVarG3 != null) {
            kotlinx.coroutines.flow.e.o(new bs3(cv9VarK, new c$f(c0Var2, null), 1), uq1Var);
        }
        return Unit.a;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h
    public final void a(long j, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g gVar) {
        ki1.C(this.f1712h, null, null, new c$b(this, j, gVar, null), 3);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p
    public final void destroy() {
        abc.m(this.f1712h, null);
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.q qVarG = g();
        if (qVarG != null) {
            qVarG.destroy();
        }
    }

    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.q g() {
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.q qVar = this.f1713i;
        return (qVar == null && (qVar = this.j) == null) ? this.k : qVar;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.o
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j getCreativeType() {
        return this.g;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h
    public final cv9 isLoaded() {
        return this.n;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.q
    public final cv9 k() {
        return this.r;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f
    public final cv9 l() {
        return this.p;
    }
}
