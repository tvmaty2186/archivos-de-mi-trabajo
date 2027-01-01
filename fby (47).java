package com.bytedance.adsdk.zb.sya.zb;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class fby {
    private final boolean dj;
    private final com.bytedance.adsdk.zb.sya.ycx.dj sya;
    private final ycx ycx;
    private final com.bytedance.adsdk.zb.sya.ycx.fby zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum ycx {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public fby(ycx ycxVar, com.bytedance.adsdk.zb.sya.ycx.fby fbyVar, com.bytedance.adsdk.zb.sya.ycx.dj djVar, boolean z) {
        this.ycx = ycxVar;
        this.zb = fbyVar;
        this.sya = djVar;
        this.dj = z;
    }

    public boolean dj() {
        return this.dj;
    }

    public com.bytedance.adsdk.zb.sya.ycx.dj sya() {
        return this.sya;
    }

    public ycx ycx() {
        return this.ycx;
    }

    public com.bytedance.adsdk.zb.sya.ycx.fby zb() {
        return this.zb;
    }
}
