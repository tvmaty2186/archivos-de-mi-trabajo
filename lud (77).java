package com.bytedance.sdk.component.fby.ycx;

import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.htf;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
final class lud {
    private static volatile lud ycx;
    private volatile Handler sya;
    private volatile HandlerThread zb;

    private lud() {
        zb();
    }

    private boolean sya() {
        return (this.zb == null || this.sya == null || !this.zb.isAlive()) ? false : true;
    }

    public static lud ycx() {
        if (ycx == null) {
            synchronized (lud.class) {
                try {
                    if (ycx == null) {
                        ycx = new lud();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ycx;
    }

    private void zb() {
        try {
            if (sya()) {
                return;
            }
            this.zb = new HandlerThread("csj_dispatch_msg") { // from class: com.bytedance.sdk.component.fby.ycx.lud.1
                boolean ycx = false;

                @Override // java.lang.Thread
                public synchronized void start() {
                    if (this.ycx) {
                        return;
                    }
                    this.ycx = true;
                    super.start();
                }
            };
            this.zb.start();
            this.sya = new Handler(this.zb.getLooper());
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5gZsi1a6mOdArJty4VY", "b9oJnBCsaNODQuNVnhShLA==", "T/w0thG5aNOFYtZTiB2lOg==", 60);
            htf.ycx("TTDispatchThread", "new handlerThread error", th);
        }
    }

    public void ycx(Runnable runnable) {
        Handler handler;
        if (sya() && (handler = this.sya) != null) {
            handler.post(runnable);
        } else {
            runnable.run();
        }
    }
}
