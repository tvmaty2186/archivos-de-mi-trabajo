package com.bytedance.sdk.component.jw.ycx;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx {
    private static volatile ycx zb;
    private volatile zb ycx;

    private ycx() {
    }

    public static ycx ycx() {
        if (zb == null) {
            synchronized (ycx.class) {
                try {
                    if (zb == null) {
                        zb = new ycx();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return zb;
    }

    public zb zb() {
        return this.ycx;
    }

    public void ycx(zb zbVar) {
        this.ycx = zbVar;
    }
}
