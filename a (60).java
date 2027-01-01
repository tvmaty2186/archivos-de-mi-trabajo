package io.adjoe.core.net;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.appsflyer.AdRevenueScheme;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.adjoe.sdk.Playtime;
import io.adjoe.sdk.internal.AdjoeActivity;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URI;
import java.net.URLConnection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a extends WebViewClient {
    public boolean a = false;
    public boolean b = false;
    public final /* synthetic */ Context c;
    public final /* synthetic */ AdjoeActivity d;

    public a(AdjoeActivity adjoeActivity, Context context) {
        this.d = adjoeActivity;
        this.c = context;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        if (this.b) {
            return;
        }
        if (!this.a) {
            JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("Catalog opened.");
            logInfo.withTag(AdjoeActivity.s);
            logInfo.log();
            this.d.m.a("aho", Boolean.TRUE);
            if (Playtime.getCatalogListener() != null) {
                this.d.n.a(this.c, new c9("offerwall_show_successful", d9.PUBLISHER));
                Playtime.getCatalogListener().onCatalogOpened("offerwall");
            }
            this.a = true;
        }
        AdjoeActivity adjoeActivity = this.d;
        LogTag logTag = AdjoeActivity.s;
        adjoeActivity.c();
        this.b = false;
        this.d.b("window.isAdjoeReady = true;");
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        if (webResourceRequest.isForMainFrame()) {
            if (webResourceError.getErrorCode() == -8 || webResourceError.getErrorCode() == -6) {
                AdjoeActivity adjoeActivity = this.d;
                LogTag logTag = AdjoeActivity.s;
                adjoeActivity.c();
                this.b = true;
                webView.loadDataWithBaseURL(null, this.d.b(), "text/html", C.UTF8_NAME, null);
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        AdjoeActivity adjoeActivity = this.d;
        LogTag logTag = AdjoeActivity.s;
        adjoeActivity.c();
        if (webResourceRequest.getUrl().toString().startsWith("https://prod.adjoe.zone/") && webResourceResponse.getStatusCode() == 406) {
            JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("Set user to fraud because request in WebView returned 406");
            logDebug.withTag(AdjoeActivity.s);
            logDebug.log();
            this.d.m.a("m", 1);
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("main WebView onRenderProcessGone");
        logWarn.withData("rendererPriority", Integer.valueOf(renderProcessGoneDetail.rendererPriorityAtExit()));
        logWarn.withData("didCrash", Boolean.valueOf(renderProcessGoneDetail.didCrash()));
        logWarn.withTag(AdjoeActivity.s);
        logWarn.log();
        if (renderProcessGoneDetail.didCrash()) {
            u4 u4Var = new u4("webview");
            u4Var.e = "WebView crash because render process is gone";
            u4Var.b.put("RendererPriority", Integer.valueOf(renderProcessGoneDetail.rendererPriorityAtExit()));
            u4Var.b.put("DidCrash", Boolean.valueOf(renderProcessGoneDetail.didCrash()));
            String str = this.d.c.uaNetwork;
            str.getClass();
            u4Var.b.put("SubId1", str);
            String str2 = this.d.c.uaChannel;
            str2.getClass();
            u4Var.b.put("SubId2", str2);
            String str3 = this.d.c.uaNetwork;
            str3.getClass();
            u4Var.b.put("ua_network", str3);
            String str4 = this.d.c.uaChannel;
            str4.getClass();
            u4Var.b.put("ua_channel", str4);
            String str5 = this.d.c.uaSubPublisherEncrypted;
            str5.getClass();
            u4Var.b.put("ua_subpublisher_encrypted", str5);
            String str6 = this.d.c.uaSubPublisherCleartext;
            str6.getClass();
            u4Var.b.put("ua_subpublisher_cleartext", str6);
            String str7 = this.d.c.placement;
            str7.getClass();
            u4Var.b.put(AdRevenueScheme.PLACEMENT, str7);
            u4Var.b.put("WebViewIsNull", Boolean.valueOf(this.d.b == null));
            String strC = io.adjoe.sdk.internal.o.c(this.d);
            strC.getClass();
            u4Var.b.put("ChromeVersion", strC);
            u4Var.a();
        }
        ViewGroup.LayoutParams layoutParams = webView.getLayoutParams();
        ViewGroup viewGroup = (ViewGroup) webView.getParent();
        viewGroup.removeView(webView);
        webView.destroy();
        AdjoeActivity adjoeActivity = this.d;
        adjoeActivity.b = null;
        adjoeActivity.b = new WebView(this.c);
        this.d.b.setLayoutParams(layoutParams);
        viewGroup.addView(this.d.b, 0);
        viewGroup.requestLayout();
        this.d.i();
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        if (!AdjoeActivity.c(str)) {
            if (this.d.k) {
                return AdjoeActivity.a(str);
            }
            return null;
        }
        Context context = webView.getContext();
        if (!AdjoeActivity.c(str)) {
            return null;
        }
        try {
            URI uri = new URI(str);
            String path = uri.getPath();
            if (!path.startsWith("/")) {
                path = "/".concat(path);
            }
            String query = uri.getQuery();
            if (query != null && query.contains("use_deep_link")) {
                path = "/index.html";
            }
            File file = new File((context.getFilesDir().getAbsolutePath() + "/adjoe/ow").concat(path));
            if (!file.exists()) {
                return AdjoeActivity.a("text/plain", 404, "Not Found", AdjoeActivity.u, AdjoeActivity.t);
            }
            String strGuessContentTypeFromName = URLConnection.guessContentTypeFromName(file.getName());
            if (file.toString().endsWith(".js")) {
                strGuessContentTypeFromName = "text/javascript";
            }
            return AdjoeActivity.a(strGuessContentTypeFromName, 200, "OK", AdjoeActivity.u, new FileInputStream(file));
        } catch (IOException e) {
            JoeLogger.Log logError = ((JoeLogger) e7.a.getValue()).error("handleBundleRequest: io exception.");
            logError.withError(e);
            logError.withTag(AdjoeActivity.s);
            logError.log();
            return AdjoeActivity.a("text/plain", 500, "Internal Error", AdjoeActivity.u, AdjoeActivity.t);
        } catch (Exception e2) {
            JoeLogger.Log logError2 = ((JoeLogger) e7.a.getValue()).error("handleBundleRequest: exception.");
            logError2.withError(e2);
            logError2.withTag(AdjoeActivity.s);
            logError2.log();
            return null;
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        try {
            this.d.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            return true;
        } catch (Exception unused) {
            return true;
        }
    }
}
