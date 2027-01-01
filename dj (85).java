package com.bytedance.sdk.component.lt.ycx.zb;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.component.lt.ycx.lud;
import com.bytedance.sdk.component.lt.ycx.ul;
import java.util.Comparator;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class dj {
    private final Comparator<com.bytedance.sdk.component.lt.ycx.dj.ycx> ea;
    private volatile Handler jc;
    private volatile com.bytedance.sdk.component.lt.ycx.zb.zb.sya jw;
    private final PriorityBlockingQueue<com.bytedance.sdk.component.lt.ycx.dj.ycx> ok;
    public static final dj ycx = new dj();
    public static final com.bytedance.sdk.component.lt.ycx.zb.ycx.ycx dj = new com.bytedance.sdk.component.lt.ycx.zb.ycx.ycx();
    public static final AtomicLong lud = new AtomicLong(0);
    public static final AtomicLong lt = new AtomicLong(0);
    public static final long ul = System.currentTimeMillis();
    public static long fby = 0;
    public volatile boolean zb = false;
    public volatile boolean sya = false;

    private dj() {
        Comparator<com.bytedance.sdk.component.lt.ycx.dj.ycx> comparator = new Comparator<com.bytedance.sdk.component.lt.ycx.dj.ycx>() { // from class: com.bytedance.sdk.component.lt.ycx.zb.dj.1
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
            public int compare(com.bytedance.sdk.component.lt.ycx.dj.ycx ycxVar, com.bytedance.sdk.component.lt.ycx.dj.ycx ycxVar2) {
                return dj.this.ycx(ycxVar, ycxVar2);
            }
        };
        this.ea = comparator;
        this.ok = new PriorityBlockingQueue<>(8, comparator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int ycx(com.bytedance.sdk.component.lt.ycx.dj.ycx ycxVar, com.bytedance.sdk.component.lt.ycx.dj.ycx ycxVar2) {
        long jYcx;
        long jZb;
        long jZb2;
        long jYcx2;
        if (ycxVar == null) {
            return ycxVar2 == null ? 0 : -1;
        }
        if (ycxVar2 == null) {
            return 1;
        }
        if (ycxVar.lud() != ycxVar2.lud()) {
            return ycxVar.lud() - ycxVar2.lud();
        }
        if (ycxVar.ycx() != null) {
            jYcx = ycxVar.ycx().ycx();
            jZb = ycxVar.ycx().zb();
        } else {
            jYcx = 0;
            jZb = 0;
        }
        if (ycxVar2.ycx() != null) {
            jYcx2 = ycxVar2.ycx().ycx();
            jZb2 = ycxVar2.ycx().zb();
        } else {
            jZb2 = 0;
            jYcx2 = 0;
        }
        if (jYcx == 0 || jYcx2 == 0) {
            return 0;
        }
        long j = jYcx - jYcx2;
        if (Math.abs(j) > 2147483647L) {
            return 0;
        }
        if (j != 0) {
            return (int) j;
        }
        if (jZb == 0 || jZb2 == 0) {
            return 0;
        }
        return (int) (jZb - jZb2);
    }

    public boolean dj() {
        try {
            if (this.jw != null || com.bytedance.sdk.component.lt.ycx.zb.zb()) {
                return false;
            }
            synchronized (this) {
                if (this.jw != null) {
                    return false;
                }
                this.jw = new com.bytedance.sdk.component.lt.ycx.zb.zb.sya(this.ok);
                this.jw.start();
                return true;
            }
        } catch (Throwable th) {
            th.getMessage();
            return false;
        }
    }

    public void lud() {
        com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(dj.kgy(), 1);
        final com.bytedance.sdk.component.lt.ycx.zb.zb.sya syaVar = this.jw;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            if (syaVar != null) {
                syaVar.sya(2);
                return;
            }
            return;
        }
        lud ludVarSyc = ul.lt().syc();
        if (ludVarSyc != null) {
            Executor executorDj = ludVarSyc.dj();
            if (executorDj == null) {
                executorDj = ludVarSyc.lud();
            }
            if (executorDj != null) {
                executorDj.execute(new com.bytedance.sdk.component.lt.ycx.lud.lud("flush") { // from class: com.bytedance.sdk.component.lt.ycx.zb.dj.3
                    @Override // java.lang.Runnable
                    public void run() {
                        com.bytedance.sdk.component.lt.ycx.zb.zb.sya syaVar2 = syaVar;
                        if (syaVar2 != null) {
                            syaVar2.sya(2);
                        }
                    }
                });
            }
        }
    }

    public void sya() {
        if (this.jw == null || !this.jw.isAlive()) {
            return;
        }
        synchronized (this) {
            try {
                if (this.jw != null && this.jw.isAlive()) {
                    if (this.jc != null) {
                        this.jc.removeCallbacksAndMessages(null);
                    }
                    this.jw.ycx(false);
                    this.jw.quitSafely();
                    this.jw = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void zb() {
        dj();
        lud();
    }

    public PriorityBlockingQueue<com.bytedance.sdk.component.lt.ycx.dj.ycx> ycx() {
        return this.ok;
    }

    public void ycx(Handler handler) {
        this.jc = handler;
    }

    public void ycx(com.bytedance.sdk.component.lt.ycx.dj.ycx ycxVar, int i2) {
        dj();
        lud ludVarSyc = ul.lt().syc();
        com.bytedance.sdk.component.lt.ycx.zb.zb.sya syaVar = this.jw;
        if (syaVar != null) {
            ycx(ludVarSyc, ycxVar);
            syaVar.ycx(ycxVar, ycxVar.lud() == 4);
        }
    }

    private void ycx(final lud ludVar, com.bytedance.sdk.component.lt.ycx.dj.ycx ycxVar) {
        if (ludVar != null) {
            try {
                if (ludVar.ul()) {
                    final long jZb = (ycxVar == null || ycxVar.ycx() == null) ? 0L : ycxVar.ycx().zb();
                    if (jZb == 1) {
                        fby = System.currentTimeMillis();
                    }
                    AtomicLong atomicLongHpv = dj.hpv();
                    com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(atomicLongHpv, 1);
                    if (atomicLongHpv.get() == 200) {
                        if (Looper.getMainLooper() == Looper.myLooper()) {
                            Executor executorDj = ludVar.dj();
                            if (executorDj == null) {
                                executorDj = ludVar.lud();
                            }
                            if (executorDj != null) {
                                executorDj.execute(new com.bytedance.sdk.component.lt.ycx.lud.lud("report") { // from class: com.bytedance.sdk.component.lt.ycx.zb.dj.2
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        dj.this.ycx(ludVar, jZb);
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        ycx(ludVar, jZb);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(lud ludVar, long j) {
        com.bytedance.sdk.component.lt.ycx.zb.zb.sya syaVar = this.jw;
        if (ludVar == null || syaVar == null) {
            return;
        }
        com.bytedance.sdk.component.lt.ycx.zb.ycx.ycx ycxVar = dj;
        syaVar.ycx(ludVar.ycx(ycxVar.zb(j)), true);
        ycxVar.yi();
    }
}
