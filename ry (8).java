package com.bytedance.sdk.openadsdk.dj;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.webkit.JavascriptInterface;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.bytedance.sdk.openadsdk.utils.yzp;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ry {
    private static final int[] sya = {10, 30, 50, 75, 100};
    private long aeu;
    private long av;
    private volatile long bba;
    private long bhi;
    private volatile long dc;
    private int dj;
    private volatile boolean dqs;
    private final AtomicBoolean duz;
    private int dv;
    private com.bytedance.sdk.openadsdk.dj.dj.lud dwi;
    private com.bytedance.sdk.openadsdk.core.widget.ycx.lt dy;
    private int ea;
    private final AtomicBoolean fby;
    private final AtomicBoolean giw;
    private String hf;
    private String hpv;
    private boolean htf;
    private WeakReference<WebView> ifb;
    private boolean iq;
    private final AtomicBoolean jc;
    private final AtomicBoolean jw;
    private final int[] kgy;
    private int lt;
    private long lud;
    private long lv;
    private volatile long mp;
    private ok nji;
    private boolean oby;
    private boolean ok;
    private final tn oty;
    private com.bytedance.sdk.openadsdk.wwx.fby pmi;
    private volatile int rl;
    private long rmf;
    private final boolean rmy;
    private String ry;
    private final Context syc;
    private final AtomicInteger sz;
    private int thx;
    private long tn;
    private long tru;
    private volatile long uf;
    private jw uh;
    private final AtomicBoolean ui;
    private final AtomicBoolean ul;
    private final AtomicBoolean ur;
    private String uz;
    private boolean wie;
    private volatile boolean wr;
    private long wwx;
    private String xkz;
    private final AtomicBoolean xym;
    private boolean xz;
    public com.bytedance.sdk.openadsdk.core.widget.ycx.lt.ycx ycx;
    private final AtomicInteger yi;
    private boolean yzp;
    AtomicBoolean zb;
    private int zr;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        private final int[] ycx;

        public ycx(int[] iArr) {
            this.ycx = iArr;
        }

        @JavascriptInterface
        public String getUrl() {
            return "";
        }

        @JavascriptInterface
        public void readPercent(String str) {
            int iIntValue;
            try {
                iIntValue = Float.valueOf(str).intValue();
                if (iIntValue > 100) {
                    iIntValue = 100;
                } else if (iIntValue < 0) {
                    iIntValue = 0;
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "d+8jkQqybveBTdJxgxbkAkjHI4EGrm/Gg08=", "SesskTO5e8SFRMM=", 785);
            }
            int[] iArr = this.ycx;
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            iArr[0] = iIntValue;
        }
    }

    public ry(tn tnVar, WebView webView, boolean z) {
        this.dj = 0;
        this.lud = -1L;
        this.lt = 1;
        this.ul = new AtomicBoolean(false);
        this.fby = new AtomicBoolean(false);
        this.jw = new AtomicBoolean(false);
        this.jc = new AtomicBoolean(false);
        this.ea = -1;
        this.htf = false;
        this.thx = 0;
        this.zb = new AtomicBoolean(false);
        this.hf = "landingpage";
        this.tru = 0L;
        this.bhi = 0L;
        this.av = 0L;
        this.rmf = 0L;
        this.aeu = 0L;
        this.xz = false;
        this.rmy = false;
        int[] iArr = {0};
        this.kgy = iArr;
        this.yzp = false;
        this.oby = false;
        this.dc = 0L;
        this.sz = new AtomicInteger(0);
        this.yi = new AtomicInteger(0);
        this.xym = new AtomicBoolean(false);
        this.rl = 0;
        this.zr = -1;
        this.duz = new AtomicBoolean(false);
        this.ui = new AtomicBoolean(false);
        this.iq = false;
        this.dqs = false;
        this.ur = new AtomicBoolean(false);
        this.wr = false;
        this.giw = new AtomicBoolean(false);
        Context contextYcx = com.bytedance.sdk.openadsdk.core.pmi.ycx();
        this.syc = contextYcx;
        this.oty = tnVar;
        if (webView == null) {
            return;
        }
        this.htf = z;
        WeakReference<WebView> weakReference = new WeakReference<>(webView);
        this.ifb = weakReference;
        WebView webView2 = weakReference.get();
        if (webView2 == null) {
            return;
        }
        if (tnVar != null && tnVar.vy()) {
            com.bytedance.sdk.openadsdk.core.widget.ycx.lt ltVar = new com.bytedance.sdk.openadsdk.core.widget.ycx.lt(webView2, tnVar, contextYcx, this.htf);
            this.dy = ltVar;
            this.ycx = ltVar.sya();
        }
        if (tnVar != null && tnVar.yw() && com.bytedance.sdk.openadsdk.core.settings.ea.zb().tn()) {
            this.uh = new jw(tnVar, webView, this.htf);
        }
        if (webView instanceof com.bytedance.sdk.component.jw.lt) {
            this.lv = ((com.bytedance.sdk.component.jw.lt) webView2).ycx;
        } else {
            this.lv = System.currentTimeMillis();
        }
        try {
            webView2.addJavascriptInterface(new ycx(iArr), "JS_LANDING_PAGE_LOG_OBJ");
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "d+8jkQqybveBTdJxgxY=", "B+cjnBfi", 215);
            htf.ycx("LandingPageLog", "addJavascriptInterface exception", e);
        }
        if (tnVar != null && tnVar.pu() != null) {
            this.lud = tnVar.pu().optLong("page_id", -1L);
        }
        this.hpv = String.valueOf(SystemClock.elapsedRealtime());
    }

    private int ea() {
        WeakReference<WebView> weakReference = this.ifb;
        WebView webView = weakReference != null ? weakReference.get() : null;
        if (webView != null) {
            try {
                WebBackForwardList webBackForwardListCopyBackForwardList = webView.copyBackForwardList();
                return (webBackForwardListCopyBackForwardList == null || webBackForwardListCopyBackForwardList.getCurrentIndex() != 0) ? 0 : 1;
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "d+8jkQqybveBTdJxgxY=", "Uv0LnBGvffeBTdI=", 936);
            }
        }
        return 0;
    }

    private boolean jc() {
        tn tnVar;
        return this.oby && (tnVar = this.oty) != null && tnVar.ifb();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject jw(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            if ("load_start".equals(str) || "load_finish".equals(str) || "progress_load_finish".equals(str)) {
                jSONObject.put("is_reused", this.iq ? 1 : 0);
            }
            if (this.thx == 1) {
                jSONObject.put("is_pre_render", 1);
            }
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "d+8jkQqybveBTdJxgxY=", "WfskmQeMaMCqWdhTqBC0KQ==", 1245);
            return null;
        }
    }

    private void zb(String str, String str2, long j) {
        if (jc() || !this.jw.compareAndSet(false, true)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (str.length() > 200) {
                int iIndexOf = str.indexOf(38, 200);
                int i2 = 300;
                if (iIndexOf == -1 || iIndexOf > 300) {
                    iIndexOf = str.indexOf(63);
                }
                if (iIndexOf != -1 && iIndexOf <= 300) {
                    i2 = iIndexOf;
                }
                str = str.substring(0, i2);
            }
            jSONObject.put("url", str);
            jSONObject.put("type", str2);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "d+8jkQqybveBTdJxgxY=", "SOsjkS+zaMOwWNhanhSzO33nI5wQtA==", 376);
        }
        ycx("load_finish_progress", jSONObject, j);
    }

    public void dj(boolean z) {
        WeakReference<WebView> weakReference = this.ifb;
        WebView webView = weakReference != null ? weakReference.get() : null;
        if (webView != null) {
            try {
                webView.removeJavascriptInterface("JS_LANDING_PAGE_LOG_OBJ");
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "d+8jkQqybveBTdJxgxY=", "VOAJkBCoe8iZ", 667);
                htf.ycx("LandingPageLog", "removeJavascriptInterface exception", e);
            }
        }
        if (this.fby.compareAndSet(false, true)) {
            ycx(z, "1");
            if (this.yzp) {
                sya.ycx(this.oty, this.hf, System.currentTimeMillis() - this.aeu, this.zr, ea());
            }
        } else if (this.lt == 2 && !this.jc.get()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("load_status", this.lt);
                jSONObject.put("max_scroll_percent", this.kgy[0]);
                jSONObject.put("jump_times", this.sz.getAndSet(0));
                jSONObject.put("click_times", this.yi.getAndSet(0));
                jSONObject.putOpt("render_type", "h5");
                jSONObject.putOpt("render_type_2", 0);
            } catch (JSONException e2) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "d+8jkQqybveBTdJxgxY=", "VOAJkBCoe8iZ", 686);
            }
            if (!ul("stay_page")) {
                ycx("stay_page", jSONObject, 0L);
            }
        }
        if ("landingpage".equals(this.hf) || "landingpage_endcard".equals(this.hf) || "landingpage_split_screen".equals(this.hf) || "landingpage_direct".equals(this.hf) || "aggregate_page".equals(this.hf) || "landingpage_split_ceiling".equals(this.hf)) {
            com.bytedance.sdk.openadsdk.lt.zb.ycx().ycx("landingFinish", this.oty, this.hpv);
        }
        this.nji = null;
        this.pmi = null;
        this.dy = null;
        this.uh = null;
        this.ycx = null;
        WeakReference<WebView> weakReference2 = this.ifb;
        if (weakReference2 != null) {
            weakReference2.clear();
            this.ifb = null;
        }
    }

    public void fby() {
        if (("landingpage".equals(this.hf) || "landingpage_endcard".equals(this.hf) || "landingpage_split_screen".equals(this.hf) || "landingpage_direct".equals(this.hf) || "aggregate_page".equals(this.hf) || "landingpage_split_ceiling".equals(this.hf)) && this.lt == 2) {
            if (this.bhi > 0 || !sya()) {
                long jCurrentTimeMillis = System.currentTimeMillis() - Math.max(this.tru, this.bhi);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("load_status", this.lt);
                    jSONObject.put("max_scroll_percent", this.kgy[0]);
                    jSONObject.put("jump_times", this.sz.getAndSet(0));
                    jSONObject.put("click_times", this.yi.getAndSet(0));
                    jSONObject.putOpt("render_type", "h5");
                    jSONObject.putOpt("render_type_2", 0);
                } catch (JSONException e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "d+8jkQqybveBTdJxgxY=", "VOAegQys", 620);
                }
                this.jc.set(true);
                if (!ul("stay_page")) {
                    ycx("stay_page", jSONObject, Math.min(jCurrentTimeMillis, 600000L));
                }
                com.bytedance.sdk.openadsdk.lt.zb.ycx().ycx("landingPause", this.oty, this.hpv);
            }
        }
    }

    public void lt() {
        if (jc() && this.mp > 0 && this.uf > 0 && !this.duz.getAndSet(true)) {
            sya.zb(this.uf - this.mp, this.oty, this.uz, (String) null);
        }
    }

    public void lud() {
        if (jc()) {
            this.mp = SystemClock.elapsedRealtime();
            lt();
        }
    }

    public void sya(String str) {
        if (!this.yzp || this.oty == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("render_type", "h5");
            jSONObject.putOpt("render_type_2", 0);
            int i2 = this.zr;
            if (i2 >= 0) {
                jSONObject.putOpt("preload_status", Integer.valueOf(i2));
            }
            if (TextUtils.isEmpty(str)) {
                str = this.oty.kh();
            }
            jSONObject.put("url", str);
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "d+8jkQqybveBTdJxgxY=", "SesekA24RciBTuRJjQO0", 1020);
        }
        ycx("load_start", jSONObject);
    }

    public void ul() {
        if (this.aeu == 0) {
            this.aeu = System.currentTimeMillis();
        }
        this.tru = System.currentTimeMillis();
        if ("landingpage".equals(this.hf) || "landingpage_endcard".equals(this.hf) || "landingpage_split_screen".equals(this.hf) || "landingpage_direct".equals(this.hf) || "aggregate_page".equals(this.hf)) {
            if (this.ui.compareAndSet(false, true)) {
                com.bytedance.sdk.openadsdk.lt.zb.ycx().ycx("landingStart", this.oty, this.hpv);
            } else {
                com.bytedance.sdk.openadsdk.lt.zb.ycx().ycx("landingContinue", this.oty, this.hpv);
            }
        }
        if ("landingpage".equals(this.hf) || "landingpage_endcard".equals(this.hf) || "landingpage_split_screen".equals(this.hf) || "landingpage_direct".equals(this.hf) || "aggregate_page".equals(this.hf) || "landingpage_split_ceiling".equals(this.hf)) {
            ycx(true, SystemClock.elapsedRealtime());
        }
    }

    public void ycx(WebView webView, String str, boolean z) {
        if (this.wr) {
            return;
        }
        ycx(false, SystemClock.elapsedRealtime());
        com.bytedance.sdk.openadsdk.core.widget.ycx.lt ltVar = this.dy;
        if (ltVar != null && z) {
            ltVar.ycx();
        }
        com.bytedance.sdk.openadsdk.dj.dj.lud ludVar = this.dwi;
        if (ludVar != null) {
            ludVar.lud();
        }
        jw jwVar = this.uh;
        if (jwVar != null && z) {
            jwVar.ycx(str);
        }
        if (webView != null && !this.xz && this.yzp) {
            this.xz = true;
            com.bytedance.sdk.component.utils.xkz.ycx(webView, "javascript:\nfunction sendScroll(){\n   var totalH = document.body.scrollHeight || document.documentElement.scrollHeight;\n   var clientH = window.innerHeight || document.documentElement.clientHeight;\n   var scrollH = document.body.scrollTop || document.documentElement.scrollTop;\n   var validH = scrollH + clientH;\n   var result = (validH/totalH*100).toFixed(2);\n   console.log('LandingPageLogscroll status: (' + scrollH + '+' + clientH + ')/' + totalH + '=' + result);\n   window.JS_LANDING_PAGE_LOG_OBJ.readPercent(result);\n}\nsendScroll();\nwindow.addEventListener('scroll', function(e){\n    sendScroll();\n});");
        }
        if (this.fby.compareAndSet(false, true)) {
            if (this.lt != 3) {
                this.lt = 2;
            }
            this.tru = System.currentTimeMillis();
            boolean z2 = this.lt == 2;
            int iEa = ea();
            if (!z2) {
                ycx(z, "2");
                if (jc()) {
                    sya.ycx(this.oty, this.uz, SystemClock.elapsedRealtime() - this.bba, this.ea, this.ry, this.xkz);
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("error_code", this.ea);
                    jSONObject.put("error_msg", this.ry);
                    jSONObject.put("error_url", this.xkz);
                    jSONObject.put("first_page", iEa);
                    int i2 = this.zr;
                    if (i2 >= 0) {
                        jSONObject.put("preload_status", i2);
                    }
                    jSONObject.putOpt("render_type", "h5");
                    jSONObject.putOpt("render_type_2", 0);
                    jSONObject.put("url", this.oty.kh());
                    jSONObject.put("preload_h5_type", this.oty.oby());
                } catch (Exception e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "d+8jkQqybveBTdJxgxY=", "VOAakAGaYMmJWd9YiA==", 536);
                }
                ycx("load_fail", jSONObject);
                if (this.ok) {
                    jSONObject.remove("render_type");
                    jSONObject.remove("render_type_2");
                    ycx("load_fail_main", jSONObject);
                    return;
                }
                return;
            }
            long j = this.rmf - this.av;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("error_code", this.ea);
                jSONObject2.put("error_msg", this.ry);
                jSONObject2.put("error_url", this.xkz);
                int i3 = this.zr;
                if (i3 >= 0) {
                    jSONObject2.put("preload_status", i3);
                }
                jSONObject2.put("first_page", iEa);
                jSONObject2.putOpt("render_type", "h5");
                jSONObject2.putOpt("render_type_2", 0);
                jSONObject2.put("url", this.oty.kh());
                jSONObject2.put("preload_h5_type", this.oty.oby());
            } catch (Exception e2) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "d+8jkQqybveBTdJxgxY=", "VOAakAGaYMmJWd9YiA==", 494);
            }
            ycx(z, MBridgeConstans.ENDCARD_URL_TYPE_PL);
            long jMin = Math.min(j, 600000L);
            if (jc()) {
                this.uf = SystemClock.elapsedRealtime();
                lt();
                sya.ycx(this.oty, this.uz, this.uf - this.bba);
            } else {
                if (!ul("load_finish") && !this.ur.get()) {
                    ycx("load_finish", jSONObject2, jMin);
                }
                zb(str, "load_finish", jMin);
            }
            ok okVar = this.nji;
            this.nji = null;
            if (okVar != null) {
                okVar.ycx(iEa);
            }
        }
    }

    public void lud(boolean z) {
        this.iq = z;
    }

    public void lud(String str) {
        fby(str);
    }

    private String lt(String str) {
        return "javascript:".concat(String.valueOf(str));
    }

    public void lt(boolean z) {
        this.wr = z;
    }

    public void jw() {
        if (this.giw.getAndSet(true)) {
            return;
        }
        ycx("web_prerender_page_show", new JSONObject());
    }

    public void sya(boolean z) {
        this.oby = z;
    }

    public boolean sya() {
        return this.oby;
    }

    public ry zb(boolean z) {
        this.yzp = z;
        return this;
    }

    public void zb(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.uz = str;
    }

    public com.bytedance.sdk.openadsdk.dj.dj.lud zb() {
        return this.dwi;
    }

    public void zb(WebView webView, String str, boolean z) {
        jw jwVar = this.uh;
        if (jwVar == null || !z) {
            return;
        }
        jwVar.ycx(webView, str);
    }

    public void zb(int i2) {
        com.bytedance.sdk.openadsdk.core.widget.ycx.lt ltVar = this.dy;
        if (ltVar == null || !this.wie) {
            return;
        }
        ltVar.ycx(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject zb(long j) {
        JSONObject jSONObject = new JSONObject();
        if (j > 0) {
            try {
                jSONObject.put("duration", j);
                return jSONObject;
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "d+8jkQqybveBTdJxgxY=", "WfskmQeZcdOqWdhT", 1207);
            }
        }
        return jSONObject;
    }

    private boolean ul(String str) {
        if (this.dqs) {
            return "load_finish".equals(str) || "stay_page".equals(str);
        }
        return false;
    }

    public void ul(boolean z) {
        this.dqs = z;
    }

    private void fby(String str) {
        if (this.yzp && this.oty != null && this.ur.compareAndSet(false, true)) {
            final JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("error_code", this.ea);
                jSONObject.put("error_msg", this.ry);
                jSONObject.put("error_url", this.xkz);
                int i2 = this.zr;
                if (i2 >= 0) {
                    jSONObject.put("preload_status", i2);
                }
                jSONObject.put("first_page", ea());
                jSONObject.putOpt("render_type", "h5");
                jSONObject.putOpt("render_type_2", 0);
                if (TextUtils.isEmpty(str)) {
                    str = this.oty.kh();
                }
                jSONObject.put("url", str);
                jSONObject.put("preload_h5_type", this.oty.oby());
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "d+8jkQqybveBTdJxgxY=", "SOsjkTOubPWFRNNYnj2vKV/IJJsKr2Hilk/ZSQ==", 1147);
            }
            com.bytedance.sdk.openadsdk.wwx.fby fbyVar = this.pmi;
            final int iYzp = fbyVar != null ? fbyVar.yzp() : -1;
            sya.ycx(System.currentTimeMillis(), this.oty, this.hf, "load_finish", new com.bytedance.sdk.openadsdk.dy.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.dj.ry.6
                @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
                public JSONObject sya() {
                    return ry.this.ycx(jSONObject, "load_finish", iYzp);
                }

                @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
                public JSONObject ycx() {
                    try {
                        JSONObject jSONObjectJw = ry.this.jw("load_finish");
                        jSONObjectJw.put("is_retransmit", 1);
                        return jSONObjectJw;
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "d+8jkQqybveBTdJxgxbkfg==", "XOs5pQK7Q9SPRPNcmBA=", 1169);
                        return null;
                    }
                }
            });
            this.fby.set(true);
        }
    }

    public void dj() {
        if (jc()) {
            this.bba = SystemClock.elapsedRealtime();
            sya.ycx(this.oty, this.uz);
        }
    }

    public void dj(String str) {
        if (!this.yzp || this.oty == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            int[] iArr = sya;
            if (i2 >= iArr.length) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("render_type", "h5");
                jSONObject.putOpt("render_type_2", 0);
                int i3 = this.zr;
                if (i3 >= 0) {
                    jSONObject.putOpt("preload_status", Integer.valueOf(i3));
                }
                jSONObject.put("url", TextUtils.isEmpty(str) ? this.oty.kh() : str);
                jSONObject.put("pct", iArr[i2]);
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "d+8jkQqybveBTdJxgxY=", "SesekA24WdWPTcVYnwKMJ1rqC5wNtXrP", 1046);
            }
            ycx("progress_load_finish", jSONObject);
            i2++;
        }
    }

    public ry(tn tnVar, WebView webView) {
        this(tnVar, webView, false);
    }

    public ry(tn tnVar, WebView webView, ok okVar, int i2) {
        this(tnVar, webView);
        this.nji = okVar;
        this.zr = i2;
    }

    public tn ycx() {
        return this.oty;
    }

    public void ycx(boolean z) {
        if (z) {
            this.thx = 1;
        }
    }

    public void ycx(ok okVar) {
        this.nji = okVar;
    }

    public void ycx(long j) {
        this.bhi = j;
    }

    public void ycx(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.widget.ycx.lt ltVar = this.dy;
        if (ltVar != null) {
            ltVar.ycx(str);
        }
        jw jwVar = this.uh;
        if (jwVar != null) {
            jwVar.sya(str);
        }
        this.hf = str;
    }

    public void ycx(int i2) {
        this.zr = i2;
    }

    public void ycx(com.bytedance.sdk.openadsdk.dj.dj.lud ludVar) {
        this.dwi = ludVar;
    }

    public void ycx(com.bytedance.sdk.openadsdk.wwx.fby fbyVar) {
        this.pmi = fbyVar;
    }

    public void ycx(WebView webView, int i2) {
        if (webView == null || this.wr) {
            return;
        }
        if (this.dc == 0) {
            this.dc = SystemClock.elapsedRealtime();
        }
        if (this.av == 0 && i2 > 0) {
            this.av = System.currentTimeMillis();
        } else if (this.rmf == 0 && i2 == 100) {
            this.rmf = System.currentTimeMillis();
        }
        if (this.dj != sya.length && ("landingpage".equals(this.hf) || "landingpage_endcard".equals(this.hf) || "landingpage_split_screen".equals(this.hf) || "landingpage_direct".equals(this.hf) || "aggregate_page".equals(this.hf))) {
            int i3 = this.dj;
            while (true) {
                int[] iArr = sya;
                if (i3 >= iArr.length || i2 < iArr[this.dj]) {
                    break;
                }
                int i4 = i3 + 1;
                this.dj = i4;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("url", webView.getUrl());
                    long j = this.lud;
                    if (j != -1) {
                        jSONObject.put("page_id", j);
                    }
                    jSONObject.putOpt("render_type", "h5");
                    jSONObject.putOpt("render_type_2", 0);
                    jSONObject.put("pct", iArr[i3]);
                } catch (Exception e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "d+8jkQqybveBTdJxgxY=", "VOAakAGMe8iHWNJOnw==", 346);
                }
                ycx("progress_load_finish", jSONObject);
                i3 = i4;
            }
        }
        if (i2 == 100) {
            ycx(false, SystemClock.elapsedRealtime());
            zb(webView.getUrl(), "progress", Math.min(this.rmf - this.av, 600000L));
        }
    }

    public void ycx(WebView webView, String str, Bitmap bitmap, boolean z, int i2) {
        if (this.wr) {
            return;
        }
        this.wie = z;
        this.dv++;
        com.bytedance.sdk.openadsdk.core.widget.ycx.lt ltVar = this.dy;
        if (ltVar != null && z) {
            ltVar.zb(str);
            this.dy.zb();
        }
        jw jwVar = this.uh;
        if (jwVar != null && z) {
            jwVar.ycx(str, i2);
        }
        WeakReference<WebView> weakReference = this.ifb;
        WebView webView2 = weakReference != null ? weakReference.get() : null;
        if (webView2 != null) {
            try {
                WebBackForwardList webBackForwardListCopyBackForwardList = webView2.copyBackForwardList();
                if (webBackForwardListCopyBackForwardList != null && webBackForwardListCopyBackForwardList.getCurrentIndex() > this.rl) {
                    this.sz.incrementAndGet();
                }
                this.rl = webBackForwardListCopyBackForwardList.getCurrentIndex();
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "d+8jkQqybveBTdJxgxY=", "VOAakAGPfcaSXtJZ", TTAdConstant.DOWNLOAD_URL_CODE);
                htf.ycx("LandingPageLog", "copyBackForwardList exception", e);
            }
        }
        if (this.dc == 0) {
            this.dc = SystemClock.elapsedRealtime();
        }
        com.bytedance.sdk.openadsdk.dj.dj.lud ludVar = this.dwi;
        if (ludVar != null) {
            ludVar.dj();
        }
        if (jc() || !this.ul.compareAndSet(false, true)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("render_type", "h5");
            jSONObject.putOpt("render_type_2", 0);
            int i3 = this.zr;
            if (i3 >= 0) {
                jSONObject.putOpt("preload_status", Integer.valueOf(i3));
            }
        } catch (Exception e2) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "d+8jkQqybveBTdJxgxY=", "VOAakAGPfcaSXtJZ", 426);
        }
        ycx("load_start", jSONObject);
    }

    public void ycx(WebView webView, int i2, String str, String str2, String str3, boolean z) {
        com.bytedance.sdk.openadsdk.dj.dj.lud ludVar = this.dwi;
        if (ludVar != null) {
            ludVar.ycx((JSONObject) null);
        }
        if ((str3 == null || !str3.startsWith("image")) && this.lt != 2) {
            this.lt = 3;
        }
        this.ea = i2;
        this.ry = str;
        this.xkz = str2;
        this.ok = z;
    }

    public void ycx(com.bytedance.sdk.component.jw.fby fbyVar) {
        int iGiw;
        Bitmap bitmapYcx;
        tn tnVar;
        if ((!"landingpage".equals(this.hf) && !"landingpage_endcard".equals(this.hf) && !"landingpage_split_screen".equals(this.hf) && !"landingpage_direct".equals(this.hf) && !"aggregate_page".equals(this.hf)) || (iGiw = com.bytedance.sdk.openadsdk.core.pmi.dj().giw()) == 0 || new Random().nextInt(100) + 1 > iGiw || fbyVar == null || fbyVar.getWebView() == null || fbyVar.getVisibility() != 0 || (bitmapYcx = dc.ycx(fbyVar)) == null || (tnVar = this.oty) == null) {
            return;
        }
        dc.ycx(tnVar, this.hf, "landing_page_blank", bitmapYcx, fbyVar.getUrl(), this.lud);
    }

    private void ycx(String str, JSONObject jSONObject) {
        ycx(str, jSONObject, -1L);
    }

    private void ycx(final String str, final JSONObject jSONObject, final long j) {
        if (!this.yzp || this.oty == null || TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.openadsdk.wwx.fby fbyVar = this.pmi;
        final int iYzp = fbyVar != null ? fbyVar.yzp() : -1;
        sya.ycx(System.currentTimeMillis(), this.oty, this.hf, str, new com.bytedance.sdk.openadsdk.dy.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.dj.ry.1
            @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
            public JSONObject sya() {
                return ry.this.ycx(jSONObject, str, iYzp);
            }

            @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
            public JSONObject ycx() {
                return ry.this.jw(str);
            }

            @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
            public JSONObject zb() {
                return ry.this.zb(j);
            }
        });
    }

    public void ycx(MotionEvent motionEvent) {
        com.bytedance.sdk.openadsdk.core.widget.ycx.lt ltVar = this.dy;
        if (ltVar != null && this.wie) {
            ltVar.ycx(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.dc != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.yi.incrementAndGet();
                this.yi.get();
                if (this.xym.getAndSet(true)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("url", this.oty.kh());
                } catch (JSONException e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "d+8jkQqybveBTdJxgxY=", "VOAZmha/YQ==", 813);
                }
                ycx("click_time", jSONObject, Math.max(SystemClock.elapsedRealtime() - this.dc, 0L));
            }
        }
    }

    public void ycx(String str, boolean z) {
        com.bytedance.sdk.openadsdk.core.widget.ycx.lt ltVar = this.dy;
        if (ltVar != null && z) {
            ltVar.sya(str);
        }
        jw jwVar = this.uh;
        if (jwVar == null || !z) {
            return;
        }
        jwVar.zb(str);
    }

    private void ycx(boolean z, final String str) {
        if (z) {
            final int iEa = ea();
            sya.ycx(new com.bytedance.sdk.component.fby.zb.sya("sendPrefLog") { // from class: com.bytedance.sdk.openadsdk.dj.ry.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        com.bytedance.sdk.openadsdk.core.settings.lt ltVarXz = com.bytedance.sdk.openadsdk.core.pmi.dj().xz();
                        boolean zYcx = ry.this.ycx(ltVarXz, str);
                        if (zYcx) {
                            if (!TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.settings.lt.zb)) {
                                ry.this.ycx(iEa, str);
                                return;
                            }
                            if (TextUtils.isEmpty(ltVarXz.sya) || !zYcx) {
                                return;
                            }
                            String str2 = ltVarXz.sya;
                            com.bytedance.sdk.component.ul.zb.zb zbVarSya = com.bytedance.sdk.openadsdk.htf.zb.zb().sya().sya();
                            zbVarSya.sya(str2);
                            HashMap map = new HashMap();
                            map.put("content-type", "application/json; charset=utf-8");
                            zbVarSya.dj(map);
                            zbVarSya.ycx(9);
                            zbVarSya.zb("sendPrefLog");
                            zbVarSya.zb(new com.bytedance.sdk.component.ul.ycx.ycx() { // from class: com.bytedance.sdk.openadsdk.dj.ry.2.1
                                @Override // com.bytedance.sdk.component.ul.ycx.ycx
                                public void ycx(com.bytedance.sdk.component.ul.zb.sya syaVar, com.bytedance.sdk.component.ul.zb zbVar) {
                                    try {
                                        com.bytedance.sdk.openadsdk.core.settings.lt.zb = zbVar.dj();
                                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                        ry.this.ycx(iEa, str);
                                    } catch (Exception e) {
                                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "d+8jkQqybveBTdJxgxbkeh+/", "VOAfkBCsZsmTTw==", 868);
                                        htf.ycx("LandingPageLog", "TTWebViewClient : onPageFinished", e);
                                    }
                                }

                                @Override // com.bytedance.sdk.component.ul.ycx.ycx
                                public void ycx(com.bytedance.sdk.component.ul.zb.sya syaVar, IOException iOException) {
                                }
                            });
                        }
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "d+8jkQqybveBTdJxgxbkeg==", "Sfsj", 878);
                        htf.sya(th.getMessage(), new Object[0]);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(int i2, String str) {
        try {
            if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.settings.lt.zb)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            StringBuilder sb = new StringBuilder(com.bytedance.sdk.openadsdk.core.settings.lt.zb);
            jSONObject.putOpt(BidResponsedEx.KEY_CID, ycx().m336if());
            jSONObject.putOpt("ad_id", ycx().m336if());
            jSONObject.put("log_extra", ycx().pks());
            oby.ycx(sb, "\"/** adInfo **/\"", jSONObject.toString());
            oby.ycx(sb, "\"/** first_page **/\"", String.valueOf(i2));
            long j = this.lud;
            String str2 = MBridgeConstans.ENDCARD_URL_TYPE_PL;
            oby.ycx(sb, "\"/** ix_to_externalurl **/\"", j != -1 ? "1" : MBridgeConstans.ENDCARD_URL_TYPE_PL);
            if (this.zr == 2) {
                str2 = "2";
            }
            oby.ycx(sb, "\"/** preload_status **/\"", str2);
            oby.ycx(sb, "\"/** scene_state **/\"", str);
            oby.ycx(sb, "\"/** web_init_time **/\"", String.valueOf(this.lv));
            oby.ycx(sb, "\"/** channel_name **/\"", "\"" + ycx().dw() + "\"");
            oby.ycx(sb, "\"/** session_id **/\"", "\"" + UUID.randomUUID().toString() + "\"");
            oby.ycx(sb, "\"/** web_url **/\"", "\"" + ycx().kh() + "\"");
            String string = sb.toString();
            if (TextUtils.isEmpty(string)) {
                return;
            }
            final String strLt = lt(string);
            WeakReference<WebView> weakReference = this.ifb;
            final WebView webView = weakReference != null ? weakReference.get() : null;
            if (TextUtils.isEmpty(strLt) || webView == null) {
                return;
            }
            yzp.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dj.ry.3
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.component.utils.xkz.ycx(webView, strLt);
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "d+8jkQqybveBTdJxgxY=", "X+EBmgK4SsiNR9hTpgI=", 921);
            htf.sya(th.getMessage(), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ycx(com.bytedance.sdk.openadsdk.core.settings.lt ltVar, String str) {
        str.getClass();
        switch (str) {
            case "0":
                return ltVar.dj;
            case "1":
                return ltVar.lud;
            case "2":
                return ltVar.lt;
            default:
                return false;
        }
    }

    public void ycx(boolean z, long j) {
        if (z) {
            this.wwx = j;
        } else {
            this.tn = j;
        }
        if (this.wwx <= 0 || this.tn <= 0 || !this.wie || !this.zb.compareAndSet(false, true)) {
            return;
        }
        ycx(this.oty, this.hf, this.tn - this.wwx, this.thx, this.iq);
    }

    public static void ycx(final tn tnVar, final String str, final long j, final int i2, final boolean z) {
        sya.ycx(System.currentTimeMillis(), tnVar, str, "lp_feeling_duration", new com.bytedance.sdk.openadsdk.dy.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.dj.ry.4
            @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
            public JSONObject ycx() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("meta_pre_render", tnVar.mtm() ? 1 : 0);
                    jSONObject.put("is_pre_render", i2);
                    com.bytedance.sdk.openadsdk.core.model.uh uhVarTru = tnVar.tru();
                    if (uhVarTru == null) {
                        uhVarTru = new com.bytedance.sdk.openadsdk.core.model.uh();
                    }
                    jSONObject.put("pre_render_status", uhVarTru.sya());
                    jSONObject.put("pre_render_use_gecko", uhVarTru.zb());
                    jSONObject.put("pre_render_add_type", uhVarTru.ycx());
                    jSONObject.put("is_reused", z ? 1 : 0);
                    return jSONObject;
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "d+8jkQqybveBTdJxgxbkfA==", "XOs5pQK7Q9SPRPNcmBA=", 997);
                    return jSONObject;
                }
            }

            @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
            public JSONObject zb() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", j);
                    return jSONObject;
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "d+8jkQqybveBTdJxgxbkfA==", "XOs5sBuoQ9SPRA==", 975);
                    return jSONObject;
                }
            }
        });
    }

    public void ycx(String str, long j) {
        if (!this.yzp || this.oty == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("error_code", this.ea);
            jSONObject.put("error_msg", this.ry);
            jSONObject.put("error_url", this.xkz);
            int i2 = this.zr;
            if (i2 >= 0) {
                jSONObject.put("preload_status", i2);
            }
            jSONObject.put("first_page", ea());
            jSONObject.putOpt("render_type", "h5");
            jSONObject.putOpt("render_type_2", 0);
            if (TextUtils.isEmpty(str)) {
                str = this.oty.kh();
            }
            jSONObject.put("url", str);
            jSONObject.put("preload_h5_type", this.oty.oby());
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "d+8jkQqybveBTdJxgxY=", "SesekA24RciBTvFUghizIA==", 1076);
        }
        ycx("load_finish", jSONObject, Math.min(j, 600000L));
    }

    public void ycx(final String str, final String str2, final long j) {
        if (!this.yzp || this.oty == null) {
            return;
        }
        sya.ycx(System.currentTimeMillis(), this.oty, this.hf, "lp_redirect_duration", new com.bytedance.sdk.openadsdk.dy.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.dj.ry.5
            @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
            public JSONObject ycx() {
                JSONObject jSONObject = new JSONObject();
                try {
                    String str3 = "";
                    jSONObject.put("first_url", TextUtils.isEmpty(str) ? "" : str);
                    if (!TextUtils.isEmpty(str2)) {
                        str3 = str2;
                    }
                    jSONObject.put("current_url", str3);
                    jSONObject.put("time_since_last_touch", j);
                    return jSONObject;
                } catch (Exception e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "d+8jkQqybveBTdJxgxbkfQ==", "XOs5pQK7Q9SPRPNcmBA=", 1107);
                    return jSONObject;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject ycx(JSONObject jSONObject, String str, int i2) {
        if (jSONObject != null) {
            try {
                boolean zZb = av.zb(this.oty);
                jSONObject.put("is_playable", zZb ? 1 : 0);
                jSONObject.put("usecache", com.bytedance.sdk.openadsdk.core.syc.sya.ycx.ycx().ycx(this.oty) ? 1 : 0);
                if (zZb && ("load_finish".equals(str) || "load_fail".equals(str))) {
                    jSONObject.put("playable_has_show", i2);
                }
                if ("stay_page".equals(str)) {
                    jSONObject.put("first_page", this.dv > 1 ? 0 : 1);
                    return jSONObject;
                }
            } catch (JSONException e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "d+8jkQqybveBTdJxgxY=", "WfskmQedbeKYXsVcqBC0KQ==", 1227);
            }
        }
        return jSONObject;
    }
}
