package com.bytedance.sdk.openadsdk.oty.ycx;

import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.fby;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {
    private static Handler ycx;
    private static HandlerThread zb;

    public static Handler ycx() {
        try {
            HandlerThread handlerThread = zb;
            if (handlerThread == null || !handlerThread.isAlive()) {
                synchronized (ycx.class) {
                    try {
                        HandlerThread handlerThread2 = zb;
                        if (handlerThread2 == null || !handlerThread2.isAlive()) {
                            zb = fby.ycx("pag_ev");
                            ycx = new Handler(zb.getLooper());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else if (ycx == null) {
                synchronized (ycx.class) {
                    try {
                        if (ycx == null) {
                            ycx = new Handler(zb.getLooper());
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        } catch (Throwable th3) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th3, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5gDoStQoCiD", "a88KsDWJfc6MWQ==", "XOs5vQKybcuFWA==", 31);
        }
        return ycx;
    }
}
