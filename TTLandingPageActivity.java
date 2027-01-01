package com.bytedance.sdk.openadsdk.activity.single;

import android.R;
import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.utils.bhi;
import com.bytedance.sdk.component.utils.wwx;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.common.jc;
import com.bytedance.sdk.openadsdk.common.ok;
import com.bytedance.sdk.openadsdk.common.syc;
import com.bytedance.sdk.openadsdk.common.thx;
import com.bytedance.sdk.openadsdk.common.wie;
import com.bytedance.sdk.openadsdk.component.reward.ycx.uh;
import com.bytedance.sdk.openadsdk.core.av;
import com.bytedance.sdk.openadsdk.core.kgy;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.dj.ry;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.ea;
import com.bytedance.sdk.openadsdk.utils.htf;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.bytedance.sdk.openadsdk.utils.xkz;
import com.bytedance.sdk.openadsdk.utils.yzp;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.do3;
import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class TTLandingPageActivity extends TTBaseLandingPageActivity {
    private xkz aeu;
    private com.bytedance.sdk.openadsdk.xkz.ycx bba;
    private int bhi;
    private ImageView dc;
    private ILoader dv;
    private boolean dwi;
    private kgy dy;
    private syc ea;
    private ImageView fby;
    private com.bytedance.sdk.openadsdk.thx.ycx.ycx.sya htf;
    private com.bytedance.sdk.openadsdk.common.lud ifb;
    private Context jc;
    private TextView jw;
    private com.bytedance.sdk.openadsdk.xkz.dj mp;
    private ImageView nji;
    private Button ok;
    private String pmi;
    private ok rmf;
    private com.bytedance.sdk.openadsdk.core.lt.lt ry;
    TTAdDislikeToast sya;
    private String syc;
    private ImageView sz;
    private String thx;
    private String tn;
    private int tru;
    private tn uh;
    private com.bytedance.sdk.component.jw.fby ul;
    private int wie;
    private String xkz;
    private boolean xym;
    private com.bytedance.sdk.openadsdk.core.widget.ycx.lt.ycx xz;
    ry ycx;
    private com.bytedance.sdk.openadsdk.common.ry yi;
    private com.bytedance.sdk.openadsdk.core.widget.ycx.lud yzp;
    wie zb;
    private com.bytedance.sdk.openadsdk.xkz.ycx.ycx zr;
    private final AtomicBoolean wwx = new AtomicBoolean(true);
    private final AtomicInteger oty = new AtomicInteger(0);
    private final AtomicInteger hf = new AtomicInteger(0);
    private final AtomicInteger av = new AtomicInteger(0);
    final AtomicBoolean dj = new AtomicBoolean(false);
    final AtomicBoolean lud = new AtomicBoolean(false);
    private boolean oby = false;
    private long rl = 0;
    int lt = -1;
    private String uf = "DOWNLOAD";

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
        private final WeakReference<TTLandingPageActivity> dj;
        private final String sya;
        private final int ycx;
        private final tn zb;

        public ycx(int i2, tn tnVar, String str, TTLandingPageActivity tTLandingPageActivity) {
            this.ycx = i2;
            this.zb = tnVar;
            this.sya = str;
            this.dj = new WeakReference<>(tTLandingPageActivity);
        }

        @Override // com.bytedance.sdk.openadsdk.dj.ok
        public void ycx(int i2) {
            TTLandingPageActivity tTLandingPageActivity = this.dj.get();
            if (tTLandingPageActivity != null) {
                com.bytedance.sdk.openadsdk.dj.sya.ycx.ycx(this.ycx, tTLandingPageActivity.hf.get(), tTLandingPageActivity.av.get(), tTLandingPageActivity.oty.get() - tTLandingPageActivity.av.get(), this.zb, this.sya, i2);
            }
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

    private void ea() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isBackIntercept", true);
            this.dy.ycx("temai_back_event", jSONObject);
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oBlA24YMmHetZaiTCjPFL4JIEa", "SOsjkSmPTNGFRMN7gwOCKVjlBJsXuXvEhVrD", 1148);
        }
    }

    private void fby() {
        kgy kgyVar = new kgy(this);
        this.dy = kgyVar;
        kgyVar.zb(this.ul).sya(this.xkz).dj(this.syc).ycx(this.uh).zb(this.wie).ycx(this.uh.row()).lud(this.uh.wbt()).ycx(this.ul).zb("landingpage");
    }

    private boolean jc() {
        return !TextUtils.isEmpty(this.thx) && this.thx.contains("__luban_sdk");
    }

    private void jw() {
        if (jc() && !this.wwx.getAndSet(true)) {
            ea();
            ycx(0);
            return;
        }
        try {
            super.onBackPressed();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oBlA24YMmHetZaiTCjPFL4JIEa", "VOAFlA24ZcKiS9RWqQelJk8=", 1119);
            th.getMessage();
        }
    }

    private String lt() {
        tn tnVar = this.uh;
        if (tnVar != null && !TextUtils.isEmpty(tnVar.bah())) {
            this.uf = this.uh.bah();
        }
        return this.uf;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void lud() {
        tn tnVar = this.uh;
        if (tnVar == null || tnVar.liq() != 4) {
            return;
        }
        syc sycVar = this.ea;
        if (sycVar != null) {
            sycVar.setVisibility(0);
        }
        Button button = (Button) findViewById(com.bytedance.sdk.openadsdk.utils.wie.f735jp);
        this.ok = button;
        if (button != null) {
            zb(lt());
            if (this.htf == null) {
                this.htf = com.bytedance.sdk.openadsdk.thx.ycx.ycx.dj.ycx(this, TextUtils.isEmpty(this.pmi) ? oby.zb(this.wie) : this.pmi);
            }
            com.bytedance.sdk.openadsdk.core.sya.ycx ycxVar = new com.bytedance.sdk.openadsdk.core.sya.ycx(this, this.uh, this.pmi, this.wie);
            ycxVar.ycx(false);
            this.ok.setOnClickListener(ycxVar);
            this.ok.setOnTouchListener(ycxVar);
            ycxVar.dj(true);
            ycxVar.ycx(this.htf);
        }
    }

    private void ok() {
        try {
            if (this.zb == null) {
                wie wieVar = new wie(this.jc, this.uh);
                this.zb = wieVar;
                wieVar.setDislikeSource("landing_page");
                this.zb.setCallback(new wie.ycx() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTLandingPageActivity.10
                    @Override // com.bytedance.sdk.openadsdk.common.wie.ycx
                    public void ycx(FilterWord filterWord) {
                        if (TTLandingPageActivity.this.lud.get() || filterWord == null || filterWord.hasSecondOptions()) {
                            return;
                        }
                        TTLandingPageActivity.this.lud.set(true);
                        TTLandingPageActivity.this.xkz();
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.wie.ycx
                    public void zb(View view) {
                        TTLandingPageActivity.this.dj.set(false);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.wie.ycx
                    public void ycx(View view) {
                        TTLandingPageActivity.this.dj.set(true);
                    }
                });
            }
            FrameLayout frameLayout = (FrameLayout) findViewById(R.id.content);
            frameLayout.addView(this.zb);
            if (this.sya == null) {
                TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this.jc);
                this.sya = tTAdDislikeToast;
                frameLayout.addView(tTAdDislikeToast);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oBlA24YMmHetZaiTCjPFL4JIEa", "UuAkgSe1esuJQdI=", 1293);
            ApmHelper.reportCustomError("initDislike error", "LandingPageActivity", th);
        }
    }

    private void ry() {
        TTAdDislikeToast tTAdDislikeToast = this.sya;
        if (tTAdDislikeToast == null) {
            return;
        }
        tTAdDislikeToast.show(TTAdDislikeToast.getDislikeTip());
    }

    private void sya() {
        if (TextUtils.isEmpty(this.thx)) {
            return;
        }
        com.bytedance.sdk.openadsdk.pmi.sya.ycx(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTLandingPageActivity.16
            @Override // com.bytedance.sdk.openadsdk.pmi.dj
            public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("lp_reuse");
                ycxVarB.dj(TTLandingPageActivity.this.pmi);
                return ycxVarB;
            }
        });
        if (!this.oby) {
            this.oby = false;
            com.bytedance.sdk.openadsdk.dy.dj.ycx(false);
            com.bytedance.sdk.openadsdk.pmi.sya.sya(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTLandingPageActivity.18
                @Override // com.bytedance.sdk.openadsdk.pmi.dj
                public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                    com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("lp_reuse");
                    ycxVarB.dj(TTLandingPageActivity.this.pmi);
                    return ycxVarB;
                }
            });
        } else {
            ry ryVar = this.ycx;
            if (ryVar != null) {
                ryVar.lud(true);
                this.uh.uh(true);
            }
            com.bytedance.sdk.openadsdk.pmi.sya.zb(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTLandingPageActivity.17
                @Override // com.bytedance.sdk.openadsdk.pmi.dj
                public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                    com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("lp_reuse");
                    ycxVarB.dj(TTLandingPageActivity.this.pmi);
                    return ycxVarB;
                }
            });
            com.bytedance.sdk.openadsdk.dy.dj.ycx(true);
        }
    }

    private void ul() {
        com.bytedance.sdk.component.jw.fby fbyVar = (com.bytedance.sdk.component.jw.fby) findViewById(com.bytedance.sdk.openadsdk.utils.wie.rl);
        this.ul = fbyVar;
        oby.ycx(this.uh, fbyVar);
        this.ea = (syc) findViewById(com.bytedance.sdk.openadsdk.utils.wie.ui);
        syc sycVar = (syc) findViewById(com.bytedance.sdk.openadsdk.utils.wie.iq);
        ok okVar = (ok) findViewById(520093721);
        this.rmf = okVar;
        if (okVar != null) {
            okVar.ycx(this.uh);
            this.rmf.ycx();
        }
        if (sycVar != null) {
            sycVar.setVisibility(0);
        }
        if (this.xym) {
            this.nji = (ImageView) findViewById(com.bytedance.sdk.openadsdk.utils.wie.dfk);
        } else {
            this.nji = (ImageView) findViewById(520093720);
        }
        ImageView imageView = this.nji;
        if (imageView != null) {
            imageView.setContentDescription(wwx.ycx(this, "landingpage_default_return"));
            this.nji.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTLandingPageActivity.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (TTLandingPageActivity.this.ul != null) {
                        if (TTLandingPageActivity.this.xz != null) {
                            TTLandingPageActivity.this.xz.ycx();
                        }
                        boolean zJw = TTLandingPageActivity.this.ul.jw();
                        TTLandingPageActivity tTLandingPageActivity = TTLandingPageActivity.this;
                        if (!zJw) {
                            if (tTLandingPageActivity.xym) {
                                return;
                            }
                            TTLandingPageActivity.this.finish();
                            return;
                        }
                        tTLandingPageActivity.ul.jc();
                        if (!TTLandingPageActivity.this.xym || TTLandingPageActivity.this.yi == null) {
                            return;
                        }
                        WebView webView = TTLandingPageActivity.this.ul.getWebView();
                        if (TTLandingPageActivity.this.yi == null || webView == null) {
                            return;
                        }
                        TTLandingPageActivity.this.yi.ycx(webView, TTLandingPageActivity.this.xz);
                    }
                }
            });
        }
        ImageView imageView2 = (ImageView) findViewById(com.bytedance.sdk.openadsdk.utils.wie.vyl);
        this.dc = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTLandingPageActivity.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (TTLandingPageActivity.this.ul == null || !TTLandingPageActivity.this.ul.ea()) {
                        return;
                    }
                    TTLandingPageActivity.this.ul.ok();
                    if (!TTLandingPageActivity.this.xym || TTLandingPageActivity.this.yi == null) {
                        return;
                    }
                    WebView webView = TTLandingPageActivity.this.ul.getWebView();
                    if (TTLandingPageActivity.this.yi == null || webView == null) {
                        return;
                    }
                    TTLandingPageActivity.this.yi.ycx(webView, TTLandingPageActivity.this.xz);
                }
            });
        }
        ImageView imageView3 = (ImageView) findViewById(520093716);
        this.fby = imageView3;
        if (imageView3 != null) {
            imageView3.setContentDescription(wwx.ycx(this, "landingpage_default_close"));
            this.fby.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTLandingPageActivity.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTLandingPageActivity.this.finish();
                }
            });
        }
        this.jw = (TextView) findViewById(com.bytedance.sdk.openadsdk.utils.wie.qt);
        com.bytedance.sdk.openadsdk.core.lt.lt ltVar = (com.bytedance.sdk.openadsdk.core.lt.lt) findViewById(com.bytedance.sdk.openadsdk.utils.wie.ufy);
        this.ry = ltVar;
        if (ltVar != null) {
            ltVar.setVisibility(0);
        }
        this.sz = (ImageView) findViewById(520093740);
        if (this.xym) {
            final thx thxVar = new thx(this, false);
            ImageView imageView4 = this.sz;
            if (imageView4 != null) {
                imageView4.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTLandingPageActivity.6
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        thxVar.setOnMenuItemClickListener(new thx.ycx() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTLandingPageActivity.6.1
                            @Override // com.bytedance.sdk.openadsdk.common.thx.ycx
                            public void dj() {
                                if (TTLandingPageActivity.this.ul != null) {
                                    Intent intent = new Intent("android.intent.action.VIEW");
                                    String url = TTLandingPageActivity.this.ul.getUrl();
                                    if (!TextUtils.isEmpty(url)) {
                                        intent.setData(Uri.parse(url));
                                        com.bytedance.sdk.component.utils.zb.ycx(TTLandingPageActivity.this, intent, null);
                                    }
                                    TTLandingPageActivity.this.sya("onSelectOpenInBrowser");
                                    thxVar.ycx();
                                }
                            }

                            @Override // com.bytedance.sdk.openadsdk.common.thx.ycx
                            public void lt() {
                                TTLandingPageActivity.this.sya("onSelectPrivacy");
                                boolean zLud = com.bytedance.sdk.openadsdk.utils.zb.lud();
                                AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                                if (zLud) {
                                    TTLandingPageActivity tTLandingPageActivity = TTLandingPageActivity.this;
                                    IABLandingPageActivity.ycx(tTLandingPageActivity, tTLandingPageActivity.uh, TTLandingPageActivity.this.pmi);
                                } else {
                                    TTLandingPageActivity tTLandingPageActivity2 = TTLandingPageActivity.this;
                                    TTWebsiteActivity.ycx(tTLandingPageActivity2, tTLandingPageActivity2.uh, TTLandingPageActivity.this.pmi);
                                }
                                thxVar.ycx();
                            }

                            @Override // com.bytedance.sdk.openadsdk.common.thx.ycx
                            public void lud() {
                                TTLandingPageActivity.this.zb();
                                TTLandingPageActivity.this.sya("onSelectReport");
                                thxVar.ycx();
                            }

                            @Override // com.bytedance.sdk.openadsdk.common.thx.ycx
                            public void sya() {
                                ClipboardManager clipboardManager;
                                if (TTLandingPageActivity.this.ul != null) {
                                    String url = TTLandingPageActivity.this.ul.getUrl();
                                    if (!TextUtils.isEmpty(url) && (clipboardManager = (ClipboardManager) TTLandingPageActivity.this.getSystemService("clipboard")) != null) {
                                        clipboardManager.setPrimaryClip(ClipData.newPlainText("URL", url));
                                    }
                                }
                                TTLandingPageActivity.this.sya("onSelectCopyLink");
                                thxVar.ycx();
                            }

                            @Override // com.bytedance.sdk.openadsdk.common.thx.ycx
                            public void ycx() {
                                if (TTLandingPageActivity.this.uh != null) {
                                    com.bytedance.sdk.openadsdk.xkz.ycx.ycx.sya.ycx().ycx(TTLandingPageActivity.this.uh);
                                }
                                com.bytedance.sdk.component.utils.zb.ycx(TTLandingPageActivity.this, new Intent(TTLandingPageActivity.this, (Class<?>) TTHistoryActivity.class), null);
                                TTLandingPageActivity.this.sya("onSelectHistory");
                                thxVar.ycx();
                            }

                            @Override // com.bytedance.sdk.openadsdk.common.thx.ycx
                            public void zb() {
                                com.bytedance.sdk.component.jw.fby fbyVar2 = TTLandingPageActivity.this.ul;
                                if (fbyVar2 == null || fbyVar2.getUrl() == null) {
                                    return;
                                }
                                if (TTLandingPageActivity.this.ry != null) {
                                    TTLandingPageActivity.this.ry.setVisibility(0);
                                    TTLandingPageActivity.this.ry.setProgress(0);
                                }
                                fbyVar2.fby();
                                String url = fbyVar2.getUrl();
                                if (url != null) {
                                    fbyVar2.a_(url);
                                }
                                TTLandingPageActivity.this.sya("onSelectRetry");
                                thxVar.ycx();
                            }
                        });
                        thxVar.ycx(view);
                    }
                });
            }
        }
        View viewFindViewById = findViewById(com.bytedance.sdk.openadsdk.utils.wie.ag);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTLandingPageActivity.7
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTLandingPageActivity.this.zb();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xkz() {
        TTAdDislikeToast tTAdDislikeToast;
        if (isFinishing() || (tTAdDislikeToast = this.sya) == null) {
            return;
        }
        tTAdDislikeToast.show(TTAdDislikeToast.getDislikeSendTip());
    }

    private View ycx(String str) {
        Bundle bundleYcx;
        com.bytedance.sdk.component.jw.fby fbyVar;
        com.bytedance.sdk.openadsdk.core.model.zb zbVarMnf;
        com.bytedance.sdk.openadsdk.core.lt.sya syaVar = new com.bytedance.sdk.openadsdk.core.lt.sya(this);
        if (Build.VERSION.SDK_INT >= 35) {
            syaVar.setFitsSystemWindows(true);
        }
        com.bytedance.sdk.openadsdk.core.lt.lud ludVar = new com.bytedance.sdk.openadsdk.core.lt.lud(this);
        ludVar.setOrientation(1);
        syaVar.addView(ludVar, new FrameLayout.LayoutParams(-1, -1));
        boolean zAv = pmi.dj().av();
        this.xym = zAv;
        tn tnVar = this.uh;
        if (tnVar != null && zAv) {
            this.yi = new com.bytedance.sdk.openadsdk.common.ry(this, tnVar, this.pmi, false);
        }
        View sycVar = new syc(this, new syc.ycx() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTLandingPageActivity.19
            @Override // com.bytedance.sdk.openadsdk.common.syc.ycx
            public View ycx(Context context) {
                return (TTLandingPageActivity.this.uh == null || !TTLandingPageActivity.this.xym) ? new jc(context) : TTLandingPageActivity.this.yi.dj();
            }
        });
        sycVar.setId(com.bytedance.sdk.openadsdk.utils.wie.iq);
        ludVar.addView(sycVar, new LinearLayout.LayoutParams(-1, this.xym ? -2 : dc.zb(this, 44.0f)));
        com.bytedance.sdk.openadsdk.core.lt.sya syaVar2 = new com.bytedance.sdk.openadsdk.core.lt.sya(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        ludVar.addView(syaVar2, layoutParams);
        if (!com.bytedance.sdk.openadsdk.dv.lud.ycx("lp_cache_enable", false) || TextUtils.isEmpty(str)) {
            bundleYcx = null;
            fbyVar = null;
        } else {
            String str2 = System.identityHashCode(this.uh) + "_" + str;
            fbyVar = com.bytedance.sdk.openadsdk.utils.thx.ycx(this, str2);
            bundleYcx = com.bytedance.sdk.openadsdk.utils.thx.ycx(str2);
        }
        if (fbyVar == null) {
            fbyVar = new com.bytedance.sdk.component.jw.fby(this, com.bytedance.sdk.component.jw.fby.sya.LANDING_PAGE);
        } else {
            if (bundleYcx != null && fbyVar.getWebView() != null) {
                fbyVar.getWebView().restoreState(bundleYcx);
            }
            this.oby = true;
        }
        fbyVar.setId(com.bytedance.sdk.openadsdk.utils.wie.rl);
        syaVar2.addView(fbyVar, new FrameLayout.LayoutParams(-1, -1));
        syc sycVar2 = new syc(this, new syc.ycx() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTLandingPageActivity.2
            @Override // com.bytedance.sdk.openadsdk.common.syc.ycx
            public View ycx(Context context) {
                return new com.bytedance.sdk.openadsdk.common.fby(context);
            }
        });
        sycVar2.setId(com.bytedance.sdk.openadsdk.utils.wie.ui);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams2.gravity = 81;
        syaVar2.addView(sycVar2, layoutParams2);
        com.bytedance.sdk.openadsdk.core.lt.lt ltVar = new com.bytedance.sdk.openadsdk.core.lt.lt(this, null, R.style.Widget.ProgressBar.Horizontal);
        ltVar.setId(com.bytedance.sdk.openadsdk.utils.wie.ufy);
        ltVar.setProgress(1);
        ltVar.setVisibility(8);
        ltVar.setProgressDrawable(ea.ycx(this, "tt_browser_progress_style"));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, dc.zb(this, 3.0f));
        layoutParams3.gravity = 49;
        syaVar2.addView(ltVar, layoutParams3);
        tn tnVar2 = this.uh;
        if (tnVar2 != null && (zbVarMnf = tnVar2.mnf()) != null) {
            String strDj = zbVarMnf.dj();
            if (!TextUtils.isEmpty(strDj)) {
                com.bytedance.sdk.openadsdk.xkz.ycx ycxVar = new com.bytedance.sdk.openadsdk.xkz.ycx(this);
                this.bba = ycxVar;
                ycxVar.setId(com.bytedance.sdk.openadsdk.utils.wie.uu);
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -2);
                this.bba.setPadding(dc.zb(this, 16.0f), dc.zb(this, 16.0f), dc.zb(this, 16.0f), dc.zb(this, 16.0f));
                this.bba.setPrivacyText(strDj);
                layoutParams4.gravity = 80;
                syaVar2.addView(this.bba, layoutParams4);
            }
        }
        ok okVar = new ok(this);
        okVar.setOnlyLoading(this.dwi);
        okVar.setId(520093721);
        syaVar.addView(okVar, new FrameLayout.LayoutParams(-1, -1));
        return syaVar;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity
    public boolean a_() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity
    public void h_() {
        jw();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        jw();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        try {
            super.onConfigurationChanged(configuration);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oBlA24YMmHetZaiTCjPFL4JIEa", "VOAOmg26YMCVWNZJhR6uC1PvI5IGuA==", 813);
        }
        lud();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    @SuppressLint({"ClickableViewAccessibility"})
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (!com.bytedance.sdk.openadsdk.core.syc.lud()) {
            finish();
            return;
        }
        try {
            pmi.zb(this);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oBlA24YMmHetZaiTCjPFL4JIEa", "VOAOhwa9fcI=", 205);
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        tn tnVarYcx = av.ycx().ycx(av.ycx(getIntent()));
        this.uh = tnVarYcx;
        if (tnVarYcx != null) {
            this.dwi = tnVarYcx.xkz();
            this.uh.sg(0);
            if (com.bytedance.sdk.openadsdk.dv.lud.ycx("lp_cache_enable", false)) {
                com.bytedance.sdk.openadsdk.utils.thx.ycx(this.uh);
            }
        }
        if (bundle != null) {
            try {
                int i2 = bundle.getInt("meta_index", -1);
                this.lt = i2;
                if (i2 >= 0) {
                    this.uh = av.ycx().ycx(this.lt);
                }
            } catch (Throwable th2) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oBlA24YMmHetZaiTCjPFL4JIEa", "VOAOhwa9fcI=", 225);
            }
        }
        toString();
        uh.zb(this, 3);
        this.thx = "";
        ycx(4);
        tn tnVar = this.uh;
        if (tnVar != null) {
            this.xkz = tnVar.m336if();
            this.syc = this.uh.pks();
            this.tn = this.uh.dw();
            this.thx = this.uh.ea();
            this.wie = this.uh.ry();
            this.pmi = this.uh.ok();
        }
        try {
            setContentView(ycx(this.thx));
            if (this.uh == null) {
                finish();
                return;
            }
            if (com.bytedance.sdk.openadsdk.dv.lud.ycx("lp_cache_enable", false)) {
                sya();
            }
            ul();
            if (!TextUtils.isEmpty(this.tn)) {
                this.dv = com.bytedance.sdk.openadsdk.ul.zb.ycx().zb();
                int iYcx = com.bytedance.sdk.openadsdk.ul.zb.ycx().ycx(this.dv, this.tn);
                this.tru = iYcx;
                this.bhi = iYcx > 0 ? 2 : 0;
            }
            this.jc = this;
            if (this.ul != null && !bhi.zb()) {
                com.bytedance.sdk.component.jw.ul.ycx(this.jc).ycx(false).zb(false).ycx(this.ul.getWebView());
            }
            if (this.xym) {
                this.yi.ycx(true);
            }
            com.bytedance.sdk.component.jw.fby fbyVar = this.ul;
            if (fbyVar != null && fbyVar.getWebView() != null) {
                ry ryVarZb = new ry(this.uh, this.ul.getWebView(), new ycx(this.tru, this.uh, "landingpage", this), this.bhi).zb(true);
                this.ycx = ryVarZb;
                this.xz = ryVarZb.ycx;
                this.ifb = oby.ycx(this.uh, this.ul, this.jc, this.pmi);
                this.ycx.lud(this.oby);
                this.mp = new com.bytedance.sdk.openadsdk.xkz.dj(this.ycx);
                this.uh.uh(this.oby);
            }
            fby();
            com.bytedance.sdk.component.jw.fby fbyVar2 = this.ul;
            if (fbyVar2 != null) {
                fbyVar2.setLandingPage(true);
                this.ul.setTag("landingpage");
                this.ul.setMaterialMeta(this.uh.gmd());
            }
            com.bytedance.sdk.openadsdk.core.widget.ycx.lud ludVar = new com.bytedance.sdk.openadsdk.core.widget.ycx.lud(this.jc, this.dy, this.xkz, this.ifb, this.ycx, true) { // from class: com.bytedance.sdk.openadsdk.activity.single.TTLandingPageActivity.1
                @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str) {
                    super.onPageFinished(webView, str);
                    try {
                        if (TTLandingPageActivity.this.ry != null && !TTLandingPageActivity.this.isFinishing()) {
                            TTLandingPageActivity.this.ry.setVisibility(8);
                        }
                    } catch (Throwable th3) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th3, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oBlA24YMmHetZaiTCjPFL4JIEa+Dg=", "VOAdlAS5T86OQ8RViRU=", 294);
                    }
                    if (TTLandingPageActivity.this.rmf != null) {
                        TTLandingPageActivity.this.rmf.zb();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
                public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                    super.onPageStarted(webView, str, bitmap);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                    try {
                        if (TextUtils.isEmpty(TTLandingPageActivity.this.tn)) {
                            return super.shouldInterceptRequest(webView, str);
                        }
                        TTLandingPageActivity.this.oty.incrementAndGet();
                        WebResourceResponseModel webResourceResponseModelYcx = com.bytedance.sdk.openadsdk.ul.zb.ycx().ycx(TTLandingPageActivity.this.dv, TTLandingPageActivity.this.tn, str);
                        if (webResourceResponseModelYcx != null && webResourceResponseModelYcx.getWebResourceResponse() != null) {
                            TTLandingPageActivity.this.av.incrementAndGet();
                            return webResourceResponseModelYcx.getWebResourceResponse();
                        }
                        if (webResourceResponseModelYcx != null && webResourceResponseModelYcx.getMsg() == 2) {
                            TTLandingPageActivity.this.hf.incrementAndGet();
                        }
                        return super.shouldInterceptRequest(webView, str);
                    } catch (Throwable th3) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th3, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oBlA24YMmHetZaiTCjPFL4JIEa+Dg=", "SOYigA+4QMmUT8VeiQG0Gl7/OJAQqA==", Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE);
                        return super.shouldInterceptRequest(webView, str);
                    }
                }
            };
            this.yzp = ludVar;
            ludVar.ycx(this.uh);
            this.yzp.ycx("landingpage");
            com.bytedance.sdk.openadsdk.xkz.dj djVar = this.mp;
            if (djVar != null) {
                this.yzp.ycx(djVar);
            }
            com.bytedance.sdk.component.jw.fby fbyVar3 = this.ul;
            if (fbyVar3 != null) {
                fbyVar3.setWebViewClient(this.yzp);
                com.bytedance.sdk.component.jw.fby fbyVar4 = this.ul;
                if (fbyVar4 != null) {
                    fbyVar4.setUserAgentString(htf.ycx(fbyVar4.getWebView(), BuildConfig.VERSION_CODE));
                }
                if (this.ul != null && !bhi.zb()) {
                    this.ul.setMixedContentMode(0);
                }
            }
            com.bytedance.sdk.openadsdk.dj.sya.ycx(this.uh, "landingpage", this.bhi);
            if (this.ul != null) {
                if (com.bytedance.sdk.openadsdk.dv.lud.ycx("lp_cache_enable", false) && this.oby) {
                    ry ryVar = this.ycx;
                    if (ryVar != null) {
                        ryVar.sya(this.thx);
                        this.ycx.dj(this.thx);
                        this.ycx.ycx(this.thx, 0L);
                    }
                    ok okVar = this.rmf;
                    if (okVar != null) {
                        okVar.zb();
                    }
                } else {
                    com.bytedance.sdk.openadsdk.utils.tn.ycx(this.ul, this.thx);
                }
                this.ul.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.ycx.dj(this.dy, this.ycx, this.ifb) { // from class: com.bytedance.sdk.openadsdk.activity.single.TTLandingPageActivity.12
                    @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.dj, android.webkit.WebChromeClient
                    public void onProgressChanged(WebView webView, int i3) {
                        super.onProgressChanged(webView, i3);
                        if (TTLandingPageActivity.this.rmf != null) {
                            TTLandingPageActivity.this.rmf.ycx(i3);
                        }
                        if (TTLandingPageActivity.this.ry != null && !TTLandingPageActivity.this.isFinishing()) {
                            if (i3 == 100 && TTLandingPageActivity.this.ry.isShown()) {
                                TTLandingPageActivity.this.ry.setVisibility(8);
                            } else {
                                TTLandingPageActivity.this.ry.setProgress(i3);
                            }
                        }
                        if (!TTLandingPageActivity.this.xym || TTLandingPageActivity.this.yi == null) {
                            return;
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (jCurrentTimeMillis - TTLandingPageActivity.this.rl >= 200 || i3 == 100) {
                            TTLandingPageActivity.this.yi.ycx(webView, TTLandingPageActivity.this.xz);
                            TTLandingPageActivity.this.rl = jCurrentTimeMillis;
                        }
                    }

                    @Override // android.webkit.WebChromeClient
                    public void onReceivedTitle(WebView webView, String str) {
                        super.onReceivedTitle(webView, str);
                        boolean z = TTLandingPageActivity.this.xym;
                        TTLandingPageActivity tTLandingPageActivity = TTLandingPageActivity.this;
                        if (!z) {
                            if (tTLandingPageActivity.jw != null) {
                                TextView textView = TTLandingPageActivity.this.jw;
                                if (TextUtils.isEmpty(str)) {
                                    str = wwx.ycx(TTLandingPageActivity.this, "tt_web_title_default");
                                }
                                textView.setText(str);
                                return;
                            }
                            return;
                        }
                        tTLandingPageActivity.yi.ycx(str);
                        TTLandingPageActivity.this.yi.zb(webView.getUrl());
                        if (com.bytedance.sdk.openadsdk.dv.lud.ycx("lp_iab_history", true)) {
                            try {
                                if (TextUtils.isEmpty(str)) {
                                    str = TTLandingPageActivity.this.thx;
                                }
                                TTLandingPageActivity.this.zr = new com.bytedance.sdk.openadsdk.xkz.ycx.ycx();
                                TTLandingPageActivity.this.zr.zb(TTLandingPageActivity.this.uh.dj().zb());
                                TTLandingPageActivity.this.zr.sya(String.valueOf(System.currentTimeMillis()));
                                TTLandingPageActivity.this.zr.lud(webView.getUrl());
                                TTLandingPageActivity.this.zr.zb(TTLandingPageActivity.this.uh.lj());
                                TTLandingPageActivity.this.zr.ycx(com.bytedance.sdk.openadsdk.xkz.ycx.ycx.sya.ycx().sya(TTLandingPageActivity.this.uh.ybg()));
                                TTLandingPageActivity.this.zr.dj(str);
                                com.bytedance.sdk.openadsdk.xkz.ycx.ycx.sya.ycx().ycx(TTLandingPageActivity.this.zr);
                            } catch (Exception e) {
                                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oBlA24YMmHetZaiTCjPFL4JIEa+Ds=", "VOAfkAC5YNGFTuNUmB2l", 394);
                                TTLandingPageActivity.this.uh.lj();
                                Objects.toString(TTLandingPageActivity.this.zr);
                            }
                        }
                    }
                });
                if (this.ul.getWebView() != null) {
                    this.ul.getWebView().setOnScrollChangeListener(new zb(this.ycx));
                    this.ul.getWebView().setOnTouchListener(new sya(this.ycx, this.ifb) { // from class: com.bytedance.sdk.openadsdk.activity.single.TTLandingPageActivity.13
                        private float dj;
                        private long lud;
                        private float sya;
                        private final int zb = pmi.zb();
                        private float lt = 0.0f;
                        private float ul = 0.0f;

                        @Override // com.bytedance.sdk.openadsdk.activity.single.TTLandingPageActivity.sya, android.view.View.OnTouchListener
                        public boolean onTouch(View view, MotionEvent motionEvent) {
                            if (TTLandingPageActivity.this.mp != null) {
                                TTLandingPageActivity.this.mp.ycx();
                            }
                            if (!TTLandingPageActivity.this.xym) {
                                return super.onTouch(view, motionEvent);
                            }
                            try {
                                int actionMasked = motionEvent.getActionMasked();
                                if (actionMasked == 0) {
                                    this.sya = motionEvent.getRawX();
                                    this.dj = motionEvent.getRawY();
                                    this.lud = System.currentTimeMillis();
                                } else if (actionMasked == 2) {
                                    float rawX = motionEvent.getRawX();
                                    float rawY = motionEvent.getRawY();
                                    if (Math.abs(rawX - this.sya) < this.zb) {
                                        Math.abs(rawY - this.dj);
                                    }
                                    this.lt += Math.abs(motionEvent.getX() - this.sya);
                                    this.ul += Math.abs(motionEvent.getY() - this.dj);
                                    System.currentTimeMillis();
                                    if (rawY - this.dj > this.zb) {
                                        TTLandingPageActivity.this.yi.ycx();
                                    }
                                    if (rawY - this.dj < (-this.zb)) {
                                        TTLandingPageActivity.this.yi.zb();
                                    }
                                }
                            } catch (Throwable th3) {
                                com.bytedance.sdk.openadsdk.oty.sya.ycx(th3, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oBlA24YMmHetZaiTCjPFL4JIEa+Do=", "VOAZmha/YQ==", 497);
                                Log.e("TTAD.LandingPageAct", "TouchRecordTool onTouch error", th3);
                            }
                            return super.onTouch(view, motionEvent);
                        }
                    });
                }
                this.ul.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTLandingPageActivity.14
                    @Override // android.webkit.DownloadListener
                    public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                        if (TTLandingPageActivity.this.htf != null) {
                            TTLandingPageActivity.this.htf.ycx(TTLandingPageActivity.this.uh);
                        }
                    }
                });
            }
            lud();
            com.bytedance.sdk.openadsdk.xkz.ycx ycxVar = this.bba;
            if (ycxVar != null) {
                ycxVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTLandingPageActivity.15
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        TTLandingPageActivity.this.sya("onSelectPrivacy");
                        TTLandingPageActivity tTLandingPageActivity = TTLandingPageActivity.this;
                        TTWebsiteActivity.ycx(tTLandingPageActivity, tTLandingPageActivity.uh, TTLandingPageActivity.this.pmi);
                    }
                });
            }
            com.bytedance.sdk.openadsdk.dj.sya.ycx.ycx(SystemClock.elapsedRealtime() - jElapsedRealtime, this.uh, "landingpage", this.dv, this.tn);
        } catch (Throwable th3) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th3, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oBlA24YMmHetZaiTCjPFL4JIEa", "VOAOhwa9fcI=", 246);
            finish();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        com.bytedance.sdk.component.jw.fby fbyVar;
        com.bytedance.sdk.component.jw.fby fbyVar2;
        super.onDestroy();
        toString();
        if (com.bytedance.sdk.openadsdk.dv.lud.ycx("lp_cache_enable", false)) {
            tn tnVar = this.uh;
            if (tnVar != null) {
                tnVar.sg(0);
            }
            ry ryVar = this.ycx;
            if (ryVar != null && (fbyVar2 = this.ul) != null) {
                ryVar.ycx(fbyVar2);
            }
            if (this.ul == null || TextUtils.isEmpty(this.thx)) {
                com.bytedance.sdk.component.jw.fby fbyVar3 = this.ul;
                if (fbyVar3 != null) {
                    bhi.ycx(fbyVar3);
                }
            } else {
                Bundle bundle = new Bundle();
                if (this.ul.getWebView() != null) {
                    this.ul.getWebView().saveState(bundle);
                }
                com.bytedance.sdk.openadsdk.utils.thx.ycx(System.identityHashCode(this.uh) + "_" + this.thx, this.ul, bundle);
            }
            this.ul = null;
        } else {
            ry ryVar2 = this.ycx;
            if (ryVar2 != null && (fbyVar = this.ul) != null) {
                ryVar2.ycx(fbyVar);
            }
        }
        try {
            if (getWindow() != null) {
                ((ViewGroup) getWindow().getDecorView()).removeAllViews();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oBlA24YMmHetZaiTCjPFL4JIEa", "VOAJkBCoe8iZ", 1193);
        }
        if (!com.bytedance.sdk.openadsdk.dv.lud.ycx("lp_cache_enable", false)) {
            com.bytedance.sdk.component.jw.fby fbyVar4 = this.ul;
            if (fbyVar4 != null) {
                bhi.ycx(fbyVar4);
            }
            this.ul = null;
        }
        kgy kgyVar = this.dy;
        if (kgyVar != null) {
            kgyVar.xkz();
        }
        ry ryVar3 = this.ycx;
        if (ryVar3 != null) {
            ryVar3.dj(true);
        }
        com.bytedance.sdk.openadsdk.xkz.dj djVar = this.mp;
        if (djVar != null) {
            djVar.sya();
        }
        if (!TextUtils.isEmpty(this.tn)) {
            com.bytedance.sdk.openadsdk.dj.sya.ycx.ycx(this.av.get(), this.oty.get(), this.uh);
        }
        com.bytedance.sdk.openadsdk.ul.zb.ycx().ycx(this.dv);
        xkz xkzVar = this.aeu;
        if (xkzVar != null) {
            xkzVar.sya();
        }
        if (com.bytedance.sdk.openadsdk.dv.lud.ycx("lp_iab_history", true) && this.xym) {
            com.bytedance.sdk.openadsdk.xkz.ycx.ycx.sya.ycx().zb();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        xkz xkzVar = this.aeu;
        if (xkzVar != null) {
            xkzVar.zb();
        }
        tn tnVar = this.uh;
        if (tnVar != null) {
            tnVar.ul(SystemClock.elapsedRealtime());
            this.uh.sg(0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        tn tnVar = this.uh;
        if (tnVar != null) {
            tnVar.sg(1);
        }
        kgy kgyVar = this.dy;
        if (kgyVar != null) {
            kgyVar.ry();
        }
        ry ryVar = this.ycx;
        if (ryVar != null) {
            ryVar.ul();
        }
        xkz xkzVar = this.aeu;
        if (xkzVar != null) {
            xkzVar.ycx();
        }
        com.bytedance.sdk.component.jw.fby fbyVar = this.ul;
        if (fbyVar != null) {
            fbyVar.ry();
            final com.bytedance.sdk.component.jw.fby fbyVar2 = this.ul;
            if (fbyVar2 != null) {
                fbyVar2.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTLandingPageActivity.8
                    @Override // java.lang.Runnable
                    public void run() {
                        fbyVar2.scrollBy(0, 1);
                        fbyVar2.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTLandingPageActivity.8.1
                            @Override // java.lang.Runnable
                            public void run() {
                                AnonymousClass8 anonymousClass8 = AnonymousClass8.this;
                                if (fbyVar2 == null || TTLandingPageActivity.this.isFinishing()) {
                                    return;
                                }
                                fbyVar2.scrollBy(0, -1);
                            }
                        }, 10L);
                    }
                }, 200L);
            }
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            int iYcx = this.uh != null ? av.ycx().ycx(this.uh) : -1;
            this.lt = iYcx;
            bundle.putInt("meta_index", iYcx);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oBlA24YMmHetZaiTCjPFL4JIEa", "VOAelBW5QMmTXtZTjxSTPFr6KA==", 1339);
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        if (this.lt >= 0) {
            av.ycx().sya(this.lt);
            this.lt = -1;
        }
        com.bytedance.sdk.openadsdk.utils.dj.ycx(this, this.uh);
        tn tnVar = this.uh;
        if (tnVar != null) {
            tnVar.sg(1);
        }
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        tn tnVar = this.uh;
        if (tnVar != null) {
            tnVar.sg(0);
        }
        ry ryVar = this.ycx;
        if (ryVar != null) {
            ryVar.fby();
        }
    }

    public void zb() {
        if (isFinishing()) {
            return;
        }
        if (this.lud.get()) {
            ry();
            return;
        }
        if (this.zb == null) {
            ok();
        }
        wie wieVar = this.zb;
        if (wieVar != null) {
            wieVar.ycx();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity
    public boolean dj() {
        return true;
    }

    private void zb(String str) {
        if (TextUtils.isEmpty(str) || this.ok == null || isFinishing()) {
            return;
        }
        this.ok.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sya(final String str) {
        com.bytedance.sdk.openadsdk.dy.dj.ycx("iab_more_options", false, new com.bytedance.sdk.openadsdk.dy.zb() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTLandingPageActivity.11
            @Override // com.bytedance.sdk.openadsdk.dy.zb
            @Nullable
            public com.bytedance.sdk.openadsdk.dy.ycx.sya ycx() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("scene", str);
                return com.bytedance.sdk.openadsdk.dy.ycx.dj.zb().ycx("iab_more_options").zb(jSONObject.toString());
            }
        });
    }

    private void ycx(final int i2) {
        if (this.fby == null || !jc()) {
            return;
        }
        yzp.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTLandingPageActivity.9
            @Override // java.lang.Runnable
            public void run() {
                dc.ycx((View) TTLandingPageActivity.this.fby, i2);
            }
        });
    }
}
