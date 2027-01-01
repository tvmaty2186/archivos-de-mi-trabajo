package com.bytedance.sdk.openadsdk.api.bidding;

import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class PAGBiddingRequest {
    private PAGBannerSize ycx = null;
    private String zb = null;
    private String sya = null;

    public String getAdxId() {
        return this.sya;
    }

    public PAGBannerSize getBannerSize() {
        return this.ycx;
    }

    public String getSlotId() {
        return this.zb;
    }

    public void setAdxId(String str) {
        this.sya = str;
    }

    public void setBannerSize(PAGBannerSize pAGBannerSize) {
        this.ycx = pAGBannerSize;
    }

    public void setSlotId(String str) {
        this.zb = str;
    }
}
