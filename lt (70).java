package com.bytedance.adsdk.zb.sya;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class lt {
    private final String sya;
    public final float ycx;
    public final float zb;

    public lt(String str, float f, float f2) {
        this.sya = str;
        this.zb = f2;
        this.ycx = f;
    }

    public boolean ycx(String str) {
        if (this.sya.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.sya.endsWith("\r")) {
            String str2 = this.sya;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
