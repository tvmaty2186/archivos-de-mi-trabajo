package com.bytedance.adsdk.zb.ul;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class sya {
    private float ycx;
    private float zb;

    public sya(float f, float f2) {
        this.ycx = f;
        this.zb = f2;
    }

    public String toString() {
        return ycx() + "x" + zb();
    }

    public void ycx(float f, float f2) {
        this.ycx = f;
        this.zb = f2;
    }

    public boolean zb(float f, float f2) {
        return this.ycx == f && this.zb == f2;
    }

    public float ycx() {
        return this.ycx;
    }

    public sya() {
        this(1.0f, 1.0f);
    }

    public float zb() {
        return this.zb;
    }
}
