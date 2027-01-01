package com.bytedance.sdk.openadsdk.oty.ycx;

import android.os.Handler;
import android.os.SystemClock;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.bytedance.sdk.openadsdk.utils.yzp;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb {
    private final tn zb;
    private int ycx = sya.zb;
    private final AtomicBoolean sya = new AtomicBoolean(false);
    private final AtomicBoolean dj = new AtomicBoolean(true);
    private final AtomicInteger lud = new AtomicInteger(0);
    private long lt = 0;
    private long ul = 0;
    private final Runnable fby = new Runnable() { // from class: com.bytedance.sdk.openadsdk.oty.ycx.zb.3
        @Override // java.lang.Runnable
        public void run() {
            zb.this.dj();
        }
    };

    public zb(tn tnVar) {
        this.zb = tnVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dj() {
        if (this.sya.compareAndSet(false, true)) {
            zb();
            final long jElapsedRealtime = (SystemClock.elapsedRealtime() - this.lt) + this.ul;
            this.ul = jElapsedRealtime;
            yzp.zb(new com.bytedance.sdk.component.fby.zb.sya("ev_tracker") { // from class: com.bytedance.sdk.openadsdk.oty.ycx.zb.1
                @Override // java.lang.Runnable
                public void run() {
                    String strYcx = oby.ycx(zb.this.zb);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("ev_wait_time_server", zb.this.zb.nfe() * 1000);
                        jSONObject.put("ev_wait_time_client", jElapsedRealtime);
                    } catch (JSONException e) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5gDoStQoCiD", "a88KsBWIe8aDQdJPyEA=", "Sfsj", 73);
                        htf.sya("EvTracker", e.getMessage());
                    }
                    com.bytedance.sdk.openadsdk.dj.sya.zb(zb.this.zb, strYcx, zb.this.zb.vd(), jSONObject);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lt() {
        if (this.lud.get() != 1 || this.lt == 0) {
            return;
        }
        Handler handlerYcx = ycx.ycx();
        if (handlerYcx != null) {
            handlerYcx.removeCallbacks(this.fby);
        }
        this.ul = (SystemClock.elapsedRealtime() - this.lt) + this.ul;
        this.lt = 0L;
        this.lud.set(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lud() {
        if (this.lud.get() == 2) {
            this.lt = SystemClock.elapsedRealtime();
            Handler handlerYcx = ycx.ycx();
            if (handlerYcx != null) {
                handlerYcx.postDelayed(this.fby, ((long) this.ycx) - this.ul);
            }
            this.lud.set(1);
        }
    }

    public boolean sya() {
        return this.lud.get() == 3;
    }

    public void ycx() {
        if (this.lud.get() != 0) {
            return;
        }
        this.ycx = this.zb.nfe() * 1000;
        this.lud.set(1);
        this.lt = SystemClock.elapsedRealtime();
        Handler handlerYcx = ycx.ycx();
        if (handlerYcx != null) {
            handlerYcx.postDelayed(this.fby, this.ycx);
        }
    }

    public void zb() {
        this.lud.set(3);
        Handler handlerYcx = ycx.ycx();
        if (handlerYcx != null) {
            handlerYcx.removeCallbacks(this.fby);
        }
    }

    public void ycx(final int i2) {
        Handler handlerYcx;
        if (this.lud.get() == 3 || (handlerYcx = ycx.ycx()) == null) {
            return;
        }
        handlerYcx.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.oty.ycx.zb.2
            @Override // java.lang.Runnable
            public void run() {
                if (i2 == 4 && zb.this.dj.get()) {
                    zb.this.lud();
                    return;
                }
                int i3 = i2;
                if (i3 == 8) {
                    zb.this.lt();
                } else if (i3 == 5) {
                    zb.this.dj();
                }
            }
        });
    }

    public void ycx(boolean z) {
        this.dj.set(z);
    }
}
