package com.applovin.impl.adview;

import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.view.MotionEvent;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.alibaba.sdk.android.oss.common.OSSHeaders;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.c4;
import com.applovin.impl.c5;
import com.applovin.impl.h2;
import com.applovin.impl.h8;
import com.applovin.impl.j2;
import com.applovin.impl.q7;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.u7;
import com.applovin.impl.v7;
import com.applovin.impl.y4;
import com.applovin.impl.y7;
import com.applovin.sdk.AppLovinAdSize;
import com.google.ads.mediation.applovin.AppLovinMediationAdapter;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.tiktok.util.UrlConst;
import com.unity3d.services.core.di.ServiceProvider;
import defpackage.dv9;
import defpackage.jl5;
import defpackage.my5;
import defpackage.qub;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class c extends y4 {
    private final com.applovin.impl.sdk.l a;
    private final com.applovin.impl.sdk.p b;
    private final com.applovin.impl.adview.a c;

    public c(com.applovin.impl.adview.a aVar, com.applovin.impl.sdk.l lVar) {
        this.a = lVar;
        this.b = lVar.Q();
        this.c = aVar;
    }

    private void b() {
        this.c.y();
    }

    private void c() {
        this.c.a();
    }

    private WebResourceResponse e() {
        return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", qub.l(OSSHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, Marker.ANY_MARKER), new ByteArrayInputStream(new byte[0]));
    }

    /* JADX WARN: Code duplicated, block: B:151:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:78:0x015d  */
    public boolean a(WebView webView, String str) {
        boolean z;
        if (this.c == null) {
            return true;
        }
        if (com.applovin.impl.sdk.p.a()) {
            this.b.d("AdWebView", "Processing click on ad URL \"" + str + "\"");
        }
        if (str != null && (webView instanceof b)) {
            Uri uri = Uri.parse(str);
            b bVar = (b) webView;
            String scheme = uri.getScheme();
            String host = uri.getHost();
            String path = uri.getPath();
            com.applovin.impl.sdk.ad.b bVarG = this.c.g();
            if (bVarG == null) {
                if (com.applovin.impl.sdk.p.a()) {
                    this.b.b("AdWebView", "Unable to process click, ad not found!");
                }
                return true;
            }
            boolean zA = bVar.a();
            if (!"applovin".equals(scheme) || !AppLovinMediationAdapter.APPLOVIN_SDK_ERROR_DOMAIN.equals(host)) {
                Iterator it = bVarG.Y().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = true;
                        break;
                    }
                    String str2 = (String) it.next();
                    if (StringUtils.isValidString(path) && path.contains(str2)) {
                        z = false;
                        break;
                    }
                }
                if (!zA) {
                    boolean zX0 = bVarG.X0();
                    boolean z2 = zX0 ? false : z;
                    a(uri, zX0, bVarG, this.a);
                    z = z2;
                }
                if (z) {
                    List listR0 = bVarG.r0();
                    List listQ0 = bVarG.q0();
                    if ((listR0.isEmpty() || listR0.contains(scheme)) && (listQ0.isEmpty() || listQ0.contains(host))) {
                        if (bVarG instanceof v7) {
                            v7 v7Var = (v7) bVarG;
                            if (v7Var.w1()) {
                                a(v7Var, bVar);
                            } else {
                                a(bVar, uri);
                            }
                        } else {
                            a(bVar, uri);
                        }
                    } else if (com.applovin.impl.sdk.p.a()) {
                        this.b.b("AdWebView", "URL is not whitelisted - bypassing click");
                    }
                }
            } else if ("/vibrate".equals(path)) {
                long j = StringUtils.parseLong(uri.getQueryParameter("duration_ms"), 0L);
                if (j > 0) {
                    u7.a(StringUtils.parseFloat(uri.getQueryParameter("intensity"), 0.5f), j, this.a);
                }
            } else if ("/adservice/close_ad".equals(path)) {
                b();
            } else if ("/adservice/expand_ad".equals(path)) {
                if (a(zA, bVarG, uri)) {
                    if (com.applovin.impl.sdk.p.a()) {
                        this.b.b("AdWebView", "Skipping expand command without user interaction");
                    }
                    return true;
                }
                a(bVar.getLastClickEvent());
            } else if ("/adservice/contract_ad".equals(path)) {
                c();
            } else {
                if ("/adservice/no_op".equals(path)) {
                    return true;
                }
                if ("/adservice/load_url".equals(path)) {
                    if (a(zA, bVarG, uri)) {
                        if (com.applovin.impl.sdk.p.a()) {
                            this.b.b("AdWebView", "Skipping URL load command without user interaction");
                        }
                        return true;
                    }
                    q7.a(uri, this.c, this.a);
                } else if ("/adservice/track_click_now".equals(path)) {
                    if (a(zA, bVarG, uri)) {
                        if (com.applovin.impl.sdk.p.a()) {
                            this.b.b("AdWebView", "Skipping click tracking command without user interaction");
                        }
                        return true;
                    }
                    if (bVarG instanceof v7) {
                        a((v7) bVarG, bVar);
                    } else {
                        a(bVar, Uri.parse("/adservice/track_click_now"));
                    }
                } else if ("/adservice/deeplink".equals(path)) {
                    if (a(zA, bVarG, uri)) {
                        if (com.applovin.impl.sdk.p.a()) {
                            this.b.b("AdWebView", "Skipping deep link plus command without user interaction");
                        }
                        return true;
                    }
                    if (bVarG instanceof v7) {
                        v7 v7Var2 = (v7) bVarG;
                        if (v7Var2.w1()) {
                            a(v7Var2, bVar);
                        } else {
                            a(bVar, uri);
                        }
                    } else {
                        a(bVar, uri);
                    }
                } else if ("/adservice/postback".equals(path)) {
                    q7.a(uri, bVarG, this.a);
                } else if ("/ga_init".equals(path)) {
                    this.c.c(uri);
                } else if ("/ga_event".equals(path)) {
                    this.c.b(uri);
                } else if ("/playable_event".equals(path)) {
                    a(uri);
                } else if ("/save_template_state".equals(path)) {
                    bVarG.b(uri.getQueryParameter("state"));
                } else if ("/template_error".equals(path)) {
                    q7.c(uri, bVarG, this.a);
                } else if ("/adservice/fully_watched".equals(path)) {
                    this.c.z();
                } else if ("/adservice/preload".equals(path)) {
                    q7.b(uri, bVarG, this.a);
                } else if ("/adservice/custom_intent".equals(path)) {
                    q7.a(uri, bVarG, this.c.i(), this.a);
                } else if ("/config_system_bars".equals(path)) {
                    this.c.a(uri);
                } else if ("/save_template_stage_info".equals(path)) {
                    bVarG.c(uri.getQueryParameter("stage_info"));
                } else {
                    if (com.applovin.impl.sdk.p.a()) {
                        this.b.k("AdWebView", "Unknown URL: ".concat(str));
                    }
                    if (com.applovin.impl.sdk.p.a()) {
                        this.b.k("AdWebView", "Path: " + path);
                    }
                }
            }
        }
        return true;
    }

    public com.applovin.impl.adview.a d() {
        return this.c;
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        super.onLoadResource(webView, str);
        if (com.applovin.impl.sdk.p.a()) {
            this.b.d("AdWebView", "Loaded resource: " + str);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        if (com.applovin.impl.sdk.p.a()) {
            this.b.d("AdWebView", "Loaded URL: " + str);
        }
        this.c.a(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i2, String str, String str2) {
        super.onReceivedError(webView, i2, str, str2);
        com.applovin.impl.sdk.ad.b bVarG = this.c.g();
        StringBuilder sbN = dv9.n(i2, "Received error with error code: ", " with description \\'", str, "\\' for URL: ");
        sbN.append(str2);
        String string = sbN.toString();
        if (com.applovin.impl.sdk.p.a()) {
            this.b.b("AdWebView", string + " for ad: " + bVarG);
        }
        if (u7.a(str2, this.a)) {
            this.a.E().a("adWebViewReceivedError", str2, i2, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        com.applovin.impl.sdk.ad.b bVarG = this.c.g();
        if (com.applovin.impl.sdk.p.a()) {
            this.b.b("AdWebView", "Received HTTP error: " + webResourceResponse + "for url: " + webResourceRequest.getUrl() + " and ad: " + bVarG);
        }
        if (u7.a(webResourceRequest.getUrl().toString(), this.a)) {
            this.a.E().a("adWebViewReceivedHttpError", webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode(), webResourceResponse.getReasonPhrase());
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        com.applovin.impl.sdk.ad.b bVarG = this.c.g();
        String str = "Received SSL error: " + sslError;
        if (com.applovin.impl.sdk.p.a()) {
            this.b.b("AdWebView", str + " for ad: " + bVarG);
        }
    }

    @Override // com.applovin.impl.y4, android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.render_process_gone"), null);
        com.applovin.impl.sdk.ad.b bVarG = this.c.g();
        com.applovin.impl.sdk.p.h("AdWebView", "Render process gone for ad: " + bVarG + ". Process did crash: " + renderProcessGoneDetail.didCrash());
        boolean zOnRenderProcessGone = super.onRenderProcessGone(webView, renderProcessGoneDetail);
        if (((Boolean) this.a.a(c5.f6)).booleanValue()) {
            a(webView, renderProcessGoneDetail, bVarG);
        }
        return zOnRenderProcessGone;
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        Uri url = webResourceRequest.getUrl();
        if (url == null || !ServiceProvider.NAMED_SDK.equals(url.getScheme())) {
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
        com.applovin.impl.sdk.ad.b bVarG = this.c.g();
        if (!(bVarG instanceof com.applovin.impl.sdk.ad.a)) {
            return e();
        }
        c4 c4VarI1 = ((com.applovin.impl.sdk.ad.a) bVarG).i1();
        if (c4VarI1 == null) {
            return e();
        }
        com.applovin.impl.sdk.n nVarI = this.a.I();
        String string = url.toString();
        if (string.equals(c4VarI1.e())) {
            byte[] bArrD = c4VarI1.d();
            return bArrD == null ? e() : new WebResourceResponse(MimeTypes.APPLICATION_MPD, "utf-8", 200, "OK", qub.l(OSSHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, Marker.ANY_MARKER), new ByteArrayInputStream(bArrD));
        }
        String strReplace = string.replace("sdk://", UrlConst.HTTPS);
        String str = webResourceRequest.getRequestHeaders().get("Range");
        if (str == null) {
            return e();
        }
        String strReplace2 = str.replace("bytes=", "");
        byte[] bArrA = c4VarI1.a(strReplace, strReplace2);
        if (bArrA == null) {
            return e();
        }
        InputStream inputStreamA = a(bArrA, strReplace2);
        String strA = nVarI.a(strReplace);
        HashMap map = new HashMap();
        map.put("Content-Range", "bytes " + strReplace2 + "/*");
        map.put("Accept-Ranges", "bytes");
        map.put(OSSHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, Marker.ANY_MARKER);
        return new WebResourceResponse(strA, null, 206, "Partial Content", map, inputStreamA);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Uri url = webResourceRequest.getUrl();
        if (url != null) {
            return a(webView, url.toString());
        }
        if (!com.applovin.impl.sdk.p.a()) {
            return false;
        }
        this.b.b("AdWebView", "No url found for request");
        return false;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return a(webView, str);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class a extends InputStream {
        final int a;
        final byte[] b;
        int c = 0;

        public a(int i2, byte[] bArr) {
            this.a = i2;
            this.b = bArr;
        }

        @Override // java.io.InputStream
        public int available() {
            return (this.a + this.b.length) - this.c;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i2, int i3) {
            int i4;
            int i5;
            int i6 = 0;
            if (i3 == 0) {
                return 0;
            }
            int i7 = this.a;
            int length = this.b.length + i7;
            int i8 = this.c;
            if (i8 >= length) {
                return -1;
            }
            if (i8 < i7) {
                int iMin = Math.min(i3, i7 - i8);
                for (int i9 = 0; i9 < iMin; i9++) {
                    bArr[i2 + i9] = 0;
                }
                this.c += iMin;
                i6 = iMin;
            }
            int i10 = i3 - i6;
            if (i10 > 0 && (i4 = this.c) >= (i5 = this.a)) {
                int i11 = i4 - i5;
                int iMin2 = Math.min(i10, this.b.length - i11);
                if (iMin2 > 0) {
                    System.arraycopy(this.b, i11, bArr, i2 + i6, iMin2);
                    this.c += iMin2;
                    i6 += iMin2;
                }
            }
            if (i6 > 0) {
                return i6;
            }
            return -1;
        }

        @Override // java.io.InputStream
        public int read() {
            int i2 = this.c;
            int i3 = this.a;
            if (i2 < i3) {
                this.c = i2 + 1;
                return 0;
            }
            int i4 = i2 - i3;
            byte[] bArr = this.b;
            if (i4 >= bArr.length) {
                return -1;
            }
            this.c = i2 + 1;
            return bArr[i4] & 255;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        onReceivedError(webView, webResourceError.getErrorCode(), webResourceError.getDescription().toString(), webResourceRequest.getUrl().toString());
    }

    @Override // com.applovin.impl.y4
    public Map a() {
        HashMap<String, String> mapHashMap = CollectionUtils.hashMap("name", "AdWebViewClient");
        mapHashMap.putAll(j2.a((AppLovinAdImpl) this.c.g()));
        return mapHashMap;
    }

    private void a(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail, com.applovin.impl.sdk.ad.b bVar) {
        if (renderProcessGoneDetail.didCrash() && ((Boolean) this.a.a(c5.l6)).booleanValue()) {
            my5.h(jl5.h("Render process crashed. This is likely caused by a crash in an AppLovin ad with ID: ", bVar != null ? String.valueOf(bVar.getAdIdNumber()) : "null"));
            return;
        }
        if (webView == null || !webView.equals(this.c.f())) {
            return;
        }
        this.c.a(((Boolean) this.a.a(c5.k7)).booleanValue());
        AppLovinAdSize appLovinAdSizeK = this.c.k();
        if (u7.a(appLovinAdSizeK)) {
            this.c.a(appLovinAdSizeK);
            this.c.D();
        }
    }

    private boolean a(boolean z, com.applovin.impl.sdk.ad.b bVar, Uri uri) {
        if (z) {
            return false;
        }
        boolean zY0 = bVar.Y0();
        a(uri, zY0, bVar, this.a);
        return zY0;
    }

    private static void a(Uri uri, boolean z, com.applovin.impl.sdk.ad.b bVar, com.applovin.impl.sdk.l lVar) {
        if (lVar.c(c5.c7).contains(uri.getScheme())) {
            return;
        }
        lVar.E().d(h2.Y0, a(bVar, uri, z));
    }

    private static Map a(com.applovin.impl.sdk.ad.b bVar, Uri uri, boolean z) {
        Map mapA = j2.a((AppLovinAdImpl) bVar);
        CollectionUtils.putStringIfValid("url", uri.toString(), mapA);
        CollectionUtils.putStringIfValid("is_blocked_auto_redirect", String.valueOf(z), mapA);
        return mapA;
    }

    private void a(MotionEvent motionEvent) {
        this.c.a(motionEvent);
    }

    private void a(v7 v7Var, b bVar) {
        y7 y7VarG1 = v7Var.g1();
        if (y7VarG1 != null) {
            h8.a(y7VarG1.b(), this.c.j());
            a(bVar, y7VarG1.c());
        }
    }

    private void a(b bVar, Uri uri) {
        com.applovin.impl.sdk.ad.b currentAd = bVar.getCurrentAd();
        AppLovinAdView appLovinAdViewI = this.c.i();
        if (appLovinAdViewI != null && currentAd != null) {
            if (currentAd instanceof v7) {
                ((v7) currentAd).getAdEventTracker().v();
            }
            this.c.a(currentAd, appLovinAdViewI, uri, bVar.getAndClearLastClickEvent());
        } else if (com.applovin.impl.sdk.p.a()) {
            this.b.b("AdWebView", "Attempting to track click that is null or not an ApplovinAdView instance for clickedUri = " + uri);
        }
    }

    private void a(Uri uri) {
        String strH;
        boolean booleanQueryParameter = uri.getBooleanQueryParameter("success", false);
        String queryParameter = uri.getQueryParameter("type");
        if (booleanQueryParameter) {
            strH = jl5.h("Tracked event: ", queryParameter);
        } else {
            strH = jl5.h("Failed to track event: ", queryParameter);
        }
        u7.a(strH, com.applovin.impl.sdk.l.p());
    }

    private InputStream a(byte[] bArr, String str) {
        if (((Boolean) this.a.a(c5.E2)).booleanValue()) {
            int i2 = 0;
            try {
                i2 = Integer.parseInt(str.split("-")[0]);
            } catch (NumberFormatException unused) {
            }
            return new a(i2, bArr);
        }
        return new ByteArrayInputStream(bArr);
    }
}
