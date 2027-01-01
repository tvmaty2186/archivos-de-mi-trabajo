package com.newleaf.app.android.victor.xbanner.entity;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class LocalImageInfo extends SimpleBannerInfo {
    private int bannerRes;

    public LocalImageInfo(int i2) {
        this.bannerRes = i2;
    }

    @Override // com.newleaf.app.android.victor.xbanner.entity.BaseBannerInfo
    public Integer getXBannerUrl() {
        return Integer.valueOf(this.bannerRes);
    }
}
