package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.content.Context;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidActivity;
import defpackage.abc;
import defpackage.b46;
import defpackage.cv9;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.uq1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class e implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.q {
    public final Context a;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b b;
    public final t0 c;
    public final q0 d;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.m e;
    public final String f;
    public final com.moloco.sdk.acm.recorder.b g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j f1714h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final uq1 f1715i;
    public g j;
    public com.moloco.sdk.internal.publisher.g0 k;
    public boolean l;
    public final kotlinx.coroutines.flow.f0 m;
    public final kotlinx.coroutines.flow.f0 n;
    public final kotlinx.coroutines.flow.f0 o;
    public final kotlinx.coroutines.flow.f0 p;

    public e(Context context, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b bVar, t0 t0Var, q0 q0Var, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.m mVar, String str, com.moloco.sdk.acm.recorder.b bVar2) {
        kotlinx.coroutines.flow.b0 b0Var = MraidActivity.D;
        bVar2.getClass();
        this.a = context;
        this.b = bVar;
        this.c = t0Var;
        this.d = q0Var;
        this.e = mVar;
        this.f = str;
        this.g = bVar2;
        this.f1714h = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.MRAID;
        pa2 pa2Var = ow2.a;
        this.f1715i = abc.b(b46.a);
        Boolean bool = Boolean.FALSE;
        kotlinx.coroutines.flow.f0 f0VarD = abc.d(bool);
        this.m = f0VarD;
        this.n = f0VarD;
        kotlinx.coroutines.flow.f0 f0VarD2 = abc.d(bool);
        this.o = f0VarD2;
        this.p = f0VarD2;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h
    public final void a(long j, g gVar) {
        this.j = gVar;
        this.d.e = new A$a(this);
        this.c.a(j, gVar);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p
    public final void destroy() {
        abc.m(this.f1715i, null);
        this.d.destroy();
        Boolean bool = Boolean.FALSE;
        kotlinx.coroutines.flow.f0 f0Var = this.m;
        f0Var.getClass();
        f0Var.k(null, bool);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.o
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j getCreativeType() {
        return this.f1714h;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h
    public final cv9 isLoaded() {
        return this.c.f;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.q
    public final cv9 k() {
        return this.p;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f
    public final cv9 l() {
        return this.n;
    }
}
