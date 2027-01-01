package com.bytedance.sdk.openadsdk.core;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya {
    private static volatile sya ycx;

    private sya() {
    }

    public static sya ycx() {
        if (ycx == null) {
            synchronized (sya.class) {
                try {
                    if (ycx == null) {
                        ycx = new sya();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ycx;
    }

    public Long zb(String str, long j) {
        return Long.valueOf(com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("ttopenadsdk", str, j));
    }

    public int zb(String str, int i2) {
        return com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("ttopenadsdk", str, i2);
    }

    public String zb(String str, String str2) {
        return com.bytedance.sdk.openadsdk.uh.dj.ycx.zb("ttopenadsdk", str, str2);
    }

    public void ycx(String str, String str2) {
        com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("ttopenadsdk", str, str2);
    }

    public void ycx(String str, int i2) {
        com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("ttopenadsdk", str, Integer.valueOf(i2));
    }

    public void ycx(String str, long j) {
        com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("ttopenadsdk", str, Long.valueOf(j));
    }

    public void ycx(String str) {
        com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("ttopenadsdk", str);
    }
}
