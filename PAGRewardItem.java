package com.bytedance.sdk.openadsdk.api.reward;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class PAGRewardItem {
    private final int ycx;
    private final String zb;

    public PAGRewardItem(int i2, String str) {
        this.ycx = i2;
        this.zb = str;
    }

    public int getRewardAmount() {
        return this.ycx;
    }

    public String getRewardName() {
        return this.zb;
    }
}
