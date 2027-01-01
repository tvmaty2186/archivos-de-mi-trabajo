package androidx.webkit;

import android.app.PendingIntent;
import android.webkit.SafeBrowsingResponse;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import defpackage.bxb;
import defpackage.jr0;
import defpackage.np;
import defpackage.pp;
import defpackage.pqb;
import defpackage.qpb;
import defpackage.rpb;
import defpackage.s39;
import defpackage.sqb;
import defpackage.t39;
import defpackage.zqb;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.chromium.support_lib_boundary.SafeBrowsingResponseBoundaryInterface;
import org.chromium.support_lib_boundary.WebResourceErrorBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewClientBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class WebViewClientCompat extends WebViewClient implements WebViewClientBoundaryInterface {
    private static final String[] sSupportedFeatures = {"VISUAL_STATE_CALLBACK", "RECEIVE_WEB_RESOURCE_ERROR", "RECEIVE_HTTP_ERROR", "SHOULD_OVERRIDE_WITH_REDIRECTS", "SAFE_BROWSING_HIT"};

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public final String[] getSupportedFeatures() {
        return sSupportedFeatures;
    }

    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, qpb qpbVar) {
        if (bxb.F("WEB_RESOURCE_ERROR_GET_CODE") && bxb.F("WEB_RESOURCE_ERROR_GET_DESCRIPTION") && webResourceRequest.isForMainFrame()) {
            onReceivedError(webView, qpbVar.b(), qpbVar.a().toString(), webResourceRequest.getUrl().toString());
        }
    }

    public void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i2, s39 s39Var) {
        if (!bxb.F("SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL")) {
            throw pqb.a();
        }
        t39 t39Var = (t39) s39Var;
        t39Var.getClass();
        np npVar = pqb.c;
        if (npVar.a()) {
            if (t39Var.a == null) {
                t39Var.a = sqb.a.a(Proxy.getInvocationHandler(t39Var.b));
            }
            pp.a(t39Var.a);
        } else {
            if (!npVar.b()) {
                throw pqb.a();
            }
            if (t39Var.b == null) {
                zqb zqbVar = sqb.a;
                t39Var.b = (SafeBrowsingResponseBoundaryInterface) jr0.e(SafeBrowsingResponseBoundaryInterface.class, zqbVar.a.convertSafeBrowsingResponse(t39Var.a));
            }
            t39Var.b.showInterstitial(true);
        }
    }

    public boolean onWebAuthnIntent(WebView webView, PendingIntent pendingIntent, InvocationHandler invocationHandler) {
        return false;
    }

    @Override // android.webkit.WebViewClient, org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return shouldOverrideUrlLoading(webView, webResourceRequest.getUrl().toString());
    }

    @Override // android.webkit.WebViewClient, org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public void onPageCommitVisible(WebView webView, String str) {
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        rpb rpbVar = new rpb();
        rpbVar.a = webResourceError;
        onReceivedError(webView, webResourceRequest, rpbVar);
    }

    @Override // org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, InvocationHandler invocationHandler) {
        rpb rpbVar = new rpb();
        rpbVar.b = (WebResourceErrorBoundaryInterface) jr0.e(WebResourceErrorBoundaryInterface.class, invocationHandler);
        onReceivedError(webView, webResourceRequest, rpbVar);
    }

    @Override // android.webkit.WebViewClient
    public final void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i2, SafeBrowsingResponse safeBrowsingResponse) {
        t39 t39Var = new t39();
        t39Var.a = safeBrowsingResponse;
        onSafeBrowsingHit(webView, webResourceRequest, i2, t39Var);
    }

    @Override // org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public final void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i2, InvocationHandler invocationHandler) {
        t39 t39Var = new t39();
        t39Var.b = (SafeBrowsingResponseBoundaryInterface) jr0.e(SafeBrowsingResponseBoundaryInterface.class, invocationHandler);
        onSafeBrowsingHit(webView, webResourceRequest, i2, t39Var);
    }

    @Override // android.webkit.WebViewClient, org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
    }
}
