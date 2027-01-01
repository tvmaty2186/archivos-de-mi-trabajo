package com.bytedance.sdk.component.jw;

import android.annotation.SuppressLint;
import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.htf;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ul {
    private final WeakReference<Context> ycx;
    private boolean zb = true;
    private final boolean sya = true;
    private final boolean dj = true;
    private final boolean lud = false;
    private final boolean lt = true;
    private boolean ul = true;

    private ul(Context context) {
        this.ycx = new WeakReference<>(context);
    }

    public static void zb(WebView webView) {
        if (webView == null) {
            return;
        }
        try {
            webView.removeJavascriptInterface("searchBoxJavaBridge_");
            webView.removeJavascriptInterface("accessibility");
            webView.removeJavascriptInterface("accessibilityTraversal");
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGPbNOUQ9lanw==", "SesgmhW5Q8aWS8RenhiwPHLgOZARumjEhVnkXIoU", 139);
            htf.sya(th.toString(), new Object[0]);
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public void ycx(WebView webView) {
        if (webView == null || this.ycx.get() == null) {
            return;
        }
        zb(webView);
        WebSettings settings = webView.getSettings();
        if (settings == null) {
            return;
        }
        ycx(settings);
        try {
            settings.setJavaScriptEnabled(true);
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGPbNOUQ9lanw==", "Wv49mRo=", 97);
            htf.sya("SSWebSettings", e.getMessage());
        }
        try {
            if (this.zb) {
                settings.setSupportZoom(true);
                settings.setBuiltInZoomControls(true);
            } else {
                settings.setSupportZoom(false);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGPbNOUQ9lanw==", "Wv49mRo=", 107);
            htf.sya("SSWebSettings", th.getMessage());
        }
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setBlockNetworkImage(false);
        settings.setSavePassword(false);
        try {
            if (this.ul) {
                webView.setLayerType(2, null);
            } else {
                webView.setLayerType(0, null);
            }
        } catch (Throwable th2) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGPbNOUQ9lanw==", "Wv49mRo=", Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE);
            htf.sya("SSWebSettings", th2.getMessage());
        }
    }

    public ul zb(boolean z) {
        this.zb = z;
        return this;
    }

    public ul ycx(boolean z) {
        this.ul = z;
        return this;
    }

    public static ul ycx(Context context) {
        return new ul(context);
    }

    private void ycx(WebSettings webSettings) {
        try {
            webSettings.setMediaPlaybackRequiresUserGesture(false);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGPbNOUQ9lanw==", "WuIhmhSRbMOJS+dRjQiXIU/mIoAXiXrCkm3STpgEsi0=", 150);
            htf.sya(th.toString(), new Object[0]);
        }
    }
}
