package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.webkit.WebView;
import defpackage.abc;
import defpackage.b46;
import defpackage.g90;
import defpackage.ki1;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.uq1;
import defpackage.yt9;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c0 implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p {
    public final View a;
    public final uq1 b;
    public yt9 c;
    public final a0 d;
    public final f0 e;
    public final f0 f;
    public final g90 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f0 f1736h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f0 f1737i;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.view.View$OnLayoutChangeListener, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.a0] */
    public c0(WebView webView, Context context, uq1 uq1Var) {
        webView.getClass();
        context.getClass();
        this.a = webView;
        pa2 pa2Var = ow2.a;
        this.b = abc.G(uq1Var, b46.a);
        ?? r4 = new View.OnLayoutChangeListener() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.a0
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                c0 c0Var = this.a;
                yt9 yt9Var = c0Var.c;
                if (yt9Var != null) {
                    yt9Var.h(null);
                }
                c0Var.c = ki1.C(c0Var.b, null, null, new u.b(c0Var, i2, i3, i4, i5, null), 3);
            }
        };
        this.d = r4;
        webView.addOnLayoutChangeListener(r4);
        f0 f0VarD = abc.d(Boolean.FALSE);
        this.e = f0VarD;
        this.f = f0VarD;
        context.getClass();
        g90 g90Var = new g90();
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        g90Var.a = applicationContext;
        g90Var.b = new Rect();
        g90Var.c = new Rect();
        g90Var.d = new Rect();
        g90Var.e = new Rect();
        g90Var.f = new Rect();
        g90Var.g = new Rect();
        g90Var.f2840h = new Rect();
        g90Var.f2841i = new Rect();
        this.g = g90Var;
        f0 f0VarD2 = abc.d(new b0(g90Var));
        this.f1736h = f0VarD2;
        this.f1737i = f0VarD2;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p
    public final void destroy() {
        yt9 yt9Var = this.c;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.a.removeOnLayoutChangeListener(this.d);
    }
}
