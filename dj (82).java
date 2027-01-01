package com.bytedance.sdk.component.ul.sya;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class dj {
    private ycx ycx;
    private zb zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class sya {
        private static final dj ycx = new dj();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum ycx {
        DEBUG,
        INFO,
        ERROR,
        OFF
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface zb {
    }

    private dj() {
        this.ycx = ycx.OFF;
        this.zb = new com.bytedance.sdk.component.ul.sya.zb();
    }

    public static void ycx(ycx ycxVar) {
        synchronized (dj.class) {
            sya.ycx.ycx = ycxVar;
        }
    }
}
