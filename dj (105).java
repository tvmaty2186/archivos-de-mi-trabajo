package com.bytedance.adsdk.zb.lt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class dj {
    private float ycx;
    private int zb;

    public void ycx(float f) {
        float f2 = this.ycx + f;
        this.ycx = f2;
        int i2 = this.zb + 1;
        this.zb = i2;
        if (i2 == Integer.MAX_VALUE) {
            this.ycx = f2 / 2.0f;
            this.zb = i2 / 2;
        }
    }
}
