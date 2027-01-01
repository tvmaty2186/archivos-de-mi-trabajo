package com.bytedance.sdk.openadsdk.component.fby;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class ycx {
    private boolean dj;
    private long lud;
    private long sya;
    private float ycx;
    private long zb;

    public long dj() {
        return this.sya;
    }

    public long sya() {
        return this.zb;
    }

    public void ycx(float f) {
        StringBuilder sb = new StringBuilder("setTotalTime() called with: time = [");
        sb.append(f);
        sb.append("]");
        this.ycx = f;
    }

    public float zb() {
        return this.ycx;
    }

    public void sya(long j) {
        this.sya = j;
    }

    public void zb(long j) {
        this.zb = j;
    }

    public long ycx() {
        return this.lud;
    }

    public void ycx(long j) {
        this.lud = j;
    }

    public void ycx(boolean z) {
        this.dj = z;
    }
}
