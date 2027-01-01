package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v;
import defpackage.as6;
import defpackage.h44;
import defpackage.yz2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class c implements Function1 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ h44 b;
    public final /* synthetic */ WebView c;
    public final /* synthetic */ int d;
    public final /* synthetic */ as6 e;
    public final /* synthetic */ Function1 f;
    public final /* synthetic */ v g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Function0 f1882h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Function0 f1883i;

    public /* synthetic */ c(h44 h44Var, WebView webView, int i2, as6 as6Var, Function1 function1, v vVar, Function0 function0, Function0 function2) {
        this.b = h44Var;
        this.c = webView;
        this.d = i2;
        this.e = as6Var;
        this.f = function1;
        this.g = vVar;
        this.f1882h = function0;
        this.f1883i = function2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        Function0 function0 = this.f1883i;
        int i3 = this.d;
        switch (i2) {
            case 0:
                Context context = (Context) obj;
                context.getClass();
                Integer numValueOf = Integer.valueOf(i3);
                as6 as6Var = this.e;
                return (View) this.b.invoke(context, this.c, numValueOf, as6Var, this.f, new d(as6Var, function0, 2), this.f1882h, this.g, new yz2(12.0f), Boolean.FALSE);
            default:
                Context context2 = (Context) obj;
                context2.getClass();
                Integer numValueOf2 = Integer.valueOf(i3);
                as6 as6Var2 = this.e;
                return (View) this.b.invoke(context2, this.c, numValueOf2, as6Var2, this.f, new d(as6Var2, this.f1882h, 3), new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.h(3, function0), this.g, new yz2(12.0f), Boolean.TRUE);
        }
    }

    public /* synthetic */ c(h44 h44Var, WebView webView, int i2, as6 as6Var, Function1 function1, Function0 function0, v vVar, Function0 function2) {
        this.b = h44Var;
        this.c = webView;
        this.d = i2;
        this.e = as6Var;
        this.f = function1;
        this.f1882h = function0;
        this.g = vVar;
        this.f1883i = function2;
    }
}
