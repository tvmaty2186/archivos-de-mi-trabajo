package com.vungle.ads.internal.ui.view;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.vungle.ads.internal.model.f0;
import com.vungle.ads.internal.ui.z;
import com.vungle.ads.internal.util.a0;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import defpackage.js1;
import defpackage.px8;
import defpackage.tm;
import kotlin.Result;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class j extends RelativeLayout {
    public final String a;
    public WebView b;
    public h c;
    public f d;
    public i e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context, String str) throws InstantiationException {
        super(context);
        context.getClass();
        this.a = str;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        setLayoutParams(layoutParams);
        WebView webViewA = a0.a(context, str);
        this.b = webViewA;
        if (webViewA != null) {
            webViewA.setLayoutParams(layoutParams);
        }
        WebView webView = this.b;
        if (webView != null) {
            webView.setTag("VungleWebView");
        }
        addView(this.b, layoutParams);
        a();
        c();
    }

    public final void a(long j) {
        try {
            px8 px8Var = Result.Companion;
            ViewParent parent = getParent();
            Unit unit = null;
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(this);
                unit = Unit.a;
            }
            Result.m806constructorimpl(unit);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
        try {
            removeAllViews();
            Result.m806constructorimpl(Unit.a);
        } catch (Throwable th2) {
            px8 px8Var3 = Result.Companion;
            js1.u(th2);
        }
        if (j <= 0) {
            new g(this).run();
        } else {
            new com.vungle.ads.internal.util.o().a(new g(this), j);
        }
    }

    public final void b() {
        WebView webView = this.b;
        if (webView != null) {
            webView.onPause();
        }
    }

    public final void c() {
        WebView webView = this.b;
        if (webView != null) {
            webView.setBackgroundColor(0);
            webView.setVisibility(8);
        }
    }

    public final void d() {
        WebView webView = this.b;
        if (webView != null) {
            webView.setVisibility(0);
        }
        WebView webView2 = this.b;
        if (webView2 != null) {
            webView2.onResume();
        }
    }

    @Nullable
    public final f getCloseDelegate$vungle_ads_release() {
        return this.d;
    }

    @Nullable
    public final String getEventId() {
        return this.a;
    }

    @Nullable
    public final h getOnViewTouchListener$vungle_ads_release() {
        return this.c;
    }

    @Nullable
    public final i getOrientationDelegate$vungle_ads_release() {
        return this.e;
    }

    @Nullable
    public final String getUrl() {
        WebView webView = this.b;
        if (webView != null) {
            return webView.getUrl();
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        ViewGroup.LayoutParams layoutParams;
        super.onAttachedToWindow();
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = -1;
            layoutParams2.width = -1;
        }
        WebView webView = this.b;
        if (webView == null || (layoutParams = webView.getLayoutParams()) == null) {
            return;
        }
        layoutParams.height = -1;
        layoutParams.width = -1;
    }

    public final void setCloseDelegate(@NotNull f fVar) {
        fVar.getClass();
        this.d = fVar;
    }

    public final void setCloseDelegate$vungle_ads_release(@Nullable f fVar) {
        this.d = fVar;
    }

    public final void setOnViewTouchListener(@Nullable h hVar) {
        this.c = hVar;
    }

    public final void setOnViewTouchListener$vungle_ads_release(@Nullable h hVar) {
        this.c = hVar;
    }

    public final void setOrientation(int i2) {
        i iVar = this.e;
        if (iVar != null) {
            ((com.vungle.ads.internal.ui.j) iVar).a.setRequestedOrientation(i2);
        }
    }

    public final void setOrientationDelegate(@Nullable i iVar) {
        this.e = iVar;
    }

    public final void setOrientationDelegate$vungle_ads_release(@Nullable i iVar) {
        this.e = iVar;
    }

    public static /* synthetic */ void getCloseDelegate$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getOnViewTouchListener$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getOrientationDelegate$vungle_ads_release$annotations() {
    }

    public final void a() {
        WebView webView = this.b;
        if (webView != null) {
            webView.setOnTouchListener(new tm(this, 9));
        }
    }

    public static final boolean a(j jVar, View view, MotionEvent motionEvent) {
        jVar.getClass();
        h hVar = jVar.c;
        if (hVar != null) {
            return hVar.onTouch(motionEvent);
        }
        return false;
    }

    public final void a(z zVar, f0 f0Var) {
        zVar.getClass();
        WebView webView = this.b;
        if (webView != null) {
            com.vungle.ads.internal.platform.g.a(webView, f0Var);
            webView.setWebViewClient(zVar);
        }
    }

    public final void a(String str) {
        str.getClass();
        boolean z = u.a;
        t.a("MRAIDAdWidget", "loadUrl: " + str);
        WebView webView = this.b;
        if (webView != null) {
            webView.loadUrl(str);
        }
    }
}
