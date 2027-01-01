package com.bytedance.sdk.openadsdk.api.banner;

import com.bytedance.sdk.openadsdk.api.PAGRequest;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class PAGBannerRequest extends PAGRequest {
    private PAGBannerSize ycx;

    public PAGBannerRequest(PAGBannerSize pAGBannerSize) {
        this.ycx = pAGBannerSize;
    }

    public PAGBannerSize getAdSize() {
        return this.ycx;
    }

    public void setAdSize(PAGBannerSize pAGBannerSize) {
        this.ycx = pAGBannerSize;
    }
}
