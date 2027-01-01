package com.bytedance.sdk.openadsdk.common;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.tru;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.utils.yzp;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lud implements tru.ycx {
    private final com.bytedance.sdk.component.jw.fby dj;
    private boolean dy;
    private float fby;
    private String htf;
    private long jc;
    private int jw;
    private dj lud;
    private int ry;
    private WebView sya;
    private long syc;
    private int uh;
    private boolean xkz;
    private final tn ycx;
    private final boolean zb;
    private String lt = "landingpage";
    private final Handler ul = new tru(com.bytedance.sdk.openadsdk.core.syc.zb().getLooper(), this);
    private final AtomicBoolean ea = new AtomicBoolean(false);
    private Pattern ok = null;
    private long pmi = -1;
    private final List<Integer> wie = new ArrayList();

    public lud(tn tnVar, com.bytedance.sdk.component.jw.fby fbyVar, String str, boolean z) {
        this.ycx = tnVar;
        this.dj = fbyVar;
        this.zb = z;
        zb();
    }

    private void dj() {
        Handler handler = this.ul;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    private void fby() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("loading_show_interval", SystemClock.elapsedRealtime() - this.pmi);
            jSONObject.put("loading_show_timestamp", this.syc);
            WebView webView = this.sya;
            jSONObject.put("arbi_current_url", webView != null ? webView.getUrl() : "");
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erSVU4A==", "evwvnBeuaMCFZthciBiuL2j6NJkG", "S/wilgaveuuPS9NUghaTIFT5", 290);
        }
        com.bytedance.sdk.openadsdk.dj.sya.ycx(this.ycx, this.lt, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean lt() {
        return ul() > 0 && !this.ea.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ClickableViewAccessibility"})
    public void lud() {
        this.xkz = false;
        if (this.ea.getAndSet(true)) {
            return;
        }
        this.jc = SystemClock.elapsedRealtime();
        this.syc = System.currentTimeMillis();
        fby();
        if (this.lud == null) {
            return;
        }
        WebView webView = this.sya;
        if (webView != null) {
            this.htf = webView.getUrl();
        }
        this.lud.setVisibility(0);
        this.lud.ycx(this.ycx);
        this.lud.ycx();
        this.lud.setAlpha(this.fby);
        this.lud.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.common.lud.3
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
        dj();
        sya();
    }

    private int ul() {
        try {
            return this.sya.copyBackForwardList().getCurrentIndex() + 1;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erSVU4A==", "evwvnBeuaMCFZthciBiuL2j6NJkG", "XOs5thaue8KOXv5TiBS4", PsExtractor.VIDEO_STREAM_MASK);
            return 0;
        }
    }

    private void zb() {
        com.bytedance.sdk.component.jw.fby fbyVar = this.dj;
        if (fbyVar != null) {
            this.sya = fbyVar.getWebView();
            View arbitrageLoadingView = this.dj.getArbitrageLoadingView();
            if (arbitrageLoadingView instanceof dj) {
                this.lud = (dj) arbitrageLoadingView;
            }
        }
        this.jw = com.bytedance.sdk.openadsdk.core.settings.ea.zb().dv();
        this.fby = com.bytedance.sdk.openadsdk.core.settings.ea.zb().oty();
    }

    public void sya(WebView webView, String str, boolean z) {
        this.wie.clear();
        this.dy = z;
        if (z) {
            this.xkz = true;
        }
        this.uh = ul();
    }

    public void ycx(WebView webView, int i2) {
        dj djVar = this.lud;
        if (djVar != null) {
            djVar.ycx(i2);
        }
        if (this.dy) {
            if (ycx(i2, 30)) {
                ycx(30, webView);
            }
            if (ycx(i2, 50)) {
                ycx(50, webView);
            }
            if (ycx(i2, 70)) {
                ycx(70, webView);
            }
        }
        if (this.lud == null || i2 != 100) {
            return;
        }
        ycx(1);
    }

    private void sya() {
        Handler handler = this.ul;
        if (handler != null) {
            handler.sendEmptyMessageDelayed(1, this.jw);
        }
    }

    public void zb(WebView webView, String str, boolean z) {
        if (!z || this.lud == null) {
            return;
        }
        ycx(1);
    }

    public void ycx(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.lt = str;
    }

    public void ycx(WebView webView, String str, boolean z) {
        if (z && lt()) {
            ycx();
        }
    }

    public void ycx(WebView webView, String str) {
        tn tnVar = this.ycx;
        if (tnVar == null || !com.bytedance.sdk.component.jw.zb.ycx(tnVar.hf().sya(), str)) {
            return;
        }
        this.ry++;
        com.bytedance.sdk.component.utils.jw.zb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.lud.1
            @Override // java.lang.Runnable
            public void run() {
                if (lud.this.lt()) {
                    lud.this.ycx();
                }
            }
        });
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void ycx() {
        if (yzp.lt()) {
            lud();
        } else {
            com.bytedance.sdk.component.utils.jw.zb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.lud.2
                @Override // java.lang.Runnable
                public void run() {
                    lud.this.lud();
                }
            });
        }
    }

    private void ycx(final int i2) {
        WebView webView = this.sya;
        if (webView != null && i2 == 1) {
            String url = webView.getUrl();
            if (TextUtils.isEmpty(url) || url.equals(this.htf)) {
                return;
            }
        }
        com.bytedance.sdk.component.utils.jw.zb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.lud.4
            @Override // java.lang.Runnable
            public void run() {
                if (lud.this.lud != null) {
                    lud.this.ea.set(false);
                    lud.this.lud.ycx(lud.this.ycx, lud.this.lt, i2, lud.this.htf, lud.this.jc, lud.this.xkz, lud.this.ry, lud.this.syc);
                    lud.this.ry = 0;
                }
            }
        });
        dj();
    }

    @Override // com.bytedance.sdk.component.utils.tru.ycx
    public void ycx(Message message) {
        if (message.what == 1) {
            ycx(0);
        }
    }

    public void ycx(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            this.pmi = SystemClock.elapsedRealtime();
        }
    }

    private boolean ycx(int i2, int i3) {
        if (i2 < i3 || this.wie.contains(Integer.valueOf(i3)) || this.uh < 2) {
            return false;
        }
        this.wie.add(Integer.valueOf(i3));
        return true;
    }

    private void ycx(int i2, WebView webView) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("load_progress", i2);
            jSONObject.put("progress_timestamp", System.currentTimeMillis());
            jSONObject.put("arbi_current_url", webView.getUrl());
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erSVU4A==", "evwvnBeuaMCFZthciBiuL2j6NJkG", "S/wilgaveveSRdBPiQKzDU3rI4E=", 279);
        }
        com.bytedance.sdk.openadsdk.dj.sya.zb(this.ycx, this.lt, jSONObject);
    }
}
