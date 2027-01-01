package com.bytedance.adsdk.zb.lt;

import defpackage.y02;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb {
    public static int ycx(float f, int i2, int i3) {
        if (i2 == i3) {
            return i2;
        }
        float f2 = ((i2 >> 24) & 255) / 255.0f;
        float f3 = ((i3 >> 24) & 255) / 255.0f;
        float fZb = zb(((i2 >> 16) & 255) / 255.0f);
        float fZb2 = zb(((i2 >> 8) & 255) / 255.0f);
        float fZb3 = zb((i2 & 255) / 255.0f);
        float fZb4 = zb(((i3 >> 16) & 255) / 255.0f);
        float fZb5 = zb(((i3 >> 8) & 255) / 255.0f);
        float fZb6 = zb((i3 & 255) / 255.0f);
        float fA = y02.a(f3, f2, f, f2);
        float fA2 = y02.a(fZb4, fZb, f, fZb);
        float fA3 = y02.a(fZb5, fZb2, f, fZb2);
        float fA4 = y02.a(fZb6, fZb3, f, fZb3);
        float fYcx = ycx(fA2) * 255.0f;
        float fYcx2 = ycx(fA3) * 255.0f;
        return Math.round(ycx(fA4) * 255.0f) | (Math.round(fYcx) << 16) | (Math.round(fA * 255.0f) << 24) | (Math.round(fYcx2) << 8);
    }

    private static float zb(float f) {
        return f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    private static float ycx(float f) {
        return f <= 0.0031308f ? f * 12.92f : (float) ((Math.pow(f, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }
}
