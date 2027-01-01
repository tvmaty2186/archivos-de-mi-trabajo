package io.bidmachine.banner;

import androidx.annotation.NonNull;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.oc0;
import io.bidmachine.BannerAdSize;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated(since = "3.5.0")
public enum BannerSize {
    Size_320x50(Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, 50),
    Size_300x250(300, 250),
    Size_728x90(728, 90);

    public final int height;
    public final int width;

    BannerSize(int i2, int i3) {
        this.width = i2;
        this.height = i3;
    }

    @NonNull
    public static BannerSize fromBannerAdSize(@NonNull BannerAdSize bannerAdSize) {
        if (bannerAdSize.equals(BannerAdSize.Leaderboard)) {
            return Size_728x90;
        }
        return bannerAdSize.equals(BannerAdSize.MediumRectangle) ? Size_300x250 : Size_320x50;
    }

    @NonNull
    public static BannerAdSize toBannerAdSize(@NonNull BannerSize bannerSize) {
        int i2 = oc0.a[bannerSize.ordinal()];
        if (i2 != 1) {
            return i2 != 2 ? BannerAdSize.Banner : BannerAdSize.Leaderboard;
        }
        return BannerAdSize.MediumRectangle;
    }
}
