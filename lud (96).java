package com.bytedance.adsdk.ugeno.zb.zb;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
final class lud {
    private static HandlerThread ycx;
    private static Handler zb;
    private volatile int ea;
    private volatile boolean fby;
    private volatile int jc;
    private long jw;
    private final dj sya;
    private lt dj = new lt();
    private lt lud = new lt();
    private lt lt = new lt();
    private final Object ul = new Object();
    private final Runnable ok = new Runnable() { // from class: com.bytedance.adsdk.ugeno.zb.zb.lud.1
        @Override // java.lang.Runnable
        public void run() {
            float f;
            if (lud.this.fby) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (lud.this.jw == 0) {
                    f = 0.016f;
                } else {
                    f = (jUptimeMillis - lud.this.jw) / 1000.0f;
                    if (f > 0.033333335f) {
                        f = 0.033333335f;
                    }
                }
                lud.this.jw = jUptimeMillis;
                lud.this.sya.ycx(lud.this.jc, lud.this.ea);
                lud.this.sya.ycx(f);
                lud.this.sya.ycx(lud.this.dj);
                synchronized (lud.this.ul) {
                    lt ltVar = lud.this.lud;
                    lud ludVar = lud.this;
                    ludVar.lud = ludVar.dj;
                    lud.this.dj = ltVar;
                }
                if (lud.this.fby) {
                    lud.fby().postDelayed(this, 16L);
                }
            }
        }
    };

    public lud(zb zbVar) {
        this.sya = new dj(zbVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized Handler fby() {
        try {
            if (ycx == null) {
                HandlerThread handlerThread = new HandlerThread("ugen-particle-physics", 10);
                ycx = handlerThread;
                handlerThread.start();
                zb = new Handler(ycx.getLooper());
            }
        } catch (Throwable th) {
            throw th;
        }
        return zb;
    }

    public void dj() {
        if (this.fby) {
            return;
        }
        this.fby = true;
        this.jw = 0L;
        fby().post(this.ok);
    }

    public void lt() {
        lud();
        synchronized (this.ul) {
            this.dj = new lt();
            this.lud = new lt();
            this.lt = new lt();
        }
    }

    public void lud() {
        this.fby = false;
        fby().removeCallbacks(this.ok);
    }

    public zb.dj[] sya() {
        return this.sya.ycx();
    }

    public lt ycx() {
        lt ltVar;
        synchronized (this.ul) {
            lt ltVar2 = this.lt;
            ltVar = this.lud;
            this.lt = ltVar;
            this.lud = ltVar2;
        }
        return ltVar;
    }

    public zb zb() {
        return this.sya.zb();
    }

    public void ycx(int i2, int i3) {
        this.jc = i2;
        this.ea = i3;
    }
}
