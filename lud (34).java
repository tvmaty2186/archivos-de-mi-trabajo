package com.bytedance.sdk.openadsdk.core.widget.ycx;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.jw.fby;
import com.bytedance.sdk.component.jw.ul;
import com.bytedance.sdk.component.utils.pmi;
import com.bytedance.sdk.component.zb.ycx.syc;
import com.bytedance.sdk.component.zb.ycx.xkz;
import com.bytedance.sdk.openadsdk.activity.single.TTCeilingLandingPageActivity;
import com.bytedance.sdk.openadsdk.core.kgy;
import com.bytedance.sdk.openadsdk.core.model.htf;
import com.bytedance.sdk.openadsdk.core.model.ok;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.dj.ry;
import com.bytedance.sdk.openadsdk.utils.dv;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.explorestack.protobuf.openrtb.LossReason;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tiktok.util.UrlConst;
import io.bidmachine.protobuf.EventTypeExtended;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Stack;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lud extends fby.ycx {
    private static final HashSet<String> wwx;
    protected final Context dj;
    private boolean dy;
    private Map<String, Object> ea;
    protected boolean fby;
    private tn htf;
    private ok jc;
    protected boolean jw;
    protected ry lt;
    protected final String lud;
    private boolean ok;
    private com.bytedance.sdk.openadsdk.core.syc.dj.zb pmi;
    private com.bytedance.sdk.openadsdk.common.lud ry;
    protected final kgy sya;
    private final Stack<String> syc;
    private com.bytedance.sdk.openadsdk.xkz.dj thx;
    private JSONObject uh;
    protected boolean ul;
    private TTCeilingLandingPageActivity.ycx wie;
    private String xkz;
    private final boolean ycx;
    private String zb;

    static {
        HashSet<String> hashSet = new HashSet<>();
        wwx = hashSet;
        hashSet.add("png");
        hashSet.add("ico");
        hashSet.add("jpg");
        hashSet.add("gif");
        hashSet.add("svg");
        hashSet.add("jpeg");
    }

    public lud(Context context, kgy kgyVar, String str, ry ryVar, boolean z) {
        this.ul = true;
        this.fby = true;
        this.jw = false;
        if (context != null && context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        this.dj = context;
        this.sya = kgyVar;
        this.lud = str;
        this.lt = ryVar;
        this.ycx = z;
        this.syc = new Stack<>();
    }

    public static String dj(String str) {
        int iLastIndexOf;
        if (str != null && (iLastIndexOf = str.lastIndexOf(46)) >= 0 && iLastIndexOf != str.length() - 1) {
            String strSubstring = str.substring(iLastIndexOf);
            if (wwx.contains(strSubstring.toLowerCase(Locale.getDefault()))) {
                return "image/".concat(strSubstring);
            }
        }
        return null;
    }

    private boolean lud(String str) {
        if (htf.ea(this.htf)) {
            return TextUtils.equals(this.htf.lbb(), str);
        }
        return false;
    }

    private WebResourceResponse ycx(WebResourceRequest webResourceRequest, String str, String str2) {
        try {
            String strReplace = webResourceRequest.getUrl().toString().replace(str, str2);
            Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
            com.bytedance.sdk.component.zb.ycx.ok.ycx ycxVarYcx = new com.bytedance.sdk.component.zb.ycx.ok.ycx().ycx().zb(strReplace).ycx("pixel_web").ycx(10);
            String cookie = CookieManager.getInstance().getCookie(UrlConst.HTTPS.concat(String.valueOf(str)));
            if (cookie != null) {
                ycxVarYcx.zb("Cookie", cookie);
            }
            if (requestHeaders != null) {
                for (Map.Entry<String, String> entry : requestHeaders.entrySet()) {
                    ycxVarYcx.zb(entry.getKey(), entry.getValue());
                }
            }
            xkz xkzVarZb = com.bytedance.sdk.openadsdk.htf.zb.zb().sya().fby().ycx(ycxVarYcx.zb()).zb();
            if (xkzVarZb == null) {
                return null;
            }
            int iSya = xkzVarZb.sya();
            syc sycVarLt = xkzVarZb.lt();
            return new WebResourceResponse(sycVarLt.lud() != null ? sycVarLt.lud().ycx() : "", sycVarLt.lt(), iSya, xkzVarZb.lud(), ycx.ycx(xkzVarZb.jc(), str), sycVarLt.sya());
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+SSRBLl9iZdP1UuFFLc=", "b9oakAGKYMKXadtUiR+0", "S/wijRqObNaVT8RJ", 263);
            return null;
        }
    }

    private void zb(Intent intent, String str, String str2) {
        Context context = this.dj;
        if (context == null || context.getApplicationContext() == null) {
            ycx(str, str2, -6, "context is null");
            return;
        }
        PackageManager packageManager = this.dj.getApplicationContext().getPackageManager();
        ActivityInfo activityInfoResolveActivityInfo = intent.resolveActivityInfo(packageManager, 65536);
        if (activityInfoResolveActivityInfo == null) {
            ycx(intent, str, str2, packageManager);
            return;
        }
        if (!activityInfoResolveActivityInfo.exported) {
            ycx(str, str2, -1, "exported is false");
            return;
        }
        intent.setFlags(intent.getFlags() & (-196));
        HashSet hashSet = new HashSet();
        hashSet.add("android.intent.action.CHOOSER");
        hashSet.add("android.intent.action.SEND");
        hashSet.add("android.intent.action.SEND_MULTIPLE");
        hashSet.add("android.media.action.IMAGE_CAPTURE");
        hashSet.add("android.media.action.IMAGE_CAPTURE_SECURE");
        hashSet.add("android.media.action.VIDEO_CAPTURE");
        if (!hashSet.contains(intent.getAction())) {
            ycx(intent, str, str2);
            return;
        }
        ycx(str, str2, -2, "blockAllowList:" + intent.getAction());
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        super.onLoadResource(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        ry ryVar = this.lt;
        if (ryVar != null) {
            ryVar.ycx(webView, str, this.ycx);
        }
        com.bytedance.sdk.openadsdk.common.lud ludVar = this.ry;
        if (ludVar != null) {
            ludVar.zb(webView, str, this.ycx);
        }
        super.onPageFinished(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        WebView webView2;
        String str2;
        tn tnVar;
        super.onPageStarted(webView, str, bitmap);
        tn tnVar2 = this.htf;
        int iYcx = (tnVar2 != null && tnVar2.yw() && com.bytedance.sdk.openadsdk.dv.lud.ycx("opt_web_index", false)) ? oby.ycx(webView) : -1;
        ry ryVar = this.lt;
        if (ryVar != null) {
            webView2 = webView;
            str2 = str;
            ryVar.ycx(webView2, str2, bitmap, this.ycx, iYcx);
        } else {
            webView2 = webView;
            str2 = str;
        }
        com.bytedance.sdk.openadsdk.common.lud ludVar = this.ry;
        if (ludVar != null) {
            ludVar.sya(webView2, str2, this.ycx);
        }
        com.bytedance.sdk.openadsdk.xkz.dj djVar = this.thx;
        if (djVar != null && this.ycx) {
            djVar.ycx(str2);
        }
        if (this.ycx && (tnVar = this.htf) != null && tnVar.yw() && this.htf.hf().zb() >= 2) {
            if (!TextUtils.isEmpty(str2) && !str2.equals(this.xkz)) {
                if (this.syc.contains(str2)) {
                    while (!str2.equals(this.syc.peek())) {
                        this.syc.pop();
                    }
                } else {
                    this.syc.push(str2);
                }
            }
            this.xkz = str2;
        }
        if (!this.fby || this.jw) {
            return;
        }
        this.jw = true;
        ul.ycx(this.dj).ycx(true).zb(webView2.getSettings().getBuiltInZoomControls()).ycx(webView2);
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(23)
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        if (this.lt == null || webResourceError == null) {
            return;
        }
        Uri url = webResourceRequest.getUrl();
        String string = url != null ? url.toString() : "";
        Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
        String str = requestHeaders.containsKey("accept") ? requestHeaders.get("accept") : "";
        this.lt.ycx(webView, webResourceError.getErrorCode(), String.valueOf(webResourceError.getDescription()), string, str, webResourceRequest.isForMainFrame());
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(21)
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        if (this.lt == null || webResourceResponse == null) {
            return;
        }
        Uri url = webResourceRequest.getUrl();
        String string = url != null ? url.toString() : "";
        Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
        String str = requestHeaders.containsKey("accept") ? requestHeaders.get("accept") : "";
        this.lt.ycx(webView, webResourceResponse.getStatusCode(), String.valueOf(webResourceResponse.getReasonPhrase()), string, str, webResourceRequest.isForMainFrame());
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        if (sslErrorHandler != null) {
            try {
                sslErrorHandler.cancel();
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+SSRBLl9iZdP1UuFFLc=", "b9oakAGKYMKXadtUiR+0", "VOAfkAC5YNGFTuROgDSyOlT8", EventTypeExtended.EVENT_TYPE_EXTENDED_ACCEPT_INVITATION_VALUE);
            }
        }
        if (this.lt != null) {
            int primaryError = 0;
            String strConcat = "SslError: unknown";
            String url = null;
            if (sslError != null) {
                try {
                    primaryError = sslError.getPrimaryError();
                    strConcat = "SslError: ".concat(String.valueOf(sslError));
                    url = sslError.getUrl();
                } catch (Throwable th2) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+SSRBLl9iZdP1UuFFLc=", "b9oakAGKYMKXadtUiR+0", "VOAfkAC5YNGFTuROgDSyOlT8", 628);
                }
            }
            String str = url;
            this.lt.ycx(webView, primaryError, strConcat, str, dj(str), true);
        }
    }

    @Override // com.bytedance.sdk.component.jw.fby.ycx, android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        try {
            com.bytedance.sdk.component.adexpress.lud.lud.ycx().zb();
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+SSRBLl9iZdP1UuFFLc=", "b9oakAGKYMKXadtUiR+0", "VOAfkA24bNWwWNheiQKzD1TgKA==", 749);
        }
        return super.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        tn tnVar;
        try {
            String host = webResourceRequest.getUrl().getHost();
            if (webResourceRequest.getMethod().equalsIgnoreCase("GET") && (tnVar = this.htf) != null && !tnVar.ae().isEmpty() && this.htf.ae().containsKey(host)) {
                String str = this.htf.ae().get(host);
                if (!TextUtils.isEmpty(str)) {
                    return ycx(webResourceRequest, host, str);
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+SSRBLl9iZdP1UuFFLc=", "b9oakAGKYMKXadtUiR+0", "SOYigA+4QMmUT8VeiQG0Gl7/OJAQqA==", LossReason.LOSS_REASON_CREATIVE_FILTERED_ANIMATION_TOO_LONG_VALUE);
        }
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        lud ludVar;
        String str2;
        Intent uri;
        ry ryVar = this.lt;
        if (ryVar != null) {
            ryVar.ycx(str, this.ycx);
        }
        com.bytedance.sdk.openadsdk.common.lud ludVar2 = this.ry;
        if (ludVar2 != null) {
            ludVar2.ycx(webView, str, this.ycx);
        }
        com.bytedance.sdk.openadsdk.xkz.dj djVar = this.thx;
        if (djVar != null && this.ycx) {
            djVar.zb(str);
        }
        if (ycx(webView, str)) {
            return true;
        }
        tn tnVar = this.htf;
        if (tnVar != null && tnVar.uh() == 1 && ((com.bytedance.sdk.openadsdk.thx.ycx.ycx.zb.ycx(str, this.htf) || com.bytedance.sdk.openadsdk.thx.ycx.ycx.zb.ycx(this.htf, str)) && com.bytedance.sdk.openadsdk.thx.ycx.ycx.zb.zb(this.htf, this.dj, true))) {
            return true;
        }
        try {
            Uri uri2 = Uri.parse(str);
            String lowerCase = uri2.getScheme().toLowerCase();
            if ("bytedance".equals(lowerCase)) {
                com.bytedance.sdk.openadsdk.utils.htf.ycx(uri2, this.sya);
                return true;
            }
            if (sya(str)) {
                return true;
            }
            if (pmi.ycx(str)) {
                ludVar = this;
                str2 = str;
                return super.shouldOverrideUrlLoading(webView, str2);
            }
            try {
                if (htf.ea(this.htf)) {
                    ycx(lowerCase, str);
                    return true;
                }
                try {
                    if (str.startsWith("intent:")) {
                        uri = Intent.parseUri(str, 1);
                    } else if (str.startsWith("android-app:")) {
                        uri = Intent.parseUri(str, 2);
                    } else {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        intent.setData(uri2);
                        uri = intent;
                    }
                    uri.addFlags(268435456);
                    if (com.bytedance.sdk.openadsdk.dv.lud.ycx("intent_safe_jump", 0) == 1) {
                        ycx(uri, lowerCase, str);
                    } else {
                        zb(uri, lowerCase, str);
                    }
                    ludVar = this;
                    str2 = str;
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+SSRBLl9iZdP1UuFFLc=", "b9oakAGKYMKXadtUiR+0", "SOYigA+4RtGFWMVUiBSVOlfCIpQHtWfA", 342);
                    com.bytedance.sdk.component.utils.htf.ycx("WebChromeClient", "parseUri", th);
                    ludVar = this;
                    str2 = str;
                    ludVar.ycx(lowerCase, false, 1, th.getMessage(), str2);
                }
                com.bytedance.sdk.openadsdk.core.syc.dj.zb zbVar = ludVar.pmi;
                if (zbVar != null) {
                    zbVar.dqs();
                }
                return true;
            } catch (Throwable th2) {
                th = th2;
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+SSRBLl9iZdP1UuFFLc=", "b9oakAGKYMKXadtUiR+0", "SOYigA+4RtGFWMVUiBSVOlfCIpQHtWfA", 353);
                kgy kgyVar = ludVar.sya;
                if (kgyVar != null && kgyVar.lt()) {
                    return true;
                }
                return super.shouldOverrideUrlLoading(webView, str2);
            }
        } catch (Throwable th3) {
            th = th3;
            ludVar = this;
            str2 = str;
        }
    }

    public boolean sya(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            if (!"play.google.com".equals(uri.getHost())) {
                return false;
            }
            if (htf.ea(this.htf) && this.uh == null && this.jc == null) {
                return true;
            }
            Intent intent = new Intent("android.intent.action.VIEW");
            if (!(this.dj instanceof Activity)) {
                intent.addFlags(268435456);
            }
            intent.setData(uri);
            intent.setPackage("com.android.vending");
            this.dj.startActivity(intent);
            sya();
            this.uh = null;
            this.jc = null;
            return true;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+SSRBLl9iZdP1UuFFLc=", "b9oakAGKYMKXadtUiR+0", "Uv0ChQayTsiPTdtYvB2hMQ==", 659);
            return false;
        }
    }

    public lud(Context context, kgy kgyVar, String str, com.bytedance.sdk.openadsdk.common.lud ludVar, ry ryVar, boolean z) {
        this(context, kgyVar, str, ryVar, z);
        this.ry = ludVar;
    }

    public lud(Context context, kgy kgyVar, String str, com.bytedance.sdk.openadsdk.common.lud ludVar, ry ryVar, boolean z, boolean z2, TTCeilingLandingPageActivity.ycx ycxVar) {
        this(context, kgyVar, str, ludVar, ryVar, z);
        this.dy = z2;
        this.wie = ycxVar;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i2, String str, String str2) {
        super.onReceivedError(webView, i2, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        ry ryVar = this.lt;
        if (ryVar != null) {
            ryVar.zb(webView, str, this.ycx);
        }
        com.bytedance.sdk.openadsdk.common.lud ludVar = this.ry;
        if (ludVar != null) {
            ludVar.ycx(webView, str);
        }
        return super.shouldInterceptRequest(webView, str);
    }

    public void sya() {
        if (TextUtils.isEmpty(this.zb) || !htf.jc(this.htf) || this.ok) {
            return;
        }
        ok okVar = this.jc;
        if (okVar != null) {
            com.bytedance.sdk.openadsdk.dj.sya.ycx("click", this.htf, okVar, this.zb, true, this.ea, 1);
            this.ok = true;
            return;
        }
        JSONObject jSONObject = this.uh;
        if (jSONObject != null) {
            com.bytedance.sdk.openadsdk.dj.sya.ycx(this.htf, this.zb, "click", jSONObject);
            this.ok = true;
        }
    }

    public ry zb() {
        return this.lt;
    }

    public void zb(JSONObject jSONObject) {
        this.uh = jSONObject;
    }

    public boolean zb(String str) {
        String strSya;
        String strYcx;
        if (this.dj == null) {
            return false;
        }
        tn tnVar = this.htf;
        if (tnVar != null && tnVar.znc() != null) {
            strSya = this.htf.znc().sya();
            strYcx = this.htf.znc().ycx();
        } else {
            strSya = "";
            strYcx = "";
        }
        Context context = this.dj;
        tn tnVar2 = this.htf;
        return com.bytedance.sdk.openadsdk.thx.ycx.ycx.ycx.ycx(context, str, tnVar2, oby.zb(tnVar2), null, true) || com.bytedance.sdk.openadsdk.thx.ycx.ycx.zb.ycx(this.htf, strSya, this.dj, this.zb, (Map<String, Object>) null) || com.bytedance.sdk.openadsdk.thx.ycx.ycx.zb.ycx(this.dj, strYcx, strSya, this.zb, this.htf);
    }

    public void ycx(ok okVar) {
        this.jc = okVar;
    }

    public void ycx(Map<String, Object> map) {
        this.ea = map;
    }

    public void ycx(String str) {
        this.zb = str;
    }

    public void ycx(tn tnVar) {
        this.htf = tnVar;
    }

    public void ycx(com.bytedance.sdk.openadsdk.xkz.dj djVar) {
        this.thx = djVar;
    }

    private void ycx(Intent intent, final String str, final String str2) {
        com.bytedance.sdk.component.utils.zb.ycx(this.dj, intent, new com.bytedance.sdk.component.utils.zb.InterfaceC0077zb() { // from class: com.bytedance.sdk.openadsdk.core.widget.ycx.lud.1
            @Override // com.bytedance.sdk.component.utils.zb.InterfaceC0077zb
            public void ycx(Throwable th) {
                lud.this.ycx(str, false, 2, th.getMessage(), str2);
            }

            @Override // com.bytedance.sdk.component.utils.zb.InterfaceC0077zb
            public void ycx() {
                lud.this.ycx(str, true, 0, "", str2);
            }
        });
    }

    private void ycx(Intent intent, String str, String str2, PackageManager packageManager) {
        List<ResolveInfo> listQueryIntentActivities;
        if (intent.getComponent() != null) {
            ycx(str, str2, -3, "explicit component not found");
            return;
        }
        if (!TextUtils.isEmpty(intent.getPackage()) && ((listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536)) == null || listQueryIntentActivities.isEmpty())) {
            ycx(str, str2, -4, "package has no matched activity");
            return;
        }
        List<ResolveInfo> listQueryIntentActivities2 = packageManager.queryIntentActivities(intent, 0);
        if (listQueryIntentActivities2 != null && !listQueryIntentActivities2.isEmpty()) {
            ycx(str, str2, -5, "matched activity without CATEGORY_DEFAULT");
        } else {
            ycx(str, str2, -4, "no matched activity");
        }
    }

    private void ycx(final String str, final String str2, final int i2, final String str3) {
        com.bytedance.sdk.openadsdk.dy.dj.ycx("intent_safe_jump", false, new com.bytedance.sdk.openadsdk.dy.zb() { // from class: com.bytedance.sdk.openadsdk.core.widget.ycx.lud.2
            @Override // com.bytedance.sdk.openadsdk.dy.zb
            public com.bytedance.sdk.openadsdk.dy.ycx.sya ycx() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(CampaignEx.JSON_KEY_ST_TS, System.currentTimeMillis());
                jSONObject.put("scheme", str);
                jSONObject.put("url", str2);
                jSONObject.put("error", i2);
                jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, str3);
                return com.bytedance.sdk.openadsdk.dy.ycx.dj.zb().ycx("intent_safe_jump").zb(jSONObject.toString());
            }
        });
    }

    private void ycx(String str, String str2) {
        if ((lud(str) || "market".equals(str)) && ((this.jc != null || this.uh != null) && zb(str2))) {
            sya();
        }
        this.jc = null;
        this.uh = null;
    }

    private boolean ycx(WebView webView, String str) {
        if (!oby.dj(this.htf) || this.htf.hf() == null || webView == null) {
            return false;
        }
        int iZb = this.htf.hf().zb();
        int size = this.syc.size();
        if (this.dy) {
            size++;
        }
        if (size + 1 != iZb) {
            return false;
        }
        dv.ycx(this.dj, str, this.htf, com.bytedance.sdk.openadsdk.dj.zb.ycx.dj, true);
        TTCeilingLandingPageActivity.ycx ycxVar = this.wie;
        if (ycxVar != null) {
            ycxVar.ycx();
        }
        return true;
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.syc.dj.zb zbVar) {
        this.pmi = zbVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(final String str, final boolean z, final int i2, final String str2, final String str3) {
        com.bytedance.sdk.openadsdk.dj.sya.ycx(System.currentTimeMillis(), this.htf, this.zb, "lp_not_http_open", new com.bytedance.sdk.openadsdk.dy.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.core.widget.ycx.lud.3
            @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
            public JSONObject ycx() {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("schema", str);
                    jSONObject.put("jump_url", str3);
                    jSONObject.put("success", z);
                    jSONObject.put("error_type", i2);
                    jSONObject.put("error_reason", str2);
                    return jSONObject;
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+SSRBLl9iZdP1UuFFLc=", "b9oakAGKYMKXadtUiR+0bAg=", "XOs5pQK7Q9SPRPNcmBA=", 734);
                    return null;
                }
            }
        });
    }
}
