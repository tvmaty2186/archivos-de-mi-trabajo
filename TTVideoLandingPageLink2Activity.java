package com.bytedance.sdk.openadsdk.activity.single;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.wwx;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.common.ok;
import com.bytedance.sdk.openadsdk.common.wie;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.syc;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.dy;
import com.bytedance.sdk.openadsdk.dj.ry;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.ea;
import com.bytedance.sdk.openadsdk.utils.oby;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class TTVideoLandingPageLink2Activity extends TTVideoLandingPageActivity implements com.bytedance.sdk.openadsdk.ea.dj {
    TTAdDislikeToast bba;
    private long dqs;
    private ok duz;
    private PAGLogoView giw;
    private TextView hpv;
    private TextView iq;
    private View lv;
    private com.bytedance.sdk.openadsdk.core.widget.ycx.lud sg;
    private boolean ui;
    private View uz;
    private com.bytedance.sdk.openadsdk.common.lud wr;
    wie zr;
    private boolean ur = false;
    final AtomicBoolean mp = new AtomicBoolean(false);
    final AtomicBoolean uf = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: private */
    public void dy() {
        com.bytedance.sdk.openadsdk.dj.sya.ycx(this.xkz, "landingpage_split_screen", "click_video", (JSONObject) null);
    }

    private void htf() {
        try {
            if (this.zr == null) {
                wie wieVar = new wie(this.lud, this.xkz);
                this.zr = wieVar;
                wieVar.setDislikeSource("landing_page");
                this.zr.setCallback(new wie.ycx() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTVideoLandingPageLink2Activity.4
                    @Override // com.bytedance.sdk.openadsdk.common.wie.ycx
                    public void ycx(FilterWord filterWord) {
                        if (TTVideoLandingPageLink2Activity.this.uf.get() || filterWord == null || filterWord.hasSecondOptions()) {
                            return;
                        }
                        TTVideoLandingPageLink2Activity.this.uf.set(true);
                        TTVideoLandingPageLink2Activity.this.thx();
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.wie.ycx
                    public void zb(View view) {
                        TTVideoLandingPageLink2Activity.this.mp.set(false);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.wie.ycx
                    public void ycx(View view) {
                        TTVideoLandingPageLink2Activity.this.mp.set(true);
                    }
                });
            }
            FrameLayout frameLayout = (FrameLayout) findViewById(R.id.content);
            frameLayout.addView(this.zr);
            if (this.bba == null) {
                TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this.lud);
                this.bba = tTAdDislikeToast;
                frameLayout.addView(tTAdDislikeToast);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9obnAe5ZuuBRNNUghaQKVzrAZwNtzvmg17eS4UFuQ==", "UuAkgSe1esuJQdI=", 673);
            ApmHelper.reportCustomError("initDislike error", "TTVideoLandingPageLink2Activity", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void thx() {
        TTAdDislikeToast tTAdDislikeToast;
        if (isFinishing() || (tTAdDislikeToast = this.bba) == null) {
            return;
        }
        tTAdDislikeToast.show(TTAdDislikeToast.getDislikeSendTip());
    }

    private void uh() {
        TTAdDislikeToast tTAdDislikeToast = this.bba;
        if (tTAdDislikeToast == null) {
            return;
        }
        tTAdDislikeToast.show(TTAdDislikeToast.getDislikeTip());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wie() {
        ok okVar = this.duz;
        if (okVar != null) {
            okVar.zb();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTVideoLandingPageActivity
    @SuppressLint({"ClickableViewAccessibility"})
    public void ea() {
        super.ea();
        tn tnVar = this.xkz;
        if (tnVar != null) {
            tnVar.xkz(true);
        }
        TextView textView = this.iq;
        if (textView != null) {
            textView.setText(sya());
            this.iq.setClickable(true);
            this.iq.setOnClickListener(this.rl);
            this.iq.setOnTouchListener(this.rl);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTVideoLandingPageActivity
    @SuppressLint({"ClickableViewAccessibility"})
    public void lt() {
        if (ul()) {
            super.lt();
            com.bytedance.sdk.openadsdk.core.syc.zb.lt ltVar = this.ok;
            if (ltVar != null) {
                if (ltVar.getNativeVideoController() != null) {
                    this.ok.getNativeVideoController().ycx(false);
                    this.ok.getNativeVideoController().lt(false);
                    this.jc.setClickable(true);
                    this.jc.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTVideoLandingPageLink2Activity.12
                        @Override // android.view.View.OnTouchListener
                        public boolean onTouch(View view, MotionEvent motionEvent) {
                            if (motionEvent.getAction() != 0) {
                                return false;
                            }
                            TTVideoLandingPageLink2Activity.this.dy();
                            return false;
                        }
                    });
                }
                this.ok.getNativeVideoController().ycx(new com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTVideoLandingPageLink2Activity.2
                    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx
                    public void ycx(long j, long j2) {
                        if (TTVideoLandingPageLink2Activity.this.hpv != null) {
                            int iMax = (int) Math.max(0L, (j2 - j) / 1000);
                            TTVideoLandingPageLink2Activity.this.hpv.setText(String.valueOf(iMax));
                            if (iMax <= 0) {
                                TTVideoLandingPageLink2Activity.this.hpv.setVisibility(8);
                            }
                        }
                    }

                    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx
                    public void zb(long j, int i2) {
                    }

                    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx
                    public void zb() {
                    }

                    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx
                    public void ycx(long j, int i2) {
                    }

                    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx
                    public void ycx() {
                    }
                });
                return;
            }
            return;
        }
        try {
            ImageView imageView = new ImageView(this);
            imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            com.bytedance.sdk.openadsdk.htf.zb.zb().ycx(this.xkz.cu().get(0), imageView, this.xkz);
            this.jc.setVisibility(0);
            this.jc.removeAllViews();
            this.jc.addView(imageView);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTVideoLandingPageLink2Activity.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    com.bytedance.sdk.openadsdk.dj.sya.zb(TTVideoLandingPageLink2Activity.this.xkz, "landingpage_split_screen");
                }
            });
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9obnAe5ZuuBRNNUghaQKVzrAZwNtzvmg17eS4UFuQ==", "UuAkgTW1bcKPfN5Ymw==", 563);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTVideoLandingPageActivity
    @SuppressLint({"ClickableViewAccessibility"})
    public void lud() {
        super.lud();
        TextView textView = (TextView) findViewById(520093713);
        if (textView != null) {
            textView.setText(wwx.ycx(pmi.ycx(), "tt_reward_feedback"));
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTVideoLandingPageLink2Activity.9
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTVideoLandingPageLink2Activity.this.xkz();
                }
            });
        }
        this.hpv = (TextView) findViewById(520093714);
        this.duz = (ok) findViewById(com.bytedance.sdk.openadsdk.utils.wie.bba);
        this.uz = findViewById(com.bytedance.sdk.openadsdk.utils.wie.zr);
        this.lv = findViewById(com.bytedance.sdk.openadsdk.utils.wie.yzp);
        TextView textView2 = (TextView) findViewById(com.bytedance.sdk.openadsdk.utils.wie.uf);
        TextView textView3 = (TextView) findViewById(com.bytedance.sdk.openadsdk.utils.wie.duz);
        com.bytedance.sdk.openadsdk.core.widget.pmi pmiVar = (com.bytedance.sdk.openadsdk.core.widget.pmi) findViewById(com.bytedance.sdk.openadsdk.utils.wie.mp);
        this.iq = (TextView) findViewById(com.bytedance.sdk.openadsdk.utils.wie.uz);
        if (this.xkz.yyc() != null && !TextUtils.isEmpty(this.xkz.yyc().ycx())) {
            com.bytedance.sdk.openadsdk.htf.zb.zb().ycx(this.xkz.yyc(), pmiVar, this.xkz);
        }
        textView2.setText(this.xkz.sp());
        textView3.setText(this.xkz.xh());
        View viewFindViewById = findViewById(com.bytedance.sdk.openadsdk.utils.wie.lv);
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTVideoLandingPageLink2Activity.10
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (com.bytedance.sdk.openadsdk.utils.zb.lud() && pmi.dj().av()) {
                    TTVideoLandingPageLink2Activity tTVideoLandingPageLink2Activity = TTVideoLandingPageLink2Activity.this;
                    IABLandingPageActivity.ycx(tTVideoLandingPageLink2Activity.lud, tTVideoLandingPageLink2Activity.xkz, tTVideoLandingPageLink2Activity.av);
                } else {
                    TTVideoLandingPageLink2Activity tTVideoLandingPageLink2Activity2 = TTVideoLandingPageLink2Activity.this;
                    TTWebsiteActivity.ycx(tTVideoLandingPageLink2Activity2.lud, tTVideoLandingPageLink2Activity2.xkz, tTVideoLandingPageLink2Activity2.av);
                }
            }
        });
        if (viewFindViewById instanceof PAGLogoView) {
            ((PAGLogoView) viewFindViewById).initData(this.xkz);
        }
        com.bytedance.sdk.component.jw.fby fbyVar = ((TTVideoLandingPageActivity) this).ycx;
        if (fbyVar != null && fbyVar.getWebView() != null) {
            oby.ycx(this.xkz, ((TTVideoLandingPageActivity) this).ycx);
        }
        if (((TTVideoLandingPageActivity) this).ycx.getWebView() != null) {
            ((TTVideoLandingPageActivity) this).ycx.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTVideoLandingPageLink2Activity.11
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    ry ryVar = TTVideoLandingPageLink2Activity.this.oby;
                    if (ryVar != null) {
                        ryVar.ycx(motionEvent);
                    }
                    if (TTVideoLandingPageLink2Activity.this.wr == null) {
                        return false;
                    }
                    TTVideoLandingPageLink2Activity.this.wr.ycx(motionEvent);
                    return false;
                }
            });
        }
        ok okVar = this.duz;
        if (okVar != null) {
            okVar.ycx(this.xkz);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ok okVar = this.duz;
        if (okVar != null) {
            okVar.ycx();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTVideoLandingPageActivity, com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        tn tnVar;
        com.bytedance.sdk.component.jw.fby fbyVar;
        super.onCreate(bundle);
        if (!syc.lud() || (tnVar = this.xkz) == null || (fbyVar = ((TTVideoLandingPageActivity) this).ycx) == null) {
            finish();
            return;
        }
        com.bytedance.sdk.openadsdk.common.lud ludVarYcx = oby.ycx(tnVar, fbyVar, this.lud, this.av);
        this.wr = ludVarYcx;
        if (ludVarYcx != null) {
            ludVarYcx.ycx("landingpage_split_screen");
        }
        if (((TTVideoLandingPageActivity) this).ycx.getWebView() != null) {
            ((TTVideoLandingPageActivity) this).ycx.getWebView().setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTVideoLandingPageLink2Activity.1
                @Override // android.view.View.OnScrollChangeListener
                public void onScrollChange(View view, int i2, int i3, int i4, int i5) {
                    ry ryVar = TTVideoLandingPageLink2Activity.this.oby;
                    if (ryVar != null) {
                        ryVar.zb(i3);
                    }
                }
            });
        }
        com.bytedance.sdk.openadsdk.core.widget.ycx.lud ludVar = new com.bytedance.sdk.openadsdk.core.widget.ycx.lud(this.lud, this.fby, this.lt, this.wr, this.oby, true) { // from class: com.bytedance.sdk.openadsdk.activity.single.TTVideoLandingPageLink2Activity.5
            @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                try {
                    if (TTVideoLandingPageLink2Activity.this.uz != null && !TTVideoLandingPageLink2Activity.this.ui) {
                        TTVideoLandingPageLink2Activity.this.uz.setVisibility(8);
                    }
                    TTVideoLandingPageLink2Activity.this.ur = true;
                    TTVideoLandingPageLink2Activity.this.wie();
                    TTVideoLandingPageLink2Activity tTVideoLandingPageLink2Activity = TTVideoLandingPageLink2Activity.this;
                    com.bytedance.sdk.openadsdk.dj.sya.ycx(tTVideoLandingPageLink2Activity.xkz, tTVideoLandingPageLink2Activity.av, System.currentTimeMillis() - TTVideoLandingPageLink2Activity.this.dqs, true);
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9obnAe5ZuuBRNNUghaQKVzrAZwNtzvmg17eS4UFuWwJ", "VOAdlAS5T86OQ8RViRU=", 143);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
                TTVideoLandingPageLink2Activity.this.dqs = System.currentTimeMillis();
            }
        };
        this.sg = ludVar;
        ludVar.ycx(this.xkz);
        ((TTVideoLandingPageActivity) this).ycx.setWebViewClient(this.sg);
        ((TTVideoLandingPageActivity) this).ycx.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.ycx.dj(this.fby, this.oby, this.wr) { // from class: com.bytedance.sdk.openadsdk.activity.single.TTVideoLandingPageLink2Activity.6
            @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.dj, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i2) {
                super.onProgressChanged(webView, i2);
                if (TTVideoLandingPageLink2Activity.this.duz != null) {
                    TTVideoLandingPageLink2Activity.this.duz.ycx(i2);
                }
            }
        });
        TextView textView = (TextView) findViewById(com.bytedance.sdk.openadsdk.utils.wie.aor);
        if (textView != null && this.xkz.oty() != null) {
            textView.setText(this.xkz.oty().lud());
        }
        tn tnVar2 = this.xkz;
        syc.sya().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTVideoLandingPageLink2Activity.7
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTVideoLandingPageLink2Activity.this.ui = true;
                    if (TTVideoLandingPageLink2Activity.this.duz != null) {
                        TTVideoLandingPageLink2Activity.this.duz.zb();
                    }
                    TTVideoLandingPageLink2Activity.this.lv.setVisibility(0);
                    if (TTVideoLandingPageLink2Activity.this.giw != null) {
                        TTVideoLandingPageLink2Activity.this.giw.setVisibility(0);
                    }
                    if (TTVideoLandingPageLink2Activity.this.ur) {
                        return;
                    }
                    TTVideoLandingPageLink2Activity tTVideoLandingPageLink2Activity = TTVideoLandingPageLink2Activity.this;
                    com.bytedance.sdk.openadsdk.dj.sya.ycx(tTVideoLandingPageLink2Activity.xkz, tTVideoLandingPageLink2Activity.av, System.currentTimeMillis() - TTVideoLandingPageLink2Activity.this.dqs, false);
                } catch (Exception e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9obnAe5ZuuBRNNUghaQKVzrAZwNtzvmg17eS4UFuWwP", "Sfsj", 188);
                }
            }
        }, (tnVar2 == null || tnVar2.oty() == null) ? 10000L : this.xkz.oty().ycx() * 1000);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTVideoLandingPageActivity, com.bytedance.sdk.openadsdk.activity.single.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        wie();
        if (!this.ui && this.oby != null && ((TTVideoLandingPageActivity) this).ycx != null && this.duz.getVisibility() == 8) {
            this.oby.ycx(((TTVideoLandingPageActivity) this).ycx);
        }
        super.onDestroy();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTVideoLandingPageActivity
    public boolean ul() {
        int i2 = this.ea;
        return i2 == 5 || i2 == 15 || i2 == 50;
    }

    public void xkz() {
        if (isFinishing()) {
            return;
        }
        if (this.uf.get()) {
            uh();
            return;
        }
        if (this.zr == null) {
            htf();
        }
        wie wieVar = this.zr;
        if (wieVar != null) {
            wieVar.ycx();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTVideoLandingPageActivity
    public View zb() {
        com.bytedance.sdk.openadsdk.core.lt.lud ludVar = new com.bytedance.sdk.openadsdk.core.lt.lud(this);
        if (Build.VERSION.SDK_INT >= 35) {
            ludVar.setFitsSystemWindows(true);
        }
        ludVar.setOrientation(1);
        ludVar.setBackgroundColor(-1);
        com.bytedance.sdk.openadsdk.core.lt.sya syaVar = new com.bytedance.sdk.openadsdk.core.lt.sya(this);
        ludVar.addView(syaVar, new LinearLayout.LayoutParams(-1, dc.zb(this, 220.0f)));
        View syaVar2 = new com.bytedance.sdk.openadsdk.core.lt.sya(this);
        syaVar2.setId(com.bytedance.sdk.openadsdk.utils.wie.dwi);
        syaVar.addView(syaVar2, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.lt.lud ludVar2 = new com.bytedance.sdk.openadsdk.core.lt.lud(this);
        ludVar2.setOrientation(0);
        ludVar2.setPadding(0, dc.zb(this, 20.0f), 0, 0);
        syaVar.addView(ludVar2, new FrameLayout.LayoutParams(-1, -2));
        View view = new View(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, 0);
        layoutParams.weight = 1.0f;
        ludVar2.addView(view, layoutParams);
        dy dyVar = new dy(this);
        dyVar.setId(520093713);
        dyVar.setGravity(17);
        dyVar.setText(wwx.ycx(this, "tt_reward_feedback"));
        dyVar.setTextColor(-1);
        dyVar.setTextSize(2, 14.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, dc.zb(this, 28.0f));
        int iZb = dc.zb(this, 16.0f);
        layoutParams2.rightMargin = iZb;
        layoutParams2.leftMargin = iZb;
        ludVar2.addView(dyVar, layoutParams2);
        com.bytedance.sdk.openadsdk.core.widget.syc sycVar = new com.bytedance.sdk.openadsdk.core.widget.syc(this);
        sycVar.setId(com.bytedance.sdk.openadsdk.utils.wie.oby);
        sycVar.setPadding(dc.zb(this, 7.0f), dc.zb(this, 7.0f), dc.zb(this, 7.0f), dc.zb(this, 7.0f));
        sycVar.setImageResource(wwx.dj(this, "tt_video_close_drawable"));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(dc.zb(this, 28.0f), dc.zb(this, 28.0f));
        layoutParams3.rightMargin = dc.zb(this, 12.0f);
        ludVar2.addView(sycVar, layoutParams3);
        com.bytedance.sdk.openadsdk.core.lt.ul ulVar = new com.bytedance.sdk.openadsdk.core.lt.ul(this);
        ulVar.setVisibility(8);
        ulVar.setId(com.bytedance.sdk.openadsdk.utils.wie.nji);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.topMargin = dc.zb(this, 10.0f);
        ludVar.addView(ulVar, layoutParams4);
        com.bytedance.sdk.openadsdk.core.widget.ycx ycxVar = new com.bytedance.sdk.openadsdk.core.widget.ycx(this);
        ycxVar.setId(com.bytedance.sdk.openadsdk.utils.wie.dc);
        ycxVar.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        ycxVar.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(dc.zb(this, 44.0f), dc.zb(this, 44.0f));
        layoutParams5.addRule(9);
        layoutParams5.leftMargin = dc.zb(this, 5.0f);
        ulVar.addView(ycxVar, layoutParams5);
        com.bytedance.sdk.openadsdk.core.lt.fby fbyVar = new com.bytedance.sdk.openadsdk.core.lt.fby(this);
        int i2 = com.bytedance.sdk.openadsdk.utils.wie.sz;
        fbyVar.setId(i2);
        fbyVar.setBackground(ea.ycx(this, "tt_circle_solid_mian"));
        fbyVar.setGravity(17);
        fbyVar.setTextColor(-1);
        fbyVar.setTextSize(2, 19.0f);
        fbyVar.setTypeface(Typeface.DEFAULT_BOLD);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(dc.zb(this, 44.0f), dc.zb(this, 44.0f));
        layoutParams6.addRule(9);
        layoutParams6.leftMargin = dc.zb(this, 5.0f);
        ulVar.addView(fbyVar, layoutParams6);
        com.bytedance.sdk.openadsdk.core.lt.fby fbyVar2 = new com.bytedance.sdk.openadsdk.core.lt.fby(this);
        fbyVar2.setId(com.bytedance.sdk.openadsdk.utils.wie.yi);
        fbyVar2.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        fbyVar2.setEllipsize(truncateAt);
        fbyVar2.setTextColor(Color.parseColor("#e5000000"));
        fbyVar2.setTextSize(2, 12.0f);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.addRule(15);
        layoutParams7.leftMargin = dc.zb(this, 5.0f);
        layoutParams7.rightMargin = dc.zb(this, 80.0f);
        layoutParams7.addRule(1, i2);
        ulVar.addView(fbyVar2, layoutParams7);
        com.bytedance.sdk.openadsdk.core.lt.fby fbyVar3 = new com.bytedance.sdk.openadsdk.core.lt.fby(this);
        fbyVar3.setId(com.bytedance.sdk.openadsdk.utils.wie.xym);
        fbyVar3.setClickable(true);
        fbyVar3.setMaxLines(1);
        fbyVar3.setEllipsize(truncateAt);
        fbyVar3.setFocusable(true);
        fbyVar3.setGravity(17);
        fbyVar3.setText(wwx.ycx(this, "tt_video_mobile_go_detail"));
        fbyVar3.setTextColor(-1);
        fbyVar3.setTextSize(2, 14.0f);
        fbyVar3.setPadding(dc.zb(this, 2.0f), dc.zb(this, 2.0f), dc.zb(this, 2.0f), dc.zb(this, 2.0f));
        fbyVar3.setBackground(ea.ycx(this, "tt_ad_cover_btn_begin_bg"));
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(dc.zb(this, 90.0f), dc.zb(this, 36.0f));
        layoutParams8.addRule(11);
        layoutParams8.addRule(15);
        layoutParams8.rightMargin = dc.zb(this, 5.0f);
        ulVar.addView(fbyVar3, layoutParams8);
        com.bytedance.sdk.openadsdk.core.lt.sya syaVar3 = new com.bytedance.sdk.openadsdk.core.lt.sya(this);
        ludVar.addView(syaVar3, new LinearLayout.LayoutParams(-1, -1));
        View fbyVar4 = new com.bytedance.sdk.component.jw.fby(this, com.bytedance.sdk.component.jw.fby.sya.LANDING_PAGE_WITH_VIDEO);
        fbyVar4.setId(com.bytedance.sdk.openadsdk.utils.wie.rl);
        FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams9.topMargin = dc.zb(this, 2.0f);
        syaVar3.addView(fbyVar4, layoutParams9);
        com.bytedance.sdk.openadsdk.core.lt.ul ulVar2 = new com.bytedance.sdk.openadsdk.core.lt.ul(this);
        ulVar2.setId(com.bytedance.sdk.openadsdk.utils.wie.zr);
        ulVar2.setBackgroundColor(Color.parseColor("#F8F8F8"));
        syaVar3.addView(ulVar2, new FrameLayout.LayoutParams(-1, -1));
        View okVar = new ok(this);
        okVar.setId(com.bytedance.sdk.openadsdk.utils.wie.bba);
        ulVar2.addView(okVar, new RelativeLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.lt.lud ludVar3 = new com.bytedance.sdk.openadsdk.core.lt.lud(this);
        ludVar3.setId(com.bytedance.sdk.openadsdk.utils.wie.yzp);
        ludVar3.setOrientation(1);
        ludVar3.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams10.addRule(13);
        ulVar2.addView(ludVar3, layoutParams10);
        com.bytedance.sdk.openadsdk.core.widget.pmi pmiVar = new com.bytedance.sdk.openadsdk.core.widget.pmi(this);
        pmiVar.setId(com.bytedance.sdk.openadsdk.utils.wie.mp);
        LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(dc.zb(this, 80.0f), dc.zb(this, 80.0f));
        layoutParams11.gravity = 17;
        ludVar3.addView(pmiVar, layoutParams11);
        com.bytedance.sdk.openadsdk.core.lt.fby fbyVar5 = new com.bytedance.sdk.openadsdk.core.lt.fby(this);
        fbyVar5.setId(com.bytedance.sdk.openadsdk.utils.wie.uf);
        fbyVar5.setTextColor(Color.parseColor("#161823"));
        fbyVar5.setTextSize(0, dc.zb(this, 24.0f));
        LinearLayout.LayoutParams layoutParams12 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams12.gravity = 17;
        layoutParams12.topMargin = dc.zb(this, 12.0f);
        ludVar3.addView(fbyVar5, layoutParams12);
        com.bytedance.sdk.openadsdk.core.lt.fby fbyVar6 = new com.bytedance.sdk.openadsdk.core.lt.fby(this);
        fbyVar6.setId(com.bytedance.sdk.openadsdk.utils.wie.duz);
        fbyVar6.setTextColor(Color.parseColor("#80161823"));
        fbyVar6.setTextSize(0, dc.zb(this, 16.0f));
        fbyVar6.setTextAlignment(4);
        LinearLayout.LayoutParams layoutParams13 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams13.gravity = 17;
        int iZb2 = dc.zb(this, 60.0f);
        layoutParams13.rightMargin = iZb2;
        layoutParams13.leftMargin = iZb2;
        layoutParams13.topMargin = dc.zb(this, 8.0f);
        ludVar3.addView(fbyVar6, layoutParams13);
        com.bytedance.sdk.openadsdk.core.lt.fby fbyVar7 = new com.bytedance.sdk.openadsdk.core.lt.fby(this);
        fbyVar7.setId(com.bytedance.sdk.openadsdk.utils.wie.uz);
        fbyVar7.setGravity(17);
        fbyVar7.setTextColor(-1);
        fbyVar7.setText(wwx.ycx(this, "tt_video_mobile_go_detail"));
        fbyVar7.setBackground(ea.ycx(this, "tt_reward_video_download_btn_bg"));
        LinearLayout.LayoutParams layoutParams14 = new LinearLayout.LayoutParams(dc.zb(this, 255.0f), dc.zb(this, 44.0f));
        layoutParams14.gravity = 17;
        layoutParams14.topMargin = dc.zb(this, 32.0f);
        ludVar3.addView(fbyVar7, layoutParams14);
        PAGLogoView pAGLogoView = new PAGLogoView(this);
        this.giw = pAGLogoView;
        pAGLogoView.setId(com.bytedance.sdk.openadsdk.utils.wie.lv);
        this.giw.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams15 = new RelativeLayout.LayoutParams(-2, dc.zb(this, 14.0f));
        layoutParams15.addRule(12);
        layoutParams15.leftMargin = dc.zb(this, 18.0f);
        layoutParams15.bottomMargin = dc.zb(this, 61.0f);
        ulVar2.addView(this.giw, layoutParams15);
        View sycVar2 = new com.bytedance.sdk.openadsdk.common.syc(this, new com.bytedance.sdk.openadsdk.common.syc.ycx() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTVideoLandingPageLink2Activity.8
            @Override // com.bytedance.sdk.openadsdk.common.syc.ycx
            public View ycx(Context context) {
                return new com.bytedance.sdk.openadsdk.common.fby(context);
            }
        });
        sycVar2.setId(com.bytedance.sdk.openadsdk.utils.wie.ui);
        FrameLayout.LayoutParams layoutParams16 = new FrameLayout.LayoutParams(-1, dc.zb(this, 48.0f));
        layoutParams16.gravity = 81;
        syaVar3.addView(sycVar2, layoutParams16);
        return ludVar;
    }
}
