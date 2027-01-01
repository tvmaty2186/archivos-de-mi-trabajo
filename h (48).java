package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer;

import android.graphics.Bitmap;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.webkit.WebViewClientCompat;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.l;
import defpackage.abc;
import defpackage.b46;
import defpackage.gn8;
import defpackage.ki1;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qpb;
import defpackage.uq1;
import defpackage.v10;
import defpackage.yt9;
import defpackage.yz0;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class h extends WebViewClientCompat {
    public static final /* synthetic */ int s = 0;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.i a;
    public final com.moloco.sdk.acm.recorder.b b;
    public final boolean c;
    public final uq1 d;
    public final f0 e;
    public final f0 f;
    public final f0 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final gn8 f1756h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f0 f1757i;
    public final gn8 j;
    public int k;
    public yt9 l;
    public yt9 m;
    public final f0 n;
    public yt9 o;
    public com.moloco.sdk.acm.i p;
    public com.moloco.sdk.acm.i q;
    public String r;

    public h(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.i iVar, com.moloco.sdk.acm.recorder.b bVar, boolean z) {
        bVar.getClass();
        this.a = iVar;
        this.b = bVar;
        this.c = z;
        pa2 pa2Var = ow2.a;
        this.d = abc.b(b46.a);
        Boolean bool = Boolean.FALSE;
        f0 f0VarD = abc.d(bool);
        this.e = f0VarD;
        this.f = f0VarD;
        f0 f0VarD2 = abc.d(bool);
        this.g = f0VarD2;
        this.f1756h = new gn8(f0VarD2);
        f0 f0VarD3 = abc.d(null);
        this.f1757i = f0VarD3;
        this.j = new gn8(f0VarD3);
        this.n = abc.d(bool);
    }

    public final void a(String str, int i2, WebView webView) {
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "TemplateWebViewClientImpl", "Retrying error... Attempt: " + (this.k + 1), null, false, 12, null);
        this.k = this.k + 1;
        com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.WebviewHtmlAdRetryAttempt.c());
        dVar.a("required", "true");
        dVar.a(com.moloco.sdk.internal.client_metrics_data.d.RetryAttempt.c(), String.valueOf(this.k));
        dVar.a(com.moloco.sdk.internal.client_metrics_data.d.Reason.c(), String.valueOf(str));
        dVar.a("status_code", String.valueOf(i2));
        ((com.moloco.sdk.acm.recorder.c) this.b).a(dVar);
        yt9 yt9Var = this.l;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.l = ki1.C(this.d, null, null, new d.b(this, webView, null), 3);
    }

    public final void b(String str, int i2, l lVar) {
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        StringBuilder sbL = v10.l(i2, "Setting unrecoverable error with description: ", str, ", code: ", ", errorType: ");
        sbL.append(lVar);
        MolocoLogger.warn$default(molocoLogger, "TemplateWebViewClientImpl", sbL.toString(), null, false, 12, null);
        com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.WebviewHtmlAdError.c());
        dVar.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "failure");
        dVar.a("required", "true");
        dVar.a(com.moloco.sdk.internal.client_metrics_data.d.Reason.c(), String.valueOf(str));
        dVar.a("status_code", String.valueOf(i2));
        dVar.a("is_loaded", String.valueOf(((Boolean) this.f.getValue()).booleanValue()));
        ((com.moloco.sdk.acm.recorder.c) this.b).a(dVar);
        this.r = str;
        this.f1757i.j(lVar);
    }

    public final void c() {
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        StringBuilder sb = new StringBuilder("HTML Page finished loading is success: ");
        gn8 gn8Var = this.j;
        sb.append(gn8Var.a.getValue() == null);
        MolocoLogger.info$default(molocoLogger, "TemplateWebViewClientImpl", sb.toString(), null, false, 12, null);
        Boolean bool = Boolean.TRUE;
        f0 f0Var = this.g;
        f0Var.getClass();
        f0Var.k(null, bool);
        Object value = gn8Var.a.getValue();
        com.moloco.sdk.acm.recorder.b bVar = this.b;
        if (value == null) {
            MolocoLogger.info$default(molocoLogger, "TemplateWebViewClientImpl", "Waiting for content HTML assets to load or error out", null, false, 12, null);
            com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.WebviewPageLoadEnd.c());
            com.moloco.sdk.internal.client_metrics_data.d dVar2 = com.moloco.sdk.internal.client_metrics_data.d.Result;
            dVar.a(dVar2.c(), "success");
            com.moloco.sdk.acm.recorder.c cVar = (com.moloco.sdk.acm.recorder.c) bVar;
            cVar.a(dVar);
            com.moloco.sdk.acm.i iVar = this.p;
            if (iVar != null) {
                iVar.a(dVar2.c(), "success");
                cVar.b(iVar);
            }
            this.o = ki1.C(this.d, null, null, new d.C0348d(this, null), 3);
            return;
        }
        MolocoLogger.info$default(molocoLogger, "TemplateWebViewClientImpl", "Unrecoverable error occurred, not setting isLoaded to true", null, false, 12, null);
        Boolean bool2 = Boolean.FALSE;
        f0 f0Var2 = this.e;
        f0Var2.getClass();
        f0Var2.k(null, bool2);
        yt9 yt9Var = this.o;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        yt9 yt9Var2 = this.l;
        if (yt9Var2 != null) {
            yt9Var2.h(null);
        }
        this.l = null;
        com.moloco.sdk.acm.d dVar3 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.WebviewPageLoadEnd.c());
        com.moloco.sdk.internal.client_metrics_data.d dVar4 = com.moloco.sdk.internal.client_metrics_data.d.Result;
        dVar3.a(dVar4.c(), "failure");
        com.moloco.sdk.internal.client_metrics_data.d dVar5 = com.moloco.sdk.internal.client_metrics_data.d.Reason;
        String strC = dVar5.c();
        String str = this.r;
        if (str == null) {
            str = "unknown";
        }
        dVar3.a(strC, str);
        com.moloco.sdk.acm.recorder.c cVar2 = (com.moloco.sdk.acm.recorder.c) bVar;
        cVar2.a(dVar3);
        com.moloco.sdk.acm.i iVar2 = this.p;
        if (iVar2 != null) {
            iVar2.a(dVar4.c(), "failure");
            String strC2 = dVar5.c();
            String str2 = this.r;
            iVar2.a(strC2, str2 != null ? str2 : "unknown");
            cVar2.b(iVar2);
        }
    }

    public final boolean d() {
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        StringBuilder sb = new StringBuilder("retryCount: ");
        sb.append(this.k);
        sb.append(", MAX_RETRY_LIMIT: 5, retryCount < MAX_RETRY_LIMIT: ");
        sb.append(this.k < 5);
        MolocoLogger.debug$default(molocoLogger, "TemplateWebViewClientImpl", sb.toString(), false, 4, null);
        return this.k < 5;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        StringBuilder sb = new StringBuilder("Webview page finished loading has pending error: ");
        f0 f0Var = this.n;
        sb.append(((Boolean) f0Var.getValue()).booleanValue());
        MolocoLogger.info$default(molocoLogger, "TemplateWebViewClientImpl", sb.toString(), null, false, 12, null);
        com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.WebviewPageLoadFinishCallback.c());
        dVar.a("pending_error", String.valueOf(((Boolean) f0Var.getValue()).booleanValue()));
        ((com.moloco.sdk.acm.recorder.c) this.b).a(dVar);
        if (!((Boolean) f0Var.getValue()).booleanValue()) {
            c();
        } else {
            this.m = ki1.C(this.d, null, null, new d.c(this, null), 3);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "TemplateWebViewClientImpl", "HTML Page started loading", null, false, 12, null);
        com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.WebviewPageLoadStart.c());
        com.moloco.sdk.acm.recorder.b bVar = this.b;
        ((com.moloco.sdk.acm.recorder.c) bVar).a(dVar);
        this.p = ((com.moloco.sdk.acm.recorder.c) bVar).c(com.moloco.sdk.internal.client_metrics_data.e.WebviewPageLoadLatency.c());
        this.q = ((com.moloco.sdk.acm.recorder.c) bVar).c(com.moloco.sdk.internal.client_metrics_data.e.WebviewRequiredContentLoadLatency.c());
    }

    @Override // androidx.webkit.WebViewClientCompat
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, qpb qpbVar) {
        webView.getClass();
        webResourceRequest.getClass();
        qpbVar.getClass();
        Boolean bool = Boolean.TRUE;
        f0 f0Var = this.n;
        f0Var.getClass();
        f0Var.k(null, bool);
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "TemplateWebViewClientImpl", "Received error: " + qpbVar.b() + ", with description: " + ((Object) qpbVar.a()) + " for url: " + webResourceRequest.getUrl() + " ad isLoaded: " + ((Boolean) this.f.getValue()).booleanValue() + ", isPageFinished: " + ((Boolean) this.f1756h.a.getValue()).booleanValue(), null, false, 12, null);
        String string = webResourceRequest.getUrl().toString();
        string.getClass();
        webView.evaluateJavascript(yz0.h("ContentChecker.isRequiredContent('", string, "');"), new f(this, qpbVar, webView, 1));
        super.onReceivedError(webView, webResourceRequest, qpbVar);
    }

    @Override // androidx.webkit.WebViewClientCompat, android.webkit.WebViewClient, org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        webView.getClass();
        webResourceRequest.getClass();
        webResourceResponse.getClass();
        Boolean bool = Boolean.TRUE;
        f0 f0Var = this.n;
        f0Var.getClass();
        f0Var.k(null, bool);
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "TemplateWebViewClientImpl", "[" + Thread.currentThread().getName() + "] Received HTTP error: " + Integer.valueOf(webResourceResponse.getStatusCode()) + ", with description: " + webResourceResponse.getReasonPhrase() + " for url: " + webResourceRequest.getUrl(), null, false, 12, null);
        String string = webResourceRequest.getUrl().toString();
        string.getClass();
        webView.evaluateJavascript(yz0.h("ContentChecker.isRequiredContent('", string, "');"), new f(this, webResourceResponse, webView, 0));
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        webView.getClass();
        com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.WebviewHtmlAdError.c());
        dVar.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "failure");
        dVar.a(com.moloco.sdk.internal.client_metrics_data.d.Reason.c(), "render_process_gone_error");
        dVar.a("is_loaded", String.valueOf(((Boolean) this.f.getValue()).booleanValue()));
        ((com.moloco.sdk.acm.recorder.c) this.b).a(dVar);
        this.f1757i.j(l.WEBVIEW_RENDER_PROCESS_GONE_ERROR);
        MolocoLogger.error$default(MolocoLogger.INSTANCE, "TemplateWebViewClientImpl", "onRenderProcessGone", null, false, 12, null);
        Boolean bool = Boolean.FALSE;
        f0 f0Var = this.n;
        f0Var.getClass();
        f0Var.k(null, bool);
        return true;
    }
}
