package com.bytedance.sdk.openadsdk.api.model;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class PAGErrorModel {
    private final int ycx;
    private final String zb;

    public PAGErrorModel(int i2, String str) {
        this.ycx = i2;
        this.zb = str;
    }

    public int getErrorCode() {
        return this.ycx;
    }

    public String getErrorMessage() {
        return this.zb;
    }
}
