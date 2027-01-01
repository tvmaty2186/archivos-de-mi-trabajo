package com.bytedance.sdk.component.jw;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.DownloadListener;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import com.bytedance.sdk.component.utils.bhi;
import com.bytedance.sdk.component.utils.dv;
import com.bytedance.sdk.component.utils.tn;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.b;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.EventTypeExtended;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class fby extends FrameLayout {
    private int aeu;
    private float av;
    private float bhi;
    private long dc;
    private com.bytedance.sdk.component.jw.zb.ycx dj;
    private boolean dv;
    private AtomicBoolean dwi;
    private com.bytedance.sdk.component.jw.ycx.InterfaceC0071ycx dy;
    private long ea;
    private float fby;
    private sya hf;
    private boolean htf;
    private Context ifb;
    private long jc;
    private float jw;
    private AttributeSet kgy;
    private JSONObject lt;
    private String lud;
    private dj nji;
    private AtomicBoolean oby;
    private long ok;
    private WebViewClient oty;
    private List<String> pmi;
    private float rmf;
    private dv rmy;
    private boolean ry;
    public int sya;
    private View syc;
    private long sz;
    private boolean thx;
    private boolean tn;
    private lud tru;
    private com.bytedance.sdk.component.jw.dj uh;
    private boolean ul;
    private com.bytedance.sdk.component.jw.ycx wie;
    private boolean wwx;
    private volatile WebView xkz;
    private zb xz;
    public int ycx;
    private AtomicBoolean yzp;
    public int zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface dj {
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes4.dex */
    public enum sya {
        ADS(b.JSON_KEY_ADS),
        ADS_V3("ads_v3"),
        ADS_V4("ads_v4"),
        ENDCARD(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD),
        USER_AGENT("ua"),
        PLAYABLE("playable"),
        DSP("dsp"),
        PRIVACY("privacy"),
        VAST_ENDCARD("vast_endcard"),
        EASY_PLAYABLE("easy_playable"),
        LANDING_PAGE("landing_page"),
        LANDING_PAGE_CEILING("landing_page_ceiling"),
        LANDING_PAGE_WITH_VIDEO("landing_page_with_video"),
        LANDING_PAGE_DIRECT("landing_page_direct"),
        LANDING_PAGE_PRE_RENDER("landing_page_pre_render");

        public final String dy;

        sya(String str) {
            this.dy = str;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx extends WebViewClient {
        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            ycx ycxVar;
            final WebView webView2;
            final RenderProcessGoneDetail renderProcessGoneDetail2;
            if ((webView instanceof lt) && bhi.ycx()) {
                final String originalUrl = webView.getOriginalUrl();
                final String url = webView.getUrl();
                ycxVar = this;
                webView2 = webView;
                renderProcessGoneDetail2 = renderProcessGoneDetail;
                tn.ycx("webview_render_exception", new tn.ycx() { // from class: com.bytedance.sdk.component.jw.fby.ycx.1
                    @Override // com.bytedance.sdk.component.utils.tn.ycx
                    public JSONObject ycx() {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            ViewParent parent = webView2.getParent();
                            if (parent instanceof fby) {
                                jSONObject.put("source", ((fby) parent).getScene());
                            }
                            if (Build.VERSION.SDK_INT >= 26) {
                                jSONObject.put("did_crash", renderProcessGoneDetail2.didCrash());
                                jSONObject.put("render_priority", renderProcessGoneDetail2.rendererPriorityAtExit());
                            }
                            jSONObject.put("original_url", originalUrl);
                            jSONObject.put("url", url);
                            return jSONObject;
                        } catch (Throwable th) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKXDvNYihC1JE/ZKJc1tWzQo0beWIIF5Hk=", "XOsjkBG9fcKqefhzoxOqLVj6HZQRvWTU", 1284);
                            return jSONObject;
                        }
                    }
                });
            } else {
                ycxVar = this;
                webView2 = webView;
                renderProcessGoneDetail2 = renderProcessGoneDetail;
            }
            if (Build.VERSION.SDK_INT < 26) {
                return super.onRenderProcessGone(webView2, renderProcessGoneDetail2);
            }
            if (webView2 == null) {
                return true;
            }
            webView2.post(new Runnable() { // from class: com.bytedance.sdk.component.jw.fby.ycx.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        ViewGroup viewGroup = (ViewGroup) webView2.getParent();
                        if (viewGroup != null) {
                            viewGroup.removeView(webView2);
                        }
                        webView2.destroy();
                    } catch (Exception e) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKXDvNYihC1JE/ZKJc1tWzQo0beWIIF5Ho=", "Sfsj", 1339);
                    }
                }
            });
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface zb {
    }

    public fby(Context context, boolean z, sya syaVar) {
        super(ycx(context));
        this.fby = 0.0f;
        this.jw = 0.0f;
        this.jc = 0L;
        this.ea = 0L;
        this.ok = 0L;
        this.ry = false;
        this.bhi = 20.0f;
        this.rmf = 50.0f;
        this.yzp = new AtomicBoolean();
        this.dwi = new AtomicBoolean();
        this.oby = new AtomicBoolean();
        this.ifb = context;
        this.hf = syaVar;
        if (z) {
            return;
        }
        try {
            this.xkz = ycx((AttributeSet) null, 0);
            ul();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "B+cjnBfi", 206);
        }
        zb(ycx(context));
    }

    private void htf() {
        if (this.rmy == null) {
            this.oby.set(false);
            this.rmy = new dv(getContext());
        }
        new Object() { // from class: com.bytedance.sdk.component.jw.fby.1
        };
        this.oby.set(true);
    }

    public static void setDataDirectorySuffix(String str) {
        if (Build.VERSION.SDK_INT >= 28) {
            WebView.setDataDirectorySuffix(str);
        }
    }

    private void setJavaScriptEnabled(String str) {
        WebSettings settings;
        try {
            if (TextUtils.isEmpty(str) || (settings = this.xkz.getSettings()) == null) {
                return;
            }
            if (Uri.parse(str).getScheme().equalsIgnoreCase("file")) {
                settings.setJavaScriptEnabled(false);
            } else {
                settings.setJavaScriptEnabled(true);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5vwKqaPSDWN5NmDSuKVniKJE=", 828);
        }
    }

    private static boolean sya(View view) {
        try {
            Class<?> clsLoadClass = view.getClass().getClassLoader().loadClass("android.support.v4.view.ScrollingView");
            if (clsLoadClass != null && clsLoadClass.isInstance(view)) {
                return true;
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "Uv0elhGzZcuJRNBrhRS3", 707);
        }
        try {
            Class<?> clsLoadClass2 = view.getClass().getClassLoader().loadClass("androidx.core.view.ScrollingView");
            return clsLoadClass2 != null && clsLoadClass2.isInstance(view);
        } catch (Throwable th2) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "Uv0elhGzZcuJRNBrhRS3", 715);
            return false;
        }
    }

    private void uh() {
        if (this.xkz == null) {
            return;
        }
        try {
            this.xkz.removeJavascriptInterface("searchBoxJavaBridge_");
            this.xkz.removeJavascriptInterface("accessibility");
            this.xkz.removeJavascriptInterface("accessibilityTraversal");
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SesgmhW5Q8aWS8RenhiwPHLgOZARumjEhVnkXIoU", 773);
        }
    }

    private void ycx(MotionEvent motionEvent) {
        if (!this.ul || this.dj == null) {
            return;
        }
        if ((this.lud == null && this.lt == null) || motionEvent == null) {
            return;
        }
        try {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.fby = motionEvent.getRawX();
                this.jw = motionEvent.getRawY();
                this.jc = System.currentTimeMillis();
                this.lt = new JSONObject();
                if (this.xkz != null) {
                    this.dc = this.jc;
                    return;
                }
                return;
            }
            if (action == 1 || action == 3) {
                this.lt.put("start_x", String.valueOf(this.fby));
                this.lt.put("start_y", String.valueOf(this.jw));
                this.lt.put("offset_x", String.valueOf(motionEvent.getRawX() - this.fby));
                this.lt.put("offset_y", String.valueOf(motionEvent.getRawY() - this.jw));
                this.lt.put("url", String.valueOf(getUrl()));
                this.lt.put("tag", "");
                this.ea = System.currentTimeMillis();
                if (this.xkz != null) {
                    this.sz = this.ea;
                }
                this.lt.put("down_time", this.jc);
                this.lt.put("up_time", this.ea);
                if (com.bytedance.sdk.component.jw.ycx.ycx.ycx().zb() != null) {
                    long j = this.ok;
                    long j2 = this.jc;
                    if (j != j2) {
                        this.ok = j2;
                        com.bytedance.sdk.component.jw.ycx.ycx.ycx().zb().ycx(this.dj, this.lud, "in_web_click", this.lt, this.ea - this.jc);
                    }
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOsjkS+9Z8OJRNBtjRalDU3rI4E=", 1229);
        }
    }

    private static boolean zb(View view) {
        try {
            Class<?> clsLoadClass = view.getClass().getClassLoader().loadClass("android.support.v4.view.ViewPager");
            if (clsLoadClass != null && clsLoadClass.isInstance(view)) {
                return true;
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "Uv0bnAarWcaHT8U=", 687);
        }
        try {
            Class<?> clsLoadClass2 = view.getClass().getClassLoader().loadClass("androidx.viewpager.widget.ViewPager");
            return clsLoadClass2 != null && clsLoadClass2.isInstance(view);
        } catch (Throwable th2) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "Uv0bnAarWcaHT8U=", 695);
            return false;
        }
    }

    public void a_(String str) {
        try {
            setJavaScriptEnabled(str);
            this.xkz.loadUrl(str);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "V+EskTauZQ==", 388);
        }
    }

    public void b_(String str) {
        try {
            this.xkz.removeJavascriptInterface(str);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SesgmhW5Q8aWS8RenhiwPHLgOZARumjEhQ==", 911);
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.xkz == null) {
            return;
        }
        try {
            this.xkz.computeScroll();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "WOEghRaobPSDWNhRgA==", 622);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        try {
            return super.dispatchTouchEvent(motionEvent);
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "X+c+hQKoas+0RcJehDS2LVX6", 860);
            return false;
        }
    }

    public boolean dj() {
        return this.tn;
    }

    public void dy() {
        if (this.xkz == null) {
            return;
        }
        sya syaVar = this.hf;
        if (syaVar != sya.ADS && syaVar != sya.ADS_V3 && syaVar != sya.ADS_V4) {
            bhi.ycx(this);
            return;
        }
        try {
            this.xkz.destroy();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "X+s+gRGzcA==", EventTypeExtended.EVENT_TYPE_EXTENDED_WATERFALL_FINISHED_VALUE);
        }
    }

    public boolean ea() {
        if (this.xkz == null) {
            return false;
        }
        try {
            return this.xkz.canGoForward();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "WO8jsgyaZtWXS8VZ", 456);
            return false;
        }
    }

    public void fby() {
        try {
            this.xkz.stopLoading();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SPoihS+zaMOJRNA=", 421);
        }
    }

    public View getArbitrageLoadingView() {
        return this.syc;
    }

    public int getContentHeight() {
        if (this.xkz == null) {
            return 0;
        }
        try {
            return this.xkz.getContentHeight();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "XOs5tgyyfcKOXv9YhRaoPA==", 539);
            return 1;
        }
    }

    public long getLandingPageClickBegin() {
        return this.dc;
    }

    public long getLandingPageClickEnd() {
        return this.sz;
    }

    public com.bytedance.sdk.component.jw.zb.ycx getMaterialMeta() {
        return this.dj;
    }

    public String getOriginalUrl() {
        String url;
        if (this.xkz == null) {
            return null;
        }
        try {
            String originalUrl = this.xkz.getOriginalUrl();
            return (originalUrl == null || !originalUrl.startsWith("data:text/html") || (url = this.xkz.getUrl()) == null || !url.startsWith("file://")) ? originalUrl : url;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "XOs5uhG1bs6OS9tonh0=", 517);
            return null;
        }
    }

    public int getProgress() {
        if (this.xkz == null) {
            return 0;
        }
        try {
            return this.xkz.getProgress();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "XOs5pRGzbtWFWcQ=", 528);
            return 100;
        }
    }

    public sya getScene() {
        return this.hf;
    }

    public String getUrl() {
        if (this.xkz == null) {
            return null;
        }
        try {
            return this.xkz.getUrl();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "XOs5oBGw", 498);
            return null;
        }
    }

    public String getUserAgentString() {
        if (this.xkz == null) {
            return "";
        }
        try {
            return this.xkz.getSettings().getUserAgentString();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "XOs5oBC5e+aHT9lJvwWyIVXp", 874);
            return "";
        }
    }

    public WebView getWebView() {
        return this.xkz;
    }

    public WebViewClient getWebViewClient() {
        return this.oty;
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    public void jc() {
        try {
            this.xkz.goBack();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "XOEPlAC3", 446);
        }
    }

    public boolean jw() {
        if (this.xkz == null) {
            return false;
        }
        try {
            return this.xkz.canGoBack();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "WO8jsgyeaMSL", 438);
            return false;
        }
    }

    public void lt() {
        try {
            if (this.xkz == null) {
                this.xkz = ycx(this.kgy, 0);
            }
            ul();
            zb(ycx(this.ifb));
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "UuAkgTS5a9GJT8A=", 262);
            th.getMessage();
        }
    }

    public boolean lud() {
        return this.dv;
    }

    public boolean m_() {
        return this.htf;
    }

    public void ok() {
        try {
            this.xkz.goForward();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "XOELmhGraNWE", 464);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.yzp.set(true);
        if (!this.dwi.get() || this.oby.get()) {
            return;
        }
        htf();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.yzp.set(false);
    }

    @Override // android.view.ViewGroup
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ViewParent viewParentYcx;
        try {
            ycx(motionEvent);
            boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            if (motionEvent.getActionMasked() == 2 || motionEvent.getActionMasked() == 0) {
                if (this.ry && (viewParentYcx = ycx(this)) != null) {
                    viewParentYcx.requestDisallowInterceptTouchEvent(true);
                }
            }
            return zOnInterceptTouchEvent;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "VOAEmxe5e8SFWsNpgwSjIH74KJsX", 640);
            return super.onInterceptTouchEvent(motionEvent);
        }
    }

    public void pmi() {
        try {
            this.xkz.pauseTimers();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "S+84hgaIYMqFWMQ=", 1061);
        }
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        try {
            this.xkz.removeAllViews();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SesgmhW5SMuMfN5YmwI=", 1088);
        }
    }

    public void ry() {
        if (this.xkz != null) {
            this.xkz.onResume();
        }
    }

    public void setAllowFileAccess(boolean z) {
        try {
            this.xkz.getSettings().setAllowFileAccess(z);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5tA+wZtCmQ9tYrRKjLUj9", 1045);
        }
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        try {
            super.setAlpha(f);
            this.xkz.setAlpha(f);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5tA+sYcY=", 1029);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i2) {
        try {
            this.xkz.setBackgroundColor(i2);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5twK/YsCSRcJTiDKvJFT8", EventTypeExtended.EVENT_TYPE_EXTENDED_FULLSCREEN_VALUE);
        }
    }

    public void setBuiltInZoomControls(boolean z) {
        try {
            this.xkz.getSettings().setBuiltInZoomControls(z);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5txa1ZdOpRO1SgxyDJ1X6P5oPrw==", 950);
        }
    }

    public void setCacheMode(int i2) {
        try {
            this.xkz.getSettings().setCacheMode(i2);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5tgK/YcKtRdNY", EventTypeExtended.EVENT_TYPE_EXTENDED_CUSTOM_WIN_VALUE);
        }
    }

    public void setCalculationMethod(int i2) {
        this.aeu = i2;
    }

    public void setDatabaseEnabled(boolean z) {
        try {
            this.xkz.getSettings().setDatabaseEnabled(z);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5sQKoaMWBWdJ4ghCiJF7q", 1007);
        }
    }

    public void setDeepShakeValue(float f) {
        this.av = f;
    }

    public void setDefaultFontSize(int i2) {
        try {
            this.xkz.getSettings().setDefaultFontSize(i2);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5sQa6aNKMXvFSggWTIUHr", 990);
        }
    }

    public void setDefaultTextEncodingName(String str) {
        try {
            this.xkz.getSettings().setDefaultTextEncodingName(str);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5sQa6aNKMXuNYlAWFJljhKZwNu0fGjU8=", 982);
        }
    }

    public void setDisplayZoomControls(boolean z) {
        try {
            this.xkz.getSettings().setDisplayZoomControls(z);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5sQqvecuBU+1SgxyDJ1X6P5oPrw==", 798);
        }
    }

    public void setDomStorageEnabled(boolean z) {
        try {
            this.xkz.getSettings().setDomStorageEnabled(z);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5sQyxWtOPWNZaiTSuKVniKJE=", 942);
        }
    }

    public void setDownloadListener(DownloadListener downloadListener) {
        try {
            this.xkz.setDownloadListener(downloadListener);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5sQyrZ8uPS9NxhQK0LVXrPw==", 596);
        }
    }

    public void setIsPreventTouchEvent(boolean z) {
        this.ry = z;
    }

    public void setJavaScriptCanOpenWindowsAutomatically(boolean z) {
        try {
            this.xkz.getSettings().setJavaScriptCanOpenWindowsAutomatically(z);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5vwKqaPSDWN5NmDKhJnT+KJs0tWfDj13EfJkFryVa+iSWArBl3g==", 934);
        }
    }

    public void setLandingPage(boolean z) {
        this.ul = z;
    }

    public void setLandingPageClickBegin(long j) {
        this.dc = j;
    }

    public void setLandingPageClickEnd(long j) {
        this.sz = j;
    }

    @Override // android.view.View
    public void setLayerType(int i2, Paint paint) {
        try {
            if (this.xkz != null) {
                this.xkz.setLayerType(i2, paint);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5uQKlbNW0U8dY", 727);
        }
    }

    public void setLayoutAlgorithm(WebSettings.LayoutAlgorithm layoutAlgorithm) {
        try {
            this.xkz.getSettings().setLayoutAlgorithm(layoutAlgorithm);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5uQKlZtKUa9tagwOpPFPj", 958);
        }
    }

    public void setLoadWithOverviewMode(boolean z) {
        try {
            this.xkz.getSettings().setLoadWithOverviewMode(z);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5uQy9bfCJXt9ymhSyPlLrOrgMuGw=", 966);
        }
    }

    public void setLpPreRender(boolean z) {
        this.htf = z;
    }

    public void setMaterialMeta(com.bytedance.sdk.component.jw.zb.ycx ycxVar) {
        this.dj = ycxVar;
    }

    public void setMediaPlaybackRequiresUserGesture(boolean z) {
        try {
            this.xkz.getSettings().setMediaPlaybackRequiresUserGesture(z);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5uAa4YMawRtZEjhCjI2nrPIAKrmzUtVnST6sUszxO/Cg=", 1069);
        }
    }

    public void setMixedContentMode(int i2) {
        try {
            this.xkz.getSettings().setMixedContentMode(i2);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5uAqkbMOjRdlJiR+0BVTqKA==", 999);
        }
    }

    public void setNetworkAvailable(boolean z) {
        try {
            this.xkz.setNetworkAvailable(z);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5uwaofsiSQfZLjRisKVniKA==", 361);
        }
    }

    public void setOnShakeListener(zb zbVar) {
        this.xz = zbVar;
    }

    @Override // android.view.View
    public void setOverScrollMode(int i2) {
        try {
            if (this.xkz != null) {
                this.xkz.setOverScrollMode(i2);
            }
            super.setOverScrollMode(i2);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5uhW5e/SDWNhRgDyvLF4=", 739);
        }
    }

    public void setPreError(boolean z) {
        this.dv = z;
    }

    public void setPreFinish(boolean z) {
        this.wwx = z;
    }

    public void setPreProgressHundred(boolean z) {
        this.tn = z;
    }

    public void setPreStart(boolean z) {
        this.thx = z;
    }

    public void setRecycler(boolean z) {
        if (this.xkz == null || !(this.xkz instanceof lt)) {
            return;
        }
        ((lt) this.xkz).setRecycled(z);
    }

    public void setSavePassword(boolean z) {
        try {
            this.xkz.getSettings().setSavePassword(z);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5pgKqbPeBWcRKgwOk", 1037);
        }
    }

    public void setShakeValue(float f) {
        this.bhi = f;
    }

    public void setSupportMultipleWindows(boolean z) {
        try {
            this.xkz.getSettings().setSupportMultipleWindows(z);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5phaseciSXvpIgAWpOFfrGpwNuGbQkw==", 1076);
        }
    }

    public void setSupportZoom(boolean z) {
        try {
            this.xkz.getSettings().setSupportZoom(z);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5phaseciSXu1Sgxw=", 918);
        }
    }

    public void setTag(String str) {
        this.lud = str;
        com.bytedance.sdk.component.jw.ycx ycxVar = this.wie;
        if (ycxVar != null) {
            ycxVar.ycx(str);
        }
        com.bytedance.sdk.component.jw.dj djVar = this.uh;
        if (djVar != null) {
            djVar.ycx(str);
        }
    }

    public void setTouchStateListener(dj djVar) {
        this.nji = djVar;
    }

    public void setUseWideViewPort(boolean z) {
        try {
            this.xkz.getSettings().setUseWideViewPort(z);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5oBC5Xs6ET+FUiQaQJ0n6", 926);
        }
    }

    public void setUserAgentString(String str) {
        try {
            this.xkz.getSettings().setUserAgentString(str);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5oBC5e+aHT9lJvwWyIVXp", 974);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        try {
            super.setVisibility(i2);
            if (this.xkz != null) {
                this.xkz.setVisibility(i2);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5owqvYMWJRt5JlQ==", 1019);
        }
    }

    public void setWebChromeClient(WebChromeClient webChromeClient) {
        try {
            this.xkz.setWebChromeClient(webChromeClient);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5oga+Ss+SRdpYrx2pLVX6", EventTypeExtended.EVENT_TYPE_EXTENDED_THIRD_QUARTILE_VALUE);
        }
    }

    public void setWebTouchProxy(lud ludVar) {
        this.tru = ludVar;
        if (this.xkz instanceof lt) {
            ((lt) this.xkz).setWebEventProxy(ludVar);
        }
    }

    public void setWebView(WebView webView) {
        this.xkz = webView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setWebViewClient(WebViewClient webViewClient) {
        try {
            if (webViewClient instanceof dj) {
                setTouchStateListener((dj) webViewClient);
            } else {
                setTouchStateListener(null);
            }
            if (webViewClient == 0) {
                webViewClient = new ycx();
            }
            this.oty = webViewClient;
            this.xkz.setWebViewClient(new jw(this.dy, webViewClient, this.pmi));
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5oga+X86FXfRRhRSuPA==", 585);
        }
    }

    public void setWriggleValue(float f) {
        this.rmf = f;
    }

    public void syc() {
        if (this.xkz == null) {
            return;
        }
        try {
            this.xkz.onPause();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "VOAdlBavbA==", 848);
        }
    }

    public void ul() {
        if (this.xkz != null) {
            removeAllViews();
            setBackground(null);
            try {
                this.xkz.setId(520093704);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "Wuopoga+X86FXQ==", 333);
            }
            addView(this.xkz, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    public void wie() {
        try {
            this.xkz.clearView();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "WOIolBGKYMKX", 1053);
        }
    }

    public void xkz() {
        try {
            this.xkz.clearHistory();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "WOIolBGUYNSURcVE", 561);
        }
    }

    @Override // android.view.View
    public String getTag() {
        return this.lud;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
    }

    public void setJavaScriptEnabled(boolean z) {
        try {
            this.xkz.getSettings().setJavaScriptEnabled(z);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5vwKqaPSDWN5NmDSuKVniKJE=", 790);
        }
    }

    private void zb(Context context) {
        sya(context);
        uh();
        if (bhi.zb()) {
            jc.ycx(this);
        }
    }

    public boolean sya() {
        return this.wwx;
    }

    private static void sya(Context context) {
    }

    public boolean zb() {
        return this.thx;
    }

    public fby(Context context, sya syaVar) {
        this(ycx(context), false, syaVar);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void ycx(boolean z, int i2, int i3, List<Integer> list, int i4, List<String> list2) {
        if (z && this.xkz != null && (this.xkz instanceof lt)) {
            this.wie = new com.bytedance.sdk.component.jw.ycx(this.ifb, i2, i3, list, i4);
            this.pmi = list2;
            if (!TextUtils.isEmpty(this.lud)) {
                this.wie.ycx(this.lud);
            }
            ((lt) this.xkz).setTouchListenerProxy(this.wie);
            this.dy = this.wie.ycx();
        }
    }

    public void ycx(int i2, long j) {
        if (this.xkz == null || !(this.xkz instanceof lt)) {
            return;
        }
        this.uh = new com.bytedance.sdk.component.jw.dj(this.ifb, this.wie, i2, j, this);
        if (!TextUtils.isEmpty(this.lud)) {
            this.uh.ycx(this.lud);
        }
        ((lt) this.xkz).setTouchListenerProxy(this.uh);
    }

    public void ycx(boolean z, View view) {
        if (z) {
            this.syc = view;
            view.setVisibility(8);
            View view2 = this.syc;
            if (view2 == null || view2.getParent() != null) {
                return;
            }
            addView(this.syc, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    private WebView ycx(AttributeSet attributeSet, int i2) {
        Context context = getContext();
        if (bhi.zb(this.hf)) {
            return bhi.zb(context, attributeSet, i2, this.hf);
        }
        if (!(context instanceof MutableContextWrapper)) {
            context = context.getApplicationContext();
        }
        try {
            return i2 == 0 ? new lt(context, attributeSet) : new lt(context, attributeSet, i2);
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "WPwolBe5XsKCfN5Ymw==", Sdk.SDKError.Reason.GENERATE_JSON_DATA_ERROR_VALUE);
            return i2 == 0 ? new lt(context, attributeSet) : new lt(context, attributeSet, i2);
        }
    }

    @TargetApi(19)
    public void ycx(String str, Map<String, String> map) {
        try {
            setJavaScriptEnabled(str);
            this.xkz.loadUrl(str, map);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "V+EskTauZQ==", 379);
        }
    }

    public void ycx(String str, String str2, String str3, String str4, String str5) {
        try {
            setJavaScriptEnabled(str);
            this.xkz.loadDataWithBaseURL(str, str2, str3, str4, str5);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "V+EskSe9fca3Q8NVrhCzLW7cAQ==", TTAdConstant.VIDEO_URL_CODE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ViewParent ycx(View view) {
        ViewParent parent = view.getParent();
        if (!(parent instanceof AbsListView) && !(parent instanceof ScrollView) && !(parent instanceof HorizontalScrollView) && (parent instanceof View)) {
            View view2 = (View) parent;
            if (!zb(view2) && !sya(view2)) {
                return ycx(view2);
            }
        }
        return parent;
    }

    @SuppressLint({"JavascriptInterface"})
    public void ycx(Object obj, String str) {
        try {
            this.xkz.addJavascriptInterface(obj, str);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "WuopvwKqaNSDWN5NmDiuPF78K5QAuQ==", 782);
        }
    }

    private static Context ycx(Context context) {
        return context;
    }
}
