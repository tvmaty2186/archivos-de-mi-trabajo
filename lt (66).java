package com.bytedance.sdk.component.fby.ycx;

import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class lt {
    public final Handler ycx;

    public lt(Handler handler) {
        this.ycx = handler;
    }

    public void sya(Runnable runnable) {
        lud.ycx().ycx(runnable);
    }

    public void ycx(final Runnable runnable) {
        if (ycx()) {
            sya(new Runnable() { // from class: com.bytedance.sdk.component.fby.ycx.lt.1
                @Override // java.lang.Runnable
                public void run() {
                    Handler handler = lt.this.ycx;
                    if (handler != null) {
                        handler.post(runnable);
                    }
                }
            });
            return;
        }
        Handler handler = this.ycx;
        if (handler != null) {
            handler.post(runnable);
        }
    }

    public abstract boolean ycx();

    public void zb(final Runnable runnable) {
        if (ycx()) {
            sya(new Runnable() { // from class: com.bytedance.sdk.component.fby.ycx.lt.2
                @Override // java.lang.Runnable
                public void run() {
                    Handler handler = lt.this.ycx;
                    if (handler != null) {
                        handler.removeCallbacks(runnable);
                    }
                }
            });
            return;
        }
        Handler handler = this.ycx;
        if (handler != null) {
            handler.removeCallbacks(runnable);
        }
    }

    public void ycx(final Runnable runnable, final long j) {
        if (ycx()) {
            sya(new Runnable() { // from class: com.bytedance.sdk.component.fby.ycx.lt.3
                @Override // java.lang.Runnable
                public void run() {
                    Handler handler = lt.this.ycx;
                    if (handler != null) {
                        handler.postDelayed(runnable, j);
                    }
                }
            });
            return;
        }
        Handler handler = this.ycx;
        if (handler != null) {
            handler.postDelayed(runnable, j);
        }
    }
}
