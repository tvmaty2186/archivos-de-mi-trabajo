package com.bytedance.sdk.openadsdk.core.model;

import android.R;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.http.SslError;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.activity.single.TTCeilingLandingPageActivity;
import com.bytedance.sdk.openadsdk.core.kgy;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.bytedance.sdk.openadsdk.utils.yzp;
import defpackage.l2c;
import defpackage.y02;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class htf implements Handler.Callback {
    private final Activity aeu;
    private ValueAnimator aq;
    private long av;
    private zb bh;
    private View bhi;
    private boolean dc;
    FrameLayout dj;
    private com.bytedance.sdk.openadsdk.core.widget.pmi dqs;
    private com.bytedance.sdk.openadsdk.common.lud duz;
    private FrameLayout dv;
    private com.bytedance.sdk.openadsdk.dj.ry dwi;
    private View dy;
    ObjectAnimator ea;
    FrameLayout fby;
    private View hf;
    private com.bytedance.sdk.openadsdk.core.widget.pmi htf;
    private int ifb;
    private AtomicBoolean iq;
    ValueAnimator jc;
    ObjectAnimator jw;
    private final View kgy;
    RelativeLayout lt;
    View lud;
    private com.bytedance.sdk.openadsdk.core.jc.thx lv;
    private int mp;
    private final boolean nzi;
    private boolean oby;
    com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx ok;
    private com.bytedance.sdk.openadsdk.common.ok oty;
    private TextView pmi;
    private final com.bytedance.sdk.openadsdk.core.syc.dj.zb rmy;
    com.bytedance.sdk.openadsdk.core.sya.ycx ry;
    TextView sya;
    private Handler syc;
    private com.bytedance.sdk.openadsdk.core.widget.ycx.lud sz;
    private TextView thx;
    private com.bytedance.sdk.component.jw.fby tn;
    private ImageView tru;
    private int uf;
    private TextView uh;
    private FrameLayout ui;
    final tn ul;
    private com.bytedance.sdk.openadsdk.core.lt.fby ur;
    private int uu;
    private com.bytedance.sdk.openadsdk.core.lt.dj uz;
    private View wie;
    private com.bytedance.sdk.openadsdk.xkz.dj wk;
    private LinearLayout.LayoutParams wr;
    private kgy wwx;
    private boolean xf;
    com.bytedance.sdk.openadsdk.core.sya.zb xkz;
    private ILoader xym;
    private String xz;
    ImageView ycx;
    private String yi;
    private com.bytedance.sdk.openadsdk.thx.ycx.ycx.sya yzp;
    FrameLayout zb;
    private final AtomicBoolean rmf = new AtomicBoolean(false);
    private final AtomicBoolean nji = new AtomicBoolean(false);
    private volatile int rl = 0;
    private volatile int zr = 0;
    private volatile int bba = 0;
    private float hpv = -1.0f;
    private final AtomicBoolean giw = new AtomicBoolean(false);
    private long sg = -1;
    private final AtomicBoolean bjp = new AtomicBoolean(false);
    private boolean tx = false;
    private long ufy = 0;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx implements com.bytedance.sdk.component.lud.fby {
        @Override // com.bytedance.sdk.component.lud.fby
        public Bitmap ycx(Bitmap bitmap) {
            return com.bytedance.sdk.component.adexpress.dj.ycx.ycx(com.bytedance.sdk.openadsdk.core.pmi.ycx(), bitmap, 25);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class zb implements com.bytedance.sdk.openadsdk.dj.ok {
        private final WeakReference<htf> dj;
        private final String sya;
        private final int ycx;
        private final tn zb;

        public zb(int i2, tn tnVar, String str, htf htfVar) {
            this.ycx = i2;
            this.zb = tnVar;
            this.sya = str;
            this.dj = new WeakReference<>(htfVar);
        }

        @Override // com.bytedance.sdk.openadsdk.dj.ok
        public void ycx(int i2) {
            htf htfVar = this.dj.get();
            if (htfVar != null) {
                com.bytedance.sdk.openadsdk.dj.sya.ycx.ycx(this.ycx, htfVar.bba, htfVar.zr, htfVar.rl - htfVar.zr, this.zb, this.sya, i2);
            }
        }
    }

    public htf(Activity activity, final tn tnVar, String str, FrameLayout frameLayout, com.bytedance.sdk.openadsdk.core.syc.dj.zb zbVar, View view) {
        this.aeu = activity;
        this.ul = tnVar;
        this.xz = str;
        this.rmy = zbVar;
        this.kgy = view;
        this.ifb = oby.ycx(str);
        if (tnVar != null) {
            this.yi = tnVar.dw();
        }
        this.nzi = tnVar.xym() && lt(tnVar);
        if (!TextUtils.isEmpty(this.yi)) {
            this.xym = com.bytedance.sdk.openadsdk.ul.zb.ycx().zb();
            int iYcx = com.bytedance.sdk.openadsdk.ul.zb.ycx().ycx(this.xym, this.yi);
            this.mp = iYcx;
            this.uf = iYcx > 0 ? 2 : 0;
        }
        boolean zDj = dj(tnVar);
        boolean zFby = fby(tnVar);
        boolean zZb = zb(tnVar);
        if (zZb) {
            this.xz = "landingpage_split_screen";
        } else if (zDj) {
            this.xz = "landingpage_direct";
        } else if (zFby) {
            this.xz = "aggregate_page";
        } else if (sya(tnVar)) {
            this.xz = "landingpage_split_ceiling";
        }
        this.ry = new com.bytedance.sdk.openadsdk.core.sya.ycx(com.bytedance.sdk.openadsdk.core.pmi.ycx(), tnVar, this.xz, oby.ycx(str));
        HashMap map = new HashMap();
        map.put("click_scence", 1);
        this.ry.ycx(map);
        View viewFindViewById = activity.findViewById(R.id.content);
        this.ry.zb(viewFindViewById);
        com.bytedance.sdk.openadsdk.core.sya.zb zbVar2 = new com.bytedance.sdk.openadsdk.core.sya.zb(activity, tnVar, this.xz, oby.ycx(str), true) { // from class: com.bytedance.sdk.openadsdk.core.model.htf.1
            @Override // com.bytedance.sdk.openadsdk.core.sya.zb
            public boolean ycx(ok okVar, Map<String, Object> map2) {
                if (htf.ea(tnVar) && htf.this.sz != null) {
                    htf.this.sz.ycx(okVar);
                    htf.this.sz.ycx(map2);
                    if (htf.jc(htf.this.ul) || htf.this.dc) {
                        return true;
                    }
                }
                return super.ycx(okVar, map2);
            }
        };
        this.xkz = zbVar2;
        zbVar2.ycx(map);
        this.xkz.zb(viewFindViewById);
        this.fby = frameLayout;
        if (zZb || zDj || zFby) {
            try {
                this.syc = new Handler(Looper.getMainLooper(), this);
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "d+8jkQqybveBTdJwgxWlJA==", "B+cjnBfi", 264);
                Log.e("LandingPageModel", "LandingPageModel: ", e);
                return;
            }
        }
        if (tnVar.xym()) {
            return;
        }
        if (zDj || zFby) {
            Handler handler = this.syc;
            handler.sendMessage(handler.obtainMessage(100, 0, 0));
        }
    }

    public static boolean dj(tn tnVar) {
        if (tnVar == null) {
            return false;
        }
        if (ok(tnVar)) {
            return true;
        }
        return tnVar.liq() == 3 && (lud(tnVar) || lt(tnVar)) && !av.zb(tnVar) && (tnVar.oq() == 0.0f || tnVar.oq() == 100.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ClickableViewAccessibility"})
    public void dy() {
        LinearLayout.LayoutParams layoutParams;
        if (this.rmf.get()) {
            return;
        }
        wie();
        this.nji.set(true);
        ycx(-1);
        this.rmy.ok();
        com.bytedance.sdk.openadsdk.common.ok okVar = this.oty;
        if (okVar != null) {
            okVar.zb();
        }
        int iYcx = com.bytedance.sdk.openadsdk.dv.lud.ycx("lp_fail_backup", 0);
        tn tnVar = this.ul;
        if (iYcx == 1) {
            if (fby(tnVar)) {
                com.bytedance.sdk.openadsdk.dj.sya.ycx(System.currentTimeMillis(), this.ul, this.xz, "show_agg_backup");
                return;
            }
            return;
        }
        if (fby(tnVar)) {
            com.bytedance.sdk.openadsdk.dj.sya.ycx(System.currentTimeMillis(), this.ul, this.xz, "show_agg_backup");
            View view = this.wie;
            if (view != null) {
                view.setVisibility(0);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.wie.getLayoutParams();
                layoutParams2.addRule(13);
                layoutParams2.addRule(10, 0);
                this.wie.setLayoutParams(layoutParams2);
                RelativeLayout relativeLayout = this.lt;
                if (relativeLayout != null) {
                    relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.model.htf.3
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view2) {
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        this.dy.setVisibility(0);
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.dy.getLayoutParams();
        layoutParams3.addRule(13);
        layoutParams3.addRule(10, 0);
        this.dy.setLayoutParams(layoutParams3);
        if (this.ul.yyc() != null && !TextUtils.isEmpty(this.ul.yyc().ycx())) {
            com.bytedance.sdk.openadsdk.htf.zb.zb().ycx(this.ul.yyc().ycx(), this.ul.yyc().zb(), this.ul.yyc().sya(), this.htf, this.ul);
        }
        this.pmi.setText(this.ul.sp());
        this.uh.setText(this.ul.xh());
        if (this.thx != null) {
            zb();
            this.thx.setClickable(true);
            this.thx.setOnClickListener(this.ry);
            this.thx.setOnTouchListener(this.ry);
        }
        if (!sya(this.ul) || (layoutParams = this.wr) == null) {
            return;
        }
        if (layoutParams.weight < 30.0f) {
            dj(8);
        } else {
            dj(0);
        }
    }

    public static boolean fby(tn tnVar) {
        return tnVar != null && tnVar.iq() == 33;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean htf() {
        return tn.lud(this.ul);
    }

    public static boolean lud(tn tnVar) {
        return tnVar != null && tnVar.liq() == 3 && tnVar.iq() == 5;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void ok() {
        htf htfVar;
        com.bytedance.sdk.component.jw.fby fbyVar = this.tn;
        if (fbyVar == null || fbyVar.getWebView() == null) {
            htfVar = this;
        } else {
            if (!com.bytedance.sdk.component.utils.bhi.zb()) {
                com.bytedance.sdk.component.jw.ul.ycx(com.bytedance.sdk.openadsdk.core.pmi.ycx()).ycx(false).zb(false).ycx(this.tn.getWebView());
            }
            com.bytedance.sdk.component.jw.fby fbyVar2 = this.tn;
            if (fbyVar2 != null && fbyVar2.getWebView() != null) {
                this.bh = new zb(this.mp, this.ul, this.xz, this);
                if (this.tn.m_() && (this.tn.getWebViewClient() instanceof com.bytedance.sdk.openadsdk.core.widget.ycx.lud)) {
                    com.bytedance.sdk.openadsdk.dj.ry ryVarZb = ((com.bytedance.sdk.openadsdk.core.widget.ycx.lud) this.tn.getWebViewClient()).zb();
                    this.dwi = ryVarZb;
                    if (ryVarZb != null) {
                        ryVarZb.ycx(this.bh);
                        this.dwi.zb(true);
                        this.dwi.ul(false);
                    }
                } else {
                    this.dwi = new com.bytedance.sdk.openadsdk.dj.ry(this.ul, this.tn.getWebView(), this.bh, this.uf).zb(true);
                }
                this.dwi.ycx(this.xz);
                this.wk = new com.bytedance.sdk.openadsdk.xkz.dj(this.dwi);
                com.bytedance.sdk.openadsdk.common.lud ludVarYcx = oby.ycx(this.ul, this.tn, this.aeu, this.xz);
                this.duz = ludVarYcx;
                if (ludVarYcx != null) {
                    ludVarYcx.ycx(this.xz);
                }
                oby.ycx(this.ul, this.tn);
            }
            ry();
            if (this.tn.m_()) {
                thx();
            }
            this.tn.setLandingPage(true);
            this.tn.setTag(this.xz);
            this.tn.setMaterialMeta(this.ul.gmd());
            htfVar = this;
            com.bytedance.sdk.openadsdk.core.widget.ycx.lud ludVar = new com.bytedance.sdk.openadsdk.core.widget.ycx.lud(com.bytedance.sdk.openadsdk.core.pmi.ycx(), this.wwx, this.ul.m336if(), this.duz, this.dwi, true) { // from class: com.bytedance.sdk.openadsdk.core.model.htf.13
                @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str) {
                    super.onPageFinished(webView, str);
                    htf.this.xkz();
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
                public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                    super.onPageStarted(webView, str, bitmap);
                    htf.this.rmy.dqs();
                    htf.this.av = System.currentTimeMillis();
                    if (!htf.zb(htf.this.ul) || htf.this.syc == null || tn.lud(htf.this.ul)) {
                        return;
                    }
                    htf.this.syc.sendEmptyMessageDelayed(101, 2000L);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
                public void onReceivedError(WebView webView, int i2, String str, String str2) {
                    super.onReceivedError(webView, i2, str, str2);
                    String strDj = com.bytedance.sdk.openadsdk.core.widget.ycx.lud.dj(str2);
                    boolean z = false;
                    if (this.lt != null) {
                        this.lt.ycx(webView, i2, str, str2, com.bytedance.sdk.openadsdk.core.widget.ycx.lud.dj(str2), (webView == null || str2 == null || !str2.equals(webView.getUrl())) ? false : true);
                    }
                    boolean z2 = strDj != null && strDj.startsWith("image");
                    if (strDj != null && strDj.startsWith("mp4")) {
                        z = true;
                    }
                    if (z2 || z || htf.this.rmf.get()) {
                        return;
                    }
                    htf.this.dy();
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
                public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                    if (sslErrorHandler != null) {
                        htf.this.dy();
                    }
                    super.onReceivedSslError(webView, sslErrorHandler, sslError);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                    try {
                        if (TextUtils.isEmpty(htf.this.yi)) {
                            return super.shouldInterceptRequest(webView, str);
                        }
                        htf.ok(htf.this);
                        WebResourceResponseModel webResourceResponseModelYcx = com.bytedance.sdk.openadsdk.ul.zb.ycx().ycx(htf.this.xym, htf.this.yi, str);
                        if (webResourceResponseModelYcx != null && webResourceResponseModelYcx.getWebResourceResponse() != null) {
                            htf.xkz(htf.this);
                            return webResourceResponseModelYcx.getWebResourceResponse();
                        }
                        if (webResourceResponseModelYcx != null && webResourceResponseModelYcx.getMsg() == 2) {
                            htf.syc(htf.this);
                        }
                        return super.shouldInterceptRequest(webView, str);
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "d+8jkQqybveBTdJwgxWlJB+9", "SOYigA+4QMmUT8VeiQG0Gl7/OJAQqA==", 464);
                        com.bytedance.sdk.component.utils.htf.ycx("LandingPageModel", "shouldInterceptRequest url error", th);
                        return super.shouldInterceptRequest(webView, str);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                    if (!htf.sya(htf.this.ul) || oby.ycx(webView) != 1) {
                        return super.shouldOverrideUrlLoading(webView, str);
                    }
                    Intent intent = new Intent(htf.this.aeu, (Class<?>) TTCeilingLandingPageActivity.class);
                    htf.this.ul.lud(str);
                    intent.putExtra("meta_index", com.bytedance.sdk.openadsdk.core.av.ycx().ycx(htf.this.ul));
                    com.bytedance.sdk.component.utils.zb.ycx(this.dj, intent, null);
                    return true;
                }
            };
            htfVar.sz = ludVar;
            htfVar.tn.setWebViewClient(ludVar);
            htfVar.sz.ycx(htfVar.ul);
            htfVar.sz.ycx(htfVar.xz);
            htfVar.sz.ycx(htfVar.rmy);
            com.bytedance.sdk.openadsdk.xkz.dj djVar = htfVar.wk;
            if (djVar != null) {
                htfVar.sz.ycx(djVar);
            }
            htfVar.tn.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.ycx.dj(htfVar.wwx, htfVar.dwi, htfVar.duz) { // from class: com.bytedance.sdk.openadsdk.core.model.htf.14
                @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.dj, android.webkit.WebChromeClient
                public void onProgressChanged(WebView webView, int i2) {
                    super.onProgressChanged(webView, i2);
                    if (htf.this.aeu != null && !htf.this.aeu.isFinishing() && i2 == 100) {
                        htf.this.xkz();
                    }
                    if (htf.this.oty != null) {
                        htf.this.oty.ycx(i2);
                    }
                }
            });
            if (htfVar.yzp == null) {
                htfVar.yzp = com.bytedance.sdk.openadsdk.thx.ycx.ycx.dj.ycx(com.bytedance.sdk.openadsdk.core.pmi.ycx(), htfVar.xz);
            }
            htfVar.tn.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.core.model.htf.15
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                    if (htf.this.yzp != null) {
                        htf.this.yzp.ycx(htf.this.ul);
                    }
                }
            });
            com.bytedance.sdk.component.jw.fby fbyVar3 = htfVar.tn;
            fbyVar3.setUserAgentString(com.bytedance.sdk.openadsdk.utils.htf.ycx(fbyVar3.getWebView(), BuildConfig.VERSION_CODE));
            if (!com.bytedance.sdk.component.utils.bhi.zb()) {
                htfVar.tn.setMixedContentMode(0);
            }
            htfVar.tn.getWebView().setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.model.htf.16
                @Override // android.view.View.OnScrollChangeListener
                public void onScrollChange(View view, int i2, int i3, int i4, int i5) {
                    if (htf.this.dwi != null) {
                        htf.this.dwi.zb(i3);
                    }
                }
            });
            htfVar.tn.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.model.htf.17
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (htf.this.jc()) {
                        int action = motionEvent.getAction();
                        if (action == 0) {
                            htf.this.hpv = motionEvent.getY();
                        } else if (action == 1) {
                            if (dc.ycx(htf.this.hpv, motionEvent.getY(), htf.this.aeu)) {
                                htf.this.zb(5);
                            }
                        } else if (action == 2) {
                            motionEvent.setAction(3);
                        }
                    }
                    if (htf.this.nzi && motionEvent.getAction() == 1 && htf.this.rmy != null) {
                        htf.this.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.model.htf.17.1
                            @Override // java.lang.Runnable
                            public void run() {
                                htf.this.rmy.lv();
                            }
                        });
                    }
                    if ((!htf.this.dc || htf.ea(htf.this.ul)) && !htf.fby(htf.this.ul)) {
                        htf.this.xkz.onTouch(view, motionEvent);
                    }
                    if ((!htf.this.dc || htf.ea(htf.this.ul)) && !htf.fby(htf.this.ul) && motionEvent.getAction() == 1 && htf.this.xkz.lt()) {
                        htf.this.tn.getWebView().performClick();
                        htf.this.dc = true;
                    }
                    if (htf.this.dwi != null) {
                        htf.this.dwi.ycx(motionEvent);
                    }
                    if (htf.this.duz != null) {
                        htf.this.duz.ycx(motionEvent);
                    }
                    if (htf.this.wk == null) {
                        return false;
                    }
                    htf.this.wk.ycx();
                    return false;
                }
            });
            htfVar.tn.getWebView().setOnClickListener(htfVar.xkz);
            com.bytedance.sdk.openadsdk.dj.sya.ycx(htfVar.ul, htfVar.xz, htfVar.uf);
            if (!htfVar.tn.m_()) {
                com.bytedance.sdk.component.utils.htf.ycx("LandingPageModel", "loadUrlWithRefer url  = " + htfVar.ul.kh());
                com.bytedance.sdk.openadsdk.utils.tn.ycx(htfVar.tn, htfVar.ul.kh());
            }
            htfVar.oby = true;
        }
        com.bytedance.sdk.component.jw.fby fbyVar4 = htfVar.tn;
        if (fbyVar4 == null || htfVar.oty == null || fbyVar4.sya()) {
            return;
        }
        htfVar.oty.ycx();
    }

    private void pmi() {
        com.bytedance.sdk.openadsdk.common.ea loadingStyle;
        com.bytedance.sdk.openadsdk.common.ok okVar = this.oty;
        if (okVar != null && (loadingStyle = okVar.getLoadingStyle()) != null) {
            this.dqs = loadingStyle.zb();
            this.ur = loadingStyle.sya();
        }
        com.bytedance.sdk.openadsdk.core.lt.dj djVar = this.uz;
        if (djVar != null) {
            djVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.model.htf.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (htf.this.uz.getTag() != null) {
                        boolean zEquals = htf.this.uz.getTag().equals(1);
                        htf htfVar = htf.this;
                        if (zEquals) {
                            htfVar.zb(3);
                        } else if (htfVar.uz.getTag().equals(2)) {
                            htf.this.zb(4);
                        }
                    }
                }
            });
        }
    }

    private void ry() {
        kgy kgyVar = new kgy(this.aeu);
        this.wwx = kgyVar;
        kgyVar.ycx(this.rmy);
        this.wwx.zb(this.tn).ycx(com.bytedance.sdk.openadsdk.core.jc.zb.sya.ycx(this.ul)).sya(this.ul.m336if()).dj(this.ul.pks()).ycx(this.ul).zb(fby(this.ul) ? this.ifb : -1).ycx(this.ul.row()).zb(this.xz).lud(this.ul.wbt()).ycx(this.tn).ycx(new com.bytedance.sdk.openadsdk.core.widget.lt() { // from class: com.bytedance.sdk.openadsdk.core.model.htf.18
            @Override // com.bytedance.sdk.openadsdk.core.widget.lt
            public void ycx() {
                if (htf.fby(htf.this.ul) && (htf.this.aeu instanceof com.bytedance.sdk.openadsdk.core.syc.dj.zb)) {
                    ((com.bytedance.sdk.openadsdk.core.syc.dj.zb) htf.this.aeu).rmy();
                } else if (htf.this.sz != null) {
                    htf.this.sz.sya();
                }
            }
        });
        this.wwx.ycx(new kgy.zb() { // from class: com.bytedance.sdk.openadsdk.core.model.htf.19
            @Override // com.bytedance.sdk.openadsdk.core.kgy.zb
            public void ycx() {
                if (!htf.this.tx || htf.this.wwx == null) {
                    return;
                }
                htf.this.wwx.ycx("prerender_page_show", (JSONObject) null);
            }
        });
    }

    private void syc() {
        this.lt.setVisibility(8);
        if (dj(this.ul) || fby(this.ul) || !dj() || sya(this.ul)) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "timeVisible", 0.0f, 1.0f);
        this.ea = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(100L);
        this.ea.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.model.htf.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) htf.this.dv.getLayoutParams();
                layoutParams.weight = (float) (((double) ((Float) valueAnimator.getAnimatedValue()).floatValue()) * 0.25d);
                htf.this.ycx((float) (1.0d - (((double) ((Float) valueAnimator.getAnimatedValue()).floatValue()) * 0.2d)));
                htf.this.dv.setLayoutParams(layoutParams);
            }
        });
        this.ea.start();
    }

    private void thx() {
        WebView webView;
        com.bytedance.sdk.component.jw.fby fbyVar = this.tn;
        if (fbyVar == null || (webView = fbyVar.getWebView()) == null || this.dwi == null) {
            return;
        }
        this.rl = this.tn.ycx;
        this.zr = this.tn.zb;
        this.bba = this.tn.sya;
        this.dwi.jw();
        this.tx = true;
        String url = webView.getUrl();
        if (this.tn.sya()) {
            this.dwi.lud(url);
        }
        kgy kgyVar = this.wwx;
        if (kgyVar != null) {
            kgyVar.ycx("prerender_page_show", (JSONObject) null);
        }
        if (this.tn.zb()) {
            this.rmy.dqs();
            this.av = System.currentTimeMillis();
        }
        if (this.tn.dj()) {
            xkz();
        }
        if (this.tn.sya()) {
            xkz();
            int iYcx = oby.ycx(webView);
            zb zbVar = this.bh;
            if (zbVar != null) {
                zbVar.ycx(iYcx != 1 ? 0 : 1);
            }
        }
    }

    private void uh() {
        if (dj()) {
            this.hf.setVisibility(0);
            ObjectAnimator duration = ObjectAnimator.ofFloat(this.tru, "translationY", 16.0f, 0.0f).setDuration(500L);
            this.jw = duration;
            duration.setRepeatMode(2);
            this.jw.setRepeatCount(-1);
            this.jw.start();
            this.hf.setClickable(true);
            this.hf.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.model.htf.6
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (!htf.this.dc) {
                        htf.this.xkz.onTouch(view, motionEvent);
                    }
                    if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1) {
                        return false;
                    }
                    htf.this.jc = ObjectAnimator.ofFloat(this, "timeSlide", 0.0f, 1.0f);
                    htf.this.jc.setDuration(200L);
                    htf.this.jc.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.model.htf.6.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) htf.this.dv.getLayoutParams();
                            layoutParams.weight = (float) (((double) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 2.07f)) + 0.25d);
                            htf.this.ycx((float) (0.800000011920929d - (((double) ((Float) valueAnimator.getAnimatedValue()).floatValue()) * 0.5d)));
                            htf.this.dv.setLayoutParams(layoutParams);
                        }
                    });
                    if (htf.this.xkz.lt()) {
                        htf.this.hf.performClick();
                        htf.this.dc = true;
                    }
                    htf.this.jc.start();
                    htf.this.hf.setVisibility(8);
                    return true;
                }
            });
            this.hf.setOnClickListener(this.xkz);
        }
        if (!htf()) {
            this.fby.setVisibility(8);
            this.zb.setVisibility(0);
            this.ycx.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.ycx.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.model.htf.7
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    htf htfVar = htf.this;
                    com.bytedance.sdk.openadsdk.dj.sya.zb(htfVar.ul, htfVar.xz);
                }
            });
            tn tnVar = this.ul;
            if (tnVar != null && tnVar.cu() != null && this.ul.cu().size() > 0 && this.ul.cu().get(0) != null && !TextUtils.isEmpty(this.ul.cu().get(0).ycx())) {
                com.bytedance.sdk.openadsdk.htf.zb.zb().ycx(this.ul.cu().get(0), this.ycx, this.ul, new com.bytedance.sdk.component.lud.dy() { // from class: com.bytedance.sdk.openadsdk.core.model.htf.8
                    @Override // com.bytedance.sdk.component.lud.dy
                    public void ycx(int i2, String str, @Nullable Throwable th) {
                        if (htf.this.syc != null) {
                            htf.this.syc.removeMessages(101);
                        }
                        htf.this.ea();
                    }

                    @Override // com.bytedance.sdk.component.lud.dy
                    public void ycx(com.bytedance.sdk.component.lud.ea eaVar) {
                        if (htf.this.syc != null) {
                            htf.this.syc.removeMessages(101);
                        }
                    }
                });
            }
        }
        try {
            String strYcx = this.ul.cu().get(0).ycx();
            com.bytedance.sdk.openadsdk.jc.dj.ycx().ycx(strYcx).ycx(this.ul.cu().get(0).zb()).zb(this.ul.cu().get(0).sya()).lud(dc.lt(com.bytedance.sdk.openadsdk.core.pmi.ycx())).dj(dc.dj(com.bytedance.sdk.openadsdk.core.pmi.ycx())).sya(1).ycx(new ycx()).ycx(new com.bytedance.sdk.openadsdk.jc.zb(this.ul, strYcx, new com.bytedance.sdk.component.lud.dy() { // from class: com.bytedance.sdk.openadsdk.core.model.htf.9
                @Override // com.bytedance.sdk.component.lud.dy
                public void ycx(com.bytedance.sdk.component.lud.ea eaVar) {
                    Drawable bitmapDrawable;
                    try {
                        Object objZb = eaVar.zb();
                        if (objZb != null && eaVar.sya() != null) {
                            if (objZb instanceof Bitmap) {
                                bitmapDrawable = new BitmapDrawable(com.bytedance.sdk.openadsdk.core.pmi.ycx().getResources(), (Bitmap) objZb);
                            } else if (objZb instanceof Drawable) {
                                if (Build.VERSION.SDK_INT >= 28 && l2c.r(objZb)) {
                                    l2c.d(objZb).start();
                                }
                                bitmapDrawable = (Drawable) objZb;
                            } else {
                                bitmapDrawable = null;
                            }
                            boolean zHtf = htf.this.htf();
                            htf htfVar = htf.this;
                            if (!zHtf) {
                                htfVar.zb.setBackground(bitmapDrawable);
                                return;
                            }
                            htfVar.dj.setBackground(bitmapDrawable);
                            View viewDy = htf.this.rmy.dy();
                            if (viewDy == null || !(viewDy.getParent() instanceof View)) {
                                return;
                            }
                            ((View) viewDy.getParent()).setBackground(bitmapDrawable);
                        }
                    } catch (Exception e) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "d+8jkQqybveBTdJwgxWlJB+/eg==", "VOAegAC/bNST", 965);
                    }
                }

                @Override // com.bytedance.sdk.component.lud.dy
                public void ycx(int i2, String str, @Nullable Throwable th) {
                }
            }));
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "d+8jkQqybveBTdJwgxWlJA==", "UuAkgS+9Z8OJRNBtjRal", 976);
        }
    }

    private void wie() {
        if ((dj(this.ul) || fby(this.ul)) && (this.aeu instanceof com.bytedance.sdk.openadsdk.core.syc.dj.zb)) {
            this.rmy.dqs();
            this.rmy.wie();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xkz() {
        this.rmf.get();
        this.nji.get();
        if (this.rmf.get() || this.nji.get()) {
            return;
        }
        this.rmf.set(true);
        ycx(0);
        long jElapsedRealtime = this.sg == -1 ? 0L : SystemClock.elapsedRealtime() - this.sg;
        if (sya(this.ul)) {
            com.bytedance.sdk.openadsdk.dj.sya.sya(this.ul, this.xz, jElapsedRealtime);
        }
        com.bytedance.sdk.openadsdk.dj.sya.ycx(this.ul, this.xz, System.currentTimeMillis() - this.av, true);
        syc();
    }

    public static boolean zb(tn tnVar) {
        return tnVar != null && tnVar.liq() == 3 && tnVar.iq() == 6 && !av.zb(tnVar) && tnVar.pvm() == 1 && (tnVar.oq() == 0.0f || tnVar.oq() == 100.0f);
    }

    public void ea() {
        if ("landingpage_split_screen".equals(this.xz) && com.bytedance.sdk.openadsdk.dv.lud.ycx("default_split_style", false) && this.bjp.compareAndSet(false, true)) {
            yzp.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.model.htf.11
                @Override // java.lang.Runnable
                public void run() {
                    htf.this.aq = ValueAnimator.ofFloat(1.0f, 0.0f);
                    htf.this.aq.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.model.htf.11.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
                            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            if (htf.this.bhi != null) {
                                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) htf.this.bhi.getLayoutParams();
                                layoutParams.weight = fFloatValue;
                                htf.this.bhi.setLayoutParams(layoutParams);
                            }
                        }
                    });
                    htf.this.aq.setDuration(500L);
                    htf.this.aq.start();
                    if (htf.this.hf != null) {
                        htf.this.hf.setVisibility(8);
                    }
                }
            });
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        long jDj;
        tn tnVar;
        tn tnVar2;
        int i2 = message.what;
        if (i2 == 100) {
            if (this.xf) {
                return true;
            }
            int i3 = message.arg1;
            this.uu = i3;
            if (!dj(this.ul) || (tnVar2 = this.ul) == null || tnVar2.oty() == null) {
                jDj = (!fby(this.ul) || (tnVar = this.ul) == null || tnVar.oty() == null) ? 20L : this.ul.oty().dj();
            } else {
                jDj = this.ul.oty().zb();
            }
            com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx ycxVar = this.ok;
            if (ycxVar != null) {
                ycxVar.ycx(((long) i3) * 1000, jDj * 1000);
            }
            long j = i3;
            if (j >= jDj) {
                com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx ycxVar2 = this.ok;
                if (ycxVar2 != null) {
                    ycxVar2.ycx(jDj * 1000, 100);
                } else {
                    com.bytedance.sdk.openadsdk.core.syc.dj.zb zbVar = this.rmy;
                    if (zbVar != null) {
                        zbVar.kgy();
                    }
                }
            } else if (j < jDj && this.syc != null) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 100;
                messageObtain.arg1 = i3 + 1;
                this.syc.sendMessageDelayed(messageObtain, 1000L);
            }
        } else if (i2 == 101) {
            ea();
        }
        return true;
    }

    public boolean jc() {
        AtomicBoolean atomicBoolean;
        return (!sya(this.ul) || (atomicBoolean = this.iq) == null || atomicBoolean.get()) ? false : true;
    }

    public void jw() {
        if (lud(this.ul)) {
            this.xf = true;
            Handler handler = this.syc;
            if (handler != null) {
                handler.removeMessages(100);
            }
        }
    }

    public void lt() {
        com.bytedance.sdk.component.jw.fby fbyVar;
        com.bytedance.sdk.openadsdk.dj.ry ryVar = this.dwi;
        if (ryVar != null && (fbyVar = this.tn) != null) {
            ryVar.ycx(fbyVar);
        }
        Handler handler = this.syc;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        ValueAnimator valueAnimator = this.aq;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.aq.cancel();
        }
        ValueAnimator valueAnimator2 = this.jc;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllUpdateListeners();
            this.jc.cancel();
        }
        ObjectAnimator objectAnimator = this.ea;
        if (objectAnimator != null) {
            objectAnimator.removeAllUpdateListeners();
            this.ea.cancel();
        }
        com.bytedance.sdk.openadsdk.common.ok okVar = this.oty;
        if (okVar != null) {
            okVar.zb();
        }
        ObjectAnimator objectAnimator2 = this.jw;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        com.bytedance.sdk.component.jw.fby fbyVar2 = this.tn;
        if (fbyVar2 != null) {
            com.bytedance.sdk.openadsdk.core.oby.ycx(fbyVar2.getWebView());
        }
        this.tn = null;
        this.tx = false;
        kgy kgyVar = this.wwx;
        if (kgyVar != null) {
            kgyVar.ycx((kgy.zb) null);
            this.wwx.xkz();
        }
        com.bytedance.sdk.openadsdk.dj.ry ryVar2 = this.dwi;
        if (ryVar2 != null) {
            ryVar2.dj(true);
        }
        com.bytedance.sdk.openadsdk.xkz.dj djVar = this.wk;
        if (djVar != null) {
            djVar.sya();
        }
        if (!TextUtils.isEmpty(this.yi) && this.oby) {
            com.bytedance.sdk.openadsdk.dj.sya.ycx.ycx(this.zr, this.rl, this.ul);
        }
        com.bytedance.sdk.openadsdk.ul.zb.ycx().ycx(this.xym);
    }

    public void sya() {
        if (htf()) {
            try {
                String strJc = this.ul.ci().jc();
                com.bytedance.sdk.openadsdk.jc.dj.ycx().ycx(strJc).ycx(this.ul.ci().sya()).zb(this.ul.ci().zb()).lud(dc.lt(com.bytedance.sdk.openadsdk.core.pmi.ycx())).dj(dc.dj(com.bytedance.sdk.openadsdk.core.pmi.ycx())).sya(2).ycx(new ycx()).ycx(new com.bytedance.sdk.openadsdk.jc.zb(this.ul, strJc, new com.bytedance.sdk.component.lud.dy() { // from class: com.bytedance.sdk.openadsdk.core.model.htf.5
                    @Override // com.bytedance.sdk.component.lud.dy
                    public void ycx(com.bytedance.sdk.component.lud.ea eaVar) {
                        try {
                            Object objZb = eaVar.zb();
                            if (objZb != null && eaVar.sya() != null) {
                                BitmapDrawable bitmapDrawable = objZb instanceof Bitmap ? new BitmapDrawable(com.bytedance.sdk.openadsdk.core.pmi.ycx().getResources(), (Bitmap) objZb) : null;
                                View viewDy = htf.this.rmy.dy();
                                if (bitmapDrawable == null || viewDy == null || !(viewDy.getParent() instanceof View)) {
                                    return;
                                }
                                ((View) viewDy.getParent()).setBackground(bitmapDrawable);
                            }
                        } catch (Throwable th) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "d+8jkQqybveBTdJwgxWlJB+/fg==", "VOAegAC/bNST", 842);
                            com.bytedance.sdk.component.utils.htf.sya("LandingPageModel", th.getMessage());
                        }
                    }

                    @Override // com.bytedance.sdk.component.lud.dy
                    public void ycx(int i2, String str, @Nullable Throwable th) {
                    }
                }));
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "d+8jkQqybveBTdJwgxWlJA==", "SOs5owq4bMiiS9RWiwOvPVXq", 853);
            }
        }
    }

    public void ul() {
        Handler handler;
        kgy kgyVar = this.wwx;
        if (kgyVar != null) {
            kgyVar.ry();
        }
        com.bytedance.sdk.openadsdk.dj.ry ryVar = this.dwi;
        if (ryVar != null) {
            ryVar.ul();
        }
        if (lud(this.ul) && this.xf && (handler = this.syc) != null) {
            this.xf = false;
            handler.removeMessages(100);
            Handler handler2 = this.syc;
            handler2.sendMessage(handler2.obtainMessage(100, this.uu, 0));
        }
    }

    public void ycx() {
        View view;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.bytedance.sdk.component.jw.fby fbyVar = (com.bytedance.sdk.component.jw.fby) this.kgy.findViewById(com.bytedance.sdk.openadsdk.utils.wie.wwx);
        this.tn = fbyVar;
        if (fbyVar == null || tn.ycx(this.ul)) {
            dc.ycx((View) this.tn, 8);
        } else if (!this.tn.m_()) {
            this.tn.lt();
        }
        this.dv = (FrameLayout) this.kgy.findViewById(com.bytedance.sdk.openadsdk.utils.wie.thx);
        this.oty = (com.bytedance.sdk.openadsdk.common.ok) this.kgy.findViewById(com.bytedance.sdk.openadsdk.utils.wie.hf);
        this.hf = this.kgy.findViewById(com.bytedance.sdk.openadsdk.utils.wie.tn);
        this.tru = (ImageView) this.kgy.findViewById(com.bytedance.sdk.openadsdk.utils.wie.dv);
        this.bhi = this.kgy.findViewById(com.bytedance.sdk.openadsdk.utils.wie.kgy);
        this.zb = (FrameLayout) this.kgy.findViewById(com.bytedance.sdk.openadsdk.utils.wie.uh);
        this.ycx = (ImageView) this.kgy.findViewById(com.bytedance.sdk.openadsdk.utils.wie.htf);
        this.lt = (RelativeLayout) this.kgy.findViewById(com.bytedance.sdk.openadsdk.utils.wie.oty);
        this.sya = (TextView) this.kgy.findViewById(com.bytedance.sdk.openadsdk.utils.wie.aor);
        this.dj = (FrameLayout) this.kgy.findViewById(com.bytedance.sdk.openadsdk.utils.wie.ok);
        View viewFindViewById = this.kgy.findViewById(com.bytedance.sdk.openadsdk.utils.wie.tru);
        this.dy = viewFindViewById;
        if (viewFindViewById == null) {
            this.dy = this.kgy.findViewById(com.bytedance.sdk.openadsdk.utils.wie.yzp);
        }
        this.wie = this.aeu.findViewById(com.bytedance.sdk.openadsdk.utils.wie.bhi);
        this.pmi = (TextView) this.kgy.findViewById(com.bytedance.sdk.openadsdk.utils.wie.rmf);
        this.uh = (TextView) this.kgy.findViewById(com.bytedance.sdk.openadsdk.utils.wie.aeu);
        this.htf = (com.bytedance.sdk.openadsdk.core.widget.pmi) this.kgy.findViewById(com.bytedance.sdk.openadsdk.utils.wie.av);
        this.thx = (TextView) this.kgy.findViewById(com.bytedance.sdk.openadsdk.utils.wie.xz);
        if (this.sya != null && this.ul.oty() != null) {
            this.sya.setText(this.ul.oty().lud());
        }
        this.lud = this.kgy.findViewById(com.bytedance.sdk.openadsdk.utils.wie.rmy);
        this.uz = (com.bytedance.sdk.openadsdk.core.lt.dj) this.kgy.findViewById(com.bytedance.sdk.openadsdk.utils.wie.cf);
        if ((dj(this.ul) || zb(this.ul) || fby(this.ul) || sya(this.ul)) && this.ul.oty() != null) {
            View view2 = this.lud;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            boolean zFby = fby(this.ul);
            tn tnVar = this.ul;
            com.bytedance.sdk.openadsdk.core.syc.sya().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.model.htf.12
                @Override // java.lang.Runnable
                public void run() {
                    if (htf.this.rmf.get()) {
                        return;
                    }
                    htf htfVar = htf.this;
                    com.bytedance.sdk.openadsdk.dj.sya.ycx(htfVar.ul, htfVar.xz, System.currentTimeMillis() - htf.this.av, false);
                    htf.this.dy();
                }
            }, (zFby ? tnVar.oty().sya() : tnVar.oty().ycx()) * 1000);
        }
        ok();
        if (zb(this.ul)) {
            uh();
            if (!dj()) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.dv.getLayoutParams();
                layoutParams.weight = 2.33f;
                this.dv.setLayoutParams(layoutParams);
            }
        }
        if ((dj(this.ul) || fby(this.ul)) && (view = this.bhi) != null) {
            view.setVisibility(8);
        }
        com.bytedance.sdk.openadsdk.common.ok okVar = this.oty;
        if (okVar != null) {
            okVar.ycx(this.ul);
        }
        if (sya(this.ul)) {
            pmi();
        }
        com.bytedance.sdk.openadsdk.dj.sya.ycx.ycx(SystemClock.elapsedRealtime() - jElapsedRealtime, this.ul, this.xz, this.xym, this.yi);
    }

    public void fby() {
        com.bytedance.sdk.openadsdk.dj.ry ryVar = this.dwi;
        if (ryVar != null) {
            ryVar.fby();
        }
    }

    public static boolean jw(tn tnVar) {
        return dj(tnVar) && !ok(tnVar);
    }

    public static boolean jc(tn tnVar) {
        return (tnVar == null || tnVar.ixr() == 1 || !ea(tnVar)) ? false : true;
    }

    public void lud() {
        FrameLayout frameLayout = this.dv;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
            View view = this.bhi;
            if (view != null) {
                view.setVisibility(0);
            }
        }
    }

    public static boolean ea(tn tnVar) {
        if (tnVar != null) {
            return tnVar.iq() == 19 || tnVar.iq() == 20;
        }
        return false;
    }

    public static boolean ul(tn tnVar) {
        hf hfVarLn;
        return (tnVar == null || (hfVarLn = tnVar.ln()) == null || hfVarLn.ycx() != 2) ? false : true;
    }

    public void zb() {
        tn tnVar = this.ul;
        if (tnVar == null || TextUtils.isEmpty(tnVar.bah())) {
            return;
        }
        this.thx.setText(this.ul.bah());
    }

    public void zb(int i2) {
        com.bytedance.sdk.openadsdk.core.jc.thx thxVar = this.lv;
        if (thxVar != null) {
            thxVar.lud(i2);
        }
    }

    public boolean dj() {
        return this.ul.pk() == 15 || this.ul.pk() == 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dj(int i2) {
        dc.ycx((View) this.dqs, i2);
        dc.ycx((View) this.ur, i2);
        if (this.nji.get()) {
            dc.ycx((View) this.pmi, i2);
            dc.ycx((View) this.uh, i2);
            dc.ycx((View) this.htf, i2);
            dc.ycx((View) this.thx, 0);
        }
    }

    public static /* synthetic */ int syc(htf htfVar) {
        int i2 = htfVar.bba;
        htfVar.bba = i2 + 1;
        return i2;
    }

    public static /* synthetic */ int xkz(htf htfVar) {
        int i2 = htfVar.zr;
        htfVar.zr = i2 + 1;
        return i2;
    }

    public static boolean xkz(tn tnVar) {
        if (tnVar != null) {
            return lt(tnVar) || ul(tnVar);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean sya(int i2) {
        return i2 == 1 || i2 == 2 || i2 == 4 || i2 == 5;
    }

    public static boolean sya(tn tnVar) {
        return tnVar != null && tnVar.liq() == 3 && tnVar.dqs() == 38 && tnVar.pvm() == 1;
    }

    public static boolean ry(tn tnVar) {
        return tnVar != null && tnVar.iq() == 8 && tnVar.ur() == 1;
    }

    public static boolean lt(tn tnVar) {
        hf hfVarLn;
        return tnVar != null && tnVar.liq() == 3 && !av.zb(tnVar) && (tnVar.oq() == 0.0f || tnVar.oq() == 100.0f) && (hfVarLn = tnVar.ln()) != null && hfVarLn.ycx() == 1;
    }

    public static /* synthetic */ int ok(htf htfVar) {
        int i2 = htfVar.rl;
        htfVar.rl = i2 + 1;
        return i2;
    }

    public static boolean ok(tn tnVar) {
        return tnVar != null && tnVar.iq() == 19;
    }

    public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx ycxVar) {
        this.ok = ycxVar;
    }

    public static boolean ycx(tn tnVar) {
        if (tnVar == null || ok(tnVar) || ul(tnVar) || lt(tnVar)) {
            return false;
        }
        return dj(tnVar) || zb(tnVar) || fby(tnVar);
    }

    public void ycx(int i2) {
        com.bytedance.sdk.openadsdk.core.syc.dj.zb zbVar = this.rmy;
        if (zbVar != null) {
            zbVar.lud();
        }
    }

    public void ycx(float f) {
        try {
            this.rmy.syc();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "d+8jkQqybveBTdJwgxWlJA==", "WuongBCoRcaZRcJJ", 1014);
        }
    }

    public void ycx(@NonNull com.bytedance.sdk.openadsdk.core.jc.thx thxVar, FrameLayout frameLayout) {
        this.lv = thxVar;
        this.ui = frameLayout;
    }

    public void ycx(final int i2, com.bytedance.sdk.component.adexpress.zb.xkz xkzVar) {
        float f;
        int iLt;
        if ((i2 != 3 && !sya(i2)) || this.ui == null || xkzVar == null) {
            return;
        }
        AtomicBoolean atomicBoolean = this.iq;
        if (atomicBoolean != null) {
            if (i2 == 1) {
                return;
            }
            if (i2 == 5 && atomicBoolean.get()) {
                return;
            }
        }
        final LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.bhi.getLayoutParams();
        this.wr = (LinearLayout.LayoutParams) this.dv.getLayoutParams();
        final float f2 = layoutParams.weight;
        uh uhVarTru = this.ul.tru();
        if (sya(i2)) {
            if (uhVarTru != null) {
                iLt = uhVarTru.lud();
                f = iLt;
            } else {
                f = 30.0f;
            }
        } else if (uhVarTru != null) {
            iLt = uhVarTru.lt();
            f = iLt;
        } else {
            f = 70.0f;
        }
        final float f3 = f;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.ui.getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        }
        final FrameLayout.LayoutParams layoutParams3 = layoutParams2;
        final int i3 = layoutParams3.height;
        final int i4 = layoutParams3.width;
        final int i5 = layoutParams3.leftMargin;
        final int i6 = layoutParams3.topMargin;
        final int iZb = dc.zb(this.aeu, (float) xkzVar.fby());
        final int iZb2 = dc.zb(this.aeu, (float) xkzVar.jw());
        final int iZb3 = dc.zb(this.aeu, (float) xkzVar.lt());
        final int iZb4 = dc.zb(this.aeu, (float) xkzVar.ul());
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.jc = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.jc.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.model.htf.10
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                LinearLayout.LayoutParams layoutParams4 = layoutParams;
                float f4 = f2;
                layoutParams4.weight = y02.a(f3, f4, fFloatValue, f4);
                htf.this.wr.weight = 100.0f - layoutParams.weight;
                if (htf.this.bhi != null) {
                    htf.this.bhi.setLayoutParams(layoutParams);
                }
                if (htf.this.dv != null) {
                    htf.this.dv.setLayoutParams(htf.this.wr);
                }
                float f5 = htf.this.wr.weight;
                htf htfVar = htf.this;
                if (f5 < 30.0f) {
                    htfVar.dj(8);
                } else {
                    htfVar.dj(0);
                }
                FrameLayout.LayoutParams layoutParams5 = layoutParams3;
                int i7 = i4;
                layoutParams5.width = i7 + ((int) ((iZb - i7) * fFloatValue));
                int i8 = i3;
                layoutParams5.height = i8 + ((int) ((iZb2 - i8) * fFloatValue));
                int i9 = i5;
                layoutParams5.leftMargin = i9 + ((int) ((iZb3 - i9) * fFloatValue));
                int i10 = i6;
                layoutParams5.topMargin = i10 + ((int) ((iZb4 - i10) * fFloatValue));
                if (htf.this.ui != null) {
                    htf.this.ui.setLayoutParams(layoutParams3);
                }
                htf.this.ycx(0.0f);
                if (fFloatValue == 1.0f) {
                    if (htf.this.uz != null) {
                        dc.ycx((View) htf.this.uz, 0);
                        boolean zSya = htf.this.sya(i2);
                        htf htfVar2 = htf.this;
                        if (zSya) {
                            htfVar2.uz.setImageDrawable(com.bytedance.sdk.component.utils.wwx.sya(htf.this.aeu, "tt_ad_zoom_down"));
                            htf.this.uz.setTag(1);
                        } else {
                            htfVar2.uz.setImageDrawable(com.bytedance.sdk.component.utils.wwx.sya(htf.this.aeu, "tt_ad_zoom_up"));
                            htf.this.uz.setTag(2);
                        }
                    }
                    if (htf.this.iq == null) {
                        htf.this.iq = new AtomicBoolean();
                    }
                    htf.this.iq.set(htf.this.sya(i2));
                }
            }
        });
        com.bytedance.sdk.openadsdk.dj.sya.dj(this.ul, this.xz, i2);
        this.jc.start();
        if (this.giw.compareAndSet(false, true)) {
            this.sg = SystemClock.elapsedRealtime();
        }
        com.bytedance.sdk.openadsdk.dj.ry ryVar = this.dwi;
        if (ryVar != null) {
            ryVar.ycx(true, SystemClock.elapsedRealtime());
        }
        dc.ycx((View) this.uz, 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ycx(Runnable runnable) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.ufy < 100) {
            return false;
        }
        this.ufy = jCurrentTimeMillis;
        if (runnable == null) {
            return true;
        }
        runnable.run();
        return true;
    }
}
