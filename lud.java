package com.bytedance.ycx.ycx;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lud {
    public static int ycx() {
        long jMaxMemory = Runtime.getRuntime().maxMemory();
        long jFreeMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        if (jMaxMemory == 0) {
            return -1;
        }
        return 100 - ((int) ((jFreeMemory * 100.0f) / jMaxMemory));
    }

    public static float ycx(boolean z) {
        int iYcx = ycx();
        if (iYcx < 0) {
            return 1.0f;
        }
        if (iYcx < 30) {
            return z ? 0.1f : 2.0f;
        }
        if (iYcx < 60) {
            return z ? 0.5f : 1.5f;
        }
        return 1.0f;
    }
}
