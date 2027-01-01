package com.bytedance.sdk.component.utils;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class syc {
    private static String sya = "";
    private static boolean ycx = false;
    private static int zb = 4;

    public static boolean sya() {
        return ycx;
    }

    public static void ycx() {
        ycx = true;
        ycx(3);
    }

    public static void zb() {
        ycx = false;
        ycx(7);
    }

    public static void ycx(int i2) {
        zb = i2;
    }

    public static void ycx(String str) {
        sya = str;
    }
}
