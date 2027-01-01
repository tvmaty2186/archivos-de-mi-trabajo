package com.bytedance.sdk.openadsdk.core.model;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class uh {
    public static int ycx = 1;
    public static int zb = 2;
    private int sya = 5;
    private int dj = 30;
    private int lud = 70;
    private int lt = 1;
    private int ul = ycx;
    private int fby = 0;
    private int jw = 0;
    private int jc = 3;

    public int dj() {
        return this.sya;
    }

    public int fby() {
        return this.ul;
    }

    public int lt() {
        return this.lud;
    }

    public int lud() {
        return this.dj;
    }

    public int sya() {
        return this.fby;
    }

    public int ul() {
        return this.lt;
    }

    public boolean ycx(boolean z) {
        int i2 = this.fby;
        if (z) {
            return i2 == 1 || i2 == 3;
        }
        return i2 == 3 || i2 == 2;
    }

    public int zb() {
        return this.jw;
    }

    public void dj(int i2) {
        this.sya = i2;
    }

    public void fby(int i2) {
        this.ul = i2;
    }

    public void lt(int i2) {
        this.lud = i2;
    }

    public void lud(int i2) {
        this.dj = i2;
    }

    public void sya(int i2) {
        this.fby = i2;
    }

    public void ul(int i2) {
        this.lt = i2;
    }

    public void zb(int i2) {
        this.jw = i2;
    }

    public void ycx(int i2) {
        this.jc = i2;
    }

    public int ycx() {
        return this.jc;
    }
}
