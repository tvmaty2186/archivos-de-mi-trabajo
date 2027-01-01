package io.adjoe.core.net;

import android.net.Uri;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.common.internal.Objects;
import defpackage.qub;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import org.apache.http.HttpHost;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class sf extends WebViewClient {
    public final /* synthetic */ WebView a;
    public final /* synthetic */ wf b;

    public sf(wf wfVar, WebView webView) {
        this.b = wfVar;
        this.a = webView;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i2, String str, String str2) {
        wf.a(this.b, "onReceivedError", webView, str2, new Object[]{str, Integer.valueOf(i2)});
        try {
            Uri uri = Uri.parse(str2);
            String scheme = uri.getScheme();
            if (i2 == -10 && "market".equals(scheme)) {
                this.b.c(str2);
                return;
            }
            if (i2 == -10 && "intent".equals(scheme)) {
                for (String str3 : uri.getFragment().split(";")) {
                    if (str3.startsWith("S.browser_fallback_url=")) {
                        shouldOverrideUrlLoading(webView, str3.substring(23));
                        return;
                    }
                }
            } else if (i2 == -1 && Build.VERSION.SDK_INT >= 28 && HttpHost.DEFAULT_SCHEME_NAME.equals(scheme) && !NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(uri.getHost())) {
                String string = uri.buildUpon().scheme("https").toString();
                JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("Replaced http with https link due to cleartext traffic");
                logDebug.withData("replacedUrl", string);
                logDebug.withTag(xf.a);
                logDebug.log();
                shouldOverrideUrlLoading(webView, string);
                return;
            }
            wf.a(this.b, i2, str2);
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Unexpected error"), new LogTag[]{xf.a}, e);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        onReceivedError(webView, webResourceResponse.getStatusCode(), webResourceResponse.getReasonPhrase(), webResourceRequest.getUrl().toString());
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        wf.a(this.b, "onRenderProcessGone", webView, webView.getUrl(), new Object[]{Boolean.valueOf(renderProcessGoneDetail.didCrash()), Integer.valueOf(renderProcessGoneDetail.rendererPriorityAtExit())});
        try {
            u4 u4Var = new u4("webview");
            u4Var.e = "WebView crash because render process is gone";
            u4Var.b.put("RendererPriority", Integer.valueOf(renderProcessGoneDetail.rendererPriorityAtExit()));
            u4Var.b.put("DidCrash", Boolean.valueOf(renderProcessGoneDetail.didCrash()));
            u4Var.b.put("WebViewIsNull", Boolean.valueOf(this.b.q.get() == null));
            u4Var.b.put("WebViewInstancesEqual", Boolean.valueOf(Objects.equal(this.a, webView)));
            String strC = io.adjoe.sdk.internal.o.c(webView.getContext());
            strC.getClass();
            u4Var.b.put("ChromeVersion", strC);
            u4Var.b.put("Component", "TLL");
            u4Var.b.put("Type", Integer.valueOf(this.b.n.a));
            u4Var.b.put("Retries", Integer.valueOf(this.b.r.get()));
            String string = this.b.x.toString();
            string.getClass();
            u4Var.b.put("ActionLog", string);
            u4Var.b.put("Redirects", Integer.valueOf(this.b.s.get()));
            String string2 = xf.c.getQueue().toString();
            string2.getClass();
            u4Var.b.put("Queue", string2);
            u4Var.a();
            wf.a(this.b, renderProcessGoneDetail.didCrash() ? 181472784 : 181472785, webView.getUrl());
            wf wfVar = this.b;
            wfVar.b();
            wfVar.a();
            wfVar.w = false;
            return true;
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Unexpected error"), new LogTag[]{xf.a}, e);
            return false;
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        wf.a(this.b, "shouldOverrideUrlLoading", webView, str, new Object[0]);
        try {
            wf wfVar = this.b;
            pf pfVar = wfVar.n;
            if ((pfVar == pf.AUTO || pfVar == pf.VIEW) && !wfVar.d) {
                return false;
            }
            Uri uri = Uri.parse(str);
            if (Build.VERSION.SDK_INT >= 28 && HttpHost.DEFAULT_SCHEME_NAME.equals(uri.getScheme()) && !NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(uri.getHost())) {
                str = uri.buildUpon().scheme("https").toString();
                JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("Replaced http with https link due to cleartext traffic");
                logDebug.withData("newUrl", str);
                logDebug.withTag(xf.a);
                logDebug.log();
            }
            this.b.c(str);
            return true;
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Unexpected error"), new LogTag[]{xf.a}, e);
            return true;
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return shouldOverrideUrlLoading(webView, webResourceRequest.getUrl().toString());
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        onReceivedError(webView, webResourceError.getErrorCode(), webResourceError.getDescription().toString(), webResourceRequest.getUrl().toString());
    }
}
