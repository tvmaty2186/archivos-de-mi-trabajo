package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec;

import android.content.Context;
import com.moloco.sdk.internal.publisher.nativead.f;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.h0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.n0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.o0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.l;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.h;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.w;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.i;
import defpackage.abc;
import defpackage.b46;
import defpackage.cd1;
import defpackage.cv9;
import defpackage.e94;
import defpackage.gn8;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.uq1;
import defpackage.wj1;
import kotlinx.coroutines.flow.b0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a implements c, p {
    public final h0 a;
    public final l b;
    public final uq1 c;
    public final wj1 d;
    public final f e;
    public final b0 f;
    public final b0 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f1861h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final n0 f1862i;
    public final w j;

    public a(h0 h0Var, h hVar, int i2, Context context, i iVar, o0 o0Var, l lVar) {
        h0Var.getClass();
        context.getClass();
        iVar.getClass();
        o0Var.getClass();
        this.a = h0Var;
        this.b = lVar;
        pa2 pa2Var = ow2.a;
        uq1 uq1VarB = abc.b(b46.a);
        this.c = uq1VarB;
        this.d = new wj1(i2, uq1VarB);
        this.e = new f(iVar, cd1.j(h0Var.c), cd1.j(h0Var.d), cd1.j(h0Var.e));
        b0 b0VarD = e94.d(0, 0, null, 7);
        this.f = b0VarD;
        this.g = b0VarD;
        this.f1861h = h0Var.a;
        this.f1862i = new n0(h0Var.f, h0Var.g, h0Var.f1723h, h0Var.f1724i);
        this.j = new w(hVar != null ? hVar.a : null, hVar != null ? Integer.valueOf(hVar.b) : null, hVar != null ? Integer.valueOf(hVar.c) : null, hVar != null ? hVar.d : null, uq1VarB, context, iVar, o0Var, null, null);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p
    public final void destroy() {
        abc.m(this.c, null);
        this.j.destroy();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.g
    public final cv9 l() {
        return (gn8) this.d.d;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.h
    public final void reset() {
        this.d.reset();
    }
}
