package com.bytedance.sdk.component.lt.ycx.lt;

import com.bytedance.sdk.component.lt.ycx.ul;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx {
    private static volatile zb ycx;

    public static zb ycx() {
        if (ycx == null) {
            synchronized (zb.class) {
                try {
                    if (ycx == null) {
                        ycx = new sya(ul.lt().lud(), new lt(ul.lt().lud()));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ycx;
    }
}
