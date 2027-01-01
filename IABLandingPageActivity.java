package com.bytedance.sdk.openadsdk.activity.single;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.utils.bhi;
import com.bytedance.sdk.component.utils.wwx;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.common.ok;
import com.bytedance.sdk.openadsdk.common.syc;
import com.bytedance.sdk.openadsdk.component.reward.ycx.uh;
import com.bytedance.sdk.openadsdk.core.av;
import com.bytedance.sdk.openadsdk.core.kgy;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.dj.ry;
import com.bytedance.sdk.openadsdk.utils.htf;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.bytedance.sdk.openadsdk.utils.thx;
import com.bytedance.sdk.openadsdk.utils.wie;
import com.bytedance.sdk.openadsdk.utils.xkz;
import defpackage.do3;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class IABLandingPageActivity extends TTBaseLandingPageActivity {
    private static final LinkedList<WeakReference<Activity>> dwi = new LinkedList<>();
    protected boolean av;
    protected int bhi;
    protected ok dj;
    protected int dy;
    protected com.bytedance.sdk.openadsdk.core.widget.ycx.lt.ycx ea;
    protected ry fby;
    protected ILoader htf;
    private Button ifb;
    protected xkz jc;
    protected com.bytedance.sdk.openadsdk.thx.ycx.ycx.sya jw;
    protected tn lt;
    protected com.bytedance.sdk.openadsdk.xkz.zb lud;
    private boolean oby;
    protected com.bytedance.sdk.openadsdk.common.lud ok;
    protected String pmi;
    protected com.bytedance.sdk.openadsdk.core.widget.ycx.lud ry;
    protected com.bytedance.sdk.openadsdk.core.lt.lt sya;
    protected String syc;
    private com.bytedance.sdk.openadsdk.xkz.dj sz;
    protected com.bytedance.sdk.openadsdk.xkz.ycx.ycx thx;
    protected int tru;
    protected String uh;
    protected kgy ul;
    protected String wie;
    RelativeLayout wwx;
    protected String xkz;
    protected int xz;
    protected com.bytedance.sdk.component.jw.fby ycx;
    private syc yzp;
    protected ImageView zb;
    int tn = -1;
    protected final AtomicInteger dv = new AtomicInteger(0);
    protected final AtomicInteger oty = new AtomicInteger(0);
    protected final AtomicInteger hf = new AtomicInteger(0);
    protected boolean rmf = false;
    protected long aeu = 0;
    private volatile boolean nji = false;
    private boolean dc = false;
    private boolean yi = false;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class sya implements View.OnTouchListener {
        private final WeakReference<ry> ycx;
        private final WeakReference<com.bytedance.sdk.openadsdk.common.lud> zb;

        public sya(ry ryVar, com.bytedance.sdk.openadsdk.common.lud ludVar) {
            this.ycx = new WeakReference<>(ryVar);
            this.zb = new WeakReference<>(ludVar);
        }

        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouch(View view, MotionEvent motionEvent) {
            ry ryVar = this.ycx.get();
            if (ryVar != null) {
                ryVar.ycx(motionEvent);
            }
            com.bytedance.sdk.openadsdk.common.lud ludVar = this.zb.get();
            if (ludVar == null) {
                return false;
            }
            ludVar.ycx(motionEvent);
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx implements com.bytedance.sdk.openadsdk.dj.ok {
        private final WeakReference<IABLandingPageActivity> dj;
        private final String sya;
        private final int ycx;
        private final tn zb;

        public ycx(int i2, tn tnVar, String str, IABLandingPageActivity iABLandingPageActivity) {
            this.ycx = i2;
            this.zb = tnVar;
            this.sya = str;
            this.dj = new WeakReference<>(iABLandingPageActivity);
        }

        @Override // com.bytedance.sdk.openadsdk.dj.ok
        public void ycx(int i2) {
            IABLandingPageActivity iABLandingPageActivity = this.dj.get();
            if (iABLandingPageActivity == null || iABLandingPageActivity.nji) {
                return;
            }
            com.bytedance.sdk.openadsdk.dj.sya.ycx.ycx(this.ycx, iABLandingPageActivity.oty.get(), iABLandingPageActivity.hf.get(), iABLandingPageActivity.dv.get() - iABLandingPageActivity.hf.get(), this.zb, this.sya, i2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class zb implements View.OnScrollChangeListener {
        private final WeakReference<ry> ycx;

        public zb(ry ryVar) {
            this.ycx = new WeakReference<>(ryVar);
        }

        @Override // android.view.View.OnScrollChangeListener
        public void onScrollChange(View view, int i2, int i3, int i4, int i5) {
            ry ryVar = this.ycx.get();
            if (ryVar != null) {
                ryVar.zb(i3);
            }
        }
    }

    private void aeu() {
        Iterator<WeakReference<Activity>> it = dwi.iterator();
        while (it.hasNext()) {
            Activity activity = it.next().get();
            if (activity == this || activity == null) {
                it.remove();
            }
        }
    }

    private void av() {
        try {
            ((ViewGroup) getWindow().getDecorView()).removeAllViews();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "cs8PuQKybc6OTedcixSBK0/nO5wXpQ==", "WOIolA2pefWFWdhInhKlOw==", 1137);
        }
        kgy kgyVar = this.ul;
        if (kgyVar != null) {
            kgyVar.xkz();
        }
        ry ryVar = this.fby;
        if (ryVar != null) {
            ryVar.dj(true);
        }
        if (!TextUtils.isEmpty(this.uh)) {
            com.bytedance.sdk.openadsdk.dj.sya.ycx.ycx(this.hf.get(), this.dv.get(), this.lt);
        }
        com.bytedance.sdk.openadsdk.ul.zb.ycx().ycx(this.htf);
        xkz xkzVar = this.jc;
        if (xkzVar != null) {
            xkzVar.sya();
        }
    }

    private void bhi() {
        com.bytedance.sdk.component.jw.fby fbyVar;
        com.bytedance.sdk.component.jw.fby fbyVar2;
        if (zb()) {
            tn tnVar = this.lt;
            if (tnVar != null) {
                tnVar.sg(0);
            }
            ry ryVar = this.fby;
            if (ryVar != null && (fbyVar2 = this.ycx) != null) {
                ryVar.ycx(fbyVar2);
            }
        } else {
            ry ryVar2 = this.fby;
            if (ryVar2 != null && (fbyVar = this.ycx) != null) {
                ryVar2.ycx(fbyVar);
            }
            com.bytedance.sdk.component.jw.fby fbyVar3 = this.ycx;
            if (fbyVar3 != null) {
                bhi.ycx(fbyVar3);
            }
        }
        this.ycx = null;
    }

    private void dv() {
        LinkedList<WeakReference<Activity>> linkedList = dwi;
        linkedList.add(new WeakReference<>(this));
        if (linkedList.size() > 30) {
            oty();
        }
    }

    private boolean hf() {
        return this.lt.pj();
    }

    private void htf() {
        try {
            com.bytedance.sdk.component.jw.fby fbyVar = this.ycx;
            if (fbyVar != null) {
                WebView webView = fbyVar.getWebView();
                if (!bhi.zb()) {
                    this.ycx.setJavaScriptEnabled(true);
                    this.ycx.setDomStorageEnabled(true);
                    this.ycx.setMixedContentMode(0);
                }
                if (!this.oby) {
                    if (bhi.zb()) {
                        return;
                    }
                    webView.getSettings().setSavePassword(false);
                    this.ycx.setAllowFileAccess(false);
                    return;
                }
                if (!bhi.zb()) {
                    com.bytedance.sdk.component.jw.ul.ycx(this).ycx(false).zb(false).ycx(webView);
                }
                this.ycx.setLandingPage(this.oby);
                this.ycx.setTag("landingpage");
                this.ycx.setMaterialMeta(this.lt.gmd());
                this.ycx.setUserAgentString(htf.ycx(webView, BuildConfig.VERSION_CODE));
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "cs8PuQKybc6OTedcixSBK0/nO5wXpQ==", "UuAkgTS5a/GJT8BuiQW0IVXpPg==", 529);
        }
    }

    private void oty() {
        Activity activity;
        while (true) {
            LinkedList<WeakReference<Activity>> linkedList = dwi;
            if (linkedList.isEmpty()) {
                return;
            }
            WeakReference<Activity> weakReferencePollFirst = linkedList.pollFirst();
            if (weakReferencePollFirst != null && (activity = weakReferencePollFirst.get()) != null && !activity.isFinishing()) {
                activity.finish();
                return;
            }
        }
    }

    private void rmf() {
        if (sya() && this.xz == 0) {
            com.bytedance.sdk.openadsdk.xkz.ycx.ycx.sya.ycx().zb();
        }
    }

    private void thx() {
        if (TextUtils.isEmpty(this.uh)) {
            return;
        }
        this.htf = com.bytedance.sdk.openadsdk.ul.zb.ycx().zb();
        int iYcx = com.bytedance.sdk.openadsdk.ul.zb.ycx().ycx(this.htf, this.uh);
        this.tru = iYcx;
        this.bhi = iYcx > 0 ? 2 : 0;
    }

    private void tn() {
        if (TextUtils.isEmpty(this.pmi)) {
            return;
        }
        com.bytedance.sdk.openadsdk.pmi.sya.ycx(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.activity.single.IABLandingPageActivity.4
            @Override // com.bytedance.sdk.openadsdk.pmi.dj
            public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("lp_reuse");
                ycxVarB.dj(IABLandingPageActivity.this.wie);
                ycxVarB.ycx(BuildConfig.VERSION_NAME);
                return ycxVarB;
            }
        });
        if (!this.rmf) {
            this.rmf = false;
            com.bytedance.sdk.openadsdk.dy.dj.ycx(false);
            com.bytedance.sdk.openadsdk.pmi.sya.sya(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.activity.single.IABLandingPageActivity.6
                @Override // com.bytedance.sdk.openadsdk.pmi.dj
                public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                    com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("lp_reuse");
                    ycxVarB.dj(IABLandingPageActivity.this.wie);
                    ycxVarB.ycx(BuildConfig.VERSION_NAME);
                    return ycxVarB;
                }
            });
        } else {
            ry ryVar = this.fby;
            if (ryVar != null) {
                ryVar.lud(true);
                this.lt.uh(true);
            }
            com.bytedance.sdk.openadsdk.pmi.sya.zb(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.activity.single.IABLandingPageActivity.5
                @Override // com.bytedance.sdk.openadsdk.pmi.dj
                public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                    com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("lp_reuse");
                    ycxVarB.dj(IABLandingPageActivity.this.wie);
                    ycxVarB.ycx(BuildConfig.VERSION_NAME);
                    return ycxVarB;
                }
            });
            com.bytedance.sdk.openadsdk.dy.dj.ycx(true);
        }
    }

    private void tru() {
        final com.bytedance.sdk.component.jw.fby fbyVar = this.ycx;
        if (fbyVar == null) {
            return;
        }
        fbyVar.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.single.IABLandingPageActivity.2
            @Override // java.lang.Runnable
            public void run() {
                fbyVar.scrollBy(0, 1);
                fbyVar.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.single.IABLandingPageActivity.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        if (fbyVar == null || IABLandingPageActivity.this.isFinishing()) {
                            return;
                        }
                        fbyVar.scrollBy(0, -1);
                    }
                }, 10L);
            }
        }, 200L);
    }

    private void uh() {
        Objects.toString(this.ycx);
        Objects.toString(this.fby);
        com.bytedance.sdk.component.jw.fby fbyVar = this.ycx;
        if (fbyVar == null || fbyVar.getWebView() == null) {
            return;
        }
        String url = this.ycx.getUrl();
        this.ycx.sya();
        if (TextUtils.isEmpty(url)) {
            return;
        }
        this.fby.jw();
        this.dc = true;
        if (this.ycx.sya()) {
            this.fby.lud(url);
        }
        kgy kgyVar = this.ul;
        if (kgyVar != null) {
            kgyVar.ycx("prerender_page_show", (JSONObject) null);
        }
    }

    private void wwx() {
        kgy kgyVar = new kgy(this);
        this.ul = kgyVar;
        kgyVar.zb(this.ycx).sya(this.xkz).dj(this.syc).ycx(this.lt).zb(this.dy).ycx(this.lt.row()).lud(this.lt.wbt()).ycx(this.ycx).zb("landingpage");
        this.ul.ycx(new kgy.zb() { // from class: com.bytedance.sdk.openadsdk.activity.single.IABLandingPageActivity.3
            @Override // com.bytedance.sdk.openadsdk.core.kgy.zb
            public void ycx() {
                kgy kgyVar2;
                if (!IABLandingPageActivity.this.dc || (kgyVar2 = IABLandingPageActivity.this.ul) == null) {
                    return;
                }
                kgyVar2.ycx("prerender_page_show", (JSONObject) null);
            }
        });
    }

    private boolean ycx(Bundle bundle) {
        Intent intent = getIntent();
        this.xz = intent.getIntExtra("scene", 0);
        this.pmi = intent.getStringExtra("landing_url");
        int i2 = this.xz;
        this.oby = i2 == 0 || i2 == 2;
        if (bundle != null) {
            try {
                int i3 = bundle.getInt("meta_index", -1);
                this.tn = i3;
                if (i3 >= 0) {
                    this.lt = av.ycx().ycx(this.tn);
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "cs8PuQKybc6OTedcixSBK0/nO5wXpQ==", "S+8/hgaVZ9OFRMN5jQWh", 285);
            }
        }
        if (this.lt == null) {
            this.lt = av.ycx().ycx(av.ycx(intent));
        }
        if (this.lt == null || TextUtils.isEmpty(this.pmi)) {
            return false;
        }
        ycx(this.lt, this.xz);
        if (this.xz == 2) {
            dv();
        }
        if (zb()) {
            thx.ycx(this.lt);
        }
        return true;
    }

    private void zb(WebView webView, String str) {
        try {
            String url = webView.getUrl();
            if (!TextUtils.isEmpty(url) && url.contains("pag_pre_render=1")) {
                url = url.replace("&pag_pre_render=1", "").replace("?pag_pre_render=1&", "?").replace("?pag_pre_render=1", "");
            }
            if (TextUtils.isEmpty(str)) {
                str = url;
            }
            this.thx = new com.bytedance.sdk.openadsdk.xkz.ycx.ycx();
            this.thx.zb(this.lt.dj().zb());
            this.thx.sya(String.valueOf(System.currentTimeMillis()));
            this.thx.lud(url);
            this.thx.zb(this.lt.lj());
            this.thx.ycx(com.bytedance.sdk.openadsdk.xkz.ycx.ycx.sya.ycx().sya(this.lt.ybg()));
            this.thx.dj(str);
            com.bytedance.sdk.openadsdk.xkz.ycx.ycx.sya.ycx().zb(this.thx);
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "cs8PuQKybc6OTedcixSBK0/nO5wXpQ==", "SO87kDezQc6TXthPlQ==", 791);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity
    public boolean a_() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity
    public boolean dj() {
        return true;
    }

    public void dy() {
        try {
            super.onBackPressed();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "cs8PuQKybc6OTedcixSBK0/nO5wXpQ==", "U+8jkQ+5S8aDQfJLiR+0", 1206);
            th.getMessage();
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void ea() {
        com.bytedance.sdk.component.jw.fby fbyVar = this.ycx;
        if (fbyVar == null || fbyVar.getWebView() == null) {
            return;
        }
        WebView webView = this.ycx.getWebView();
        webView.setOnScrollChangeListener(new zb(this.fby));
        webView.setOnTouchListener(new sya(this.fby, this.ok) { // from class: com.bytedance.sdk.openadsdk.activity.single.IABLandingPageActivity.9
            private float sya;
            private final int zb = pmi.zb();

            @Override // com.bytedance.sdk.openadsdk.activity.single.IABLandingPageActivity.sya, android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (IABLandingPageActivity.this.sz != null) {
                    IABLandingPageActivity.this.sz.ycx();
                }
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    this.sya = motionEvent.getRawY();
                } else if (actionMasked == 2) {
                    float rawY = motionEvent.getRawY();
                    if (rawY - this.sya > this.zb) {
                        IABLandingPageActivity.this.lud.zb();
                    }
                    if (rawY - this.sya < (-this.zb)) {
                        IABLandingPageActivity.this.lud.sya();
                    }
                }
                return super.onTouch(view, motionEvent);
            }
        });
        if (this.oby) {
            this.ycx.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.activity.single.IABLandingPageActivity.10
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                    IABLandingPageActivity iABLandingPageActivity = IABLandingPageActivity.this;
                    com.bytedance.sdk.openadsdk.thx.ycx.ycx.sya syaVar = iABLandingPageActivity.jw;
                    if (syaVar != null) {
                        syaVar.ycx(iABLandingPageActivity.lt);
                    }
                }
            });
        }
    }

    public com.bytedance.sdk.openadsdk.core.widget.ycx.lud fby() {
        return new com.bytedance.sdk.openadsdk.core.widget.ycx.lud(this, this.ul, this.xkz, this.ok, this.fby, true) { // from class: com.bytedance.sdk.openadsdk.activity.single.IABLandingPageActivity.7
            @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                IABLandingPageActivity.this.jw();
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
                com.bytedance.sdk.openadsdk.core.lt.lt ltVar = IABLandingPageActivity.this.sya;
                if (ltVar != null) {
                    ltVar.setVisibility(0);
                    IABLandingPageActivity.this.sya.setProgress(0);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                try {
                    if (TextUtils.isEmpty(IABLandingPageActivity.this.uh)) {
                        return super.shouldInterceptRequest(webView, str);
                    }
                    WebView webView2 = IABLandingPageActivity.this.ycx.getWebView();
                    IABLandingPageActivity.this.dv.incrementAndGet();
                    com.bytedance.sdk.openadsdk.ul.zb zbVarYcx = com.bytedance.sdk.openadsdk.ul.zb.ycx();
                    IABLandingPageActivity iABLandingPageActivity = IABLandingPageActivity.this;
                    WebResourceResponseModel webResourceResponseModelYcx = zbVarYcx.ycx(iABLandingPageActivity.htf, iABLandingPageActivity.uh, str);
                    if (webResourceResponseModelYcx != null && webResourceResponseModelYcx.getWebResourceResponse() != null) {
                        IABLandingPageActivity.this.hf.incrementAndGet();
                        return webResourceResponseModelYcx.getWebResourceResponse();
                    }
                    if (webResourceResponseModelYcx != null && webResourceResponseModelYcx.getMsg() == 2) {
                        IABLandingPageActivity.this.oty.incrementAndGet();
                    }
                    return super.shouldInterceptRequest(webView2, str);
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "cs8PuQKybc6OTedcixSBK0/nO5wXpS2R", "SOYigA+4QMmUT8VeiQG0Gl7/OJAQqA==", 691);
                    return super.shouldInterceptRequest(webView, str);
                }
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity
    public void h_() {
        dy();
    }

    public void jc() {
        com.bytedance.sdk.component.jw.fby fbyVar = this.ycx;
        if (fbyVar == null) {
            return;
        }
        fbyVar.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.ycx.dj(this.ul, this.fby, this.ok) { // from class: com.bytedance.sdk.openadsdk.activity.single.IABLandingPageActivity.8
            @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.dj, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i2) {
                super.onProgressChanged(webView, i2);
                IABLandingPageActivity.this.ycx(i2);
            }

            @Override // android.webkit.WebChromeClient
            public void onReceivedTitle(WebView webView, String str) {
                super.onReceivedTitle(webView, str);
                IABLandingPageActivity.this.ycx(webView, str);
            }
        });
        if (!this.ycx.m_() || this.ycx.getWebView() == null) {
            return;
        }
        WebView webView = this.ycx.getWebView();
        String title = webView.getTitle();
        if (TextUtils.isEmpty(title)) {
            return;
        }
        ycx(webView, title);
    }

    public void jw() {
        try {
            if (this.sya != null && !isFinishing()) {
                this.sya.setVisibility(8);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "cs8PuQKybc6OTedcixSBK0/nO5wXpQ==", "U+8jkQ+5WcaHT/FUghizIF7q", 713);
        }
        ok okVar = this.dj;
        if (okVar != null) {
            okVar.zb();
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void lt() {
        ok okVar = this.dj;
        if (okVar != null) {
            okVar.ycx(this.lt);
            this.dj.ycx();
        }
        ImageView imageView = (ImageView) findViewById(520093716);
        this.zb = imageView;
        if (imageView != null) {
            if (this.oby) {
                imageView.setContentDescription(wwx.ycx(this, "landingpage_default_close"));
            } else {
                imageView.setContentDescription(wwx.ycx(this, "privacy_default_close"));
            }
        }
    }

    public View lud() {
        com.bytedance.sdk.openadsdk.core.lt.sya syaVar = new com.bytedance.sdk.openadsdk.core.lt.sya(this);
        if (Build.VERSION.SDK_INT >= 35) {
            syaVar.setFitsSystemWindows(true);
        }
        com.bytedance.sdk.openadsdk.core.lt.lud ludVar = new com.bytedance.sdk.openadsdk.core.lt.lud(this);
        ludVar.setOrientation(1);
        syaVar.addView(ludVar, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.xkz.zb zbVar = new com.bytedance.sdk.openadsdk.xkz.zb(this, this.lt, this.xz, zb(), hf(), this.pmi);
        this.lud = zbVar;
        ludVar.addView(zbVar.lt(), new FrameLayout.LayoutParams(-1, -1));
        this.ycx = this.lud.ul();
        this.wwx = this.lud.ycx();
        this.zb = this.lud.lud();
        this.sya = this.lud.dj();
        Bundle bundleFby = this.lud.fby();
        this.yi = this.lud.jw();
        syc sycVar = new syc(this, new syc.ycx() { // from class: com.bytedance.sdk.openadsdk.activity.single.IABLandingPageActivity.1
            @Override // com.bytedance.sdk.openadsdk.common.syc.ycx
            public View ycx(Context context) {
                return new com.bytedance.sdk.openadsdk.common.fby(context);
            }
        });
        sycVar.setId(wie.ui);
        this.yzp = sycVar;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 81;
        ludVar.addView(sycVar, layoutParams);
        if (this.oby) {
            ok();
        }
        if (this.xz == 0) {
            ycx(syaVar);
        }
        if (this.oby) {
            wwx();
            oby.ycx(this.lt, this.ycx);
        }
        ul();
        jc();
        ea();
        htf();
        if (!this.yi) {
            zb(bundleFby);
            return syaVar;
        }
        this.pmi = this.ycx.getUrl();
        uh();
        return syaVar;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void ok() {
        tn tnVar = this.lt;
        if (tnVar == null || tnVar.liq() != 4) {
            return;
        }
        syc sycVar = this.yzp;
        if (sycVar != null) {
            sycVar.setVisibility(0);
        }
        Button button = (Button) findViewById(wie.f735jp);
        this.ifb = button;
        if (button == null) {
            return;
        }
        ycx(ry());
        if (this.jw == null) {
            this.jw = com.bytedance.sdk.openadsdk.thx.ycx.ycx.dj.ycx(this, TextUtils.isEmpty(this.wie) ? oby.zb(this.dy) : this.wie);
        }
        com.bytedance.sdk.openadsdk.core.sya.ycx ycxVar = new com.bytedance.sdk.openadsdk.core.sya.ycx(this, this.lt, this.wie, this.dy);
        ycxVar.ycx(false);
        ycxVar.dj(true);
        ycxVar.ycx(this.jw);
        this.ifb.setOnClickListener(ycxVar);
        this.ifb.setOnTouchListener(ycxVar);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        dy();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        try {
            super.onConfigurationChanged(configuration);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "cs8PuQKybc6OTedcixSBK0/nO5wXpQ==", "VOAOmg26YMCVWNZJhR6uC1PvI5IGuA==", 1183);
        }
        ok();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (!com.bytedance.sdk.openadsdk.core.syc.lud()) {
            finish();
            return;
        }
        try {
            pmi.zb(this);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "cs8PuQKybc6OTedcixSBK0/nO5wXpQ==", "VOAOhwa9fcI=", 248);
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (!ycx(bundle)) {
            finish();
            return;
        }
        uh.zb(this, 3);
        try {
            setContentView(lud());
            if (this.oby) {
                com.bytedance.sdk.openadsdk.dj.sya.ycx.ycx(SystemClock.elapsedRealtime() - jElapsedRealtime, this.lt, "landingpage", this.htf, this.uh);
            }
        } catch (Throwable th2) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "cs8PuQKybc6OTedcixSBK0/nO5wXpQ==", "VOAOhwa9fcI=", 261);
            finish();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        bhi();
        com.bytedance.sdk.component.jw.fby fbyVar = this.ycx;
        if (fbyVar != null) {
            fbyVar.fby();
        }
        av();
        rmf();
        com.bytedance.sdk.openadsdk.xkz.zb zbVar = this.lud;
        if (zbVar != null) {
            zbVar.ea();
        }
        if (this.xz == 2) {
            aeu();
        }
        this.ycx = null;
        this.nji = true;
        this.dc = false;
        kgy kgyVar = this.ul;
        if (kgyVar != null) {
            kgyVar.ycx((kgy.zb) null);
        }
        com.bytedance.sdk.openadsdk.xkz.dj djVar = this.sz;
        if (djVar != null) {
            djVar.sya();
        }
        super.onDestroy();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        xkz xkzVar = this.jc;
        if (xkzVar != null) {
            xkzVar.zb();
        }
        tn tnVar = this.lt;
        if (tnVar != null) {
            tnVar.ul(SystemClock.elapsedRealtime());
            this.lt.sg(0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        tn tnVar = this.lt;
        if (tnVar != null) {
            tnVar.sg(1);
        }
        kgy kgyVar = this.ul;
        if (kgyVar != null) {
            kgyVar.ry();
        }
        ry ryVar = this.fby;
        if (ryVar != null) {
            ryVar.ul();
        }
        xkz xkzVar = this.jc;
        if (xkzVar != null) {
            xkzVar.ycx();
        }
        com.bytedance.sdk.component.jw.fby fbyVar = this.ycx;
        if (fbyVar != null) {
            fbyVar.ry();
            tru();
        }
        com.bytedance.sdk.openadsdk.xkz.zb zbVar = this.lud;
        if (zbVar != null) {
            zbVar.jc();
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            int iYcx = this.lt != null ? av.ycx().ycx(this.lt) : -1;
            this.tn = iYcx;
            bundle.putInt("meta_index", iYcx);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "cs8PuQKybc6OTedcixSBK0/nO5wXpQ==", "VOAelBW5QMmTXtZTjxSTPFr6KA==", 987);
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        if (this.tn >= 0) {
            av.ycx().sya(this.tn);
            this.tn = -1;
        }
        com.bytedance.sdk.openadsdk.utils.dj.ycx(this, this.lt);
        tn tnVar = this.lt;
        if (tnVar != null) {
            tnVar.sg(1);
        }
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        tn tnVar = this.lt;
        if (tnVar != null) {
            tnVar.sg(0);
        }
        ry ryVar = this.fby;
        if (ryVar != null) {
            ryVar.fby();
        }
    }

    public String ry() {
        tn tnVar = this.lt;
        return (tnVar == null || TextUtils.isEmpty(tnVar.bah())) ? getString(wwx.zb(this, "tt_native_banner_download")) : this.lt.bah();
    }

    public boolean sya() {
        return com.bytedance.sdk.openadsdk.dv.lud.ycx("lp_iab_history", true) && this.oby;
    }

    public void ul() {
        if (this.yi && (this.ycx.getWebViewClient() instanceof com.bytedance.sdk.openadsdk.core.widget.ycx.lud)) {
            com.bytedance.sdk.openadsdk.core.widget.ycx.lud ludVar = (com.bytedance.sdk.openadsdk.core.widget.ycx.lud) this.ycx.getWebViewClient();
            this.ry = ludVar;
            this.fby = ludVar.zb();
        }
        if (this.oby) {
            ry ryVar = this.fby;
            if (ryVar == null || !this.yi) {
                ycx ycxVar = new ycx(this.tru, this.lt, "landingpage", this);
                this.fby = new ry(this.lt, this.ycx.getWebView(), ycxVar, this.bhi).zb(true);
            } else {
                ryVar.zb(true);
                this.fby.ul(false);
            }
            this.ea = this.fby.ycx;
            this.ok = oby.ycx(this.lt, this.ycx, this, this.wie);
            this.sz = new com.bytedance.sdk.openadsdk.xkz.dj(this.fby);
        }
        if (this.ry == null) {
            this.ry = fby();
        }
        this.ry.ycx(this.lt);
        this.ry.ycx("landingpage");
        com.bytedance.sdk.openadsdk.xkz.dj djVar = this.sz;
        if (djVar != null) {
            this.ry.ycx(djVar);
        }
        com.bytedance.sdk.component.jw.fby fbyVar = this.ycx;
        if (fbyVar != null) {
            fbyVar.setWebViewClient(this.ry);
        }
        if (this.oby) {
            com.bytedance.sdk.openadsdk.dj.sya.ycx(this.lt, "landingpage", this.bhi);
        }
    }

    public void wie() {
        com.bytedance.sdk.component.jw.fby fbyVar;
        com.bytedance.sdk.openadsdk.xkz.zb zbVar = this.lud;
        if (zbVar == null || (fbyVar = this.ycx) == null) {
            return;
        }
        zbVar.ycx(fbyVar.getWebView(), this.ea);
    }

    public void xkz() {
        ry ryVar;
        if (this.ycx == null || TextUtils.isEmpty(this.pmi)) {
            return;
        }
        if (!this.oby) {
            try {
                com.bytedance.sdk.openadsdk.utils.tn.ycx(this.ycx, this.pmi);
                return;
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "cs8PuQKybc6OTedcixSBK0/nO5wXpQ==", "V+EskTauZQ==", 944);
                th.getMessage();
                this.ycx.a_(this.pmi);
                return;
            }
        }
        if (!zb()) {
            ry ryVar2 = this.fby;
            if (ryVar2 != null) {
                ryVar2.lt(false);
            }
            com.bytedance.sdk.openadsdk.utils.tn.ycx(this.ycx, this.pmi);
            return;
        }
        if (!this.rmf || (ryVar = this.fby) == null) {
            ry ryVar3 = this.fby;
            if (ryVar3 != null) {
                ryVar3.lt(false);
            }
            com.bytedance.sdk.openadsdk.utils.tn.ycx(this.ycx, this.pmi);
            return;
        }
        ryVar.lud(true);
        this.lt.uh(true);
        this.fby.lt(true);
        this.fby.sya(this.pmi);
        this.fby.dj(this.pmi);
        this.fby.ycx(this.pmi, 0L);
        ok okVar = this.dj;
        if (okVar != null) {
            okVar.zb();
        }
    }

    public static void ycx(Context context, tn tnVar, String str) {
        ycx(context, tnVar, str, null, null);
    }

    public static void ycx(Context context, tn tnVar, String str, String str2, String str3) {
        tn tnVar2;
        if (tnVar == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.model.zb zbVarMnf = tnVar.mnf();
        if (TextUtils.isEmpty(zbVarMnf.sya())) {
            tnVar2 = tnVar;
        } else {
            tnVar2 = tnVar;
            ycx(context, tnVar2, ycx(zbVarMnf.sya(), tnVar), 1, str2, str3);
        }
        com.bytedance.sdk.openadsdk.dj.sya.ycx(System.currentTimeMillis(), tnVar2, str, "open_policy");
        com.bytedance.sdk.openadsdk.component.dj.ycx.ycx(tnVar2, tnVar2.ghr());
    }

    private static void ycx(Context context, tn tnVar, String str, int i2) {
        ycx(context, tnVar, str, i2, null, null);
    }

    private static void ycx(Context context, tn tnVar, String str, int i2, String str2, String str3) {
        if (context == null || tnVar == null) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) IABLandingPageActivity.class);
        intent.putExtra("scene", i2);
        intent.putExtra("meta_index", av.ycx().ycx(tnVar));
        intent.putExtra("landing_url", str);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            com.bytedance.sdk.openadsdk.core.widget.lud.ycx(intent, str2, str3);
        }
        com.bytedance.sdk.component.utils.zb.ycx(context, intent, null);
    }

    public static void zb(Context context, tn tnVar, String str) {
        ycx(context, tnVar, str, 2);
    }

    public boolean zb() {
        return com.bytedance.sdk.openadsdk.dv.lud.ycx("lp_cache_enable", false) && this.xz == 0;
    }

    private void zb(Bundle bundle) {
        thx();
        lt();
        if (this.ycx != null && bundle != null && !bundle.isEmpty() && this.ycx.getWebView() != null) {
            this.ycx.getWebView().restoreState(bundle);
            this.lud.ycx(bundle);
            this.rmf = true;
        }
        xkz();
        if (zb()) {
            tn();
        }
    }

    private static String ycx(String str, tn tnVar) {
        String strAv = tnVar != null ? tnVar.av() : null;
        if (!TextUtils.isEmpty(strAv) && !TextUtils.isEmpty(str)) {
            try {
                String strEncode = URLEncoder.encode(strAv);
                if (str.contains("?")) {
                    return str + "&gdid_encrypted=" + strEncode;
                }
                return str + "?gdid_encrypted=" + strEncode;
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "cs8PuQKybc6OTedcixSBK0/nO5wXpQ==", "Wuopsg+za8aMbt5ZuB6VOlc=", 326);
            }
        }
        return str;
    }

    private void ycx(tn tnVar, int i2) {
        if (i2 == 0) {
            this.av = tnVar.xkz();
            tnVar.sg(0);
        }
        this.xkz = tnVar.m336if();
        this.syc = tnVar.pks();
        this.uh = tnVar.dw();
        this.dy = tnVar.ry();
        this.wie = tnVar.ok();
    }

    private void ycx(FrameLayout frameLayout) {
        ok okVar = new ok(this);
        this.dj = okVar;
        okVar.setOnlyLoading(this.av);
        this.dj.setId(520093721);
        frameLayout.addView(this.dj, new FrameLayout.LayoutParams(-1, -1));
    }

    public void ycx(WebView webView, String str) {
        com.bytedance.sdk.openadsdk.xkz.zb zbVar;
        if (this.nji || isFinishing() || (zbVar = this.lud) == null) {
            return;
        }
        zbVar.ycx(str);
        String url = webView.getUrl();
        if (url == null) {
            url = "";
        }
        this.lud.zb(url);
        if (sya()) {
            zb(webView, str);
        }
    }

    public void ycx(int i2) {
        ok okVar = this.dj;
        if (okVar != null) {
            okVar.ycx(i2);
        }
        if (this.sya != null && !isFinishing()) {
            if (i2 == 100 && this.sya.isShown()) {
                this.sya.setVisibility(8);
            } else {
                this.sya.setProgress(i2);
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.aeu >= 200 || i2 == 100) {
            wie();
            this.aeu = jCurrentTimeMillis;
        }
    }

    public void ycx(String str) {
        if (TextUtils.isEmpty(str) || this.ifb == null || isFinishing()) {
            return;
        }
        this.ifb.setText(str);
    }
}
