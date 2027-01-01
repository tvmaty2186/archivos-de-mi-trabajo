package com.bytedance.sdk.component.adexpress.ycx.ycx;

import com.bytedance.sdk.component.lud.syc;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx {
    private static ycx lud = new ycx();
    private volatile syc dj;
    private volatile lud lt;
    private volatile sya sya;
    private volatile zb ycx;
    private volatile dj zb;

    private ycx() {
    }

    public static ycx ycx() {
        return lud;
    }

    public dj dj() {
        return this.zb;
    }

    public lud lt() {
        return this.lt;
    }

    public syc lud() {
        return this.dj;
    }

    public sya sya() {
        return this.sya;
    }

    public zb zb() {
        return this.ycx;
    }

    public void ycx(zb zbVar) {
        this.ycx = zbVar;
    }

    public void ycx(sya syaVar) {
        this.sya = syaVar;
    }

    public void ycx(dj djVar) {
        this.zb = djVar;
    }

    public void ycx(syc sycVar) {
        this.dj = sycVar;
    }
}
