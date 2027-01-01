package io.adjoe.core.net;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import com.google.android.gms.fido.u2f.api.common.ErrorResponseData;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.tapjoy.TJAdUnitConstants;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.jl5;
import defpackage.qub;
import defpackage.v10;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class wf implements Runnable, Comparable {
    public final long a;
    public final int b;
    public final int c;
    public final boolean d;
    public final vf e = new vf(this);
    public final long f;
    public final Object g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f3067h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f3068i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final pf n;
    public final nf o;
    public final AtomicReference p;
    public final AtomicReference q;
    public final AtomicInteger r;
    public final AtomicInteger s;
    public final AtomicReference t;
    public final AtomicBoolean u;
    public long v;
    public boolean w;
    public ArrayList x;
    public final boolean y;

    public wf(String str, FrameLayout frameLayout, String str2, String str3, String str4, String str5, pf pfVar, boolean z, nf nfVar) {
        LogTag logTag = io.adjoe.sdk.internal.o.a;
        this.f = System.currentTimeMillis();
        this.g = new Object();
        this.f3067h = new Object();
        this.u = new AtomicBoolean(false);
        this.y = z;
        this.f3068i = str;
        this.k = str3;
        this.l = str4;
        this.m = str5;
        this.j = str2;
        this.n = pfVar;
        this.o = nfVar;
        this.p = new AtomicReference(frameLayout);
        this.q = new AtomicReference(null);
        this.r = new AtomicInteger(0);
        this.s = new AtomicInteger(0);
        this.t = new AtomicReference("");
        if (pfVar == pf.AUTO || pfVar == pf.VIEW) {
            this.a = 2500L;
            this.b = 1;
            this.c = 20;
            this.d = false;
            return;
        }
        this.a = 8000L;
        this.b = 3;
        this.c = 20;
        this.d = true;
    }

    public final void a(String str, String str2) {
        nf nfVar;
        pf pfVar = this.n;
        boolean zB = false;
        if (pfVar == pf.AUTO) {
            c("tracking_link_autoclick_load", str2);
        } else if (pfVar == pf.VIEW) {
            c("tracking_link_view_load", str2);
        } else if (this.y) {
            FrameLayout frameLayout = (FrameLayout) this.p.get();
            if (frameLayout != null && frameLayout.getContext() != null) {
                yf.a(frameLayout.getContext(), str);
            }
        } else {
            try {
                zB = b(str, str2);
            } catch (Exception e) {
                qub.r(((JoeLogger) e7.a.getValue()).error("finishLoading: play store open failed with exception"), new LogTag[]{xf.a}, e);
                FrameLayout frameLayout2 = (FrameLayout) this.p.get();
                if (frameLayout2 != null && frameLayout2.getContext() != null) {
                    Context context = frameLayout2.getContext();
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                    intent.addFlags(603979776);
                    if (intent.resolveActivity(context.getPackageManager()) != null) {
                        context.startActivity(intent);
                        c("tracking_link_load", str2);
                        JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("Started PlayStore");
                        logDebug.withData("url", str);
                        logDebug.withTag(xf.a);
                        logDebug.log();
                        zB = true;
                    } else {
                        JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("No App Market installed, or market deeplink changed");
                        logWarn.withData("url", str);
                        logWarn.withTag(xf.a);
                        logWarn.log();
                    }
                }
            }
        }
        if (this.u.getAndSet(true)) {
            JoeLogger.Log logWarn2 = ((JoeLogger) e7.a.getValue()).warn("Task already timed out.");
            logWarn2.withTag(xf.a);
            logWarn2.log();
            return;
        }
        this.e.cancel();
        WebView webView = (WebView) this.q.get();
        webView.setWebViewClient(new WebViewClient());
        webView.setWebChromeClient(null);
        webView.stopLoading();
        webView.setVisibility(4);
        JoeLogger.Log logDebug2 = ((JoeLogger) e7.a.getValue()).debug("Finished loading");
        logDebug2.withData("trackingLink", this.f3068i);
        logDebug2.withTag(xf.a);
        logDebug2.log();
        synchronized (this.g) {
            this.g.notifyAll();
        }
        if (this.n != pf.CLICK || (nfVar = this.o) == null) {
            return;
        }
        String str3 = this.j;
        if (zB) {
            nfVar.onSuccess(str3);
        } else {
            nfVar.onError(str3);
        }
    }

    public final boolean b(String str, String str2) {
        FrameLayout frameLayout = (FrameLayout) this.p.get();
        if (frameLayout != null && frameLayout.getContext() != null) {
            Context context = frameLayout.getContext();
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addFlags(603979776);
            intent.setPackage("com.android.vending");
            if (intent.resolveActivity(context.getPackageManager()) != null) {
                context.startActivity(intent);
                c("tracking_link_load", str2);
                JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("Started PlayStore");
                logDebug.withData("url", str);
                logDebug.withTag(xf.a);
                logDebug.log();
                return true;
            }
            JoeLogger.Log logError = ((JoeLogger) e7.a.getValue()).error("Play Store not installed, or market deeplink changed");
            logError.withData("url", str);
            logError.withTag(xf.a);
            logError.log();
            c("tracking_link_load_no_playstore", str2);
        }
        return false;
    }

    public final void c() {
        String str;
        if (this.r.getAndIncrement() >= this.b) {
            if (this.n != pf.CLICK) {
                a((String) this.t.get(), "too_many_retries");
                return;
            }
            if (!this.y) {
                b("too_many_retries");
            }
            if (this.y) {
                str = this.f3068i;
            } else {
                str = "market://details?id=" + this.j;
            }
            a(str, "too_many_retries");
            return;
        }
        Lazy lazy = e7.a;
        JoeLogger.Log logDebug = ((JoeLogger) lazy.getValue()).debug("Retry");
        logDebug.withData("retries", this.r);
        LogTag logTag = xf.a;
        logDebug.withTag(logTag);
        logDebug.log();
        this.s.set(0);
        WebView webView = (WebView) this.q.get();
        String userAgentString = (String) ((cf) z3.Z.getValue()).a(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, String.class, null);
        if (userAgentString == null || userAgentString.isEmpty()) {
            userAgentString = webView.getSettings().getUserAgentString();
        }
        JoeLogger.Log logDebug2 = ((JoeLogger) lazy.getValue()).debug("Preparing WebView");
        logDebug2.withData(TJAdUnitConstants.String.USER_AGENT, webView.getSettings().getUserAgentString());
        logDebug2.withTag(logTag);
        logDebug2.log();
        String strSubstring = userAgentString.substring(userAgentString.length() - 2);
        if (strSubstring.equals(" .") || strSubstring.equals(" ,") || strSubstring.equals(" :")) {
            userAgentString = jl5.d(2, 0, userAgentString);
        }
        int iOrdinal = this.n.ordinal();
        if (iOrdinal == 0) {
            userAgentString = userAgentString.concat(" .");
        } else if (iOrdinal == 1) {
            userAgentString = userAgentString.concat(" ,");
        } else if (iOrdinal == 2) {
            userAgentString = userAgentString.concat(" :");
        }
        JoeLogger.Log logDebug3 = ((JoeLogger) lazy.getValue()).debug("Set user agent");
        logDebug3.withData(TJAdUnitConstants.String.USER_AGENT, userAgentString);
        logDebug3.withTag(logTag);
        logDebug3.log();
        webView.getSettings().setUserAgentString(userAgentString);
        webView.loadUrl(AndroidWebViewClient.BLANK_PAGE);
        webView.clearHistory();
        webView.clearFormData();
        webView.clearMatches();
        webView.clearSslPreferences();
        if (this.w) {
            JoeLogger.Log logDebug4 = ((JoeLogger) lazy.getValue()).debug("WebView is already prepared");
            logDebug4.withTag(logTag);
            logDebug4.log();
        } else {
            webView.getSettings().setJavaScriptEnabled(true);
            webView.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
            webView.getSettings().setLoadsImagesAutomatically(false);
            webView.getSettings().setCacheMode(2);
            webView.setWebChromeClient(new rf(this));
            webView.setWebViewClient(new sf(this, webView));
            webView.setVisibility(4);
            this.w = true;
        }
        JoeLogger.Log logDebug5 = ((JoeLogger) lazy.getValue()).debug("Loading URL");
        logDebug5.withData("trackingLink", this.f3068i);
        logDebug5.withTag(logTag);
        logDebug5.log();
        a(this.f3068i);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        wf wfVar = (wf) obj;
        if (wfVar == null) {
            return -1;
        }
        if (wfVar.n.b > this.n.b) {
            return 1;
        }
        return Long.valueOf(this.f).compareTo(Long.valueOf(wfVar.f));
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            synchronized (this.g) {
                try {
                    LogTag logTag = io.adjoe.sdk.internal.o.a;
                    long jCurrentTimeMillis = System.currentTimeMillis() + this.a;
                    xf.b.post(new qf(this));
                    while (System.currentTimeMillis() < jCurrentTimeMillis && !this.u.get()) {
                        this.g.wait(this.a);
                    }
                    xf.b.postDelayed(new tf(this), 1500L);
                    long jCurrentTimeMillis2 = System.currentTimeMillis() + this.a;
                    while (System.currentTimeMillis() < jCurrentTimeMillis2 && this.p.get() != null) {
                        synchronized (this.f3067h) {
                            this.f3067h.wait(this.a);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Unexpected error"), new LogTag[]{xf.a}, e);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LoaderTask{waitTime=");
        sb.append(this.a);
        sb.append(", maxRetries=");
        sb.append(this.b);
        sb.append(", maxRedirects=");
        sb.append(this.c);
        sb.append(", redirectAutoClicksManually=");
        sb.append(this.d);
        sb.append(", waitingTask=");
        sb.append(this.e);
        sb.append(", scheduledAt=");
        sb.append(this.f);
        sb.append(", lock=");
        sb.append(this.g);
        sb.append(", container=");
        sb.append(this.p);
        sb.append(", webView=");
        sb.append(this.q);
        sb.append(", trackingLink='");
        sb.append(this.f3068i);
        sb.append("', appId='");
        sb.append(this.j);
        sb.append("', targetingGroupUUID='");
        sb.append(this.k);
        sb.append("', clickUUID='");
        sb.append(this.l);
        sb.append("', campaignUUID='");
        sb.append(this.m);
        sb.append("', type=");
        sb.append(this.n.a);
        sb.append(", retries=");
        sb.append(this.r);
        sb.append(", redirects=");
        sb.append(this.s);
        sb.append(", currentUrl='");
        sb.append(this.t);
        sb.append("', loadingStart=");
        sb.append(this.v);
        sb.append(", webViewPrepared=");
        return v10.k(sb, this.w, '}');
    }

    public final void b() {
        JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("Destroying WebView");
        logDebug.withTag(xf.a);
        logDebug.log();
        if (this.p.get() != null) {
            ((FrameLayout) this.p.get()).removeAllViews();
        }
        WebView webView = (WebView) this.q.getAndSet(null);
        if (webView != null) {
            webView.setWebViewClient(new WebViewClient());
            webView.stopLoading();
            webView.onPause();
            webView.removeAllViews();
            webView.destroy();
        }
    }

    public final void b(String str) {
        FrameLayout frameLayout = (FrameLayout) this.p.get();
        if (frameLayout == null || frameLayout.getContext() == null) {
            return;
        }
        try {
            z3.b().a(frameLayout.getContext(), this.k, this.l, this.j, this.m, str, (String) this.t.get(), this.f3068i);
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).error("Error while posting failed tracking link"), new LogTag[]{xf.a}, e);
        }
    }

    public static void a(wf wfVar, int i2, String str) {
        JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Failed to load tracking link");
        logWarn.withData(ErrorResponseData.JSON_ERROR_CODE, Integer.valueOf(i2));
        logWarn.withData("failingUrl", str);
        logWarn.withTag(xf.a);
        logWarn.log();
        wfVar.t.set(str);
        if ((i2 == 181472784 || i2 == 181472785) && !wfVar.y) {
            wfVar.b("crash_render_process_gone");
        }
        wfVar.c();
    }

    public final void a(String str) {
        WebView webView = (WebView) this.q.get();
        ((FrameLayout) this.p.get()).getContext();
        if (this.n == pf.AUTO && str.contains("https://prod.adjoe.zone/")) {
            str = Uri.parse(str).buildUpon().appendQueryParameter("type", "1").toString();
        }
        if (str.contains("{gaid}")) {
            str = str.replace("{gaid}", (CharSequence) ((cf) z3.Z.getValue()).a("c", String.class, null));
        }
        String str2 = this.f3068i;
        if (!str2.startsWith("http://play.google.com") && !str2.startsWith("https://play.google.com") && !str2.startsWith("market://")) {
            webView.setVisibility(0);
            webView.loadUrl(str);
        } else {
            JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("We got a market link.");
            logDebug.withTag(xf.a);
            logDebug.log();
            c(this.f3068i);
        }
    }

    public final void a() {
        if (this.q.get() != null) {
            JoeLogger.Log logError = ((JoeLogger) e7.a.getValue()).error("createWebView called with existing WebView");
            logError.withTag(xf.a);
            logError.log();
        }
        Lazy lazy = e7.a;
        JoeLogger.Log logDebug = ((JoeLogger) lazy.getValue()).debug("Creating WebView");
        LogTag logTag = xf.a;
        logDebug.withTag(logTag);
        logDebug.log();
        Context context = ((FrameLayout) this.p.get()).getContext();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1, 17);
        FrameLayout frameLayout = (FrameLayout) this.p.get();
        WebView webView = (WebView) frameLayout.findViewById(708878);
        if (webView == null) {
            JoeLogger.Log logDebug2 = ((JoeLogger) lazy.getValue()).debug("No existing WebView found, creating it new");
            logDebug2.withTag(logTag);
            logDebug2.log();
            webView = new WebView(context.getApplicationContext());
            webView.setId(708878);
            frameLayout.addView(webView, layoutParams);
        }
        this.q.set(webView);
    }

    public static void a(wf wfVar, String str, WebView webView, String str2, Object[] objArr) {
        try {
            JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("logAction");
            logDebug.withData(HandleInvocationsFromAdViewer.KEY_ACTION, str);
            logDebug.withData("url", str2);
            logDebug.withData("additionalInfo", Arrays.toString(objArr));
            logDebug.withTag(xf.a);
            logDebug.log();
            ArrayList arrayList = wfVar.x;
            StringBuilder sb = new StringBuilder("[");
            LogTag logTag = io.adjoe.sdk.internal.o.a;
            sb.append(io.adjoe.sdk.internal.o.a(System.currentTimeMillis()));
            sb.append(" -::- ");
            sb.append(str);
            sb.append(" -::- ");
            sb.append(webView);
            sb.append(" -::- ");
            sb.append(str2);
            sb.append(" -::- ");
            sb.append(Arrays.toString(objArr));
            sb.append("]");
            arrayList.add(sb.toString());
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Unexpected error"), new LogTag[]{xf.a}, e);
        }
    }

    public final void c(String str) {
        String str2;
        this.t.set(str);
        if (this.y) {
            JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("openInBrowser=true, resolving with URL");
            logDebug.withData("url", str);
            logDebug.withTag(xf.a);
            logDebug.log();
            a(str, "resolved");
            return;
        }
        if (!str.startsWith("http://play.google.com") && !str.startsWith("https://play.google.com") && !str.startsWith("market://")) {
            if (!str.startsWith("msew:/") && this.s.incrementAndGet() < this.c) {
                JoeLogger.Log logDebug2 = ((JoeLogger) e7.a.getValue()).debug("Redirect to");
                logDebug2.withData("url", str);
                logDebug2.withTag(xf.a);
                logDebug2.log();
                this.s.incrementAndGet();
                a(str);
                return;
            }
            c();
            return;
        }
        Lazy lazy = e7.a;
        JoeLogger.Log logDebug3 = ((JoeLogger) lazy.getValue()).debug("Play Store URL detected");
        logDebug3.withData("url", str);
        LogTag logTag = xf.a;
        logDebug3.withTag(logTag);
        logDebug3.log();
        String str3 = this.j;
        if ((str3 != null && !str3.isEmpty() && str.contains(this.j)) || (this.j == null && this.n == pf.AUTO)) {
            a(str, "resolved");
            return;
        }
        if (this.n == pf.CLICK) {
            b("resolved_no_appid");
            JoeLogger.Log logDebug4 = ((JoeLogger) lazy.getValue()).debug("Replacing URL with default");
            logDebug4.withTag(logTag);
            logDebug4.log();
            if (this.y) {
                str2 = this.f3068i;
            } else {
                str2 = "market://details?id=" + this.j;
            }
            a(str2, "resolved_no_appid");
            return;
        }
        a(str, "resolved_no_appid");
    }

    public final void c(String str, String str2) {
        FrameLayout frameLayout = (FrameLayout) this.p.get();
        if (frameLayout == null || frameLayout.getContext() == null) {
            return;
        }
        try {
            Context context = frameLayout.getContext();
            HashMap map = new HashMap();
            map.put("tracking_link", this.f3068i);
            map.put("resolved_url", this.t.get());
            map.put("reason", str2);
            map.put(MBridgeConstans.APP_ID, this.j);
            map.put("click_uuid", this.l);
            map.put("targeting_group_uuid", this.k);
            map.put("campaign_uuid", this.m);
            map.put("retries", Integer.valueOf(this.r.get()));
            map.put("redirects", this.s);
            LogTag logTag = io.adjoe.sdk.internal.o.a;
            map.put("duration", Long.valueOf(System.currentTimeMillis() - this.v));
            ((z4) z3.G.getValue()).a(context, new c9(str, d9.SYSTEM, new HashMap(), map, null));
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Unexpected error"), new LogTag[]{xf.a}, e);
        }
    }
}
