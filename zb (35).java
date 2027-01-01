package com.bytedance.sdk.openadsdk.component.reward.sya;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.component.utils.tru;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.component.reward.ycx.ok;
import com.bytedance.sdk.openadsdk.component.reward.ycx.syc;
import com.bytedance.sdk.openadsdk.core.jc.dv;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.utils.dy;
import defpackage.k5c;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zb implements tru.ycx, PAGExpressAdWrapperListener, ycx, com.bytedance.sdk.openadsdk.component.reward.sya.ycx.lud {
    protected Activity dj;
    private ViewGroup dv;
    protected boolean dy;
    protected com.bytedance.sdk.openadsdk.component.reward.sya.zb.sya ea;
    protected com.bytedance.sdk.openadsdk.component.reward.sya.zb.dj fby;
    private com.bytedance.sdk.openadsdk.component.reward.sya.zb.ul htf;
    protected com.bytedance.sdk.openadsdk.component.reward.ycx.ycx jc;
    protected ok jw;
    protected String lt;
    protected tn lud;
    private com.bytedance.sdk.openadsdk.thx.ycx.ycx.sya oty;
    protected Context ry;
    protected long syc;
    private com.bytedance.sdk.openadsdk.component.reward.sya.zb.ycx thx;
    private com.bytedance.sdk.openadsdk.component.reward.sya.zb.lud uh;
    public syc ul;
    protected boolean wie;
    private com.bytedance.sdk.openadsdk.core.lt.sya wwx;
    protected String ycx;
    public boolean zb;
    private final AtomicBoolean pmi = new AtomicBoolean(false);
    protected boolean sya = false;
    private boolean tn = false;
    protected final tru ok = new tru(Looper.getMainLooper(), this);
    protected AtomicBoolean xkz = new AtomicBoolean(false);
    private AtomicBoolean hf = new AtomicBoolean(false);
    private AtomicBoolean tru = new AtomicBoolean(false);
    private boolean bhi = false;

    public zb(Activity activity, Context context, tn tnVar, String str, ViewGroup viewGroup, String str2, boolean z) {
        this.dj = activity;
        this.lud = tnVar;
        this.lt = str;
        this.ry = context;
        this.zb = z;
        this.dv = viewGroup;
        this.fby = new com.bytedance.sdk.openadsdk.component.reward.sya.zb.dj(this, activity, tnVar, str);
        this.ul = new syc(viewGroup, tnVar, str, activity, activity.getApplicationContext(), this);
        this.jw = new ok(activity, tnVar, tnVar.pvm(), z, null);
        this.uh = new com.bytedance.sdk.openadsdk.component.reward.sya.zb.lud(this, activity, tnVar);
        this.htf = new com.bytedance.sdk.openadsdk.component.reward.sya.zb.ul(tnVar);
        this.thx = new com.bytedance.sdk.openadsdk.component.reward.sya.zb.ycx(viewGroup, activity);
        this.jc = new com.bytedance.sdk.openadsdk.component.reward.ycx.ycx(activity, tnVar, tnVar.pvm(), str);
        this.ycx = str2;
        com.bytedance.sdk.openadsdk.core.lt.sya syaVar = new com.bytedance.sdk.openadsdk.core.lt.sya(activity);
        this.wwx = syaVar;
        com.bytedance.sdk.openadsdk.component.reward.sya.zb.sya syaVar2 = new com.bytedance.sdk.openadsdk.component.reward.sya.zb.sya(activity, tnVar, syaVar, viewGroup, this.ul);
        this.ea = syaVar2;
        syaVar2.ycx(this);
        this.fby.ycx(this);
        this.ul.ycx((PAGExpressAdWrapperListener) this);
        this.jc.ycx(ycx(tnVar));
        this.jw.ycx();
    }

    private void htf() {
        if (this.thx == null || this.ul == null || !this.xkz.get() || !fby.ul() || this.bhi) {
            return;
        }
        this.thx.ycx(new com.bytedance.sdk.openadsdk.component.reward.sya.zb.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.component.reward.sya.zb.3
            @Override // com.bytedance.sdk.openadsdk.component.reward.sya.zb.zb.ycx
            public void ycx(com.bytedance.sdk.openadsdk.component.reward.sya.zb.zb.EnumC0090zb enumC0090zb) {
                htf.ycx("BaseManagerBundle", "onHeartbeatStatusChanged: ".concat(String.valueOf(enumC0090zb)));
                if (enumC0090zb != com.bytedance.sdk.openadsdk.component.reward.sya.zb.zb.EnumC0090zb.TIMEOUT || zb.this.bhi) {
                    return;
                }
                zb.this.bhi = true;
                if (zb.this.thx != null) {
                    zb.this.thx.zb();
                    zb.this.thx.ycx(zb.this.lud);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.sya.zb.zb.ycx
            public void ycx() {
                syc sycVar = zb.this.ul;
                if (sycVar != null) {
                    sycVar.ycx();
                }
                htf.ycx("BaseManagerBundle", "onSendHeartbeat: ");
            }
        });
    }

    private void thx() {
        if (this.fby != null) {
            JSONObject jSONObject = new JSONObject();
            syc sycVar = this.ul;
            if (sycVar != null && sycVar.zb() != null) {
                jSONObject = this.ul.zb().ycx(jSONObject, this.lud);
            }
            this.syc = System.currentTimeMillis();
            this.fby.ycx(jSONObject);
        }
    }

    private void uh() {
        com.bytedance.sdk.openadsdk.component.reward.ycx.ycx ycxVar = this.jc;
        if (ycxVar == null) {
            return;
        }
        ycxVar.ycx();
        if (this.jc.lt() != null) {
            this.dv.addView(this.jc.lt(), new FrameLayout.LayoutParams(-1, -1));
            this.jc.sya();
        }
    }

    private void wwx() {
        htf.ycx("BaseManagerBundle", "removeLoadingPage: ");
        try {
            com.bytedance.sdk.openadsdk.component.reward.ycx.ycx ycxVar = this.jc;
            if (ycxVar != null) {
                ycxVar.dj();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCBK4hXfc=", "buAkkxqeaNSFfdJfoRCuKVzrP7cWsm3LhQ==", "X+s+gRGzcOuPS9NUghaQKVzr", 503);
            htf.ycx("BaseManagerBundle", "removeLoadingPage: ", th);
            com.bytedance.sdk.openadsdk.component.reward.ycx.ycx ycxVar2 = this.jc;
            if (ycxVar2 == null || ycxVar2.lt() == null) {
                return;
            }
            this.jc.lt().setAlpha(0.0f);
        }
    }

    public void dj() {
        if (this.tn || this.lud == null) {
            return;
        }
        this.tn = true;
        this.dj.getWindow().getDecorView().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.sya.zb.1
            @Override // java.lang.Runnable
            public void run() {
                float[] fArrYcx;
                boolean zZb = com.bytedance.sdk.openadsdk.core.jc.zb.ycx.zb(zb.this.dj);
                zb zbVar = zb.this;
                if (zZb) {
                    fArrYcx = ok.ycx(zbVar.dj, zbVar.lud.pvm(), true);
                } else {
                    int iPvm = zbVar.lud.pvm();
                    zb zbVar2 = zb.this;
                    fArrYcx = ok.ycx(iPvm, zbVar2.dj, zbVar2.lud);
                }
                htf.ycx("BaseManagerBundle", "show loading page");
                syc sycVar = zb.this.ul;
                if (sycVar != null) {
                    sycVar.ycx(fArrYcx);
                    zb zbVar3 = zb.this;
                    zbVar3.ul.ycx(zbVar3.ea);
                    zb.this.ul.ycx(fArrYcx, zZb);
                    zb.this.lud();
                    zb.this.ul.lud();
                    zb.this.ul.ycx(new com.bytedance.sdk.openadsdk.core.jc.lud() { // from class: com.bytedance.sdk.openadsdk.component.reward.sya.zb.1.1
                        @Override // com.bytedance.sdk.openadsdk.core.jc.lud
                        public void ycx(String str) {
                            if (zb.this.uh != null) {
                                zb.this.uh.ycx(str);
                            }
                        }
                    });
                }
            }
        });
    }

    public abstract void dy();

    public void ea() {
        ok();
        syc sycVar = this.ul;
        if (sycVar == null || sycVar.zb() == null) {
            return;
        }
        this.ul.zb().uh();
    }

    public void fby() {
        wwx();
        com.bytedance.sdk.openadsdk.component.reward.sya.zb.dj djVar = this.fby;
        if (djVar != null && djVar.ycx() && this.fby.zb() > 0 && !pmi()) {
            String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - this.fby.zb());
            syc sycVar = this.ul;
            com.bytedance.sdk.openadsdk.dj.sya.ycx(strValueOf, this.lud, this.lt, (sycVar == null || sycVar.zb() == null) ? null : this.ul.zb().getAdShowTime());
        }
        com.bytedance.sdk.openadsdk.component.reward.sya.zb.lud ludVar = this.uh;
        if (ludVar != null) {
            ludVar.ycx();
        }
        syc sycVar2 = this.ul;
        if (sycVar2 != null) {
            sycVar2.lt();
        }
        dy.ycx();
    }

    public void jc() {
        htf.ycx("BaseManagerBundle", "invoke callback onAdClicked, ".concat(String.valueOf(this)));
        ry();
    }

    public void jw() {
        ok okVar = this.jw;
        if (okVar != null) {
            okVar.zb();
        }
    }

    public void lt() {
        htf.ycx("BaseManagerBundle", "onPause: ");
        syc sycVar = this.ul;
        if (sycVar != null) {
            sycVar.dj();
        }
        com.bytedance.sdk.openadsdk.component.reward.sya.zb.ycx ycxVar = this.thx;
        if (ycxVar != null) {
            ycxVar.sya();
        }
    }

    public void lud() {
        syc sycVar = this.ul;
        if (sycVar == null) {
            return;
        }
        dv dvVarZb = sycVar.zb();
        this.ul.ycx((ycx) this);
        if (dvVarZb != null) {
            this.htf.ycx(dvVarZb.getWebView());
            this.ul.ycx(this.htf);
            dvVarZb.setJsbLandingPageOpenListener(new com.bytedance.sdk.openadsdk.core.widget.lt() { // from class: com.bytedance.sdk.openadsdk.component.reward.sya.zb.2
                @Override // com.bytedance.sdk.openadsdk.core.widget.lt
                public void ycx() {
                    zb.this.jc();
                }
            });
        }
    }

    public abstract void ok();

    public void onRenderFail(View view, String str, int i2) {
        this.xkz.set(false);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
    public void onRenderSuccess(View view, float f, float f2) {
        this.xkz.set(true);
        if (!com.bytedance.sdk.openadsdk.core.model.htf.lud(this.lud)) {
            thx();
            com.bytedance.sdk.openadsdk.component.reward.ycx.ycx ycxVar = this.jc;
            if (ycxVar != null) {
                ycxVar.lud();
                this.jc.dj();
            }
        } else if (!this.tru.get() || this.hf.get()) {
            com.bytedance.sdk.openadsdk.component.reward.ycx.ycx ycxVar2 = this.jc;
            if (ycxVar2 != null) {
                ycxVar2.zb();
            }
        } else {
            this.hf.set(true);
            thx();
            com.bytedance.sdk.openadsdk.component.reward.sya.zb.sya syaVar = this.ea;
            if (syaVar != null) {
                syaVar.ycx();
            }
            com.bytedance.sdk.openadsdk.component.reward.ycx.ycx ycxVar3 = this.jc;
            if (ycxVar3 != null) {
                ycxVar3.lud();
                this.jc.dj();
            }
        }
        if (this.thx == null || !fby.ul()) {
            return;
        }
        this.thx.ycx();
        this.thx.ycx(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.sya.zb.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                zb zbVar = zb.this;
                if (zbVar.dj != null) {
                    syc sycVar = zbVar.ul;
                    if (sycVar != null && sycVar.zb() != null) {
                        zb.this.ul.zb().setDirectDestroyWebView(true);
                    }
                    zb.this.xkz();
                    zb.this.dj.finish();
                }
            }
        });
        htf();
        this.ul.ycx(new dj() { // from class: com.bytedance.sdk.openadsdk.component.reward.sya.zb.5
            @Override // com.bytedance.sdk.openadsdk.component.reward.sya.dj
            public void ycx() {
                if (zb.this.thx != null) {
                    zb.this.thx.dj();
                    htf.ycx("BaseManagerBundle", "responseHeartBeat: ");
                }
            }
        });
    }

    public boolean pmi() {
        syc sycVar = this.ul;
        if (sycVar == null) {
            return false;
        }
        return sycVar.ul();
    }

    public abstract void ry();

    public void sya(Bundle bundle) {
        if (bundle != null) {
            this.dy = bundle.getBoolean("enable_new_arch", false);
            return;
        }
        Activity activity = this.dj;
        if (activity == null || activity.getIntent() == null) {
            return;
        }
        this.dy = this.dj.getIntent().getBooleanExtra("enable_new_arch", false);
    }

    public boolean syc() {
        return this.sya;
    }

    public void ul() {
        com.bytedance.sdk.openadsdk.component.reward.sya.zb.sya syaVar = this.ea;
        if (syaVar != null) {
            syaVar.sya();
        }
    }

    public void wie() {
        Activity activity;
        if (com.bytedance.sdk.openadsdk.dv.lud.jw() && (activity = this.dj) != null && activity.isChangingConfigurations()) {
            htf.ycx("BVA", "callback close is invoke by config change.");
            return;
        }
        if (this.wie) {
            htf.ycx("BVA", "invoke callback onAdClose has already been called ");
            return;
        }
        this.wie = true;
        tn tnVar = this.lud;
        if (tnVar != null && !tnVar.yi()) {
            long jJw = this.lud.jw();
            if (jJw > 0) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - jJw;
                if (jElapsedRealtime > 0) {
                    this.lud.zb(jElapsedRealtime);
                }
            }
            if (this.fby != null) {
                JSONObject jSONObject = new JSONObject();
                syc sycVar = this.ul;
                if (sycVar != null && sycVar.zb() != null) {
                    jSONObject = this.ul.zb().ycx(jSONObject, this.lud);
                }
                this.syc = System.currentTimeMillis();
                this.fby.ycx(jSONObject);
            }
        }
        dy();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.sya.ycx.lud
    public void ycx(String str, int i2, int i3) {
        syc sycVar = this.ul;
        if (sycVar != null) {
            sycVar.ycx(str, i2, i3);
            if (i2 == 2 || i2 == 3) {
                System.currentTimeMillis();
                this.tru.set(true);
                if (!this.xkz.get() || !com.bytedance.sdk.openadsdk.core.model.htf.lud(this.lud) || this.hf.get()) {
                    com.bytedance.sdk.openadsdk.core.lt.sya syaVar = this.wwx;
                    if (syaVar != null) {
                        syaVar.setVisibility(0);
                    }
                    com.bytedance.sdk.openadsdk.component.reward.sya.zb.sya syaVar2 = this.ea;
                    if (syaVar2 == null || i2 != 2) {
                        return;
                    }
                    syaVar2.ycx();
                    return;
                }
                this.hf.set(true);
                thx();
                com.bytedance.sdk.openadsdk.core.lt.sya syaVar3 = this.wwx;
                if (syaVar3 != null) {
                    syaVar3.setVisibility(0);
                }
                com.bytedance.sdk.openadsdk.component.reward.sya.zb.sya syaVar4 = this.ea;
                if (syaVar4 != null && i2 == 2) {
                    syaVar4.ycx();
                }
                com.bytedance.sdk.openadsdk.component.reward.ycx.ycx ycxVar = this.jc;
                if (ycxVar != null) {
                    ycxVar.dj();
                    this.jc.lud();
                }
            }
        }
    }

    public abstract void ycx(boolean z, int i2, String str, int i3, String str2, int i4, tn tnVar);

    public void zb(Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.sya.zb.dj djVar = this.fby;
        if (djVar != null && djVar.ycx()) {
            this.lud.jc(true);
        }
        if (this.pmi.get()) {
            this.lud.fby(true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
    public void onAdClicked() {
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
    public void onAdDismissed() {
    }

    public void xkz() {
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.sya.ycx
    public void zb() {
        if (this.pmi.compareAndSet(false, true)) {
            htf.ycx("BVA", "invoke callback onShow, ".concat(String.valueOf(this)));
            ea();
        }
    }

    public void zb(boolean z) {
        this.sya = z;
    }

    public void sya() {
        dj();
        ok okVar = this.jw;
        if (okVar != null) {
            okVar.ycx(this.ok);
        }
        com.bytedance.sdk.openadsdk.component.reward.sya.zb.sya syaVar = this.ea;
        if (syaVar != null) {
            syaVar.zb();
        }
        htf();
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
    public void onAdShow(View view, int i2) {
    }

    public void ycx(@Nullable Bundle bundle) {
        dy.ycx(this.lud, this.ry, this.lt, this);
        uh();
        if (com.bytedance.sdk.openadsdk.core.model.htf.lud(this.lud)) {
            this.jc.zb();
        }
        this.dv.addView(this.wwx, new ViewGroup.LayoutParams(-1, -1));
        this.wwx.setVisibility(8);
    }

    public void ycx(boolean z) {
        if (this.fby == null || pmi()) {
            return;
        }
        syc sycVar = this.ul;
        this.fby.ycx(z, (sycVar == null || sycVar.zb() == null) ? null : this.ul.zb().getAdShowTime());
        this.fby.ycx(z, this.lud, this.lt);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.sya.ycx
    public void ycx() {
        jc();
        this.lud.goq();
        this.lud.dj(true);
        if (!tn.lud(this.lud) || pmi()) {
            return;
        }
        tn tnVar = this.lud;
        com.bytedance.sdk.openadsdk.dj.sya.zb(tnVar, this.lt, tnVar.eu());
    }

    public com.bytedance.sdk.openadsdk.core.sya.lud ycx(tn tnVar) {
        if (this.oty == null) {
            this.oty = com.bytedance.sdk.openadsdk.thx.ycx.ycx.dj.ycx(this.dj, this.lt);
        }
        Activity activity = this.dj;
        String str = this.lt;
        com.bytedance.sdk.openadsdk.core.sya.lud ludVar = new com.bytedance.sdk.openadsdk.core.sya.lud(activity, tnVar, str, TextUtils.equals(str, "rewarded_video") ? 7 : 5) { // from class: com.bytedance.sdk.openadsdk.component.reward.sya.zb.6
            @Override // com.bytedance.sdk.openadsdk.core.sya.lud
            public void ycx(View view, float f, float f2, float f3, float f4, SparseArray<com.bytedance.sdk.openadsdk.core.sya.sya.ycx> sparseArray, int i2, int i3, int i4, boolean z) {
                HashMap map = new HashMap();
                k5c.z(0, map, "duration", 1, "click_scence");
                ycx(map);
                zb.this.jc();
            }
        };
        ludVar.ycx(this.oty);
        return ludVar;
    }

    @Override // com.bytedance.sdk.component.utils.tru.ycx
    public void ycx(Message message) {
    }
}
