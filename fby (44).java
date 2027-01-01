package com.bytedance.sdk.component.utils;

import android.os.HandlerThread;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class fby {
    public static volatile boolean ycx;
    private static HandlerThread zb;

    public static HandlerThread ycx(String str, int i2) {
        if (ycx) {
            return zb;
        }
        try {
            HandlerThread handlerThread = new HandlerThread(str, i2) { // from class: com.bytedance.sdk.component.utils.fby.1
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
            handlerThread.start();
            return handlerThread;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "c+8jkQ+5e/OIWNJciCS0IVf9", "SO8rkCCubMaUT/9cghWsLUnaJYcGvW0=", 41);
            htf.ycx("HandlerThreadUtils", "new handlerThread error", th);
            return zb;
        }
    }

    public static HandlerThread ycx(String str) {
        return ycx(str, 0);
    }

    public static void ycx(HandlerThread handlerThread) {
        zb = handlerThread;
    }
}
