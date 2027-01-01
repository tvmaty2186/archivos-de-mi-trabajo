package com.vungle.ads.internal.ui;

import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.vungle.ads.BuildConfig;
import com.vungle.ads.OutOfMemory;
import com.vungle.ads.VungleError;
import com.vungle.ads.WebViewRenderingProcessGone;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.model.i0;
import com.vungle.ads.internal.model.j3;
import com.vungle.ads.internal.p1;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.ui.z;
import defpackage.bh7;
import defpackage.do3;
import defpackage.ij6;
import defpackage.js1;
import defpackage.l02;
import defpackage.p6c;
import defpackage.px8;
import defpackage.q7c;
import defpackage.rj5;
import defpackage.vc;
import defpackage.y02;
import defpackage.yz0;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.apache.http.HttpHost;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class z extends WebViewClient implements com.vungle.ads.internal.util.v {
    public final i0 a;
    public final j3 b;
    public final ExecutorService c;
    public final com.vungle.ads.internal.platform.f d;
    public final com.vungle.ads.internal.load.f e;
    public final Long f;
    public final Lazy g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2560h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f2561i;
    public String j;
    public String k;
    public String l;
    public WebView m;
    public boolean n;
    public com.vungle.ads.internal.ui.view.n o;
    public com.vungle.ads.internal.ui.view.o p;
    public com.vungle.ads.internal.omsdk.f q;
    public Boolean r;
    public final p1 s;
    public final p1 t;

    public z(i0 i0Var, j3 j3Var, ExecutorService executorService, com.vungle.ads.internal.platform.f fVar, com.vungle.ads.internal.load.f fVar2, Long l) {
        i0Var.getClass();
        j3Var.getClass();
        executorService.getClass();
        this.a = i0Var;
        this.b = j3Var;
        this.c = executorService;
        this.d = fVar;
        this.e = fVar2;
        this.f = l;
        this.g = kotlin.a.b(p.a);
        Sdk.SDKMetric.SDKMetricType sDKMetricType = Sdk.SDKMetric.SDKMetricType.AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET;
        this.s = new p1(sDKMetricType);
        this.t = new p1(sDKMetricType);
    }

    public static final void a(boolean z, z zVar) {
        zVar.getClass();
        l02 l02Var = new l02(1);
        bh7.E(l02Var, "placementType", zVar.a.G());
        Boolean bool = zVar.r;
        if (bool != null) {
            bh7.D(l02Var, "isViewable", bool);
        }
        bh7.E(l02Var, "os", "android");
        bh7.E(l02Var, "osVersion", String.valueOf(Build.VERSION.SDK_INT));
        bh7.D(l02Var, "incentivized", Boolean.valueOf(zVar.b.j()));
        com.vungle.ads.internal.platform.f fVar = zVar.d;
        if (fVar != null) {
            bh7.D(l02Var, "isSilent", Boolean.valueOf(((com.vungle.ads.internal.platform.c) fVar).n()));
        }
        Long l = zVar.f;
        LinkedHashMap linkedHashMap = l02Var.a;
        if (l != null) {
            kotlinx.serialization.json.d dVarB = rj5.b(l);
            dVarB.getClass();
        }
        if (zVar.f2560h) {
            bh7.D(l02Var, "consentRequired", Boolean.TRUE);
            bh7.E(l02Var, "consentTitleText", zVar.f2561i);
            bh7.E(l02Var, "consentBodyText", zVar.j);
            bh7.E(l02Var, "consentAcceptButtonText", zVar.k);
            bh7.E(l02Var, "consentDenyButtonText", zVar.l);
        } else {
            bh7.D(l02Var, "consentRequired", Boolean.FALSE);
        }
        bh7.E(l02Var, "sdkVersion", BuildConfig.VERSION_NAME);
        String str = "window.vungle.mraidBridge.notifyPropertiesChange(" + new kotlinx.serialization.json.c(linkedHashMap) + ',' + z + ')';
        WebView webView = zVar.m;
        if (webView != null) {
            zVar.a(webView, str);
        }
    }

    public static final void c(z zVar, WebView webView) throws Throwable {
        zVar.getClass();
        com.vungle.ads.internal.load.f fVar = zVar.e;
        if (fVar != null) {
            fVar.a();
        }
        zVar.a(webView, "window.vungle.mraidBridge.notifyCommandComplete()");
    }

    public final void b(boolean z) {
        this.r = Boolean.valueOf(z);
        WebView webView = this.m;
        if (webView != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            kotlinx.serialization.json.d dVarA = rj5.a(Boolean.valueOf(z));
            dVarA.getClass();
            a(webView, "window.vungle.mraidBridge.notifyPropertiesChange(" + new kotlinx.serialization.json.c(linkedHashMap) + ')');
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        boolean z = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.a("VungleWebClient", s.a);
        if (webView == null) {
            return;
        }
        this.m = webView;
        webView.setVisibility(0);
        a();
        if (Build.VERSION.SDK_INT >= 29) {
            webView.setWebViewRenderProcessClient(new o(this.p));
        }
        com.vungle.ads.internal.omsdk.f fVar = this.q;
        if (fVar != null) {
            ((com.vungle.ads.internal.omsdk.e) fVar).a(webView);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        String strValueOf = String.valueOf(webResourceError != null ? webResourceError.getDescription() : null);
        String strValueOf2 = String.valueOf(webResourceRequest != null ? webResourceRequest.getUrl() : null);
        boolean z = false;
        boolean z2 = webResourceRequest != null && webResourceRequest.isForMainFrame();
        boolean z3 = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.b("VungleWebClient", "Error desc " + strValueOf + ' ' + z2 + " for URL " + strValueOf2);
        if ((strValueOf2.length() > 0 ? this.a.b(strValueOf2) : false) && z2) {
            z = true;
        }
        String strF = yz0.f(' ', strValueOf2, strValueOf);
        com.vungle.ads.internal.ui.view.o oVar = this.p;
        if (oVar != null) {
            ((com.vungle.ads.internal.presenter.r) oVar).a(z, strF);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        String strValueOf = String.valueOf(webResourceResponse != null ? Integer.valueOf(webResourceResponse.getStatusCode()) : null);
        String strValueOf2 = String.valueOf(webResourceRequest != null ? webResourceRequest.getUrl() : null);
        boolean z = false;
        boolean z2 = webResourceRequest != null && webResourceRequest.isForMainFrame();
        boolean z3 = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.b("VungleWebClient", "Http Error desc " + strValueOf + ' ' + z2 + " for URL " + strValueOf2);
        if ((strValueOf2.length() > 0 ? this.a.b(strValueOf2) : false) && z2) {
            z = true;
        }
        String strF = yz0.f(' ', strValueOf2, strValueOf);
        com.vungle.ads.internal.ui.view.o oVar = this.p;
        if (oVar != null) {
            ((com.vungle.ads.internal.presenter.r) oVar).a(z, strF);
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        this.m = null;
        if (Build.VERSION.SDK_INT < 26) {
            boolean z = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("VungleWebClient", new t(webView));
            com.vungle.ads.internal.ui.view.o oVar = this.p;
            if (oVar != null) {
                ((com.vungle.ads.internal.presenter.r) oVar).a((VungleError) new WebViewRenderingProcessGone("didCrash=true"), true, (String) null);
            }
            return true;
        }
        boolean z2 = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.a("VungleWebClient", new u(webView, renderProcessGoneDetail));
        com.vungle.ads.internal.ui.view.o oVar2 = this.p;
        if (oVar2 != null) {
            Boolean boolValueOf = renderProcessGoneDetail != null ? Boolean.valueOf(renderProcessGoneDetail.didCrash()) : null;
            com.vungle.ads.internal.presenter.r rVar = (com.vungle.ads.internal.presenter.r) oVar2;
            boolean zBooleanValue = boolValueOf != null ? boolValueOf.booleanValue() : true;
            rVar.a(new WebViewRenderingProcessGone("didCrash=" + zBooleanValue), zBooleanValue, (String) null);
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) throws Throwable {
        String scheme;
        Object objH;
        Pair pair;
        Uri url = webResourceRequest != null ? webResourceRequest.getUrl() : null;
        if (url != null && (scheme = url.getScheme()) != null) {
            Locale locale = Locale.ROOT;
            String strJ = yz0.j(locale, scheme, locale);
            if (strJ.equals(HttpHost.DEFAULT_SCHEME_NAME) || strJ.equals("https")) {
                if (!this.a.B()) {
                    boolean z = com.vungle.ads.internal.util.u.a;
                    com.vungle.ads.internal.util.t.a("VungleWebClient", x.a);
                    return null;
                }
                String string = url.toString();
                string.getClass();
                com.vungle.ads.internal.model.b bVarA = this.a.a(string);
                String strC = bVarA != null ? bVarA.c() : null;
                if (strC != null && strC.length() != 0) {
                    File file = new File(strC);
                    if (file.exists()) {
                        long jB = bVarA.b();
                        if (jB > 0) {
                            long length = file.length();
                            String str = webResourceRequest.getRequestHeaders().get("Range");
                            this.s.a(str + " cached:" + length + ' ' + string);
                            AnalyticsClient.a(AnalyticsClient.INSTANCE, this.s, this.a.q());
                            try {
                                px8 px8Var = Result.Companion;
                                if (str == null || !kotlin.text.d.y(str, "bytes=", false)) {
                                    pair = new Pair(0L, null);
                                } else {
                                    List listSplit$default = StringsKt__StringsKt.split$default(StringsKt.a0(str, "bytes="), new String[]{"-"}, false, 0, 6, null);
                                    String str2 = (String) CollectionsKt.R(0, listSplit$default);
                                    Long lW0 = str2 != null ? StringsKt.w0(str2) : null;
                                    String str3 = (String) CollectionsKt.R(1, listSplit$default);
                                    Long lW1 = str3 != null ? StringsKt.w0(str3) : null;
                                    if (lW0 == null) {
                                        if (lW1 == null) {
                                            lW0 = 0L;
                                        } else {
                                            lW0 = Long.valueOf(jB - lW1.longValue());
                                            lW1 = null;
                                        }
                                    }
                                    pair = new Pair(lW0, lW1);
                                }
                                objH = Result.m806constructorimpl(pair);
                            } catch (Throwable th) {
                                px8 px8Var2 = Result.Companion;
                                objH = y02.h(th);
                            }
                            if (Result.m809exceptionOrNullimpl(objH) != null) {
                                objH = new Pair(0L, null);
                            }
                            Pair pair2 = (Pair) objH;
                            bVarA.c(((Number) pair2.getFirst()).longValue());
                            bVarA.a((Long) pair2.getSecond());
                            long jLongValue = ((Number) pair2.component1()).longValue();
                            Long l = (Long) pair2.component2();
                            long j = length - jLongValue;
                            boolean z2 = com.vungle.ads.internal.util.u.a;
                            StringBuilder sb = new StringBuilder(">>request: ");
                            sb.append(url);
                            sb.append(" rangeStart=");
                            sb.append(jLongValue);
                            sb.append(" rangeEnd=");
                            sb.append(l);
                            sb.append(" cachedFileLength=");
                            sb.append(length);
                            ij6.y(sb, j, " availableBytes=", " contentLength=");
                            sb.append(jB);
                            sb.append(' ');
                            com.vungle.ads.internal.util.t.a(sb.toString());
                            if (j <= 0) {
                                com.vungle.ads.internal.util.t.a("VungleWebClient", new y(str));
                                bVarA.r();
                                length = file.length();
                            }
                            long jLongValue2 = l != null ? l.longValue() : length - 1;
                            long j2 = (jLongValue2 - jLongValue) + 1;
                            try {
                                FileInputStream fileInputStream = new FileInputStream(file);
                                WebResourceResponse webResourceResponse = new WebResourceResponse(bVarA.d(), C.UTF8_NAME, 206, "Partial Content", kotlin.collections.b.h(new Pair("Content-Type", bVarA.d()), new Pair("Accept-Ranges", "bytes"), new Pair(HttpHeaders.CONTENT_LENGTH, String.valueOf(j2)), new Pair("Content-Range", "bytes " + jLongValue + '-' + jLongValue2 + '/' + jB)), new BufferedInputStream(fileInputStream, 1024));
                                StringBuilder sb2 = new StringBuilder("<<Return:");
                                sb2.append(webResourceResponse.getResponseHeaders());
                                com.vungle.ads.internal.util.t.a(sb2.toString());
                                return webResourceResponse;
                            } catch (Throwable th2) {
                                px8 px8Var3 = Result.Companion;
                                Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(Result.m806constructorimpl(new Result.Failure(th2)));
                                if (thM809exceptionOrNullimpl != null) {
                                    boolean z3 = com.vungle.ads.internal.util.u.a;
                                    StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Error serving local range video: ");
                                    sbA.append(thM809exceptionOrNullimpl.getMessage());
                                    com.vungle.ads.internal.util.t.a("VungleWebClient", sbA.toString(), thM809exceptionOrNullimpl);
                                    p1 p1Var = this.t;
                                    StringBuilder sbM = do3.m(string, ' ');
                                    sbM.append(thM809exceptionOrNullimpl.getMessage());
                                    p1Var.a(sbM.toString());
                                    AnalyticsClient.a(AnalyticsClient.INSTANCE, this.t, this.a.q());
                                }
                                return null;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Uri url;
        return a(webView, (webResourceRequest == null || (url = webResourceRequest.getUrl()) == null) ? null : url.toString(), webResourceRequest != null ? webResourceRequest.isForMainFrame() : true);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return a(webView, str, true);
    }

    public /* synthetic */ z(i0 i0Var, j3 j3Var, ExecutorService executorService, com.vungle.ads.internal.platform.f fVar) {
        this(i0Var, j3Var, executorService, fVar, null, null);
    }

    public static final void b(z zVar, WebView webView) throws Throwable {
        zVar.getClass();
        com.vungle.ads.internal.load.f fVar = zVar.e;
        if (fVar != null) {
            fVar.b();
        }
        zVar.a(webView, "window.vungle.mraidBridge.notifyCommandComplete()");
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i2, String str, String str2) {
        str.getClass();
        str2.getClass();
        super.onReceivedError(webView, i2, str, str2);
    }

    public final void a(int i2) {
        ((com.vungle.ads.internal.util.j) this.g.getValue()).a(this.m, i2, new q(this));
    }

    public final void a(boolean z, String str, String str2, String str3, String str4) {
        this.f2560h = z;
        this.f2561i = str;
        this.j = str2;
        this.k = str3;
        this.l = str4;
    }

    public final void a(com.vungle.ads.internal.ui.view.n nVar) {
        this.o = nVar;
    }

    public final boolean a(WebView webView, String str, boolean z) {
        boolean zA;
        String host;
        try {
            boolean z2 = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("VungleWebClient", "MRAID Command " + str + " mainFrame=" + z);
            if (str != null && str.length() != 0) {
                Uri uri = Uri.parse(str);
                uri.getClass();
                String scheme = uri.getScheme();
                if (scheme != null && scheme.length() != 0) {
                    if (!z) {
                        if (Intrinsics.b(scheme, CampaignEx.JSON_KEY_MRAID)) {
                            host = uri.getHost();
                        } else if (!kotlin.text.d.q(scheme, HttpHost.DEFAULT_SCHEME_NAME, true) && !kotlin.text.d.q(scheme, "https", true)) {
                            host = "unknownScheme";
                        } else {
                            host = "openNonMraid";
                        }
                        if (host != null) {
                            com.vungle.ads.internal.ui.view.n nVar = this.o;
                            if (nVar != null) {
                                ((com.vungle.ads.internal.presenter.r) nVar).a(host, str);
                            }
                            return true;
                        }
                    }
                    if (Intrinsics.b(scheme, CampaignEx.JSON_KEY_MRAID)) {
                        zA = a(webView, uri);
                    } else {
                        zA = (kotlin.text.d.q(scheme, HttpHost.DEFAULT_SCHEME_NAME, true) || kotlin.text.d.q(scheme, "https", true)) ? a(str) : false;
                    }
                    if (zA) {
                        return true;
                    }
                    com.vungle.ads.internal.util.t.a("VungleWebClient", new r(str));
                }
                return false;
            }
            com.vungle.ads.internal.util.t.b("VungleWebClient", "Invalid URL ");
            return false;
        } catch (Throwable th) {
            if (th instanceof OutOfMemoryError) {
                new OutOfMemory(com.iab.omid.library.vungle.d.a("mraid:", str)).logErrorNoReturnValue$vungle_ads_release();
            }
            return false;
        }
    }

    public static final void a(com.vungle.ads.internal.ui.view.n nVar, String str) {
        nVar.getClass();
        str.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        kotlinx.serialization.json.d dVarC = rj5.c(str);
        dVarC.getClass();
        ((com.vungle.ads.internal.presenter.r) nVar).a("openNonMraid", new kotlinx.serialization.json.c(linkedHashMap));
    }

    public static final void a(com.vungle.ads.internal.ui.view.n nVar, String str, z zVar, WebView webView, Uri uri) {
        nVar.getClass();
        str.getClass();
        zVar.getClass();
        uri.getClass();
        try {
            try {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (String str2 : uri.getQueryParameterNames()) {
                    str2.getClass();
                    String queryParameter = uri.getQueryParameter(str2);
                    str2.getClass();
                    kotlinx.serialization.json.d dVarC = rj5.c(queryParameter);
                    dVarC.getClass();
                }
                ((com.vungle.ads.internal.presenter.r) nVar).a(str, new kotlinx.serialization.json.c(linkedHashMap));
            } catch (Exception e) {
                boolean z = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.a("VungleWebClient", "MRAID command failed", e);
            }
        } finally {
            zVar.a(webView, "window.vungle.mraidBridge.notifyCommandComplete()");
        }
    }

    public final boolean a(final WebView webView, Uri uri) {
        String host = uri.getHost();
        final int i2 = 0;
        if (host == null) {
            return false;
        }
        int iHashCode = host.hashCode();
        final int i3 = 1;
        if (iHashCode != -1943542072) {
            if (iHashCode != 88409791) {
                if (iHashCode == 119543762 && host.equals("readyToPlay")) {
                    this.c.execute(new Runnable(this) { // from class: f8c
                        public final /* synthetic */ z b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() throws Throwable {
                            int i4 = i2;
                            WebView webView2 = webView;
                            z zVar = this.b;
                            switch (i4) {
                                case 0:
                                    z.b(zVar, webView2);
                                    break;
                                case 1:
                                    z.c(zVar, webView2);
                                    break;
                                default:
                                    z.a(zVar, webView2);
                                    break;
                            }
                        }
                    });
                    return true;
                }
            } else if (host.equals("failToLoad")) {
                this.c.execute(new Runnable(this) { // from class: f8c
                    public final /* synthetic */ z b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        int i4 = i3;
                        WebView webView2 = webView;
                        z zVar = this.b;
                        switch (i4) {
                            case 0:
                                z.b(zVar, webView2);
                                break;
                            case 1:
                                z.c(zVar, webView2);
                                break;
                            default:
                                z.a(zVar, webView2);
                                break;
                        }
                    }
                });
                return true;
            }
        } else if (host.equals("propertiesChangeCompleted")) {
            if (!this.n) {
                this.n = true;
                final int i4 = 2;
                this.c.execute(new Runnable(this) { // from class: f8c
                    public final /* synthetic */ z b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        int i5 = i4;
                        WebView webView2 = webView;
                        z zVar = this.b;
                        switch (i5) {
                            case 0:
                                z.b(zVar, webView2);
                                break;
                            case 1:
                                z.c(zVar, webView2);
                                break;
                            default:
                                z.a(zVar, webView2);
                                break;
                        }
                    }
                });
            }
            return true;
        }
        a(webView, uri, host);
        return true;
    }

    public static final void a(z zVar, WebView webView) {
        zVar.getClass();
        zVar.a(webView, "window.vungle.mraidBridge.notifyReadyEvent(" + zVar.a.g() + ')');
    }

    public final void a(WebView webView, Uri uri, String str) {
        com.vungle.ads.internal.ui.view.n nVar = this.o;
        if (nVar == null) {
            a(webView, "window.vungle.mraidBridge.notifyCommandComplete()");
        } else {
            this.c.execute(new vc(nVar, str, this, webView, uri, 15));
        }
    }

    public final boolean a(String str) {
        boolean z = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.a("VungleWebClient", "Open URL" + str);
        com.vungle.ads.internal.ui.view.n nVar = this.o;
        if (nVar == null) {
            return true;
        }
        this.c.execute(new q7c(9, nVar, str));
        return true;
    }

    public final void a() {
        this.c.execute(new p6c(this, 6));
    }

    public final void a(long j, long j2) {
        WebView webView = this.m;
        if (webView != null) {
            StringBuilder sb = new StringBuilder("window.vungle.mraidBridgeExt.notifyAvailableDiskSpace(");
            sb.append(j);
            sb.append('-');
            a(webView, js1.j(sb, j2, ')'));
        }
    }

    public final void a(String str, int i2) {
        str.getClass();
        WebView webView = this.m;
        if (webView != null) {
            a(webView, "window.vungle.mraidBridgeExt.notifyBlackScreenResult(" + i2 + ')');
        }
        boolean z = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.a("VungleWebClient", "Returning black screen result: " + i2 + '%');
        if (i2 >= 0) {
            AnalyticsClient.a(AnalyticsClient.INSTANCE, Sdk.SDKMetric.SDKMetricType.BLACK_SCREEN_IS_DETECTED, i2, this.a.q(), null, 8);
        } else {
            AnalyticsClient.INSTANCE.c(Sdk.SDKError.Reason.BLACK_SCREEN_DETECTION_ERROR, str, this.a.q());
        }
    }

    @Override // com.vungle.ads.internal.util.v
    public final void a(boolean z) {
        WebView webView = this.m;
        if (webView != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            kotlinx.serialization.json.d dVarA = rj5.a(Boolean.valueOf(z));
            dVarA.getClass();
            a(webView, "window.vungle.mraidBridge.notifyPropertiesChange(" + new kotlinx.serialization.json.c(linkedHashMap) + ')');
        }
    }

    public final void a(com.vungle.ads.internal.ui.view.o oVar) {
        oVar.getClass();
        this.p = oVar;
    }

    public final void a(com.vungle.ads.internal.omsdk.e eVar) {
        this.q = eVar;
    }

    public final void a(WebView webView, String str) {
        boolean z = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.a("VungleWebClient", new v(str));
        Handler handler = com.vungle.ads.internal.util.y.a;
        com.vungle.ads.internal.util.y.a(new w(this, webView, str));
    }
}
