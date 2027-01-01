package com.bytedance.sdk.component.utils;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class jw {
    private static volatile Handler ycx;

    public static Handler ycx() {
        return com.bytedance.sdk.component.fby.ycx.ycx.ycx().zb();
    }

    public static Handler zb() {
        if (ycx == null) {
            synchronized (jw.class) {
                try {
                    if (ycx == null) {
                        ycx = new Handler(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ycx;
    }
}
