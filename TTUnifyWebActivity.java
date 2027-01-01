package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity;
import com.bytedance.sdk.openadsdk.component.reward.sya.lud;
import com.bytedance.sdk.openadsdk.component.reward.sya.zb;
import com.bytedance.sdk.openadsdk.component.reward.xkz;
import com.bytedance.sdk.openadsdk.component.reward.ycx.ok;
import com.bytedance.sdk.openadsdk.core.av;
import com.bytedance.sdk.openadsdk.core.dwi;
import com.bytedance.sdk.openadsdk.core.lt.sya;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.syc;
import com.bytedance.sdk.openadsdk.dj.jc;
import com.bytedance.sdk.openadsdk.utils.bhi;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.dj;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class TTUnifyWebActivity extends TTBaseActivity implements lud {
    protected zb dj;
    private sya fby;
    private Context jc;
    private int jw;
    private final ok.zb lt;
    protected tn lud;
    int sya;
    private final AtomicBoolean ul;
    public final String ycx;
    protected boolean zb;

    public TTUnifyWebActivity() {
        this.ycx = ycx() ? "rewarded_video" : "fullscreen_interstitial_ad";
        this.sya = 1;
        this.lt = new ok.zb();
        this.ul = new AtomicBoolean(false);
        this.jw = -1;
    }

    private void ycx(tn tnVar, Bundle bundle) {
        Intent intent = getIntent();
        boolean z = false;
        if (intent != null) {
            z = intent.getIntExtra("orientation_angle", 0) == 3;
            tnVar.ycx(intent.getLongExtra("start_show_time", 0L));
        }
        boolean z2 = z;
        this.jc = pmi.ycx();
        sya syaVar = new sya(this);
        this.fby = syaVar;
        zb zbVarYcx = ycx(this, this.jc, tnVar, this.ycx, syaVar, this.kgy, z2);
        this.dj = zbVarYcx;
        zbVarYcx.sya(bundle);
        av.ycx().lud();
        com.bytedance.sdk.openadsdk.component.reward.ycx.sya.ycx(this.dj, intent, bundle);
        zb zbVar = this.dj;
        zbVar.zb = z2;
        zbVar.ycx(bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity
    public boolean dj() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void finish() {
        super.finish();
        if (bhi.lt()) {
            dc.sya((Activity) this);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        zb zbVar = this.dj;
        if (zbVar != null) {
            zbVar.jw();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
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
        com.bytedance.sdk.openadsdk.utils.zb.ycx(tnVarYcx);
        this.zb = com.bytedance.sdk.openadsdk.dv.lud.ycx("adapt_decor_size", 0) == 1;
        htf.ycx("BVA", "activity onCreate isAdaptDecorSize =" + this.zb);
        tnVarYcx.dwi(String.valueOf(hashCode()));
        this.sya = tnVarYcx.pvm();
        this.lud = tnVarYcx;
        ycx(tnVarYcx, bundle);
        if (bundle != null) {
            if (tnVarYcx.nji()) {
                this.ul.set(true);
            }
            jc.ycx(tnVarYcx, "activity_recreate", tnVarYcx.lud(), "activity_recreate", null);
        }
        try {
            sya();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmM", "b9oYmwq6cPCFSPZemBi2IU/3", "VOAOhwa9fcI=", 98);
            htf.ycx("TTUnifyWebActivity", "onCreate: ", th);
            jc.ycx(tnVarYcx, "show_ad_fail", this.ycx, "init_view_crash");
            finish();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        htf.ycx("BVA", "onDestroy ".concat(String.valueOf(this)));
        zb zbVar = this.dj;
        if (zbVar == null) {
            return;
        }
        zbVar.fby();
        AdSlot adSlotQn = this.lud.qn();
        if (!this.dj.syc() && adSlotQn != null && TextUtils.isEmpty(adSlotQn.getBidAdm()) && !this.lud.oiz()) {
            syc.zb().post(new xkz(ycx(), adSlotQn));
        }
        this.lt.ycx(this);
        dwi.ycx().ycx(String.valueOf(hashCode()));
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        htf.ycx("BVA", "onPause ".concat(String.valueOf(this)));
        zb zbVar = this.dj;
        if (zbVar != null) {
            zbVar.lt();
        }
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
        tn tnVar = this.lud;
        if (tnVar != null) {
            if (this.rmy && !tnVar.ai() && !TextUtils.isEmpty(tn.ycx(this, this.lud))) {
                finish();
            }
            if (this.lud.ai()) {
                this.lud.syc(false);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        htf.ycx("BVA", "onResume ".concat(String.valueOf(this)));
        if (this.dj == null) {
            return;
        }
        this.lt.ycx(this, this.sya, this.lud.oq());
        this.dj.sya();
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        zb zbVar = this.dj;
        if (zbVar == null) {
            super.onSaveInstanceState(bundle);
            return;
        }
        zbVar.zb(bundle);
        if (!TextUtils.isEmpty(this.kgy)) {
            bundle.putString("single_process_listener_key", this.kgy);
        }
        int iYcx = this.lud != null ? av.ycx().ycx(this.lud) : -1;
        this.jw = iYcx;
        com.bytedance.sdk.openadsdk.component.reward.ycx.sya.ycx(this.dj, bundle, iYcx);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        htf.ycx("BVA", "onStart mMetaIndex =" + this.jw + " this =" + this);
        if (this.jw >= 0) {
            av.ycx().sya(this.jw);
            this.jw = -1;
        }
        if (this.dj != null) {
            dj.ycx(this, this.lud);
        }
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        zb zbVar = this.dj;
        if (zbVar != null) {
            zbVar.ul();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        zb zbVar = this.dj;
        if (zbVar != null) {
            zbVar.ycx(z);
        }
    }

    public void sya() {
        setContentView(this.fby);
    }

    public abstract zb ycx(Activity activity, Context context, tn tnVar, String str, sya syaVar, String str2, boolean z);

    public abstract boolean ycx();

    public void zb() {
        finish();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.sya.lud
    public void ycx(Bundle bundle) {
        if (bundle != null) {
            this.kgy = bundle.getString("single_process_listener_key");
        } else if (getIntent() != null) {
            this.kgy = getIntent().getStringExtra("single_process_listener_key");
        } else {
            this.kgy = "";
        }
    }
}
