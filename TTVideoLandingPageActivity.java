package com.bytedance.sdk.openadsdk.activity.single;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.lud.dy;
import com.bytedance.sdk.component.lud.ea;
import com.bytedance.sdk.component.utils.bhi;
import com.bytedance.sdk.component.utils.hf;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.component.utils.wwx;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.common.syc;
import com.bytedance.sdk.openadsdk.core.av;
import com.bytedance.sdk.openadsdk.core.kgy;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.dj.ok;
import com.bytedance.sdk.openadsdk.dj.ry;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.bytedance.sdk.openadsdk.utils.wie;
import com.bytedance.sdk.openadsdk.utils.yzp;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class TTVideoLandingPageActivity extends TTBaseLandingPageActivity implements com.bytedance.sdk.openadsdk.ea.dj {
    protected String av;
    protected TextView dj;
    private int duz;
    protected TextView dv;
    protected com.bytedance.sdk.openadsdk.uh.sya.ycx dwi;
    protected kgy fby;
    protected Button hf;
    protected RelativeLayout htf;
    protected FrameLayout jc;
    protected int jw;
    protected String lt;
    protected Context lud;
    protected ry oby;
    protected com.bytedance.sdk.openadsdk.core.syc.zb.lt ok;
    protected syc oty;
    protected long ry;
    protected ImageView sya;
    protected String sz;
    protected TextView thx;
    protected TextView tn;
    protected com.bytedance.sdk.openadsdk.thx.ycx.ycx.sya tru;
    protected String ul;
    private int uz;
    protected com.bytedance.sdk.openadsdk.core.widget.ycx wwx;
    protected tn xkz;
    protected com.bytedance.sdk.component.jw.fby ycx;
    protected com.bytedance.sdk.openadsdk.core.widget.ycx.lt.ycx yi;
    protected int yzp;
    protected ImageView zb;
    private ILoader zr;
    protected int ea = -1;
    protected int syc = 0;
    protected int dy = 0;
    protected int wie = 0;
    protected int pmi = 0;
    protected String uh = "ダウンロード";
    protected boolean bhi = false;
    protected boolean rmf = false;
    protected boolean aeu = true;
    protected boolean xz = false;
    protected String ifb = null;
    protected AtomicBoolean nji = new AtomicBoolean(true);
    protected JSONArray dc = null;
    private final AtomicInteger bba = new AtomicInteger(0);
    private final AtomicInteger mp = new AtomicInteger(0);
    private final AtomicInteger uf = new AtomicInteger(0);
    int xym = -1;
    protected com.bytedance.sdk.openadsdk.core.sya.ycx rl = null;
    private final com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.zb lv = new com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.zb() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTVideoLandingPageActivity.11
        @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.zb
        public void ycx(boolean z) {
            TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
            tTVideoLandingPageActivity.bhi = z;
            if (tTVideoLandingPageActivity.isFinishing()) {
                return;
            }
            TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
            if (!z) {
                dc.ycx((View) tTVideoLandingPageActivity2.ycx, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) TTVideoLandingPageActivity.this.jc.getLayoutParams();
                TTVideoLandingPageActivity tTVideoLandingPageActivity3 = TTVideoLandingPageActivity.this;
                marginLayoutParams.width = tTVideoLandingPageActivity3.wie;
                marginLayoutParams.height = tTVideoLandingPageActivity3.pmi;
                marginLayoutParams.leftMargin = tTVideoLandingPageActivity3.dy;
                marginLayoutParams.topMargin = tTVideoLandingPageActivity3.syc;
                tTVideoLandingPageActivity3.jc.setLayoutParams(marginLayoutParams);
                return;
            }
            dc.ycx((View) tTVideoLandingPageActivity2.ycx, 8);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) TTVideoLandingPageActivity.this.jc.getLayoutParams();
            TTVideoLandingPageActivity tTVideoLandingPageActivity4 = TTVideoLandingPageActivity.this;
            tTVideoLandingPageActivity4.dy = marginLayoutParams2.leftMargin;
            tTVideoLandingPageActivity4.syc = marginLayoutParams2.topMargin;
            tTVideoLandingPageActivity4.wie = marginLayoutParams2.width;
            tTVideoLandingPageActivity4.pmi = marginLayoutParams2.height;
            marginLayoutParams2.width = -1;
            marginLayoutParams2.height = -1;
            marginLayoutParams2.topMargin = 0;
            marginLayoutParams2.leftMargin = 0;
            tTVideoLandingPageActivity4.jc.setLayoutParams(marginLayoutParams2);
        }
    };
    private final hf.ycx ui = new hf.ycx() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTVideoLandingPageActivity.2
        /* JADX INFO: Access modifiers changed from: private */
        public void ycx(int i2) {
            com.bytedance.sdk.component.jw.fby fbyVar;
            String str;
            TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
            if (tTVideoLandingPageActivity.yzp == 0 && i2 != 0 && (fbyVar = tTVideoLandingPageActivity.ycx) != null && (str = tTVideoLandingPageActivity.ifb) != null) {
                fbyVar.a_(str);
            }
            com.bytedance.sdk.openadsdk.core.syc.zb.lt ltVar = TTVideoLandingPageActivity.this.ok;
            if (ltVar != null && ltVar.getNativeVideoController() != null) {
                TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
                if (!tTVideoLandingPageActivity2.rmf && tTVideoLandingPageActivity2.yzp != i2) {
                    tTVideoLandingPageActivity2.ok.getNativeVideoController().sya(i2);
                }
            }
            TTVideoLandingPageActivity.this.yzp = i2;
        }

        @Override // com.bytedance.sdk.component.utils.hf.ycx
        public void ycx(Context context, Intent intent, boolean z, final int i2) {
            yzp.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTVideoLandingPageActivity.2.1
                @Override // java.lang.Runnable
                public void run() {
                    ycx(i2);
                }
            });
        }
    };

    private void dv() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isBackIntercept", true);
            this.fby.ycx("temai_back_event", jSONObject);
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9obnAe5ZuuBRNNUghaQKVzrDJYXtX/OlFM=", "SOsjkSmPTNGFRMN7gwOCKVjlBJsXuXvEhVrD", 915);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void dy() {
        tn tnVar = this.xkz;
        if (tnVar == null || tnVar.liq() != 4) {
            return;
        }
        this.oty.setVisibility(0);
        Button button = (Button) findViewById(wie.f735jp);
        this.hf = button;
        if (button != null) {
            ycx(sya());
            this.hf.setOnClickListener(this.rl);
            this.hf.setOnTouchListener(this.rl);
        }
    }

    private void htf() {
        com.bytedance.sdk.openadsdk.core.syc.zb.lt ltVar = this.ok;
        if (ltVar == null || ltVar.getNativeVideoController() == null || wwx()) {
            return;
        }
        this.ok.syc();
    }

    private void thx() {
        if (this.ok == null || wwx()) {
            return;
        }
        this.ok.syc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean tn() {
        return !TextUtils.isEmpty(this.ifb) && this.ifb.contains("__luban_sdk");
    }

    private void uh() {
        com.bytedance.sdk.openadsdk.core.syc.zb.lt ltVar;
        if (this.bhi && (ltVar = this.ok) != null && ltVar.getNativeVideoController() != null) {
            this.ok.getNativeVideoController().lud(null, null);
            this.bhi = false;
        } else if (!tn() || this.nji.getAndSet(true)) {
            super.onBackPressed();
        } else {
            dv();
            ycx(0);
        }
    }

    private void wie() {
        kgy kgyVar = new kgy(this);
        this.fby = kgyVar;
        kgyVar.zb(this.ycx).sya(this.lt).dj(this.ul).zb(this.jw).ycx(this.xkz).ycx(this.xkz.row()).ycx(this.ycx).zb("landingpage_split_screen").lud(this.xkz.wbt());
    }

    private boolean wwx() {
        com.bytedance.sdk.openadsdk.core.syc.zb.lt ltVar = this.ok;
        if (ltVar == null || ltVar.getNativeVideoController() == null) {
            return true;
        }
        return this.ok.getNativeVideoController().ry();
    }

    @NonNull
    private com.bytedance.sdk.openadsdk.core.widget.ycx.lud xkz() {
        com.bytedance.sdk.openadsdk.core.widget.ycx.lud ludVar = new com.bytedance.sdk.openadsdk.core.widget.ycx.lud(this.lud, this.fby, this.lt, this.oby, true) { // from class: com.bytedance.sdk.openadsdk.activity.single.TTVideoLandingPageActivity.6
            @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                try {
                    if (TextUtils.isEmpty(TTVideoLandingPageActivity.this.sz)) {
                        return super.shouldInterceptRequest(webView, str);
                    }
                    TTVideoLandingPageActivity.this.bba.incrementAndGet();
                    WebResourceResponseModel webResourceResponseModelYcx = com.bytedance.sdk.openadsdk.ul.zb.ycx().ycx(TTVideoLandingPageActivity.this.zr, TTVideoLandingPageActivity.this.sz, str);
                    if (webResourceResponseModelYcx != null && webResourceResponseModelYcx.getWebResourceResponse() != null) {
                        TTVideoLandingPageActivity.this.mp.incrementAndGet();
                        return webResourceResponseModelYcx.getWebResourceResponse();
                    }
                    if (webResourceResponseModelYcx != null && webResourceResponseModelYcx.getMsg() == 2) {
                        TTVideoLandingPageActivity.this.uf.incrementAndGet();
                    }
                    return super.shouldInterceptRequest(webView, str);
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9obnAe5ZuuBRNNUghaQKVzrDJYXtX/OlFOTCQ==", "SOYigA+4QMmUT8VeiQG0Gl7/OJAQqA==", 350);
                    htf.ycx("TTVideoLandingPage", "shouldInterceptRequest url error", th);
                    return super.shouldInterceptRequest(webView, str);
                }
            }
        };
        ludVar.ycx(this.xkz);
        return ludVar;
    }

    private void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar) {
        this.rmf = this.rmf || syaVar.ry();
        Boolean bool = Boolean.TRUE;
        com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_multi_native_video_data", "key_video_is_update_flag", bool);
        com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_multi_native_video_data", "key_video_isfromvideodetailpage", bool);
        com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_multi_native_video_data", "key_native_video_complete", Boolean.valueOf(this.rmf));
        com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_multi_native_video_data", "key_video_current_play_position", Long.valueOf(syaVar.lt()));
        com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_multi_native_video_data", "key_video_total_play_duration", Long.valueOf(syaVar.ul() + syaVar.jw()));
        com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_multi_native_video_data", "key_video_duration", Long.valueOf(syaVar.jw()));
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void ea() {
        if (this.xkz == null) {
            return;
        }
        this.tru = com.bytedance.sdk.openadsdk.thx.ycx.ycx.dj.ycx(this, this.av);
        com.bytedance.sdk.openadsdk.core.sya.ycx ycxVar = new com.bytedance.sdk.openadsdk.core.sya.ycx(this, this.xkz, this.av, this.jw);
        this.rl = ycxVar;
        ycxVar.ycx(false);
        this.rl.dj(true);
        this.dv.setOnClickListener(this.rl);
        this.dv.setOnTouchListener(this.rl);
        this.rl.ycx(this.tru);
    }

    public long fby() {
        com.bytedance.sdk.openadsdk.core.syc.zb.lt ltVar = this.ok;
        if (ltVar == null || ltVar.getNativeVideoController() == null) {
            return 0L;
        }
        return this.ok.getNativeVideoController().jw();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity
    public void h_() {
        uh();
    }

    public void jc() {
        String strSp;
        tn tnVar = this.xkz;
        if (tnVar == null || tnVar.liq() != 4) {
            return;
        }
        dc.ycx((View) this.htf, 0);
        boolean zIsEmpty = TextUtils.isEmpty(this.xkz.spv());
        tn tnVar2 = this.xkz;
        if (zIsEmpty) {
            boolean zIsEmpty2 = TextUtils.isEmpty(tnVar2.xh());
            tn tnVar3 = this.xkz;
            if (zIsEmpty2) {
                strSp = !TextUtils.isEmpty(tnVar3.sp()) ? this.xkz.sp() : "";
            } else {
                strSp = tnVar3.xh();
            }
        } else {
            strSp = tnVar2.spv();
        }
        if (this.xkz.yyc() != null && this.xkz.yyc().ycx() != null) {
            dc.ycx((View) this.wwx, 0);
            dc.ycx((View) this.thx, 4);
            com.bytedance.sdk.openadsdk.htf.zb.zb().ycx(this.xkz.yyc(), this.wwx, this.xkz);
        } else if (!TextUtils.isEmpty(strSp)) {
            dc.ycx((View) this.wwx, 4);
            dc.ycx((View) this.thx, 0);
            this.thx.setText(strSp.substring(0, 1));
        }
        if (!TextUtils.isEmpty(this.xkz.bah())) {
            this.dv.setText(this.xkz.bah());
        }
        if (!TextUtils.isEmpty(strSp)) {
            this.tn.setText(strSp);
        }
        dc.ycx((View) this.tn, 0);
        dc.ycx((View) this.dv, 0);
    }

    public int jw() {
        com.bytedance.sdk.openadsdk.core.syc.zb.lt ltVar = this.ok;
        if (ltVar == null || ltVar.getNativeVideoController() == null) {
            return 0;
        }
        return this.ok.getNativeVideoController().jc();
    }

    public void lt() {
        if (ul()) {
            try {
                com.bytedance.sdk.openadsdk.core.syc.zb.lt ltVar = new com.bytedance.sdk.openadsdk.core.syc.zb.lt(this.lud, this.xkz, true, null);
                this.ok = ltVar;
                if (ltVar.getNativeVideoController() != null) {
                    this.ok.getNativeVideoController().ycx(false);
                }
                if (this.rmf) {
                    this.jc.setVisibility(0);
                    this.jc.removeAllViews();
                    this.jc.addView(this.ok);
                    this.ok.zb(true);
                } else {
                    if (!this.xz) {
                        this.ry = 0L;
                    }
                    if (this.dwi != null && this.ok.getNativeVideoController() != null) {
                        this.ok.getNativeVideoController().sya(this.dwi.ul);
                        this.ok.getNativeVideoController().dj(this.dwi.lud);
                        this.ok.ycx(pmi.dj().sya(String.valueOf(this.xkz.ksy())), "landingPageInit");
                    }
                    if (this.ok.ycx(this.ry, this.aeu, this.rmf)) {
                        this.jc.setVisibility(0);
                        this.jc.removeAllViews();
                        this.jc.addView(this.ok);
                    }
                    if (this.ok.getNativeVideoController() != null) {
                        this.ok.getNativeVideoController().ycx(false);
                        this.ok.getNativeVideoController().ycx(this.lv);
                    }
                }
                String strYcx = this.xkz.cu().get(0).ycx();
                com.bytedance.sdk.openadsdk.jc.dj.ycx().ycx(strYcx).ycx(this.xkz.cu().get(0).zb()).zb(this.xkz.cu().get(0).sya()).lud(dc.lt(pmi.ycx())).dj(dc.dj(pmi.ycx())).sya(2).ycx(new com.bytedance.sdk.openadsdk.jc.zb(this.xkz, strYcx, new dy() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTVideoLandingPageActivity.10
                    @Override // com.bytedance.sdk.component.lud.dy
                    public void ycx(ea eaVar) {
                        try {
                            Object objZb = eaVar.zb();
                            if (objZb instanceof Bitmap) {
                                new ycx((Bitmap) objZb, TTVideoLandingPageActivity.this.ok.getNativeVideoController().ok()).execute(new Void[0]);
                            }
                        } catch (Exception e) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9obnAe5ZuuBRNNUghaQKVzrDJYXtX/OlFOTBQ==", "VOAegAC/bNST", 531);
                        }
                    }

                    @Override // com.bytedance.sdk.component.lud.dy
                    public void ycx(int i2, String str, @Nullable Throwable th) {
                    }
                }), 4);
                this.ok.findViewById(520093726).setOnTouchListener(null);
                this.ok.findViewById(520093726).setOnClickListener(null);
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9obnAe5ZuuBRNNUghaQKVzrDJYXtX/OlFM=", "UuAkgTW1bcKPfN5Ymw==", 545);
                htf.sya("TTVideoLandingPage", e.getMessage());
                if (this.ok == null) {
                    ApmHelper.reportCustomError("mNativeVideoTsView is null", "FUNCTION EXCEPTION", e);
                }
            }
            if (this.yzp == 0) {
                try {
                    Toast.makeText(this, wwx.ycx(this, "tt_no_network"), 0).show();
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9obnAe5ZuuBRNNUghaQKVzrDJYXtX/OlFM=", "UuAkgTW1bcKPfN5Ymw==", 555);
                }
            }
        }
    }

    public void lud() {
        this.oty = (syc) findViewById(wie.ui);
        this.ycx = (com.bytedance.sdk.component.jw.fby) findViewById(wie.rl);
        ImageView imageView = (ImageView) findViewById(520093720);
        this.zb = imageView;
        if (imageView != null) {
            imageView.setContentDescription(wwx.ycx(this, "landingpage_default_return"));
            this.zb.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTVideoLandingPageActivity.8
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    JSONObject jSONObjectYcx;
                    TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                    if (tTVideoLandingPageActivity.ycx != null) {
                        com.bytedance.sdk.openadsdk.core.widget.ycx.lt.ycx ycxVar = tTVideoLandingPageActivity.yi;
                        if (ycxVar != null) {
                            ycxVar.ycx();
                        }
                        boolean zJw = TTVideoLandingPageActivity.this.ycx.jw();
                        TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
                        if (zJw) {
                            tTVideoLandingPageActivity2.ycx.jc();
                            return;
                        }
                        boolean zTn = tTVideoLandingPageActivity2.tn();
                        TTVideoLandingPageActivity tTVideoLandingPageActivity3 = TTVideoLandingPageActivity.this;
                        if (zTn) {
                            tTVideoLandingPageActivity3.onBackPressed();
                            return;
                        }
                        com.bytedance.sdk.openadsdk.core.syc.zb.lt ltVar = tTVideoLandingPageActivity3.ok;
                        if (ltVar == null || ltVar.getNativeVideoController() == null) {
                            jSONObjectYcx = null;
                        } else {
                            TTVideoLandingPageActivity tTVideoLandingPageActivity4 = TTVideoLandingPageActivity.this;
                            jSONObjectYcx = oby.ycx(tTVideoLandingPageActivity4.xkz, tTVideoLandingPageActivity4.ok.getNativeVideoController().ul(), TTVideoLandingPageActivity.this.ok.getNativeVideoController().ea());
                        }
                        JSONObject jSONObject = jSONObjectYcx;
                        TTVideoLandingPageActivity tTVideoLandingPageActivity5 = TTVideoLandingPageActivity.this;
                        com.bytedance.sdk.openadsdk.dj.sya.ycx(tTVideoLandingPageActivity5.xkz, "embeded_ad", "detail_back", tTVideoLandingPageActivity5.fby(), TTVideoLandingPageActivity.this.jw(), jSONObject, (com.bytedance.sdk.openadsdk.dj.ul) null);
                        TTVideoLandingPageActivity.this.finish();
                    }
                }
            });
        }
        com.bytedance.sdk.openadsdk.core.syc.zb.lt ltVar = this.ok;
        if (ltVar != null) {
            ltVar.setIsAutoPlay(this.xz);
        }
        ImageView imageView2 = (ImageView) findViewById(wie.oby);
        this.sya = imageView2;
        if (imageView2 != null) {
            imageView2.setContentDescription(wwx.ycx(this, "landingpage_default_close"));
            this.sya.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTVideoLandingPageActivity.9
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    JSONObject jSONObjectYcx;
                    com.bytedance.sdk.openadsdk.core.syc.zb.lt ltVar2 = TTVideoLandingPageActivity.this.ok;
                    if (ltVar2 != null) {
                        if (ltVar2.getNativeVideoController() != null) {
                            TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                            jSONObjectYcx = oby.ycx(tTVideoLandingPageActivity.xkz, tTVideoLandingPageActivity.ok.getNativeVideoController().ul(), TTVideoLandingPageActivity.this.ok.getNativeVideoController().ea());
                        } else {
                            jSONObjectYcx = null;
                        }
                        JSONObject jSONObject = jSONObjectYcx;
                        TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
                        com.bytedance.sdk.openadsdk.dj.sya.ycx(tTVideoLandingPageActivity2.xkz, "embeded_ad", "detail_skip", tTVideoLandingPageActivity2.fby(), TTVideoLandingPageActivity.this.jw(), jSONObject, (com.bytedance.sdk.openadsdk.dj.ul) null);
                    }
                    TTVideoLandingPageActivity.this.finish();
                }
            });
        }
        this.dj = (TextView) findViewById(wie.qt);
        this.jc = (FrameLayout) findViewById(wie.dwi);
        this.htf = (RelativeLayout) findViewById(wie.nji);
        this.thx = (TextView) findViewById(wie.sz);
        this.tn = (TextView) findViewById(wie.yi);
        this.dv = (TextView) findViewById(wie.xym);
        this.wwx = (com.bytedance.sdk.openadsdk.core.widget.ycx) findViewById(wie.dc);
        jc();
    }

    public void ok() {
        hf.ycx(this.ui, this.lud);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        uh();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        dy();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        String strSpv;
        super.onCreate(bundle);
        if (!com.bytedance.sdk.openadsdk.core.syc.lud()) {
            finish();
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            getWindow().addFlags(16777216);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9obnAe5ZuuBRNNUghaQKVzrDJYXtX/OlFM=", "VOAOhwa9fcI=", 200);
        }
        try {
            pmi.zb(this);
        } catch (Throwable th2) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9obnAe5ZuuBRNNUghaQKVzrDJYXtX/OlFM=", "VOAOhwa9fcI=", 205);
        }
        this.yzp = com.bytedance.sdk.component.utils.pmi.sya(getApplicationContext());
        try {
            setContentView(zb());
            this.lud = this;
            Intent intent = getIntent();
            this.xz = intent.getBooleanExtra("video_is_auto_play", true);
            if (bundle != null && bundle.getLong("video_play_position") > 0) {
                this.ry = bundle.getLong("video_play_position", 0L);
            }
            String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_DATA);
            tn tnVarYcx = av.ycx().ycx(av.ycx(intent));
            this.xkz = tnVarYcx;
            if (tnVarYcx != null) {
                this.ea = tnVarYcx.pk();
                this.lt = this.xkz.m336if();
                this.ul = this.xkz.pks();
                strSpv = this.xkz.spv();
                this.sz = this.xkz.dw();
                this.ifb = this.xkz.ea();
                this.jw = this.xkz.ry();
                this.av = this.xkz.ok();
            } else {
                strSpv = null;
            }
            String strYcx = strSpv;
            if (this.xkz == null) {
                finish();
                return;
            }
            if (!TextUtils.isEmpty(this.sz)) {
                this.zr = com.bytedance.sdk.openadsdk.ul.zb.ycx().zb();
                int iYcx = com.bytedance.sdk.openadsdk.ul.zb.ycx().ycx(this.zr, this.sz);
                this.duz = iYcx;
                this.uz = iYcx > 0 ? 2 : 0;
            }
            if (stringExtra != null) {
                try {
                    this.dwi = com.bytedance.sdk.openadsdk.uh.sya.ycx.ycx(new JSONObject(stringExtra));
                } catch (Exception e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9obnAe5ZuuBRNNUghaQKVzrDJYXtX/OlFM=", "VOAOhwa9fcI=", 250);
                }
                com.bytedance.sdk.openadsdk.uh.sya.ycx ycxVar = this.dwi;
                if (ycxVar != null) {
                    this.ry = ycxVar.ul;
                }
            }
            if (bundle != null) {
                this.xkz = av.ycx().ycx(bundle.getInt("meta_index", -1));
                long j = bundle.getLong("video_play_position");
                if (j > 0) {
                    this.ry = j;
                }
            }
            lud();
            ea();
            wie();
            ycx(4);
            if (this.ycx != null) {
                if (!bhi.zb()) {
                    com.bytedance.sdk.component.jw.ul.ycx(this.lud).ycx(true).zb(false).ycx(this.ycx.getWebView());
                    com.bytedance.sdk.component.jw.fby fbyVar = this.ycx;
                    if (fbyVar != null) {
                        fbyVar.setMixedContentMode(0);
                    }
                }
                ry ryVarZb = new ry(this.xkz, this.ycx.getWebView(), new ok() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTVideoLandingPageActivity.1
                    @Override // com.bytedance.sdk.openadsdk.dj.ok
                    public void ycx(int i2) {
                        com.bytedance.sdk.openadsdk.dj.sya.ycx.ycx(TTVideoLandingPageActivity.this.duz, TTVideoLandingPageActivity.this.uf.get(), TTVideoLandingPageActivity.this.mp.get(), TTVideoLandingPageActivity.this.bba.get() - TTVideoLandingPageActivity.this.mp.get(), TTVideoLandingPageActivity.this.xkz, "landingpage_split_screen", i2);
                    }
                }, this.uz).zb(true);
                this.oby = ryVarZb;
                this.yi = ryVarZb.ycx;
                ryVarZb.ycx("landingpage_split_screen");
            }
            com.bytedance.sdk.component.jw.fby fbyVar2 = this.ycx;
            if (fbyVar2 != null) {
                fbyVar2.setLandingPage(true);
                this.ycx.setTag("landingpage_split_screen");
                this.ycx.setMaterialMeta(this.xkz.gmd());
                this.ycx.setWebViewClient(xkz());
                com.bytedance.sdk.component.jw.fby fbyVar3 = this.ycx;
                fbyVar3.setUserAgentString(com.bytedance.sdk.openadsdk.utils.htf.ycx(fbyVar3.getWebView(), BuildConfig.VERSION_CODE));
            }
            com.bytedance.sdk.openadsdk.dj.sya.ycx(this.xkz, "landingpage_split_screen", this.uz);
            com.bytedance.sdk.openadsdk.utils.tn.ycx(this.ycx, this.ifb);
            this.ycx.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.ycx.dj(this.fby, this.oby) { // from class: com.bytedance.sdk.openadsdk.activity.single.TTVideoLandingPageActivity.4
                @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.dj, android.webkit.WebChromeClient
                public void onProgressChanged(WebView webView, int i2) {
                    super.onProgressChanged(webView, i2);
                }
            });
            this.ycx.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTVideoLandingPageActivity.5
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str, String str2, String str3, String str4, long j2) {
                    TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                    com.bytedance.sdk.openadsdk.thx.ycx.ycx.sya syaVar = tTVideoLandingPageActivity.tru;
                    if (syaVar != null) {
                        syaVar.ycx(tTVideoLandingPageActivity.xkz);
                    }
                }
            });
            TextView textView = this.dj;
            if (textView != null) {
                if (TextUtils.isEmpty(strYcx)) {
                    strYcx = wwx.ycx(this, "tt_web_title_default");
                }
                textView.setText(strYcx);
            }
            ok();
            lt();
            dy();
            com.bytedance.sdk.openadsdk.dj.sya.ycx.ycx(SystemClock.elapsedRealtime() - jElapsedRealtime, this.xkz, "landingpage_split_screen", this.zr, this.sz);
        } catch (Throwable th3) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th3, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9obnAe5ZuuBRNNUghaQKVzrDJYXtX/OlFM=", "VOAOhwa9fcI=", 212);
            finish();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ry();
        try {
            if (getWindow() != null) {
                ((ViewGroup) getWindow().getDecorView()).removeAllViews();
            }
            this.xkz.xkz(false);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9obnAe5ZuuBRNNUghaQKVzrDJYXtX/OlFM=", "VOAJkBCoe8iZ", 818);
        }
        com.bytedance.sdk.component.jw.fby fbyVar = this.ycx;
        if (fbyVar != null) {
            com.bytedance.sdk.openadsdk.core.oby.ycx(fbyVar.getWebView());
        }
        this.ycx = null;
        kgy kgyVar = this.fby;
        if (kgyVar != null) {
            kgyVar.xkz();
        }
        com.bytedance.sdk.openadsdk.core.syc.zb.lt ltVar = this.ok;
        if (ltVar != null && ltVar.getNativeVideoController() != null) {
            this.ok.getNativeVideoController().lud();
        }
        this.ok = null;
        this.xkz = null;
        ry ryVar = this.oby;
        if (ryVar != null) {
            ryVar.dj(true);
        }
        if (!TextUtils.isEmpty(this.sz)) {
            com.bytedance.sdk.openadsdk.dj.sya.ycx.ycx(this.mp.get(), this.bba.get(), this.xkz);
        }
        com.bytedance.sdk.openadsdk.ul.zb.ycx().ycx(this.zr);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        thx();
        com.bytedance.sdk.openadsdk.core.syc.zb.lt ltVar = this.ok;
        if (ltVar == null || ltVar.getNativeVideoController() == null) {
            return;
        }
        ycx(this.ok.getNativeVideoController());
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (!this.aeu) {
            htf();
        }
        this.aeu = false;
        kgy kgyVar = this.fby;
        if (kgyVar != null) {
            kgyVar.ry();
        }
        ry ryVar = this.oby;
        if (ryVar != null) {
            ryVar.ul();
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        int iYcx = this.xkz != null ? av.ycx().ycx(this.xkz) : -1;
        this.xym = iYcx;
        bundle.putInt("meta_index", iYcx);
        bundle.putLong("video_play_position", this.ry);
        bundle.putBoolean("is_complete", this.rmf);
        long jLt = this.ry;
        com.bytedance.sdk.openadsdk.core.syc.zb.lt ltVar = this.ok;
        if (ltVar != null && ltVar.getNativeVideoController() != null) {
            jLt = this.ok.getNativeVideoController().lt();
        }
        bundle.putLong("video_play_position", jLt);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        if (this.xym >= 0) {
            av.ycx().sya(this.xym);
            this.xym = -1;
        }
        com.bytedance.sdk.openadsdk.utils.dj.ycx(this, this.xkz);
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        ry ryVar = this.oby;
        if (ryVar != null) {
            ryVar.fby();
        }
    }

    public void ry() {
        try {
            hf.ycx(this.ui);
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9obnAe5ZuuBRNNUghaQKVzrDJYXtX/OlFM=", "TuA/kAS1etOFWPlYmCOlK17nO5AR", 854);
        }
    }

    public String sya() {
        tn tnVar = this.xkz;
        if (tnVar != null && !TextUtils.isEmpty(tnVar.bah())) {
            this.uh = this.xkz.bah();
        }
        return this.uh;
    }

    public abstract boolean ul();

    public abstract View zb();

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity
    public boolean dj() {
        return true;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @SuppressLint({"StaticFieldLeak"})
    public static class ycx extends AsyncTask<Void, Void, Drawable> {
        private final Bitmap ycx;
        private final WeakReference<com.bykv.vk.openvk.ycx.ycx.ycx.dj.zb> zb;

        private ycx(Bitmap bitmap, com.bykv.vk.openvk.ycx.ycx.ycx.dj.zb zbVar) {
            this.ycx = bitmap;
            this.zb = new WeakReference<>(zbVar);
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
        public Drawable doInBackground(Void... voidArr) {
            try {
                Bitmap bitmapYcx = com.bytedance.sdk.component.adexpress.dj.ycx.ycx(pmi.ycx(), this.ycx, 25);
                if (bitmapYcx == null) {
                    return null;
                }
                return new BitmapDrawable(pmi.ycx().getResources(), bitmapYcx);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9obnAe5ZuuBRNNUghaQKVzrDJYXtX/OlFOTf4AEshxa/SY=", "X+EEmyG9asyHWNhIghU=", 943);
                htf.sya("TTVideoLandingPage", th.getMessage());
                return null;
            }
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Drawable drawable) {
            WeakReference<com.bykv.vk.openvk.ycx.ycx.ycx.dj.zb> weakReference;
            if (drawable == null || (weakReference = this.zb) == null || weakReference.get() == null) {
                return;
            }
            this.zb.get().ycx(drawable);
        }
    }

    private void ycx(final String str) {
        Button button;
        if (TextUtils.isEmpty(str) || (button = this.hf) == null) {
            return;
        }
        button.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTVideoLandingPageActivity.7
            @Override // java.lang.Runnable
            public void run() {
                TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                if (tTVideoLandingPageActivity.hf == null || tTVideoLandingPageActivity.isFinishing()) {
                    return;
                }
                TTVideoLandingPageActivity.this.hf.setText(str);
            }
        });
    }

    private void ycx(final int i2) {
        if (this.sya == null || !tn()) {
            return;
        }
        yzp.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTVideoLandingPageActivity.3
            @Override // java.lang.Runnable
            public void run() {
                dc.ycx((View) TTVideoLandingPageActivity.this.sya, i2);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.ea.dj
    public void ycx(boolean z, JSONArray jSONArray) {
        if (!z || jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        this.dc = jSONArray;
    }
}
