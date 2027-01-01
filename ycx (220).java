package com.bytedance.adsdk.ycx.zb.ycx;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx {
    private String ycx;
    private Object[] zb;

    public String toString() {
        return "MethodResult{methodName='" + this.ycx + "', args=" + Arrays.toString(this.zb) + '}';
    }

    public String ycx() {
        return this.ycx;
    }

    public Object[] zb() {
        return this.zb;
    }

    public void ycx(String str) {
        this.ycx = str;
    }

    public void ycx(Object[] objArr) {
        this.zb = objArr;
    }
}
