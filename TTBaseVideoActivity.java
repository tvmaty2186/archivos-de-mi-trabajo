package com.bytedance.sdk.openadsdk.activity.single;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.component.utils.tru;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.reward.BackupConstant;
import com.bytedance.sdk.openadsdk.common.dy;
import com.bytedance.sdk.openadsdk.common.xkz;
import com.bytedance.sdk.openadsdk.component.reward.ycx.ea;
import com.bytedance.sdk.openadsdk.component.reward.ycx.ok;
import com.bytedance.sdk.openadsdk.component.reward.ycx.wie;
import com.bytedance.sdk.openadsdk.core.av;
import com.bytedance.sdk.openadsdk.core.dwi;
import com.bytedance.sdk.openadsdk.core.model.rmf;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.syc;
import com.bytedance.sdk.openadsdk.dj.jc;
import com.bytedance.sdk.openadsdk.utils.bhi;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.rmy;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class TTBaseVideoActivity extends TTBaseActivity implements tru.ycx, com.bytedance.sdk.openadsdk.core.syc.dj.zb {
    final tru dj;
    private int dy;
    protected boolean ea;
    int fby;
    protected boolean jc;
    protected boolean jw;
    boolean lt;
    int lud;
    protected long ok;
    private int pmi;
    protected boolean ry;

    @Nullable
    protected com.bytedance.sdk.openadsdk.component.reward.zb.zb sya;
    private boolean syc;
    protected rmy ul;
    private final ok.zb wie;
    private final AtomicBoolean xkz;
    public final String ycx;
    com.bytedance.sdk.openadsdk.component.reward.ycx.zb zb;

    public TTBaseVideoActivity() {
        this.ycx = oty() ? "rewarded_video" : "fullscreen_interstitial_ad";
        this.xkz = new AtomicBoolean(false);
        this.dj = new tru(Looper.getMainLooper(), this);
        this.syc = false;
        this.dy = 0;
        this.fby = 1;
        this.wie = new ok.zb();
        this.jw = false;
        this.pmi = -1;
    }

    private boolean dc() {
        if ((this instanceof TTFullScreenExpressVideoActivity) || (this instanceof TTRewardExpressVideoActivity)) {
            return this.zb.jw.get();
        }
        return true;
    }

    private void nji() {
        com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVar;
        if (this.zb == null || (zbVar = this.sya) == null) {
            super.onBackPressed();
        } else {
            zbVar.htf();
        }
    }

    private void oby() {
        com.bytedance.sdk.openadsdk.core.xkz.dj djVarYcx;
        this.sya.dv();
        this.lud = (int) this.zb.thx.dwi();
        if (this.ry) {
            com.bytedance.sdk.openadsdk.common.ycx.zb(new xkz.ycx(this.zb, "TTAD.BVA", new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity.1
                @Override // java.lang.Runnable
                public void run() {
                    TTBaseVideoActivity.this.finish();
                }
            }, new com.bytedance.sdk.openadsdk.common.ycx.zb() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity.2
                @Override // com.bytedance.sdk.openadsdk.common.ycx.zb
                public void ycx(boolean z, int i2) {
                    TTBaseVideoActivity.this.ycx(z, i2);
                }

                @Override // com.bytedance.sdk.openadsdk.common.ycx.zb
                public void ycx() {
                    TTBaseVideoActivity.this.finish();
                }
            }).ycx(fby()).ycx(jw()).ycx());
        } else {
            dv();
        }
        xkz();
        com.bytedance.sdk.openadsdk.core.model.dj djVarQye = this.zb.zb.qye();
        if (djVarQye == null || (djVarYcx = djVarQye.ycx()) == null) {
            return;
        }
        djVarYcx.ycx(0L);
    }

    public void bhi() {
        tn tnVar;
        rmf rmfVarZg;
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.zb;
        if (zbVar == null || (tnVar = zbVar.zb) == null || (rmfVarZg = tnVar.zg()) == null) {
            return;
        }
        if (rmfVarZg.zb() == 1 || rmfVarZg.zb() == 2) {
            com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = this.zb;
            rmy rmyVar = new rmy(zbVar2, zbVar2.zb);
            this.ul = rmyVar;
            wie wieVar = this.zb.thx;
            if (wieVar != null) {
                wieVar.ycx(rmyVar);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity
    public boolean dj() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void dqs() {
        this.zb.hf.ycx();
    }

    public abstract void dv();

    public Map<String, Object> dwi() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public View dy() {
        return this.zb.thx.nji();
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void ea() {
        com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVar = this.sya;
        if (zbVar == null) {
            return;
        }
        zbVar.ea();
    }

    public boolean fby() {
        return !oty();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void finish() {
        super.finish();
        if (this.zb != null && bhi.lt()) {
            dc.sya((Activity) this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity
    public void h_() {
        nji();
    }

    public abstract boolean hf();

    public void htf() {
        if (tru() && !this.syc) {
            this.syc = true;
            getWindow().getDecorView().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity.3
                @Override // java.lang.Runnable
                public void run() {
                    TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                    com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = tTBaseVideoActivity.zb;
                    zbVar.tru.ycx(zbVar.oty.ycx(tTBaseVideoActivity.fby));
                    TTBaseVideoActivity.this.thx();
                }
            });
        }
    }

    public void ifb() {
        boolean zUf = this.zb.zb.uf();
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.zb;
        if (!zUf) {
            if (!tn.lud(zbVar.zb)) {
                this.zb.thx.ycx("skip", true);
            }
            finish();
            return;
        }
        boolean zLt = zbVar.zb.lt();
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = this.zb;
        if (!zLt) {
            zbVar2.xz.sya();
        } else if (zbVar2.dv.ea() == 1) {
            this.zb.xz.sya();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public final void jc() {
        tn tnVar;
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.zb;
        if (zbVar == null || (tnVar = zbVar.zb) == null || tnVar.nji()) {
            return;
        }
        toString();
        this.zb.zb.fby(true);
        uh();
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = this.zb;
        com.bytedance.sdk.openadsdk.component.reward.view.jw jwVar = zbVar2.dv;
        if (jwVar != null) {
            com.bytedance.sdk.openadsdk.component.dj.ycx.zb(zbVar2.zb, jwVar.ea());
        }
    }

    public abstract dy jw();

    public abstract void lt();

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void ok() {
        this.zb.xkz.set(true);
        ea();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.zb;
        if (zbVar == null) {
            return;
        }
        zbVar.oty.zb();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        nji();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        boolean z;
        super.onCreate(bundle);
        if (bundle != null) {
            z = bundle.getBoolean("enable_new_arch", false);
        } else {
            z = getIntent() != null && getIntent().getBooleanExtra("enable_new_arch", false);
        }
        this.jc = z;
        this.ok = SystemClock.elapsedRealtime();
        pmi.zb(getApplicationContext());
        if (!syc.lud()) {
            finish();
            return;
        }
        tn tnVarYcx = com.bytedance.sdk.openadsdk.component.reward.ycx.sya.ycx(getIntent(), bundle, this);
        if (tnVarYcx == null) {
            finish();
            return;
        }
        this.ry = com.bytedance.sdk.openadsdk.dv.lud.ea();
        com.bytedance.sdk.openadsdk.utils.zb.ycx(tnVarYcx);
        this.ea = com.bytedance.sdk.openadsdk.dv.lud.ycx("adapt_decor_size", 0) == 1;
        tnVarYcx.dwi(String.valueOf(hashCode()));
        this.fby = tnVarYcx.pvm();
        ycx(tnVarYcx, bundle);
        if (bundle != null) {
            jc.ycx(tnVarYcx, "activity_recreate", tnVarYcx.lud(), "activity_recreate", null);
        }
        try {
            pmi();
            zb();
            oby();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oPlBC5X86ET9h8jwWpPlL6NA==", "VOAOhwa9fcI=", 149);
            htf.ycx("TTAD.BVA", "onCreate: ", th);
            jc.ycx(tnVarYcx, "show_ad_fail", this.ycx, "init_view_crash");
            finish();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        tn tnVar;
        super.onDestroy();
        toString();
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.zb;
        if (zbVar == null || this.sya == null) {
            return;
        }
        if (zbVar.ui > 0 && (tnVar = zbVar.zb) != null && tnVar.yi()) {
            String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - this.zb.ui);
            com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = this.zb;
            com.bytedance.sdk.openadsdk.dj.sya.ycx(strValueOf, zbVar2.zb, this.ycx, zbVar2.thx.lud());
            this.zb.ui = 0L;
        }
        this.zb.bhi.zb();
        this.dj.removeCallbacksAndMessages(null);
        this.sya.uh();
        com.bytedance.sdk.openadsdk.oty.zb.lud.ycx(this.zb.zb);
        com.bytedance.sdk.openadsdk.oty.ycx.sya.zb(this.zb.zb);
        AdSlot adSlotQn = this.zb.zb.qn();
        if (!this.zb.thx.rmy() && adSlotQn != null && TextUtils.isEmpty(adSlotQn.getBidAdm()) && !this.zb.zb.oiz() && !tn.ul(this.zb.zb)) {
            syc.zb().post(new com.bytedance.sdk.openadsdk.component.reward.xkz(oty(), adSlotQn));
        }
        com.bytedance.sdk.openadsdk.utils.dy.ycx();
        rmy rmyVar = this.ul;
        if (rmyVar != null) {
            rmyVar.lud();
            this.ul = null;
        }
        this.wie.ycx(this);
        dwi.ycx().ycx(String.valueOf(hashCode()));
        com.bytedance.sdk.openadsdk.component.dj.ycx.ycx(this.zb.zb);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        toString();
        com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVar = this.sya;
        if (zbVar == null) {
            return;
        }
        zbVar.wie();
    }

    @Override // android.app.Activity
    public void onRestart() {
        tn tnVar;
        super.onRestart();
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.zb;
        if (zbVar == null || (tnVar = zbVar.zb) == null) {
            return;
        }
        if (this.rmy && !tnVar.ai() && !TextUtils.isEmpty(tn.ycx(this, tnVar))) {
            finish();
        }
        if (tnVar.ai()) {
            tnVar.syc(false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onResume() {
        com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVar;
        super.onResume();
        toString();
        if (this.zb == null || (zbVar = this.sya) == null) {
            return;
        }
        zbVar.syc();
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = this.zb;
        zbVar2.xym = true;
        this.wie.ycx(this, zbVar2.bba, zbVar2.mp);
        if (dc()) {
            com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar3 = this.zb;
            zbVar3.xz.ycx(zbVar3.zb.kfb());
        }
        this.zb.kgy.dy();
        this.zb.rmf.wie();
        this.zb.tn.lud();
        if (this.sya.zb()) {
            this.zb.thx.ycx(this.sya);
            this.zb.thx.ycx(false, this, this.dy != 0);
        }
        this.dy++;
        htf();
        com.bytedance.sdk.openadsdk.component.reward.view.jw jwVar = this.zb.dv;
        if (jwVar != null) {
            jwVar.ul();
        }
        this.zb.oty.ycx(this.dj);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (this.zb == null) {
            super.onSaveInstanceState(bundle);
            return;
        }
        if (!TextUtils.isEmpty(this.kgy)) {
            bundle.putString("single_process_listener_key", this.kgy);
        }
        bundle.putBoolean("enable_new_arch", this.jc);
        tn tnVar = this.zb.zb;
        int iYcx = tnVar != null ? av.ycx().ycx(tnVar) : -1;
        this.pmi = iYcx;
        com.bytedance.sdk.openadsdk.component.reward.ycx.sya.ycx(this.zb, bundle, iYcx);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        toString();
        if (this.pmi >= 0) {
            av.ycx().sya(this.pmi);
            this.pmi = -1;
        }
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.zb;
        if (zbVar == null) {
            return;
        }
        zbVar.rmf.oty();
        com.bytedance.sdk.openadsdk.utils.dj.ycx(this, this.zb.zb);
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        toString();
        com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVar = this.sya;
        if (zbVar == null) {
            return;
        }
        zbVar.pmi();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        ea eaVar;
        super.onWindowFocusChanged(z);
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.zb;
        if (zbVar == null || (eaVar = zbVar.hf) == null) {
            return;
        }
        eaVar.zb(z);
        this.zb.hf.sya(z);
    }

    public abstract boolean oty();

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void rmf() {
        this.jw = true;
    }

    public abstract void ry();

    public abstract void sya();

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void syc() {
        this.zb.thx.oby();
    }

    public void tn() {
        this.dj.removeMessages(400);
    }

    public boolean tru() {
        return false;
    }

    public abstract void uh();

    public void ul() {
        if (com.bytedance.sdk.openadsdk.dv.lud.jw() && isChangingConfigurations()) {
            htf.ycx("BVA", "callback close is invoke by config change.");
            return;
        }
        if (this.lt) {
            htf.ycx("BVA", "invoke callback onAdClose has already been called ");
            return;
        }
        this.lt = true;
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.zb;
        tn tnVar = zbVar != null ? zbVar.zb : null;
        if (tnVar != null && !tnVar.yi()) {
            long jJw = tnVar.jw();
            if (jJw > 0) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - jJw;
                if (jElapsedRealtime > 0) {
                    tnVar.zb(jElapsedRealtime);
                }
            }
            this.zb.ycx(BackupConstant.CLOSE_NOT_SHOW_CODE, BackupConstant.CLOSE_NOT_SHOW_CODE_MSG, 1003);
            this.zb.hf.ycx();
        }
        lt();
        sya();
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public List<tn> uz() {
        return this.zb.zb.szb();
    }

    public void wwx() {
        Message message = new Message();
        message.what = 400;
        if (oty()) {
            zb(10000);
        }
        this.dj.sendMessageDelayed(message, 2000L);
    }

    public void xkz() {
        if (com.bytedance.sdk.openadsdk.core.model.av.sya(this.zb.zb)) {
            ycx(false, com.bytedance.sdk.openadsdk.dj.zb.C0133zb.sya);
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVar = this.sya;
        if (zbVar != null) {
            zbVar.ycx(this.zb.kgy.lt());
            this.sya.tn();
        }
    }

    public abstract FrameLayout xz();

    public abstract void ycx(long j, long j2);

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public boolean ycx(long j, boolean z) {
        com.bytedance.sdk.openadsdk.component.reward.view.ea eaVar;
        com.bytedance.sdk.openadsdk.core.model.htf htfVar;
        if (this.zb == null) {
            return false;
        }
        this.xkz.set(false);
        com.bytedance.sdk.openadsdk.dj.ul ulVarFby = this.zb.fby();
        FrameLayout frameLayoutXz = xz();
        if (frameLayoutXz == null) {
            return false;
        }
        this.zb.thx.ycx(frameLayoutXz, ulVarFby);
        Map<String, Object> mapDwi = dwi();
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx ycxVar = new com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity.4
            @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx
            public void ycx(long j2, int i2) {
                com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar;
                com.bytedance.sdk.openadsdk.utils.xkz xkzVar;
                TTBaseVideoActivity.this.xkz.get();
                if (TTBaseVideoActivity.this.xkz.getAndSet(true)) {
                    return;
                }
                TTBaseVideoActivity.this.xkz.set(true);
                TTBaseVideoActivity.this.tn();
                TTBaseVideoActivity.this.av();
                TTBaseVideoActivity.this.zb.thx.ycx(j2, j2);
                boolean zTru = TTBaseVideoActivity.this.tru();
                TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                if (zTru) {
                    tTBaseVideoActivity.zb.dv.zb(true);
                } else {
                    tTBaseVideoActivity.zb.dy.set(true);
                }
                TTBaseVideoActivity.this.aeu();
                if (TTBaseVideoActivity.this.zb.zb.iq() == 36) {
                    com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = TTBaseVideoActivity.this.zb;
                    if (zbVar2.sya) {
                        zbVar2.wwx.sya().ycx(TTBaseVideoActivity.this.zb.zb);
                        com.bytedance.sdk.openadsdk.utils.dy.zb();
                    }
                }
                if (!TTBaseVideoActivity.this.tru() && TTBaseVideoActivity.this.zb.zb.zmn()) {
                    TTBaseVideoActivity.this.zb.zb.mp(1);
                    TTBaseVideoActivity.this.zb.kgy.uh();
                }
                if (TTBaseVideoActivity.this.zb.zb.iq() == 21 && !TTBaseVideoActivity.this.zb.zb.htf()) {
                    TTBaseVideoActivity.this.zb.zb.lud(true);
                    TTBaseVideoActivity.this.zb.kgy.uh();
                }
                TTBaseVideoActivity tTBaseVideoActivity2 = TTBaseVideoActivity.this;
                if (tTBaseVideoActivity2.jw && tTBaseVideoActivity2.zb.dv.ok()) {
                    return;
                }
                if (!TTBaseVideoActivity.this.tru()) {
                    if (com.bytedance.sdk.openadsdk.core.model.htf.dj(TTBaseVideoActivity.this.zb.zb) || com.bytedance.sdk.openadsdk.core.model.htf.zb(TTBaseVideoActivity.this.zb.zb) || com.bytedance.sdk.openadsdk.core.model.htf.fby(TTBaseVideoActivity.this.zb.zb)) {
                        TTBaseVideoActivity.this.ycx(false, 5);
                        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar3 = TTBaseVideoActivity.this.zb;
                        com.bytedance.sdk.openadsdk.utils.xkz xkzVar2 = zbVar3.giw;
                        if (xkzVar2 != null) {
                            xkzVar2.ycx(zbVar3, 0L);
                            return;
                        }
                        return;
                    }
                    if (com.bytedance.sdk.openadsdk.core.model.htf.ycx(TTBaseVideoActivity.this.zb.zb) && !TTBaseVideoActivity.this.zb.ry.get()) {
                        TTBaseVideoActivity.this.zb.ycx(true);
                        TTBaseVideoActivity.this.zb.xz.lud(true);
                        return;
                    }
                }
                TTBaseVideoActivity tTBaseVideoActivity3 = TTBaseVideoActivity.this;
                com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar4 = tTBaseVideoActivity3.zb;
                if (!zbVar4.sya) {
                    tTBaseVideoActivity3.ifb();
                    return;
                }
                boolean zUf = zbVar4.zb.uf();
                TTBaseVideoActivity tTBaseVideoActivity4 = TTBaseVideoActivity.this;
                if (zUf) {
                    boolean zTru2 = tTBaseVideoActivity4.tru();
                    TTBaseVideoActivity tTBaseVideoActivity5 = TTBaseVideoActivity.this;
                    if (!zTru2) {
                        tTBaseVideoActivity5.zb.xz.sya();
                        return;
                    } else {
                        if (tTBaseVideoActivity5.zb.dv.ea() == 1) {
                            TTBaseVideoActivity.this.zb.xz.sya();
                            return;
                        }
                        return;
                    }
                }
                tTBaseVideoActivity4.ycx(false, 5);
                if (!TTBaseVideoActivity.this.tru() && com.bytedance.sdk.openadsdk.core.model.htf.zb(TTBaseVideoActivity.this.zb.zb) && (xkzVar = (zbVar = TTBaseVideoActivity.this.zb).giw) != null) {
                    xkzVar.ycx(zbVar, 0L);
                }
                if (tn.lud(TTBaseVideoActivity.this.zb.zb)) {
                    return;
                }
                TTBaseVideoActivity.this.zb.thx.ycx("skip", true);
            }

            @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx
            public void zb(long j2, int i2) {
                com.bytedance.sdk.openadsdk.core.model.htf htfVar2;
                TTBaseVideoActivity.this.zb.thx.ea();
                com.bytedance.sdk.openadsdk.component.reward.view.ea eaVar2 = TTBaseVideoActivity.this.zb.kgy;
                if (eaVar2 != null && (htfVar2 = eaVar2.dy) != null) {
                    htfVar2.ea();
                }
                boolean zLt = TTBaseVideoActivity.this.zb.thx.lt();
                TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                if (zLt) {
                    tTBaseVideoActivity.wwx();
                    return;
                }
                tTBaseVideoActivity.zb.thx.htf();
                TTBaseVideoActivity.this.av();
                if (TTBaseVideoActivity.this.zb.zb.lt()) {
                    TTBaseVideoActivity.this.zb.dv.ycx(true);
                }
                TTBaseVideoActivity tTBaseVideoActivity2 = TTBaseVideoActivity.this;
                if (!tTBaseVideoActivity2.zb.sya) {
                    tTBaseVideoActivity2.finish();
                    return;
                }
                tTBaseVideoActivity2.ycx(false, true, 3);
                wie wieVar = TTBaseVideoActivity.this.zb.thx;
                wieVar.ycx(!wieVar.yzp() ? 1 : 0, 2);
            }

            @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx
            public void zb() {
                tru truVar;
                com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = TTBaseVideoActivity.this.zb;
                if (zbVar == null || (truVar = zbVar.nji) == null) {
                    return;
                }
                truVar.removeMessages(300);
            }

            @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx
            public void ycx() {
                TTBaseVideoActivity.this.zb.thx.ea();
                TTBaseVideoActivity.this.tn();
                TTBaseVideoActivity.this.av();
                TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                if (tTBaseVideoActivity.zb.sya) {
                    tTBaseVideoActivity.ycx(false, true, 6);
                } else {
                    tTBaseVideoActivity.finish();
                }
                wie wieVar = TTBaseVideoActivity.this.zb.thx;
                wieVar.ycx(!wieVar.yzp() ? 1 : 0, 1 ^ (TTBaseVideoActivity.this.zb.thx.yzp() ? 1 : 0));
                TTBaseVideoActivity.this.zb.thx.htf();
            }

            @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx
            public void ycx(long j2, long j3) {
                com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = TTBaseVideoActivity.this.zb;
                if (!zbVar.xym && zbVar.thx.lt()) {
                    TTBaseVideoActivity.this.zb.thx.wwx();
                }
                if (TTBaseVideoActivity.this.zb.jw.get()) {
                    return;
                }
                if (j2 != TTBaseVideoActivity.this.zb.thx.xkz()) {
                    TTBaseVideoActivity.this.tn();
                }
                if (TTBaseVideoActivity.this.tru() && !TTBaseVideoActivity.this.zb.thx.lt()) {
                    TTBaseVideoActivity.this.dj.removeMessages(300);
                    return;
                }
                TTBaseVideoActivity.this.zb.thx.ycx(j2, j3);
                TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                long j4 = j2 / 1000;
                tTBaseVideoActivity.lud = (int) (tTBaseVideoActivity.zb.thx.dwi() - j4);
                int i2 = (int) j4;
                if ((TTBaseVideoActivity.this.zb.wie.get() || TTBaseVideoActivity.this.zb.jc.get()) && TTBaseVideoActivity.this.zb.thx.lt()) {
                    TTBaseVideoActivity.this.zb.thx.wwx();
                }
                if (TTBaseVideoActivity.this.oty()) {
                    TTBaseVideoActivity.this.zb.kgy.lt(i2);
                }
                boolean zHf = TTBaseVideoActivity.this.hf();
                TTBaseVideoActivity tTBaseVideoActivity2 = TTBaseVideoActivity.this;
                if (zHf) {
                    boolean zDj = tTBaseVideoActivity2.zb.thx.dj();
                    TTBaseVideoActivity tTBaseVideoActivity3 = TTBaseVideoActivity.this;
                    if (zDj) {
                        rmy rmyVar = tTBaseVideoActivity3.ul;
                        if (rmyVar != null) {
                            rmyVar.ycx(j2);
                            return;
                        }
                        return;
                    }
                    rmy rmyVar2 = tTBaseVideoActivity3.ul;
                    if (rmyVar2 == null || !rmyVar2.ycx()) {
                        TTBaseVideoActivity.this.ycx(j2, j3);
                        return;
                    }
                    return;
                }
                tTBaseVideoActivity2.ycx(j2, j3);
            }
        };
        this.zb.thx.ycx(ycxVar);
        if (!this.zb.zb.lt() && (eaVar = this.zb.kgy) != null && (htfVar = eaVar.dy) != null) {
            htfVar.ycx(ycxVar);
        }
        boolean zYcx = this.zb.thx.ycx(j, z, mapDwi, this.sya);
        zb(zYcx, z);
        return zYcx;
    }

    public boolean yzp() {
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.zb;
        if (zbVar != null) {
            return zbVar.hpv;
        }
        return false;
    }

    public void zb() {
        setContentView(this.zb.ifb);
        this.zb.ifb.ycx(this.sya);
        this.sya.ycx(this, this.dj);
        this.sya.jc();
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.zb;
        com.bytedance.sdk.openadsdk.tn.ycx.ycx.ycx(this, zbVar.ifb, com.bytedance.sdk.openadsdk.tn.ycx.ycx.ycx(zbVar.zb.ac()));
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void dj(boolean z) {
    }

    public void aeu() {
    }

    public void av() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void lud() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void lv() {
    }

    public void thx() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void wie() {
    }

    public void zb(boolean z, boolean z2) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void ycx(boolean z) {
    }

    private void ycx(tn tnVar, Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = new com.bytedance.sdk.openadsdk.component.reward.ycx.zb(this, this.dj, tnVar, this, 0);
        this.zb = zbVar;
        com.bytedance.sdk.openadsdk.component.reward.ycx.sya.ycx(zbVar, getIntent(), bundle);
        Intent intent = getIntent();
        if (intent != null) {
            ycx(intent);
            tnVar.ycx(intent.getLongExtra("start_show_time", 0L));
        }
        if (bundle != null && this.zb.lv) {
            ry();
        }
        com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVarYcx = com.bytedance.sdk.openadsdk.component.reward.zb.lt.ycx(this.zb);
        this.sya = zbVarYcx;
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = this.zb;
        zbVar2.ur = zbVarYcx;
        com.bytedance.sdk.openadsdk.utils.dy.ycx(tnVar, zbVar2.oby, zbVar2.lud, zbVar2.dwi);
        Objects.toString(this.sya);
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void ycx(Bundle bundle) {
        if (this.jc) {
            if (bundle != null) {
                this.kgy = bundle.getString("single_process_listener_key");
            } else if (getIntent() != null) {
                this.kgy = getIntent().getStringExtra("single_process_listener_key");
            } else {
                this.kgy = "";
            }
        }
    }

    public void ycx(@NonNull Intent intent) {
        this.zb.hpv = intent.getBooleanExtra("back_up", false);
        this.zb.iq = intent.getIntExtra("extra_conversion_link", 0);
    }

    public void ycx(boolean z, int i2) {
        ycx(z, false, i2);
    }

    public void ycx(boolean z, boolean z2, int i2) {
        com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVar = this.sya;
        if (zbVar == null) {
            return;
        }
        zbVar.ycx(z, z2, false, i2);
    }

    public void ycx(boolean z, boolean z2) {
        if (!this.jc || TextUtils.isEmpty(this.kgy)) {
            return;
        }
        av.ycx().ycx(this.kgy, z, z2);
    }

    @Override // com.bytedance.sdk.component.utils.tru.ycx
    public void ycx(Message message) {
        com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVar = this.sya;
        if (zbVar == null) {
            return;
        }
        zbVar.ycx(message);
    }
}
