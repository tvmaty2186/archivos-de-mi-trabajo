package com.bytedance.sdk.openadsdk.core.model;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class thx {
    private long ycx = 10000;
    private long zb = 10000;
    private long sya = 10;
    private long dj = 20;
    private String lud = "";

    public void dj(long j) {
        if (j < 0) {
            this.dj = 20L;
        } else {
            this.dj = j;
        }
    }

    public String lud() {
        return this.lud;
    }

    public void sya(long j) {
        if (j <= 0) {
            this.sya = 10L;
        } else {
            this.sya = j;
        }
    }

    public void ycx(long j) {
        if (j <= 0) {
            this.ycx = 10L;
        } else {
            this.ycx = j;
        }
    }

    public void zb(long j) {
        if (j < 0) {
            this.zb = 20L;
        } else {
            this.zb = j;
        }
    }

    public long dj() {
        return this.dj;
    }

    public long sya() {
        return this.sya;
    }

    public long ycx() {
        return this.ycx;
    }

    public long zb() {
        return this.zb;
    }

    public void ycx(String str) {
        this.lud = str;
    }
}
