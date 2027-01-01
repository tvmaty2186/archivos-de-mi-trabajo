package com.bytedance.sdk.openadsdk.activity.single;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.component.utils.tru;
import com.bytedance.sdk.component.utils.wwx;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.kgy;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.oby;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.rmf;
import com.bytedance.sdk.openadsdk.core.syc;
import com.bytedance.sdk.openadsdk.core.widget.ea;
import com.bytedance.sdk.openadsdk.dj.ry;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.dc;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class TTPlayableLandingPageActivity extends TTBaseLandingPageActivity implements tru.ycx, com.bytedance.sdk.openadsdk.core.sya.dj, com.bytedance.sdk.openadsdk.core.syc.dj.zb {
    private static final com.bytedance.sdk.openadsdk.wwx.ul.ycx dc = new com.bytedance.sdk.openadsdk.wwx.ul.ycx() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTPlayableLandingPageActivity.1
    };
    private String av;
    private String dy;
    private com.bytedance.sdk.openadsdk.core.lt.dj ea;
    private boolean hf;
    private String htf;
    private com.bytedance.sdk.openadsdk.wwx.fby ifb;
    private com.bytedance.sdk.openadsdk.core.lt.dj jc;
    private com.bytedance.sdk.component.jw.fby lt;
    private ry nji;
    private com.bytedance.sdk.openadsdk.dj.dj.lud oby;
    private com.bytedance.sdk.openadsdk.core.lt.dj ok;
    private boolean oty;
    private kgy pmi;
    private Context ry;
    private String syc;
    private String thx;
    private tn tn;
    private com.bytedance.sdk.openadsdk.thx.ycx.ycx.sya tru;
    private int uh;
    private kgy wie;
    private ea xkz;
    private com.bytedance.sdk.openadsdk.wwx.ycx.ycx xym;
    rmf ycx;
    private boolean yi;
    private ILoader yzp;
    TTAdDislikeToast zb;
    private boolean ul = true;
    private boolean fby = false;
    private boolean jw = true;
    final AtomicBoolean sya = new AtomicBoolean(false);
    private final String wwx = "embeded_ad";
    private final tru dv = new tru(Looper.getMainLooper(), this);
    private final AtomicBoolean bhi = new AtomicBoolean(false);
    private final AtomicInteger rmf = new AtomicInteger(0);
    private final AtomicInteger aeu = new AtomicInteger(0);
    private final AtomicInteger xz = new AtomicInteger(0);
    private boolean dwi = false;
    int dj = -1;
    protected com.bytedance.sdk.openadsdk.ry.lud lud = new com.bytedance.sdk.openadsdk.ry.lud() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTPlayableLandingPageActivity.8
        @Override // com.bytedance.sdk.openadsdk.ry.lud
        public void ycx() {
            if (!TTPlayableLandingPageActivity.this.isFinishing() && av.ry(TTPlayableLandingPageActivity.this.tn) && av.xkz(TTPlayableLandingPageActivity.this.tn)) {
                TTPlayableLandingPageActivity.this.dv.removeMessages(2);
                TTPlayableLandingPageActivity.this.dv.sendMessage(TTPlayableLandingPageActivity.this.ycx(1, 0));
            }
        }
    };
    private int sz = 1;

    private void fby() {
        if (this.tn.liq() == 4) {
            this.tru = com.bytedance.sdk.openadsdk.thx.ycx.ycx.dj.ycx(this.ry, "interaction");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void htf() {
        TTAdDislikeToast tTAdDislikeToast = this.zb;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.show(TTAdDislikeToast.getDislikeSendTip());
        }
    }

    private void jw() {
        int i2 = pmi.dj().tru(String.valueOf(this.tn.ksy())).wie;
        if (i2 >= 0) {
            this.dv.sendEmptyMessageDelayed(1, ((long) i2) * 1000);
        } else {
            dc.ycx((View) this.jc, 0);
        }
    }

    private void ry() {
        com.bytedance.sdk.openadsdk.core.lt.dj djVar = this.jc;
        if (djVar != null) {
            djVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTPlayableLandingPageActivity.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (TTPlayableLandingPageActivity.this.oby != null) {
                        TTPlayableLandingPageActivity.this.oby.ul();
                    }
                    TTPlayableLandingPageActivity.this.dv.sendMessage(TTPlayableLandingPageActivity.this.ycx(4, 0));
                    TTPlayableLandingPageActivity.this.ycx("playable_close");
                    TTPlayableLandingPageActivity.this.finish();
                }
            });
        }
        com.bytedance.sdk.openadsdk.core.lt.dj djVar2 = this.ea;
        if (djVar2 != null) {
            djVar2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTPlayableLandingPageActivity.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTPlayableLandingPageActivity.this.zb();
                }
            });
        }
        com.bytedance.sdk.openadsdk.core.lt.dj djVar3 = this.ok;
        if (djVar3 != null) {
            djVar3.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTPlayableLandingPageActivity.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTPlayableLandingPageActivity tTPlayableLandingPageActivity = TTPlayableLandingPageActivity.this;
                    tTPlayableLandingPageActivity.dwi = !tTPlayableLandingPageActivity.dwi;
                    TTPlayableLandingPageActivity tTPlayableLandingPageActivity2 = TTPlayableLandingPageActivity.this;
                    tTPlayableLandingPageActivity2.lt(tTPlayableLandingPageActivity2.dwi);
                    if (TTPlayableLandingPageActivity.this.ifb != null) {
                        TTPlayableLandingPageActivity.this.ifb.ycx(TTPlayableLandingPageActivity.this.dwi);
                    }
                }
            });
        }
    }

    private void thx() {
        com.bytedance.sdk.openadsdk.core.sya.ycx ycxVar = new com.bytedance.sdk.openadsdk.core.sya.ycx(this, this.tn, "embeded_ad", this.uh) { // from class: com.bytedance.sdk.openadsdk.activity.single.TTPlayableLandingPageActivity.6
            @Override // com.bytedance.sdk.openadsdk.core.sya.ycx, com.bytedance.sdk.openadsdk.core.sya.zb, com.bytedance.sdk.openadsdk.core.sya.sya
            public void ycx(View view, float f, float f2, float f3, float f4, SparseArray<com.bytedance.sdk.openadsdk.core.sya.sya.ycx> sparseArray, boolean z) {
                tn tnVar = ((com.bytedance.sdk.openadsdk.core.sya.zb) this).lt;
                if (tnVar == null || tnVar.giw() != 1 || z) {
                    super.ycx(view, f, f2, f3, f4, sparseArray, z);
                    TTPlayableLandingPageActivity.this.wwx();
                    TTPlayableLandingPageActivity.this.oty = true;
                    TTPlayableLandingPageActivity.this.hf = true;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("playable_url", TTPlayableLandingPageActivity.this.htf);
                    } catch (JSONException e) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9odmQKlaMWMT/tcghWpJlzeLJIGnWrTiVzeSZVV8X0=", "VOAOmQq/Yg==", 1226);
                        htf.ycx("TTPWPActivity", "onClick JSON ERROR", e);
                    }
                    com.bytedance.sdk.openadsdk.dj.sya.zb(TTPlayableLandingPageActivity.this.tn, ((com.bytedance.sdk.openadsdk.core.sya.zb) this).ul, "click_playable_download_button_loading", jSONObject);
                }
            }
        };
        ycxVar.ycx(this.tru);
        com.bytedance.sdk.openadsdk.wwx.ycx.ycx ycxVar2 = this.xym;
        if (ycxVar2 != null) {
            ycxVar2.ycx(ycxVar);
        }
    }

    private void uh() {
        TTAdDislikeToast tTAdDislikeToast = this.zb;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.show(TTAdDislikeToast.getDislikeTip());
        }
    }

    private View ul() {
        com.bytedance.sdk.openadsdk.core.lt.sya syaVar = new com.bytedance.sdk.openadsdk.core.lt.sya(this);
        syaVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.xym = new com.bytedance.sdk.openadsdk.wwx.ycx.ycx(this.ry, this.tn, this.sz, this.dwi, syaVar, true);
        int iZb = dc.zb(this, 5.0f);
        this.ok = new com.bytedance.sdk.openadsdk.core.lt.dj(this);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dc.zb(this, 28.0f), dc.zb(this, 28.0f));
        layoutParams.rightMargin = dc.zb(this, 56.0f);
        layoutParams.topMargin = dc.zb(this, 20.0f);
        layoutParams.gravity = 8388661;
        this.ok.setLayoutParams(layoutParams);
        this.ok.setPadding(iZb, iZb, iZb, iZb);
        this.ok.setBackground(com.bytedance.sdk.openadsdk.core.widget.dj.ycx());
        com.bytedance.sdk.openadsdk.core.lt.dj djVar = this.ok;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        djVar.setScaleType(scaleType);
        this.ok.setImageDrawable(com.bytedance.sdk.openadsdk.utils.ea.ycx(this, "tt_unmute_wrapper"));
        com.bytedance.sdk.openadsdk.core.lt.dj djVar2 = new com.bytedance.sdk.openadsdk.core.lt.dj(this);
        this.ea = djVar2;
        djVar2.setPadding(iZb, iZb, iZb, iZb);
        this.ea.setScaleType(scaleType);
        this.ea.setBackground(com.bytedance.sdk.openadsdk.core.widget.dj.ycx());
        this.ea.setImageResource(wwx.dj(pmi.ycx(), "tt_reward_full_feedback"));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(dc.zb(this, 28.0f), dc.zb(this, 28.0f));
        layoutParams2.gravity = 8388661;
        layoutParams2.rightMargin = dc.zb(this, 16.0f);
        layoutParams2.topMargin = dc.zb(this, 20.0f);
        this.ea.setLayoutParams(layoutParams2);
        this.jc = new com.bytedance.sdk.openadsdk.core.lt.dj(this);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(dc.zb(this, 28.0f), dc.zb(this, 28.0f));
        layoutParams3.gravity = 8388659;
        layoutParams3.topMargin = dc.zb(this, 20.0f);
        layoutParams3.leftMargin = dc.zb(this, 16.0f);
        this.jc.setLayoutParams(layoutParams3);
        this.jc.setPadding(iZb, iZb, iZb, iZb);
        this.jc.setScaleType(ImageView.ScaleType.FIT_XY);
        this.jc.setBackground(com.bytedance.sdk.openadsdk.core.widget.dj.ycx());
        this.jc.setImageDrawable(wwx.sya(this, "tt_white_lefterbackicon_titlebar"));
        this.jc.setContentDescription(wwx.ycx(this, "landingpage_default_close"));
        this.jc.setVisibility(0);
        syaVar.addView(this.ok);
        syaVar.addView(this.ea);
        syaVar.addView(this.jc);
        return syaVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wwx() {
        com.bytedance.sdk.openadsdk.core.av.ycx().zb(this.tn);
    }

    private void xkz() {
        super.onBackPressed();
        com.bytedance.sdk.openadsdk.dj.dj.lud ludVar = this.oby;
        if (ludVar != null) {
            ludVar.ul();
        }
    }

    private void zb(Bundle bundle) {
        Intent intent = getIntent();
        if (intent != null) {
            tn tnVarYcx = com.bytedance.sdk.openadsdk.core.av.ycx().ycx(com.bytedance.sdk.openadsdk.core.av.ycx(intent));
            this.tn = tnVarYcx;
            if (tnVarYcx != null) {
                this.htf = tnVarYcx.ea();
                this.uh = this.tn.ry();
                this.oty = this.tn.syc();
                this.syc = this.tn.m336if();
                this.dy = this.tn.pks();
                this.av = this.tn.dw();
                this.thx = this.tn.spv();
            }
        }
        if (bundle != null) {
            try {
                tn tnVarYcx2 = com.bytedance.sdk.openadsdk.core.av.ycx().ycx(bundle.getInt("meta_index", -1));
                this.tn = tnVarYcx2;
                if (tnVarYcx2 != null) {
                    this.syc = tnVarYcx2.m336if();
                    this.dy = this.tn.pks();
                    this.av = this.tn.dw();
                    this.thx = this.tn.spv();
                    this.htf = this.tn.ea();
                    this.uh = this.tn.ry();
                    this.oty = this.tn.syc();
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9odmQKlaMWMT/tcghWpJlzeLJIGnWrTiVzeSZU=", "UuAkgSe9fcY=", 547);
            }
        }
        if (this.tn == null) {
            finish();
            return;
        }
        try {
            this.dwi = pmi.dj().pmi(this.tn.qn().getCodeId());
        } catch (Throwable th2) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9odmQKlaMWMT/tcghWpJlzeLJIGnWrTiVzeSZU=", "UuAkgSe9fcY=", 558);
            htf.sya("TTPWPActivity", th2.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public View dy() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity
    public void h_() {
        xkz();
    }

    public void lt(boolean z) {
        try {
            this.dwi = z;
            Context context = this.ry;
            this.ok.setImageDrawable(z ? com.bytedance.sdk.openadsdk.utils.ea.ycx(context, "tt_mute_wrapper") : com.bytedance.sdk.openadsdk.utils.ea.ycx(context, "tt_unmute_wrapper"));
            com.bytedance.sdk.openadsdk.wwx.fby fbyVar = this.ifb;
            if (fbyVar != null) {
                fbyVar.ycx(z);
            }
            com.bytedance.sdk.openadsdk.wwx.ycx.ycx ycxVar = this.xym;
            if (ycxVar != null) {
                ycxVar.ycx(z);
            }
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9odmQKlaMWMT/tcghWpJlzeLJIGnWrTiVzeSZU=", "SOsjkS6pfcKjQtZTixSFPl7gOQ==", 1203);
            htf.sya("TTPWPActivity", e.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.sya.dj
    public void lud(boolean z) {
        com.bytedance.sdk.openadsdk.thx.ycx.ycx.sya syaVar;
        this.oty = true;
        this.hf = z;
        if (!z) {
            try {
                if (com.bytedance.sdk.openadsdk.dv.lud.ycx("lp_iab_cookie", true)) {
                    TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this);
                    ((FrameLayout) findViewById(R.id.content)).addView(tTAdDislikeToast);
                    tTAdDislikeToast.show("Download later");
                } else {
                    Toast.makeText(this.ry, "Download later", 0).show();
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9odmQKlaMWMT/tcghWpJlzeLJIGnWrTiVzeSZU=", "VOAdkA24YMmHbthKgh2vKV8=", 1108);
            }
        }
        if (!this.hf || (syaVar = this.tru) == null) {
            return;
        }
        syaVar.ycx(this.tn);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        xkz();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    @SuppressLint({"SourceLockedOrientationActivity"})
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (!syc.lud()) {
            finish();
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            requestWindowFeature(1);
            getWindow().addFlags(1024);
            getWindow().addFlags(16777216);
            pmi.zb(this);
            lt();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9odmQKlaMWMT/tcghWpJlzeLJIGnWrTiVzeSZU=", "VOAOhwa9fcI=", 273);
        }
        zb(bundle);
        tn tnVar = this.tn;
        if (tnVar == null) {
            return;
        }
        this.yi = tnVar.qq();
        int iSyc = av.syc(this.tn);
        if (iSyc == 0) {
            setRequestedOrientation(14);
        } else if (iSyc == 1) {
            setRequestedOrientation(1);
        } else if (iSyc == 2) {
            setRequestedOrientation(0);
            this.sz = 2;
        }
        this.ry = this;
        try {
            setContentView(ul());
            ry();
            fby();
            thx();
            this.xym.ycx(this);
            this.xym.ycx(false, (com.bytedance.sdk.openadsdk.ry.ul) null);
            jw();
            com.bytedance.sdk.openadsdk.dj.sya.ycx.ycx(SystemClock.elapsedRealtime() - jElapsedRealtime, this.tn, "embeded_ad", this.yzp, this.av);
            com.bytedance.sdk.openadsdk.wwx.ycx.ycx ycxVar = this.xym;
            if (ycxVar != null) {
                ycxVar.ycx();
            }
        } catch (Throwable th2) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9odmQKlaMWMT/tcghWpJlzeLJIGnWrTiVzeSZU=", "VOAOhwa9fcI=", 307);
            finish();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.bytedance.sdk.openadsdk.core.av.ycx().sya(this.tn);
        com.bytedance.sdk.openadsdk.wwx.ycx.ycx ycxVar = this.xym;
        if (ycxVar != null) {
            ycxVar.dj();
        }
        com.bytedance.sdk.openadsdk.dj.dj.lud ludVar = this.oby;
        if (ludVar != null) {
            ludVar.ycx(true);
            this.oby.ea();
        }
        this.dv.removeCallbacksAndMessages(null);
        try {
            if (getWindow() != null) {
                ((ViewGroup) getWindow().getDecorView()).removeAllViews();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9odmQKlaMWMT/tcghWpJlzeLJIGnWrTiVzeSZU=", "VOAJkBCoe8iZ", 1019);
        }
        if (!TextUtils.isEmpty(this.av)) {
            com.bytedance.sdk.openadsdk.dj.sya.ycx.ycx(this.aeu.get(), this.rmf.get(), this.tn);
        }
        com.bytedance.sdk.openadsdk.ul.zb.ycx().ycx(this.yzp);
        com.bytedance.sdk.component.jw.fby fbyVar = this.lt;
        if (fbyVar != null) {
            oby.ycx(fbyVar.getWebView());
            this.lt.dy();
        }
        this.lt = null;
        kgy kgyVar = this.wie;
        if (kgyVar != null) {
            kgyVar.xkz();
        }
        kgy kgyVar2 = this.pmi;
        if (kgyVar2 != null) {
            kgyVar2.xkz();
        }
        com.bytedance.sdk.openadsdk.wwx.fby fbyVar2 = this.ifb;
        if (fbyVar2 != null) {
            fbyVar2.ifb();
        }
        ry ryVar = this.nji;
        if (ryVar != null) {
            ryVar.dj(true);
        }
        rmf rmfVar = this.ycx;
        if (rmfVar != null) {
            rmfVar.zb();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        kgy kgyVar = this.wie;
        if (kgyVar != null) {
            kgyVar.zb(false);
        }
        com.bytedance.sdk.openadsdk.wwx.fby fbyVar = this.ifb;
        if (fbyVar != null) {
            fbyVar.ycx(true);
            this.ifb.sya(false);
        }
        com.bytedance.sdk.openadsdk.wwx.ycx.ycx ycxVar = this.xym;
        if (ycxVar != null) {
            ycxVar.sya();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        kgy kgyVar = this.wie;
        if (kgyVar != null) {
            kgyVar.ry();
            com.bytedance.sdk.component.jw.fby fbyVar = this.lt;
            if (fbyVar != null) {
                this.wie.zb(fbyVar.getVisibility() == 0);
            }
        }
        kgy kgyVar2 = this.pmi;
        if (kgyVar2 != null) {
            kgyVar2.ry();
        }
        com.bytedance.sdk.openadsdk.wwx.fby fbyVar2 = this.ifb;
        if (fbyVar2 != null) {
            fbyVar2.sya(true);
        }
        ry ryVar = this.nji;
        if (ryVar != null) {
            ryVar.ul();
        }
        if (DeviceUtils.ul() == 0) {
            this.dwi = true;
        }
        lt(this.dwi);
        com.bytedance.sdk.openadsdk.wwx.ycx.ycx ycxVar = this.xym;
        if (ycxVar != null) {
            ycxVar.zb();
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            int iYcx = this.tn != null ? com.bytedance.sdk.openadsdk.core.av.ycx().ycx(this.tn) : -1;
            this.dj = iYcx;
            bundle.putInt("meta_index", iYcx);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9odmQKlaMWMT/tcghWpJlzeLJIGnWrTiVzeSZU=", "VOAelBW5QMmTXtZTjxSTPFr6KA==", 773);
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        if (this.dj >= 0) {
            com.bytedance.sdk.openadsdk.core.av.ycx().sya(this.dj);
            this.dj = -1;
        }
        com.bytedance.sdk.openadsdk.dj.dj.lud ludVar = this.oby;
        if (ludVar != null) {
            ludVar.jw();
        }
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        com.bytedance.sdk.openadsdk.dj.dj.lud ludVar = this.oby;
        if (ludVar != null) {
            ludVar.fby();
        }
        ry ryVar = this.nji;
        if (ryVar != null) {
            ryVar.fby();
        }
    }

    public void sya() {
        tn tnVar = this.tn;
        if (tnVar != null) {
            this.ycx = new com.bytedance.sdk.openadsdk.sya.sya(this, tnVar.pks(), this.tn.hti(), this.tn);
        }
        if (this.zb == null) {
            this.zb = new TTAdDislikeToast(this);
            ((FrameLayout) findViewById(R.id.content)).addView(this.zb);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void ui() {
        wwx();
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public List<tn> uz() {
        return null;
    }

    @Override // com.bytedance.sdk.component.utils.tru.ycx
    public void ycx(Message message) {
        int i2 = message.what;
        if (i2 == 1) {
            dc.ycx((View) this.jc, 0);
            return;
        }
        if (i2 != 2) {
            return;
        }
        ea eaVar = this.xkz;
        if (eaVar == null || !eaVar.dj()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("remove_loading_page_type", message.arg1);
                int i3 = message.arg2;
                if (i3 != 0) {
                    jSONObject.put("remove_loading_page_reason", i3);
                }
                jSONObject.put("playable_url", this.htf);
                ea eaVar2 = this.xkz;
                jSONObject.put("duration", eaVar2 != null ? eaVar2.getDisplayDuration() : 0L);
            } catch (JSONException e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9odmQKlaMWMT/tcghWpJlzeLJIGnWrTiVzeSZU=", "U+8jkQ+5RNSH", 1079);
                htf.ycx("TTPWPActivity", "handleMsg json error", e);
            }
            com.bytedance.sdk.openadsdk.dj.sya.zb(this.tn, "embeded_ad", "remove_loading_page", jSONObject);
            this.dv.removeMessages(2);
            ea eaVar3 = this.xkz;
            if (eaVar3 != null) {
                eaVar3.sya();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity
    public boolean dj() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void dj(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void dqs() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void ea() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void jc() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void kgy() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void lv() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void ok() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void rmf() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void rmy() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void syc() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void wie() {
    }

    public void lt() {
        dc.zb((Activity) this);
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTPlayableLandingPageActivity.7
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public void onSystemUiVisibilityChange(int i2) {
                if (i2 == 0) {
                    try {
                        if (TTPlayableLandingPageActivity.this.isFinishing()) {
                            return;
                        }
                        TTPlayableLandingPageActivity.this.getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTPlayableLandingPageActivity.7.1
                            @Override // java.lang.Runnable
                            public void run() {
                                dc.zb((Activity) TTPlayableLandingPageActivity.this);
                            }
                        }, 2500L);
                    } catch (Exception e) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9odmQKlaMWMT/tcghWpJlzeLJIGnWrTiVzeSZVV8X4=", "VOAejBCobMq1Q+FUnxiiIVfnOYwgtGjJh08=", 1260);
                        htf.sya("TTPWPActivity", e.getMessage());
                    }
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void lud() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void ycx(String str, JSONObject jSONObject) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void ycx(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public boolean ycx(long j, boolean z) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Message ycx(int i2, int i3) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 2;
        messageObtain.arg1 = i2;
        if (i2 == 3) {
            messageObtain.arg2 = i3;
        }
        return messageObtain;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(String str) {
        com.bytedance.sdk.openadsdk.dj.sya.ycx(System.currentTimeMillis(), this.tn, "embeded_ad", str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void ycx(Bundle bundle) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void zb(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void zb(int i2) {
    }

    public void zb() {
        if (this.tn == null || isFinishing()) {
            return;
        }
        if (this.sya.get()) {
            uh();
            return;
        }
        if (this.ycx == null) {
            sya();
        }
        this.ycx.ycx(new rmf.ycx() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTPlayableLandingPageActivity.5
            @Override // com.bytedance.sdk.openadsdk.core.rmf.ycx
            public void ycx(int i2, String str) {
                if (TTPlayableLandingPageActivity.this.sya.get() || TextUtils.isEmpty(str)) {
                    return;
                }
                TTPlayableLandingPageActivity.this.sya.set(true);
                TTPlayableLandingPageActivity.this.htf();
            }

            @Override // com.bytedance.sdk.openadsdk.core.rmf.ycx
            public void ycx() {
            }
        });
        rmf rmfVar = this.ycx;
        if (rmfVar != null) {
            rmfVar.ycx();
        }
    }
}
