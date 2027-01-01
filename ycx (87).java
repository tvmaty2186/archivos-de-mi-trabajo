package com.bytedance.sdk.openadsdk.core;

import android.util.Base64;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class ycx {
    private static final String ycx = sya();
    private static final String zb = pmi.dj().dj();

    private static String sya() {
        char[] cArr = {203, 182, 168, 176, 207, 148, 149, 178, 205, 182, 149, 166, 134, 178, 184, 176, 206, 174, 187, 178, 150, 185, 167, 166};
        char[] cArr2 = new char[24];
        for (int i2 = 23; i2 >= 0; i2--) {
            cArr2[23 - i2] = (char) (cArr[i2] ^ 255);
        }
        return new String(cArr2);
    }

    public static String ycx() {
        return new String(Base64.decode(ycx, 0)).substring(2);
    }

    public static String zb() {
        return new String(Base64.decode(zb, 0)).substring(2);
    }
}
