package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.content.Context;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.c;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.fullscreen.FullscreenWebviewActivity;
import defpackage.abc;
import defpackage.b46;
import defpackage.cv9;
import defpackage.ow2;
import defpackage.oz;
import defpackage.pa2;
import defpackage.uq1;
import java.lang.ref.WeakReference;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class m implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.q {
    public final Context a;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b b;
    public final com.moloco.sdk.acm.recorder.b c;
    public final uq1 d;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.d e;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.b f;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.j g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f1728h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.f f1729i;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.a j;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j k;
    public final kotlinx.coroutines.flow.f0 l;
    public final Lazy m;
    public final kotlinx.coroutines.flow.f0 n;

    public m(Context context, String str, com.moloco.sdk.internal.services.x xVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b bVar, p0 p0Var, com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.f fVar, com.moloco.sdk.acm.recorder.b bVar2, boolean z, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.a aVar) {
        str.getClass();
        fVar.getClass();
        bVar2.getClass();
        this.a = context;
        this.b = bVar;
        this.c = bVar2;
        pa2 pa2Var = ow2.a;
        uq1 uq1VarB = abc.b(b46.a);
        this.d = uq1VarB;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.d dVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.d(uq1VarB);
        this.e = dVar;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.i iVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.i(uq1VarB);
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.b bVar3 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.b(xVar, uq1VarB);
        this.f = bVar3;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.h hVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.h(uq1VarB);
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.j jVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.j(uq1VarB);
        this.g = jVar;
        c cVar = new c(uq1VarB);
        this.f1728h = cVar;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.f fVar2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.f(uq1VarB);
        this.f1729i = fVar2;
        this.j = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.a(context, str, oz.Q(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a[]{dVar, bVar3, iVar, new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.a(bVar2), new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.a(p0Var), new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.e(fVar), hVar, jVar, cVar, fVar2}), bVar3, iVar, hVar, bVar2, z, aVar);
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j jVarA = g0.a(str);
        MolocoLogger.debug$default(MolocoLogger.INSTANCE, "TemplateFullscreenAd", "Template ad resolved creativeType: " + jVarA, false, 4, null);
        this.k = jVarA;
        Boolean bool = Boolean.FALSE;
        this.l = abc.d(bool);
        this.m = kotlin.a.b(new com.moloco.sdk.acm.services.d(this, 11));
        this.n = abc.d(bool);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h
    public final void a(long j, g gVar) {
        this.j.a(j, gVar);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p
    public final void destroy() {
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "TemplateFullscreenAd", "destroy called", null, false, 12, null);
        this.j.destroy();
        WeakReference weakReference = FullscreenWebviewActivity.y;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0.h();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.o
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j getCreativeType() {
        return this.k;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h
    public final cv9 isLoaded() {
        return this.j.f1751i.e;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.q
    public final cv9 k() {
        return this.n;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f
    public final cv9 l() {
        return (cv9) this.m.getValue();
    }
}
