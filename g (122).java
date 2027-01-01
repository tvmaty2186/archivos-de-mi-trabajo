package com.vungle.ads.internal.platform;

import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.vungle.ads.internal.model.f0;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import defpackage.ap1;
import defpackage.px8;
import defpackage.y02;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class g {
    /* JADX WARN: Code duplicated, block: B:22:0x0059 A[PHI: r2
      0x0059: PHI (r2v2 int) = (r2v1 int), (r2v0 int) binds: [B:26:0x0063, B:21:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    public static void a(WebView webView, f0 f0Var) {
        Boolean boolB;
        Boolean boolA;
        webView.getClass();
        WebSettings settings = webView.getSettings();
        settings.getClass();
        int i2 = 0;
        settings.setBuiltInZoomControls(false);
        int i3 = 1;
        settings.setJavaScriptEnabled(true);
        settings.setLoadWithOverviewMode(true);
        settings.setSaveFormData(true);
        settings.setUseWideViewPort(false);
        settings.setAllowFileAccess(true);
        settings.setAllowFileAccessFromFileURLs((f0Var == null || (boolA = f0Var.a()) == null) ? false : boolA.booleanValue());
        settings.setAllowUniversalAccessFromFileURLs((f0Var == null || (boolB = f0Var.b()) == null) ? false : boolB.booleanValue());
        webView.setVisibility(4);
        settings.setMediaPlaybackRequiresUserGesture(false);
        Integer numC = f0Var != null ? f0Var.c() : null;
        if (numC != null && numC.intValue() == 1) {
            i2 = i3;
        } else if (numC != null) {
            i3 = 2;
            if (numC.intValue() == 2) {
                i2 = i3;
            }
        }
        webView.setLayerType(i2, null);
    }

    public static void a(Context context, ap1 ap1Var) {
        Object objH;
        context.getClass();
        ap1Var.getClass();
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(WebSettings.getDefaultUserAgent(context));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        if (Result.m813isSuccessimpl(objH)) {
            ap1Var.accept((String) objH);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl != null) {
            boolean z = u.a;
            t.a("WebViewUtil", "Failed to get user agent", thM809exceptionOrNullimpl);
            ap1Var.accept(null);
        }
    }
}
