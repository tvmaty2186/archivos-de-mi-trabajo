package com.bytedance.sdk.openadsdk.core.settings;

import android.util.Log;
import com.bytedance.sdk.component.utils.htf;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ul {
    private static final AtomicInteger ycx = new AtomicInteger(1);

    public static void ycx(int i2) {
        boolean z = true;
        if (i2 == 1 || i2 == 2) {
            try {
                AtomicInteger atomicInteger = ycx;
                if (atomicInteger.get() != i2) {
                    try {
                        atomicInteger.set(i2);
                    } catch (Throwable th) {
                        th = th;
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "aOomphS1fcSI", "SPcjljCrYNODQg==", 65);
                        htf.sya("SdkSwitch", th.getMessage());
                    }
                } else {
                    z = false;
                }
            } catch (Throwable th2) {
                th = th2;
                z = false;
            }
            if (z) {
                Log.e("SdkSwitch", "switch status changed: " + ycx());
                if (ycx()) {
                    com.bytedance.sdk.openadsdk.dj.ycx.zb.zb();
                } else {
                    com.bytedance.sdk.openadsdk.dj.ycx.zb.sya();
                }
            }
        }
    }

    public static boolean ycx() {
        return ycx.get() == 1;
    }
}
