package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.content.Context;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g;
import defpackage.abc;
import defpackage.b46;
import defpackage.cv9;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.uq1;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class j implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.q {
    public final Context a;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b b;
    public final com.moloco.sdk.acm.recorder.b c;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j d;
    public final uq1 e;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.a f;
    public final i g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kotlinx.coroutines.flow.f0 f1726h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f1727i;
    public final kotlinx.coroutines.flow.f0 j;

    public j(Context context, com.moloco.sdk.internal.services.events.a aVar, String str, p0 p0Var, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b bVar, com.moloco.sdk.acm.recorder.b bVar2) {
        str.getClass();
        bVar2.getClass();
        this.a = context;
        this.b = bVar;
        this.c = bVar2;
        this.d = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.STATIC;
        pa2 pa2Var = ow2.a;
        uq1 uq1VarB = abc.b(b46.a);
        this.e = uq1VarB;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.a aVar2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.a(context, new com.moloco.sdk.internal.services.x(p0Var, aVar), new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.q(), false, 50);
        this.f = aVar2;
        this.g = new i(str, uq1VarB, aVar2, null, 24);
        Boolean bool = Boolean.FALSE;
        this.f1726h = abc.d(bool);
        this.f1727i = kotlin.a.b(new com.moloco.sdk.acm.services.d(this, 9));
        this.j = abc.d(bool);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h
    public final void a(long j, g gVar) {
        this.g.a(j, gVar);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p
    public final void destroy() {
        abc.m(this.e, null);
        this.f.destroy();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.o
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j getCreativeType() {
        return this.d;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h
    public final cv9 isLoaded() {
        return this.g.f1725h;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.q
    public final cv9 k() {
        return this.j;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f
    public final cv9 l() {
        return (cv9) this.f1727i.getValue();
    }
}
