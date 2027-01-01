package com.bytedance.sdk.openadsdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class TTImage {
    private double dj;
    private final String sya;
    private final int ycx;
    private final int zb;

    public TTImage(int i2, int i3, String str, double d) {
        this.ycx = i2;
        this.zb = i3;
        this.sya = str;
        this.dj = d;
    }

    public double getDuration() {
        return this.dj;
    }

    public int getHeight() {
        return this.ycx;
    }

    public String getImageUrl() {
        return this.sya;
    }

    public int getWidth() {
        return this.zb;
    }

    public boolean isValid() {
        String str;
        return this.ycx > 0 && this.zb > 0 && (str = this.sya) != null && str.length() > 0;
    }

    public TTImage(int i2, int i3, String str) {
        this(i2, i3, str, 0.0d);
    }
}
