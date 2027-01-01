package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.explorestack.protobuf.openrtb.LossReason;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class jw implements xkz, Runnable {
    private boolean fby;
    private syc jw;
    private boolean lt;
    private long lud;
    private final ycx ul;
    private final Activity zb;
    private int dj = 5000;
    private final AtomicBoolean jc = new AtomicBoolean(false);
    private final Handler sya = new Handler(Looper.getMainLooper());
    private View ycx = lud();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface ycx {
        View ycx();

        void zb();
    }

    private jw(Activity activity, ycx ycxVar) {
        this.ul = ycxVar;
        this.zb = activity;
    }

    private void fby() {
        ViewParent parent = this.ycx.getParent();
        if (parent instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup.indexOfChild(this.ycx) != viewGroup.getChildCount() - 1) {
                this.ycx.bringToFront();
            }
        }
    }

    private void lt() {
        this.fby = false;
        this.lud = SystemClock.elapsedRealtime();
        Handler handler = this.sya;
        if (handler != null) {
            handler.postDelayed(this, this.dj);
        }
    }

    private View lud() {
        ycx ycxVar = this.ul;
        if (ycxVar != null) {
            return ycxVar.ycx();
        }
        return null;
    }

    private void ul() {
        Activity activity;
        View childAt;
        if (this.lt || (activity = this.zb) == null || activity.isFinishing() || this.zb.isDestroyed()) {
            return;
        }
        if (this.ycx == null) {
            this.ycx = lud();
        }
        View view = this.ycx;
        if (view != null) {
            if (zb(view)) {
                ycx(this.ycx);
                View view2 = this.ycx;
                if ((view2 instanceof ViewGroup) && ((ViewGroup) view2).getChildCount() > 0 && (childAt = ((ViewGroup) this.ycx).getChildAt(0)) != null && zb(childAt)) {
                    ycx(childAt);
                }
                ycx ycxVar = this.ul;
                if (ycxVar != null) {
                    ycxVar.zb();
                }
                syc sycVar = this.jw;
                if (sycVar != null) {
                    sycVar.ycx();
                }
            }
            fby();
        }
        this.lt = true;
    }

    @Override // com.bytedance.sdk.openadsdk.utils.xkz
    public void dj() {
        this.jc.set(false);
        this.fby = false;
        this.lt = false;
        this.dj = 0;
        Handler handler = this.sya;
        if (handler != null) {
            try {
                handler.removeCallbacks(this);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "eOIihgaefNOURdl+gx+0OlTiIZAR", "Ses+kBc=", 225);
                com.bytedance.sdk.component.utils.htf.sya(th.getMessage(), new Object[0]);
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        ul();
    }

    @Override // com.bytedance.sdk.openadsdk.utils.xkz
    public void sya() {
        if (this.lt) {
            return;
        }
        this.lt = true;
        Handler handler = this.sya;
        if (handler != null) {
            try {
                handler.removeCallbacks(this);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "eOIihgaefNOURdl+gx+0OlTiIZAR", "X+s+gRGzcA==", LossReason.LOSS_REASON_CREATIVE_FILTERED_ANIMATION_TOO_LONG_VALUE);
                com.bytedance.sdk.component.utils.htf.sya(th.getMessage(), new Object[0]);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.utils.xkz
    public void ycx(long j) {
        this.jc.get();
        if (this.jc.compareAndSet(false, true)) {
            if (j < 0) {
                j = 0;
            }
            this.dj = (int) (((long) this.dj) + j);
            lt();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.utils.xkz
    public void zb() {
        if (this.lud <= 0 || this.lt) {
            return;
        }
        if (!this.fby) {
            this.dj = (int) (((long) this.dj) - (SystemClock.elapsedRealtime() - this.lud));
        }
        this.fby = true;
        if (this.dj <= 0) {
            ul();
            return;
        }
        Handler handler = this.sya;
        if (handler != null) {
            try {
                handler.removeCallbacks(this);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "eOIihgaefNOURdl+gx+0OlTiIZAR", "S+84hgY=", 130);
                com.bytedance.sdk.component.utils.htf.sya(th.getMessage(), new Object[0]);
            }
        }
    }

    public static xkz ycx(Activity activity, ycx ycxVar) {
        return new jw(activity, ycxVar);
    }

    @Override // com.bytedance.sdk.openadsdk.utils.xkz
    public void ycx(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar, long j) {
        if (zbVar == null) {
            return;
        }
        if (j < 0) {
            j = 0;
        }
        int iYcx = com.bytedance.sdk.openadsdk.dv.lud.ycx(zbVar);
        if (iYcx >= 0) {
            ycx(iYcx);
            ycx(j);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.utils.xkz
    public void ycx() {
        if (this.lud == 0 || !this.fby) {
            return;
        }
        lt();
    }

    private void ycx(View view) {
        view.setVisibility(0);
        view.setAlpha(1.0f);
    }

    @Override // com.bytedance.sdk.openadsdk.utils.xkz
    public void ycx(int i2) {
        this.dj = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.utils.xkz
    public void ycx(syc sycVar) {
        this.jw = sycVar;
    }

    private boolean zb(View view) {
        if (view == null) {
            return true;
        }
        return !view.isShown() || ((double) view.getAlpha()) <= 0.9d;
    }
}
