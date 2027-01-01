package com.bytedance.sdk.component.zb.ycx;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class lt {
    private final String[] ycx;

    public lt(String[] strArr) {
        this.ycx = strArr;
    }

    public String ycx(int i2) {
        return this.ycx[i2 * 2];
    }

    public String zb(int i2) {
        return this.ycx[(i2 * 2) + 1];
    }

    public int ycx() {
        return this.ycx.length / 2;
    }
}
