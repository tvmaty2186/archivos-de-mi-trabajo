package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.content.Context;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g;
import defpackage.abc;
import defpackage.b46;
import defpackage.cv9;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.uq1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class p implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.q {
    public final Context a;
    public final com.moloco.sdk.internal.ortb.model.z b;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b c;
    public final com.moloco.sdk.acm.recorder.b d;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j e;
    public final uq1 f;
    public final n g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kotlinx.coroutines.flow.f0 f1746h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final kotlinx.coroutines.flow.f0 f1747i;
    public final kotlinx.coroutines.flow.f0 j;
    public final kotlinx.coroutines.flow.f0 k;

    public p(Context context, com.moloco.sdk.internal.ortb.model.z zVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.m mVar, l0 l0Var, boolean z, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b bVar, com.moloco.sdk.acm.recorder.b bVar2) {
        bVar2.getClass();
        this.a = context;
        this.b = zVar;
        this.c = bVar;
        this.d = bVar2;
        this.e = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.VAST;
        pa2 pa2Var = ow2.a;
        uq1 uq1VarB = abc.b(b46.a);
        this.f = uq1VarB;
        this.g = new n(zVar, uq1VarB, mVar, l0Var, z, bVar2);
        Boolean bool = Boolean.FALSE;
        kotlinx.coroutines.flow.f0 f0VarD = abc.d(bool);
        this.f1746h = f0VarD;
        this.f1747i = f0VarD;
        kotlinx.coroutines.flow.f0 f0VarD2 = abc.d(bool);
        this.j = f0VarD2;
        this.k = f0VarD2;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h
    public final void a(long j, g gVar) {
        this.g.a(j, gVar);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p
    public final void destroy() {
        abc.m(this.f, null);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.o
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j getCreativeType() {
        return this.e;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h
    public final cv9 isLoaded() {
        return this.g.f1745i;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.q
    public final cv9 k() {
        return this.k;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f
    public final cv9 l() {
        return this.f1747i;
    }
}
