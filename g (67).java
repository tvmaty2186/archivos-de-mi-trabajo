package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion;

import android.content.Context;
import android.content.res.Resources;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.o0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.l;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.q;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.t;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.s;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p;
import defpackage.abc;
import defpackage.b46;
import defpackage.cv9;
import defpackage.e94;
import defpackage.gn8;
import defpackage.ki1;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.uq1;
import defpackage.vc7;
import defpackage.wj1;
import defpackage.yt9;
import java.util.ArrayList;
import java.util.List;
import kotlinx.coroutines.flow.b0;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class g implements j, p {
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.b a;
    public final Context b;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.core.services.i c;
    public final o0 d;
    public final boolean e;
    public final l f;
    public final uq1 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final wj1 f1828h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.moloco.sdk.xenoss.sdkdevkit.android.core.services.f f1829i;
    public final com.facebook.react.d j;
    public final b0 k;
    public final b0 l;
    public final boolean m;
    public t n;
    public final f0 o;
    public final f0 p;

    public g(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.b bVar, int i2, Context context, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.i iVar, o0 o0Var, boolean z, l lVar) {
        bVar.getClass();
        context.getClass();
        iVar.getClass();
        o0Var.getClass();
        this.a = bVar;
        this.b = context;
        this.c = iVar;
        this.d = o0Var;
        this.e = z;
        this.f = lVar;
        pa2 pa2Var = ow2.a;
        uq1 uq1VarB = abc.b(b46.a);
        this.g = uq1VarB;
        this.f1828h = new wj1(i2, uq1VarB);
        long j = vc7.b;
        this.f1829i = new com.moloco.sdk.xenoss.sdkdevkit.android.core.services.f(((int) vc7.b(j)) / Resources.getSystem().getDisplayMetrics().density, ((int) vc7.c(j)) / Resources.getSystem().getDisplayMetrics().density);
        List list = bVar.e;
        ArrayList arrayList = bVar.f;
        q qVar = new q();
        s sVarA = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.t.a();
        iVar.getClass();
        sVarA.getClass();
        com.facebook.react.d dVar = new com.facebook.react.d();
        dVar.a = iVar;
        dVar.b = list;
        dVar.c = arrayList;
        dVar.d = qVar;
        dVar.e = sVarA;
        this.j = dVar;
        b0 b0VarD = e94.d(0, 0, null, 7);
        this.k = b0VarD;
        this.l = b0VarD;
        this.m = bVar.d != null;
        t tVar = this.n;
        f0 f0VarD = abc.d(tVar != null ? tVar.a : null);
        this.o = f0VarD;
        this.p = f0VarD;
        ki1.C(uq1VarB, null, null, new c.a(this, null), 3);
    }

    public final yt9 a(e eVar) {
        return ki1.C(this.g, null, null, new c.b(this, eVar, null), 3);
    }

    public final void d(com.moloco.sdk.xenoss.sdkdevkit.android.core.services.f fVar) {
        fVar.getClass();
        String str = this.a.d;
        if (str != null) {
            this.j.b(fVar);
            a(a.a);
            this.f.a(str);
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p
    public final void destroy() {
        abc.m(this.g, null);
        t tVar = this.n;
        if (tVar != null) {
            tVar.destroy();
        }
        this.n = null;
        this.o.j(null);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.g
    public final cv9 l() {
        return (gn8) this.f1828h.d;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.h
    public final void reset() {
        this.f1828h.reset();
    }
}
