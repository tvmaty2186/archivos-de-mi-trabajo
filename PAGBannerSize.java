package com.bytedance.sdk.openadsdk.api.banner;

import android.content.Context;
import com.bytedance.sdk.openadsdk.utils.sya;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class PAGBannerSize {
    private int dj;
    private int sya = 1;
    private int ycx;
    private int zb;
    public static final PAGBannerSize BANNER_W_320_H_50 = new PAGBannerSize(Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, 50);
    public static final PAGBannerSize BANNER_W_300_H_250 = new PAGBannerSize(300, 250);
    public static final PAGBannerSize BANNER_W_728_H_90 = new PAGBannerSize(728, 90);

    public PAGBannerSize(int i2, int i3) {
        this.ycx = i2;
        this.zb = i3;
    }

    public static PAGBannerSize getCurrentOrientationAnchoredAdaptiveBannerAdSize(Context context, int i2) {
        int iYcx = sya.ycx(context, i2, 0);
        if (iYcx == sya.ycx) {
            return new PAGBannerSize(-1, -1);
        }
        PAGBannerSize pAGBannerSize = new PAGBannerSize(i2, iYcx);
        pAGBannerSize.sya = 2;
        return pAGBannerSize;
    }

    public static PAGBannerSize getCurrentOrientationInlineAdaptiveBannerAdSize(Context context, int i2) {
        int iYcx = sya.ycx(context, 0);
        if (iYcx == sya.ycx) {
            return new PAGBannerSize(-1, -1);
        }
        PAGBannerSize pAGBannerSize = new PAGBannerSize(i2, 0);
        pAGBannerSize.dj = iYcx;
        pAGBannerSize.sya = 3;
        return pAGBannerSize;
    }

    public static PAGBannerSize getInlineAdaptiveBannerAdSize(int i2, int i3) {
        PAGBannerSize pAGBannerSize = new PAGBannerSize(i2, 0);
        pAGBannerSize.dj = i3;
        pAGBannerSize.sya = 3;
        return pAGBannerSize;
    }

    public int getHeight() {
        return this.zb;
    }

    public int getMaxHeight() {
        return this.dj;
    }

    public int getType() {
        return this.sya;
    }

    public int getWidth() {
        return this.ycx;
    }
}
