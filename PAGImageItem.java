package com.bytedance.sdk.openadsdk.api.nativeAd;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class PAGImageItem {
    private float dj;
    private final String sya;
    private final int ycx;
    private final int zb;

    public PAGImageItem(int i2, int i3, String str, float f) {
        this.ycx = i2;
        this.zb = i3;
        this.sya = str;
        this.dj = f;
    }

    public float getDuration() {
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

    public PAGImageItem(int i2, int i3, String str) {
        this(i2, i3, str, 0.0f);
    }
}
