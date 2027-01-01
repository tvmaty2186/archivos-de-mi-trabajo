package com.bytedance.adsdk.ugeno.fby;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class jc implements Runnable {
    private WeakReference<Runnable> ycx;

    public jc(Runnable runnable) {
        this.ycx = new WeakReference<>(runnable);
    }

    @Override // java.lang.Runnable
    public void run() {
        Runnable runnable = this.ycx.get();
        if (runnable != null) {
            runnable.run();
        }
    }
}
