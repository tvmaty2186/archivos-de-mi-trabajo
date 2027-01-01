package com.bytedance.sdk.component.lt.ycx.ul;

import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.sdk.component.lt.ycx.lud;
import com.bytedance.sdk.component.lt.ycx.ul;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx {
    private static int sya = 3000;
    private static volatile HandlerThread ycx;
    private static volatile Handler zb;

    static {
        sya();
    }

    private static void sya() {
        HandlerThread handlerThreadYcx;
        lud ludVarSyc = ul.lt().syc();
        if (ludVarSyc != null && (handlerThreadYcx = ludVarSyc.ycx("csj_ad_log", 10)) != null) {
            ycx = handlerThreadYcx;
            return;
        }
        HandlerThread handlerThread = new HandlerThread("csj_ad_log", 10);
        ycx = handlerThread;
        handlerThread.start();
    }

    public static Handler ycx() {
        if (ycx == null || !ycx.isAlive()) {
            synchronized (ycx.class) {
                try {
                    if (ycx == null || !ycx.isAlive()) {
                        sya();
                        zb = new Handler(ycx.getLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (zb == null) {
            synchronized (ycx.class) {
                try {
                    if (zb == null) {
                        zb = new Handler(ycx.getLooper());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return zb;
    }

    public static int zb() {
        if (sya <= 0) {
            sya = 3000;
        }
        return sya;
    }
}
