package com.bytedance.sdk.openadsdk.activity.single;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.openadsdk.core.av;
import com.bytedance.sdk.openadsdk.core.dwi;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.dj.jc;
import com.bytedance.sdk.openadsdk.utils.dy;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class TTAdActivity extends TTBaseActivity {
    private zb ycx;
    private boolean zb;
    private int sya = -1;
    private final AtomicBoolean dj = new AtomicBoolean(false);

    private void lud() {
        zb zbVar = this.ycx;
        if (zbVar == null) {
            super.onBackPressed();
        } else {
            zbVar.fby();
        }
    }

    private void sya() {
        if (!this.zb) {
            av.ycx().ycx((com.bytedance.sdk.openadsdk.ycx.lud.ycx) null);
            av.ycx().ycx((com.bytedance.sdk.openadsdk.ycx.sya.zb) null);
        } else if (!TextUtils.isEmpty(this.kgy)) {
            av.ycx().ycx(this.kgy, isFinishing(), isChangingConfigurations());
        }
        dy.ycx();
        dwi.ycx().ycx(String.valueOf(hashCode()));
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity
    public boolean dj() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity
    public void h_() {
        lud();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        zb zbVar = this.ycx;
        if (zbVar != null) {
            zbVar.ycx((Activity) this);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        lud();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x004f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0076 A[Catch: all -> 0x006d, TryCatch #0 {all -> 0x006d, blocks: (B:12:0x0053, B:14:0x0061, B:16:0x0067, B:19:0x006f, B:21:0x0076, B:22:0x007d), top: B:26:0x0053 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0053 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        long longExtra;
        com.bytedance.sdk.openadsdk.ycx.lud.ycx ycxVarYcx;
        com.bytedance.sdk.openadsdk.ycx.sya.zb zbVarZb;
        tn tnVarYcx;
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (bundle == null) {
            if (intent != null) {
                this.kgy = intent.getStringExtra("single_process_listener_key");
                this.zb = intent.getBooleanExtra("enable_new_arch", false);
                longExtra = intent.getLongExtra("start_show_time", SystemClock.elapsedRealtime());
            }
            ycxVarYcx = ycx(this.kgy);
            zbVarZb = zb(this.kgy);
            tnVarYcx = com.bytedance.sdk.openadsdk.component.reward.ycx.sya.ycx(getIntent(), bundle, (com.bytedance.sdk.openadsdk.core.syc.dj.zb) null);
            if (tnVarYcx == null) {
                finish();
                return;
            }
            try {
                tnVarYcx.ycx(longExtra);
                this.ycx = new zb(this, tnVarYcx, this.zb);
                if (bundle != null && tnVarYcx.dc()) {
                    this.ycx.wie();
                }
                this.ycx.ycx(this, bundle, ycxVarYcx, zbVarZb);
                if (bundle != null) {
                    jc.ycx(tnVarYcx, "activity_recreate", tnVarYcx.lud(), "activity_recreate", null);
                }
                com.bytedance.sdk.openadsdk.utils.zb.ycx(tnVarYcx);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oMkSK/fc6WQ8NE", "VOAOhwa9fcI=", 76);
                htf.ycx("BVA", "onCreate: ", th);
                jc.ycx(tnVarYcx, "show_ad_fail", tnVarYcx.lud(), "init_view_crash");
                finish();
                return;
            }
        }
        this.kgy = bundle.getString("single_process_listener_key");
        this.zb = bundle.getBoolean("enable_new_arch", false);
        longExtra = 0;
        ycxVarYcx = ycx(this.kgy);
        zbVarZb = zb(this.kgy);
        tnVarYcx = com.bytedance.sdk.openadsdk.component.reward.ycx.sya.ycx(getIntent(), bundle, (com.bytedance.sdk.openadsdk.core.syc.dj.zb) null);
        if (tnVarYcx == null) {
            finish();
            return;
        }
        tnVarYcx.ycx(longExtra);
        this.ycx = new zb(this, tnVarYcx, this.zb);
        if (bundle != null) {
            this.ycx.wie();
        }
        this.ycx.ycx(this, bundle, ycxVarYcx, zbVarZb);
        if (bundle != null) {
            jc.ycx(tnVarYcx, "activity_recreate", tnVarYcx.lud(), "activity_recreate", null);
        }
        com.bytedance.sdk.openadsdk.utils.zb.ycx(tnVarYcx);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        zb();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        zb zbVar = this.ycx;
        if (zbVar != null) {
            zbVar.sya(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        zb zbVar = this.ycx;
        if (zbVar != null) {
            zbVar.zb(this);
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (!TextUtils.isEmpty(this.kgy)) {
            bundle.putString("single_process_listener_key", this.kgy);
        }
        bundle.putBoolean("enable_new_arch", this.zb);
        zb zbVar = this.ycx;
        if (zbVar != null) {
            int iYcx = av.ycx().ycx(zbVar.ycx());
            this.sya = iYcx;
            this.ycx.ycx(this, bundle, iYcx);
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        if (this.sya >= 0) {
            av.ycx().sya(this.sya);
            this.sya = -1;
        }
        zb zbVar = this.ycx;
        if (zbVar != null) {
            zbVar.ycx(this);
        }
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        zb zbVar = this.ycx;
        if (zbVar != null) {
            zbVar.dj(this);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        zb zbVar = this.ycx;
        if (zbVar != null) {
            zbVar.ycx(z);
        }
    }

    public com.bytedance.sdk.openadsdk.ycx.lud.ycx ycx(String str) {
        if (!this.zb) {
            return av.ycx().zb();
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (com.bytedance.sdk.openadsdk.ycx.lud.ycx) av.ycx().ycx(str, com.bytedance.sdk.openadsdk.ycx.lud.ycx.class);
    }

    public com.bytedance.sdk.openadsdk.ycx.sya.zb zb(String str) {
        if (!this.zb) {
            return av.ycx().sya();
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (com.bytedance.sdk.openadsdk.ycx.sya.zb) av.ycx().ycx(str, com.bytedance.sdk.openadsdk.ycx.sya.zb.class);
    }

    private void zb() {
        if (this.dj.compareAndSet(false, true)) {
            zb zbVar = this.ycx;
            if (zbVar != null) {
                zbVar.lud(this);
            }
            sya();
        }
    }
}
