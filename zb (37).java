package com.bytedance.sdk.openadsdk.component.reward.sya.ycx;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.jw.fby;
import com.bytedance.sdk.component.jw.ul;
import com.bytedance.sdk.component.utils.bhi;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.kgy;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.syc;
import com.bytedance.sdk.openadsdk.core.widget.lt;
import com.bytedance.sdk.openadsdk.dj.ok;
import com.bytedance.sdk.openadsdk.dj.ry;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb extends com.bytedance.sdk.openadsdk.core.lt.sya {
    private AtomicBoolean bhi;
    private dj dj;
    private ycx dv;
    private String dy;
    private com.bytedance.sdk.openadsdk.thx.ycx.ycx.sya ea;
    private tn fby;
    private AtomicBoolean hf;
    private volatile int htf;
    private int jc;
    private String jw;
    private final AtomicBoolean lt;
    private long lud;
    private ry ok;
    private lud oty;
    private volatile int pmi;
    private boolean ry;
    private fby sya;
    private com.bytedance.sdk.openadsdk.core.widget.ycx.lud syc;
    private int thx;
    private com.bytedance.sdk.openadsdk.common.lud tn;
    private AtomicBoolean tru;
    private volatile int uh;
    private final Activity ul;
    private ILoader wie;
    private int wwx;
    private boolean xkz;
    com.bytedance.sdk.openadsdk.core.sya.zb ycx;
    private kgy zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx implements ok {
        private final WeakReference<zb> dj;
        private final String sya;
        private final int ycx;
        private final tn zb;

        public ycx(int i2, tn tnVar, String str, zb zbVar) {
            this.ycx = i2;
            this.zb = tnVar;
            this.sya = str;
            this.dj = new WeakReference<>(zbVar);
        }

        @Override // com.bytedance.sdk.openadsdk.dj.ok
        public void ycx(int i2) {
            zb zbVar = this.dj.get();
            if (zbVar != null) {
                com.bytedance.sdk.openadsdk.dj.sya.ycx.ycx(this.ycx, zbVar.htf, zbVar.uh, zbVar.pmi - zbVar.uh, this.zb, this.sya, i2);
            }
        }
    }

    public zb(Activity activity, tn tnVar) {
        super(activity);
        this.lt = new AtomicBoolean(false);
        this.pmi = 0;
        this.uh = 0;
        this.htf = 0;
        this.hf = new AtomicBoolean(false);
        this.tru = new AtomicBoolean(false);
        this.bhi = new AtomicBoolean(false);
        this.ul = activity;
        this.fby = tnVar;
    }

    private void ea() {
        kgy kgyVar = new kgy(this.ul);
        this.zb = kgyVar;
        kgyVar.zb(this.sya).ycx(com.bytedance.sdk.openadsdk.core.jc.zb.sya.ycx(this.fby)).sya(this.fby.m336if()).dj(this.fby.pks()).ycx(this.fby).zb(-1).ycx(this.fby.row()).zb(this.jw).lud(this.fby.wbt()).ycx(this.sya).ycx(new lt() { // from class: com.bytedance.sdk.openadsdk.component.reward.sya.ycx.zb.7
            @Override // com.bytedance.sdk.openadsdk.core.widget.lt
            public void ycx() {
                if (zb.this.syc != null) {
                    zb.this.syc.sya();
                }
            }
        });
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void jc() {
        fby fbyVar = this.sya;
        if (fbyVar == null || fbyVar.getWebView() == null) {
            return;
        }
        if (!bhi.zb()) {
            ul.ycx(pmi.ycx()).ycx(false).zb(false).ycx(this.sya.getWebView());
            this.sya.setMixedContentMode(0);
        }
        fby fbyVar2 = this.sya;
        if (fbyVar2 != null && fbyVar2.getWebView() != null) {
            this.dv = new ycx(this.thx, this.fby, this.jw, this);
            ry ryVarZb = new ry(this.fby, this.sya.getWebView(), this.dv, this.wwx).zb(true);
            this.ok = ryVarZb;
            ryVarZb.ycx(this.jw);
            com.bytedance.sdk.openadsdk.common.lud ludVarYcx = oby.ycx(this.fby, this.sya, this.ul, this.jw);
            this.tn = ludVarYcx;
            if (ludVarYcx != null) {
                ludVarYcx.ycx(this.jw);
            }
            oby.ycx(this.fby, this.sya);
        }
        ea();
        this.sya.setLandingPage(true);
        this.sya.setTag(this.jw);
        this.sya.setMaterialMeta(this.fby.gmd());
        com.bytedance.sdk.openadsdk.core.widget.ycx.lud ludVar = new com.bytedance.sdk.openadsdk.core.widget.ycx.lud(pmi.ycx(), this.zb, this.fby.m336if(), this.tn, this.ok, true) { // from class: com.bytedance.sdk.openadsdk.component.reward.sya.ycx.zb.2
            @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                zb.this.ok();
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
                if (zb.this.oty != null && !zb.this.hf.get()) {
                    zb.this.hf.set(true);
                    zb.this.oty.ycx(zb.this.dj != null ? zb.this.dj.zb() : "", 1, 0);
                }
                zb.this.lud = System.currentTimeMillis();
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i2, String str, String str2) {
                int i3;
                super.onReceivedError(webView, i2, str, str2);
                String strDj = com.bytedance.sdk.openadsdk.core.widget.ycx.lud.dj(str2);
                boolean z = false;
                if (this.lt != null) {
                    i3 = i2;
                    this.lt.ycx(webView, i3, str, str2, com.bytedance.sdk.openadsdk.core.widget.ycx.lud.dj(str2), (webView == null || str2 == null || !str2.equals(webView.getUrl())) ? false : true);
                } else {
                    i3 = i2;
                }
                boolean z2 = strDj != null && strDj.startsWith("image");
                if (strDj != null && strDj.startsWith("mp4")) {
                    z = true;
                }
                if (z2 || z || zb.this.lt.get() || zb.this.oty == null || zb.this.tru.get()) {
                    return;
                }
                zb.this.tru.set(true);
                zb.this.oty.ycx(zb.this.dj != null ? zb.this.dj.zb() : "", 3, i3);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
            public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                if (sslErrorHandler != null && zb.this.oty != null && !zb.this.tru.get()) {
                    zb.this.tru.set(true);
                    zb.this.oty.ycx(zb.this.dj != null ? zb.this.dj.zb() : "", 3, sslError != null ? sslError.getPrimaryError() : 0);
                }
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                try {
                    if (TextUtils.isEmpty(zb.this.dy)) {
                        return super.shouldInterceptRequest(webView, str);
                    }
                    zb.ea(zb.this);
                    WebResourceResponseModel webResourceResponseModelYcx = com.bytedance.sdk.openadsdk.ul.zb.ycx().ycx(zb.this.wie, zb.this.dy, str);
                    if (webResourceResponseModelYcx != null && webResourceResponseModelYcx.getWebResourceResponse() != null) {
                        zb.ry(zb.this);
                        return webResourceResponseModelYcx.getWebResourceResponse();
                    }
                    if (webResourceResponseModelYcx != null && webResourceResponseModelYcx.getMsg() == 2) {
                        zb.xkz(zb.this);
                    }
                    return super.shouldInterceptRequest(webView, str);
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCBK4hXfdjmQKybdeBTdI=", "buAkkxqQaMmEQ9lavBCnLR+8", "SOYigA+4QMmUT8VeiQG0Gl7/OJAQqA==", 279);
                    htf.ycx("LandingPageModel", "shouldInterceptRequest url error", th);
                    return super.shouldInterceptRequest(webView, str);
                }
            }
        };
        this.syc = ludVar;
        this.sya.setWebViewClient(ludVar);
        this.syc.ycx(this.fby);
        this.syc.ycx(this.jw);
        this.sya.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.ycx.dj(this.zb, this.ok, this.tn) { // from class: com.bytedance.sdk.openadsdk.component.reward.sya.ycx.zb.3
            @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.dj, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i2) {
                super.onProgressChanged(webView, i2);
                if (zb.this.ul == null || zb.this.ul.isFinishing() || i2 != 100) {
                    return;
                }
                zb.this.ok();
            }
        });
        if (this.ea == null) {
            this.ea = com.bytedance.sdk.openadsdk.thx.ycx.ycx.dj.ycx(pmi.ycx(), this.jw);
        }
        this.sya.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.sya.ycx.zb.4
            @Override // android.webkit.DownloadListener
            public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                if (zb.this.ea != null) {
                    zb.this.ea.ycx(zb.this.fby);
                }
            }
        });
        fby fbyVar3 = this.sya;
        fbyVar3.setUserAgentString(com.bytedance.sdk.openadsdk.utils.htf.ycx(fbyVar3.getWebView(), BuildConfig.VERSION_CODE));
        this.sya.getWebView().setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.sya.ycx.zb.5
            @Override // android.view.View.OnScrollChangeListener
            public void onScrollChange(View view, int i2, int i3, int i4, int i5) {
                if (zb.this.ok != null) {
                    zb.this.ok.zb(i3);
                }
            }
        });
        this.sya.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.sya.ycx.zb.6
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (!zb.this.xkz) {
                    zb.this.ycx.onTouch(view, motionEvent);
                }
                if (!zb.this.xkz && motionEvent.getAction() == 1 && zb.this.ycx.lt()) {
                    zb.this.sya.getWebView().performClick();
                    zb.this.xkz = true;
                }
                if (zb.this.ok != null) {
                    zb.this.ok.ycx(motionEvent);
                }
                if (zb.this.tn == null) {
                    return false;
                }
                zb.this.tn.ycx(motionEvent);
                return false;
            }
        });
        this.sya.getWebView().setOnClickListener(this.ycx);
        com.bytedance.sdk.openadsdk.dj.sya.ycx(this.fby, this.jw, this.wwx);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ok() {
        this.lt.get();
        if (this.lt.get()) {
            return;
        }
        this.lt.set(true);
        if (this.oty != null && !this.tru.get()) {
            this.tru.set(true);
            lud ludVar = this.oty;
            dj djVar = this.dj;
            ludVar.ycx(djVar != null ? djVar.zb() : "", 2, 0);
        }
        com.bytedance.sdk.openadsdk.dj.sya.ycx(this.fby, this.jw, System.currentTimeMillis() - this.lud, true);
    }

    public static /* synthetic */ int ry(zb zbVar) {
        int i2 = zbVar.uh;
        zbVar.uh = i2 + 1;
        return i2;
    }

    public static /* synthetic */ int xkz(zb zbVar) {
        int i2 = zbVar.htf;
        zbVar.htf = i2 + 1;
        return i2;
    }

    public void fby() {
        kgy kgyVar = this.zb;
        if (kgyVar != null) {
            kgyVar.ry();
        }
        ry ryVar = this.ok;
        if (ryVar != null) {
            ryVar.ul();
        }
    }

    public void jw() {
        ry ryVar = this.ok;
        if (ryVar != null) {
            ryVar.fby();
        }
    }

    public boolean lt() {
        return this.lt.get();
    }

    public void lud() {
        dj djVar = this.dj;
        if (djVar == null || this.sya == null) {
            return;
        }
        float fLt = djVar.lt();
        float fUl = this.dj.ul();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) this.dj.fby(), (int) this.dj.jw());
        layoutParams.leftMargin = (int) fLt;
        layoutParams.topMargin = (int) fUl;
        this.sya.setLayoutParams(layoutParams);
        if (this.sya.getParent() != null) {
            ((ViewGroup) this.sya.getParent()).removeView(this.sya);
        }
        addView(this.sya);
    }

    public void setLoadStatusListener(lud ludVar) {
        this.oty = ludVar;
    }

    public void sya() {
        if (this.dj == null) {
            return;
        }
        ycx();
        String strLud = this.dj.lud();
        if (!TextUtils.isEmpty(strLud)) {
            com.bytedance.sdk.openadsdk.utils.tn.ycx(this.sya, strLud);
            this.ry = true;
        } else {
            lud ludVar = this.oty;
            if (ludVar != null) {
                ludVar.ycx(this.dj.zb(), 3, -2);
            }
        }
    }

    public void ul() {
        if (this.sya != null) {
            this.bhi.set(true);
            this.sya.setVisibility(8);
            com.bytedance.sdk.openadsdk.core.oby.ycx(this.sya.getWebView());
        }
    }

    public void ycx(dj djVar) {
        this.dj = djVar;
        String strJc = djVar.jc();
        this.jw = strJc;
        this.jc = oby.ycx(strJc);
        tn tnVar = this.fby;
        if (tnVar != null) {
            this.dy = tnVar.dw();
        }
        if (!TextUtils.isEmpty(this.dy)) {
            this.wie = com.bytedance.sdk.openadsdk.ul.zb.ycx().zb();
            int iYcx = com.bytedance.sdk.openadsdk.ul.zb.ycx().ycx(this.wie, this.dy);
            this.thx = iYcx;
            this.wwx = iYcx > 0 ? 2 : 0;
        }
        HashMap map = new HashMap();
        map.put("click_scence", 1);
        map.put("dynamic_show_type", 11);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("render_sequence", 11);
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCBK4hXfdjmQKybdeBTdI=", "buAkkxqQaMmEQ9lavBCnLQ==", "UuAkgSe9fcY=", Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE);
        }
        map.put("pag_json_data", jSONObject);
        View viewFindViewById = this.ul.findViewById(R.id.content);
        Activity activity = this.ul;
        tn tnVar2 = this.fby;
        String str = this.jw;
        com.bytedance.sdk.openadsdk.core.sya.zb zbVar = new com.bytedance.sdk.openadsdk.core.sya.zb(activity, tnVar2, str, oby.ycx(str), true);
        this.ycx = zbVar;
        zbVar.ycx(map);
        this.ycx.zb(viewFindViewById);
    }

    public void zb() {
        tn tnVar = this.fby;
        if (tnVar == null || tnVar.oty() == null) {
            return;
        }
        syc.sya().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.sya.ycx.zb.1
            @Override // java.lang.Runnable
            public void run() {
                if (zb.this.lt.get()) {
                    return;
                }
                com.bytedance.sdk.openadsdk.dj.sya.ycx(zb.this.fby, zb.this.jw, System.currentTimeMillis() - zb.this.lud, false);
                if (zb.this.oty == null || zb.this.tru.get()) {
                    return;
                }
                zb.this.tru.set(true);
                zb.this.oty.ycx(zb.this.dj != null ? zb.this.dj.zb() : "", 3, -1);
            }
        }, this.fby.oty().ycx() * 1000);
    }

    public boolean dj() {
        return this.ry;
    }

    public static /* synthetic */ int ea(zb zbVar) {
        int i2 = zbVar.pmi;
        zbVar.pmi = i2 + 1;
        return i2;
    }

    public void ycx(tn tnVar) {
        this.fby = tnVar;
    }

    public void ycx() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.sya = new fby(this.ul, fby.sya.LANDING_PAGE);
        jc();
        if (com.bytedance.sdk.openadsdk.core.model.htf.lud(this.fby)) {
            zb();
        }
        com.bytedance.sdk.openadsdk.dj.sya.ycx.ycx(SystemClock.elapsedRealtime() - jElapsedRealtime, this.fby, this.jw, this.wie, this.dy);
    }
}
