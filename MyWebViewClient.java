package com.newleaf.app.android.victor.config;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslCertificate;
import android.net.http.SslError;
import android.os.Build;
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SafeBrowsingResponse;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.gms.fido.u2f.api.common.ErrorResponseData;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import defpackage.cd1;
import defpackage.dv9;
import defpackage.ff2;
import defpackage.jl5;
import defpackage.lt8;
import defpackage.oz;
import defpackage.zy5;
import java.security.Principal;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0019\u001a\u00020\u00132\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012J\u000e\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0007J\u0018\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\fH\u0016J\u001c\u0010 \u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u00032\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u0018\u0010#\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\fH\u0016J(\u0010$\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\f2\u0006\u0010(\u001a\u00020\fH\u0017J&\u0010$\u001a\u00020\u00132\b\u0010\u001e\u001a\u0004\u0018\u00010\u00032\b\u0010)\u001a\u0004\u0018\u00010*2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J&\u0010-\u001a\u00020\u00132\b\u0010\u001e\u001a\u0004\u0018\u00010\u00032\b\u0010)\u001a\u0004\u0018\u00010*2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J<\u00100\u001a\u00020\u00132\b\u0010\u001e\u001a\u0004\u0018\u00010\u00032\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\f2\b\u0010(\u001a\u0004\u0018\u00010\f2\u0006\u00101\u001a\u00020\f2\u0006\u00102\u001a\u00020\u0007H\u0002J&\u00103\u001a\u00020\u00132\b\u0010\u001e\u001a\u0004\u0018\u00010\u00032\b\u00104\u001a\u0004\u0018\u0001052\b\u0010+\u001a\u0004\u0018\u000106H\u0017J\u0010\u00107\u001a\u00020\u00132\u0006\u00108\u001a\u000209H\u0002J(\u0010:\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010)\u001a\u00020*2\u0006\u0010;\u001a\u00020&2\u0006\u0010<\u001a\u00020=H\u0016J\u0018\u0010>\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010)\u001a\u00020?H\u0016J(\u0010@\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u00104\u001a\u00020A2\u0006\u0010B\u001a\u00020\f2\u0006\u0010C\u001a\u00020\fH\u0016J&\u0010D\u001a\u00020\u00132\b\u0010\u001e\u001a\u0004\u0018\u00010\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010\f2\b\u0010E\u001a\u0004\u0018\u00010FH\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006G"}, d2 = {"Lcom/newleaf/app/android/victor/config/MyWebViewClient;", "Landroid/webkit/WebViewClient;", "myWebView", "Landroid/webkit/WebView;", "<init>", "(Landroid/webkit/WebView;)V", "isLoadFail", "", "()Z", "setLoadFail", "(Z)V", "mCurLoadUrl", "", "getMCurLoadUrl", "()Ljava/lang/String;", "setMCurLoadUrl", "(Ljava/lang/String;)V", "onRendererGone", "Lkotlin/Function0;", "", "getOnRendererGone", "()Lkotlin/jvm/functions/Function0;", "setOnRendererGone", "(Lkotlin/jvm/functions/Function0;)V", "extendedLoadFailureEnabled", "setRendererGoneListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setExtendedLoadFailureEnabled", TJAdUnitConstants.String.ENABLED, "shouldOverrideUrlLoading", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "url", "onRenderProcessGone", "detail", "Landroid/webkit/RenderProcessGoneDetail;", "onPageFinished", "onReceivedError", ErrorResponseData.JSON_ERROR_CODE, "", TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, "failingUrl", "request", "Landroid/webkit/WebResourceRequest;", "error", "Landroid/webkit/WebResourceError;", "onReceivedHttpError", "errorResponse", "Landroid/webkit/WebResourceResponse;", "handleMainFrameResourceError", TJAdUnitConstants.String.METHOD, "isRedirect", "onReceivedSslError", "handler", "Landroid/webkit/SslErrorHandler;", "Landroid/net/http/SslError;", "notifyLoadFailed", "failureInfo", "Lcom/newleaf/app/android/victor/config/WebLoadFailureInfo;", "onSafeBrowsingHit", "threatType", "callback", "Landroid/webkit/SafeBrowsingResponse;", "onReceivedClientCertRequest", "Landroid/webkit/ClientCertRequest;", "onReceivedHttpAuthRequest", "Landroid/webkit/HttpAuthHandler;", "host", "realm", "onPageStarted", "favicon", "Landroid/graphics/Bitmap;", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MyWebViewClient extends WebViewClient {
    private boolean extendedLoadFailureEnabled;
    private boolean isLoadFail;

    @Nullable
    private String mCurLoadUrl;

    @Nullable
    private final WebView myWebView;

    @Nullable
    private Function0<Unit> onRendererGone;

    public /* synthetic */ MyWebViewClient(WebView webView, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : webView);
    }

    private final void handleMainFrameResourceError(WebView view, int errorCode, String description, String failingUrl, String method, boolean isRedirect) {
        zy5.a.e("WebView", CommonWebViewConfigKt.buildWebViewDiagnostic("resource_error", CollectionsKt.b0(cd1.i(new Pair(ErrorResponseData.JSON_ERROR_CODE, Integer.valueOf(errorCode)), new Pair(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, description), new Pair(TJAdUnitConstants.String.METHOD, method), new Pair("redirect", Boolean.valueOf(isRedirect)), new Pair("url", CommonWebViewConfigKt.sanitizeWebViewUrl(failingUrl))), CommonWebViewConfigKt.buildWebViewContext(view))));
        notifyLoadFailed(new WebLoadFailureInfo(CommonWebViewConfigKt.WEB_LOAD_FAILURE_MAIN_FRAME_RESOURCE_ERROR, Integer.valueOf(errorCode), description));
        LinkedHashMap linkedHashMapO = jl5.o("_err_code", "-99001");
        StringBuilder sbN = dv9.n(errorCode, "WebView onReceivedError: errorCode=", ",description=", description, ",failingUrl=");
        sbN.append(failingUrl);
        linkedHashMapO.put("_err_info", sbN.toString());
        c cVar = lt8.a;
        cVar.getClass();
        cVar.I("m_error_log", "", linkedHashMapO);
    }

    private final void notifyLoadFailed(WebLoadFailureInfo failureInfo) {
        this.isLoadFail = true;
        LiveEventBus.get(CommonWebViewConfigKt.WEBVIEW_PAGE_LOAD_STATUS).post(new WebLoadStatus(3, failureInfo, this));
    }

    @Nullable
    public final String getMCurLoadUrl() {
        return this.mCurLoadUrl;
    }

    @Nullable
    public final Function0<Unit> getOnRendererGone() {
        return this.onRendererGone;
    }

    /* JADX INFO: renamed from: isLoadFail, reason: from getter */
    public final boolean getIsLoadFail() {
        return this.isLoadFail;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(@NotNull WebView view, @NotNull String url) {
        view.getClass();
        url.getClass();
        super.onPageFinished(view, url);
        this.mCurLoadUrl = null;
        zy5.a.e("WebView", "page finish");
        if (this.isLoadFail) {
            this.isLoadFail = false;
        } else {
            LiveEventBus.get(CommonWebViewConfigKt.WEBVIEW_PAGE_LOAD_STATUS).post(new WebLoadStatus(2, null, this, 2, null));
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(@Nullable WebView view, @Nullable String url, @Nullable Bitmap favicon) {
        super.onPageStarted(view, url, favicon);
        zy5.a.e("WebView", "onPageStarted, url = " + url);
        this.isLoadFail = false;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedClientCertRequest(@NotNull WebView view, @NotNull ClientCertRequest request) {
        view.getClass();
        request.getClass();
        List listBuildWebViewContext = CommonWebViewConfigKt.buildWebViewContext(view);
        String host = request.getHost();
        if (host == null) {
            host = "";
        }
        Pair pair = new Pair("host", host);
        Pair pair2 = new Pair("port", Integer.valueOf(request.getPort()));
        String[] keyTypes = request.getKeyTypes();
        String strF = keyTypes != null ? oz.F(keyTypes, ",", null, 62) : null;
        Pair pair3 = new Pair("keyTypes", strF != null ? strF : "");
        Principal[] principals = request.getPrincipals();
        zy5.a.e("WebView", CommonWebViewConfigKt.buildWebViewDiagnostic("client_cert_request", CollectionsKt.b0(cd1.i(pair, pair2, pair3, new Pair("principalsCount", Integer.valueOf(principals != null ? principals.length : 0))), listBuildWebViewContext)));
        super.onReceivedClientCertRequest(view, request);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(@Nullable WebView view, @Nullable WebResourceRequest request, @Nullable WebResourceError error) {
        CharSequence description;
        if (request == null || !request.isForMainFrame()) {
            return;
        }
        int errorCode = error != null ? error.getErrorCode() : -1;
        String string = (error == null || (description = error.getDescription()) == null) ? null : description.toString();
        String str = string == null ? "" : string;
        Uri url = request.getUrl();
        String string2 = url != null ? url.toString() : null;
        String method = request.getMethod();
        handleMainFrameResourceError(view, errorCode, str, string2, method == null ? "" : method, CommonWebViewConfigKt.isRedirectCompat(request));
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(@NotNull WebView view, @NotNull HttpAuthHandler handler, @NotNull String host, @NotNull String realm) {
        view.getClass();
        handler.getClass();
        host.getClass();
        realm.getClass();
        zy5.a.e("WebView", CommonWebViewConfigKt.buildWebViewDiagnostic("http_auth_request", CollectionsKt.b0(cd1.i(new Pair("host", host), new Pair("realm", realm)), CommonWebViewConfigKt.buildWebViewContext(view))));
        super.onReceivedHttpAuthRequest(view, handler, host, realm);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(@Nullable WebView view, @Nullable WebResourceRequest request, @Nullable WebResourceResponse errorResponse) {
        super.onReceivedHttpError(view, request, errorResponse);
        if (request == null || !request.isForMainFrame()) {
            return;
        }
        List listBuildWebViewContext = CommonWebViewConfigKt.buildWebViewContext(view);
        Pair pair = new Pair("statusCode", Integer.valueOf(errorResponse != null ? errorResponse.getStatusCode() : 0));
        String reasonPhrase = errorResponse != null ? errorResponse.getReasonPhrase() : null;
        if (reasonPhrase == null) {
            reasonPhrase = "";
        }
        Pair pair2 = new Pair("reason", reasonPhrase);
        String method = request.getMethod();
        Pair pair3 = new Pair(TJAdUnitConstants.String.METHOD, method != null ? method : "");
        Pair pair4 = new Pair("redirect", Boolean.valueOf(CommonWebViewConfigKt.isRedirectCompat(request)));
        Uri url = request.getUrl();
        zy5.a.e("WebView", CommonWebViewConfigKt.buildWebViewDiagnostic("http_error", CollectionsKt.b0(cd1.i(pair, pair2, pair3, pair4, new Pair("url", CommonWebViewConfigKt.sanitizeWebViewUrl(url != null ? url.toString() : null))), listBuildWebViewContext)));
        if (this.extendedLoadFailureEnabled) {
            notifyLoadFailed(new WebLoadFailureInfo(CommonWebViewConfigKt.WEB_LOAD_FAILURE_MAIN_FRAME_HTTP_ERROR, errorResponse != null ? Integer.valueOf(errorResponse.getStatusCode()) : null, errorResponse != null ? errorResponse.getReasonPhrase() : null));
        }
    }

    @Override // android.webkit.WebViewClient
    @SuppressLint({"WebViewClientOnReceivedSslError"})
    public void onReceivedSslError(@Nullable WebView view, @Nullable SslErrorHandler handler, @Nullable SslError error) {
        Date validNotAfterDate;
        Date validNotBeforeDate;
        SslCertificate.DName issuedBy;
        SslCertificate.DName issuedTo;
        SslCertificate certificate = error != null ? error.getCertificate() : null;
        List listBuildWebViewContext = CommonWebViewConfigKt.buildWebViewContext(view);
        Pair pair = new Pair("primaryError", Integer.valueOf(error != null ? error.getPrimaryError() : -1));
        Pair pair2 = new Pair("url", CommonWebViewConfigKt.sanitizeWebViewUrl(error != null ? error.getUrl() : null));
        String dName = (certificate == null || (issuedTo = certificate.getIssuedTo()) == null) ? null : issuedTo.getDName();
        if (dName == null) {
            dName = "";
        }
        Pair pair3 = new Pair("issuedTo", dName);
        String dName2 = (certificate == null || (issuedBy = certificate.getIssuedBy()) == null) ? null : issuedBy.getDName();
        if (dName2 == null) {
            dName2 = "";
        }
        zy5.a.e("WebView", CommonWebViewConfigKt.buildWebViewDiagnostic(CommonWebViewConfigKt.WEB_LOAD_FAILURE_SSL_ERROR, CollectionsKt.b0(cd1.i(pair, pair2, pair3, new Pair("issuedBy", dName2), new Pair("validFrom", Long.valueOf((certificate == null || (validNotBeforeDate = certificate.getValidNotBeforeDate()) == null) ? 0L : validNotBeforeDate.getTime())), new Pair("validTo", Long.valueOf((certificate == null || (validNotAfterDate = certificate.getValidNotAfterDate()) == null) ? 0L : validNotAfterDate.getTime()))), listBuildWebViewContext)));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_err_code", "-99001");
        linkedHashMap.put("_err_info", "WebView onReceivedSslError: error=" + error);
        c cVar = lt8.a;
        cVar.getClass();
        cVar.I("m_error_log", "", linkedHashMap);
        if (this.extendedLoadFailureEnabled) {
            notifyLoadFailed(new WebLoadFailureInfo(CommonWebViewConfigKt.WEB_LOAD_FAILURE_SSL_ERROR, error != null ? Integer.valueOf(error.getPrimaryError()) : null, null, 4, null));
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(@Nullable WebView view, @Nullable RenderProcessGoneDetail detail) {
        WebView webView;
        int i2 = Build.VERSION.SDK_INT;
        int iRendererPriorityAtExit = 0;
        boolean zDidCrash = (i2 < 26 || detail == null) ? false : detail.didCrash();
        if (i2 >= 26 && detail != null) {
            iRendererPriorityAtExit = detail.rendererPriorityAtExit();
        }
        zy5.a.e("WebView", CommonWebViewConfigKt.buildWebViewDiagnostic("renderer_gone", CollectionsKt.b0(cd1.i(new Pair("didCrash", Boolean.valueOf(zDidCrash)), new Pair("rendererPriorityAtExit", Integer.valueOf(iRendererPriorityAtExit))), CommonWebViewConfigKt.buildWebViewContext(view))));
        if (i2 < 26 || (webView = this.myWebView) == null || !Intrinsics.b(view, webView)) {
            return super.onRenderProcessGone(view, detail);
        }
        Function0<Unit> function0 = this.onRendererGone;
        if (function0 == null) {
            return true;
        }
        function0.invoke();
        return true;
    }

    @Override // android.webkit.WebViewClient
    public void onSafeBrowsingHit(@NotNull WebView view, @NotNull WebResourceRequest request, int threatType, @NotNull SafeBrowsingResponse callback) {
        view.getClass();
        request.getClass();
        callback.getClass();
        List listBuildWebViewContext = CommonWebViewConfigKt.buildWebViewContext(view);
        Pair pair = new Pair("threatType", Integer.valueOf(threatType));
        Pair pair2 = new Pair("mainFrame", Boolean.valueOf(request.isForMainFrame()));
        String method = request.getMethod();
        if (method == null) {
            method = "";
        }
        Pair pair3 = new Pair(TJAdUnitConstants.String.METHOD, method);
        Uri url = request.getUrl();
        zy5.a.e("WebView", CommonWebViewConfigKt.buildWebViewDiagnostic("safe_browsing", CollectionsKt.b0(cd1.i(pair, pair2, pair3, new Pair("url", CommonWebViewConfigKt.sanitizeWebViewUrl(url != null ? url.toString() : null))), listBuildWebViewContext)));
        super.onSafeBrowsingHit(view, request, threatType, callback);
    }

    public final void setExtendedLoadFailureEnabled(boolean enabled) {
        this.extendedLoadFailureEnabled = enabled;
    }

    public final void setLoadFail(boolean z) {
        this.isLoadFail = z;
    }

    public final void setMCurLoadUrl(@Nullable String str) {
        this.mCurLoadUrl = str;
    }

    public final void setOnRendererGone(@Nullable Function0<Unit> function0) {
        this.onRendererGone = function0;
    }

    public final void setRendererGoneListener(@NotNull Function0<Unit> listener) {
        listener.getClass();
        this.onRendererGone = listener;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(@NotNull WebView view, @NotNull String url) {
        view.getClass();
        url.getClass();
        WebView.HitTestResult hitTestResult = view.getHitTestResult();
        hitTestResult.getClass();
        zy5.a.e("WebView", "shouldOverrideUrlLoading(),type-->" + Integer.valueOf(hitTestResult.getType()) + ", extra-->" + hitTestResult.getExtra() + ", url-->" + url);
        this.mCurLoadUrl = url;
        view.loadUrl(url);
        return true;
    }

    public MyWebViewClient(@Nullable WebView webView) {
        this.myWebView = webView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MyWebViewClient() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // android.webkit.WebViewClient
    @ff2
    public void onReceivedError(@NotNull WebView view, int errorCode, @NotNull String description, @NotNull String failingUrl) {
        view.getClass();
        description.getClass();
        failingUrl.getClass();
        handleMainFrameResourceError(view, errorCode, description, failingUrl, "", false);
    }
}
