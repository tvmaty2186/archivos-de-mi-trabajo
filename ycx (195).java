package com.bytedance.sdk.component.fby.ycx;

import android.os.Handler;
import com.bytedance.sdk.component.utils.fby;
import com.bytedance.sdk.component.utils.tru;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx {
    private final dj<zb> ycx;
    private Handler zb;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.fby.ycx.ycx$ycx, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class C0070ycx {
        private static final ycx ycx = new ycx();
    }

    private ycx() {
        this.ycx = dj.ycx(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(final Handler handler, final Handler handler2) {
        if (!handler.getLooper().getQueue().isIdle()) {
            handler2.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.fby.ycx.ycx.1
                @Override // java.lang.Runnable
                public void run() {
                    ycx.this.ycx(handler, handler2);
                }
            }, 1000L);
        } else {
            handler.removeCallbacksAndMessages(null);
            handler.getLooper().quit();
        }
    }

    public Handler zb() {
        if (this.zb == null) {
            synchronized (ycx.class) {
                try {
                    if (this.zb == null) {
                        this.zb = ycx("csj_io_handler");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.zb;
    }

    private zb zb(tru.ycx ycxVar, String str) {
        return new zb(fby.ycx(str), ycxVar);
    }

    public static ycx ycx() {
        return C0070ycx.ycx;
    }

    public tru ycx(tru.ycx ycxVar, final String str) {
        zb zbVar = (zb) this.ycx.ycx();
        if (zbVar != null) {
            zbVar.ycx(ycxVar);
            zbVar.post(new Runnable() { // from class: com.bytedance.sdk.component.fby.ycx.ycx.2
                @Override // java.lang.Runnable
                public void run() {
                    Thread.currentThread().setName(str);
                }
            });
            return zbVar;
        }
        return zb(ycxVar, str);
    }

    public tru ycx(String str) {
        return ycx((tru.ycx) null, str);
    }

    public boolean ycx(tru truVar) {
        if (!(truVar instanceof zb)) {
            return false;
        }
        zb zbVar = (zb) truVar;
        if (this.ycx.ycx(zbVar)) {
            return true;
        }
        zbVar.zb();
        return true;
    }
}
