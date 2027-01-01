package com.bytedance.adsdk.ycx.zb.sya.ycx;

import java.util.Deque;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class lt {
    public char ycx(int i2, String str) {
        if (i2 >= str.length()) {
            return (char) 26;
        }
        return str.charAt(i2);
    }

    public abstract int ycx(String str, int i2, Deque<com.bytedance.adsdk.ycx.zb.zb.ycx> deque, com.bytedance.adsdk.ycx.zb.sya.ycx ycxVar);

    public int zb(int i2, String str) {
        while (com.bytedance.adsdk.ycx.zb.lud.ycx.ycx(ycx(i2, str))) {
            i2++;
        }
        return i2;
    }
}
