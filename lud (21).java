package com.bytedance.sdk.openadsdk.ycx.zb;

import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.yzp;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lud implements PAGNativeAdLoadListener {
    private final PAGNativeAdLoadListener ycx;

    public lud(PAGNativeAdLoadListener pAGNativeAdLoadListener) {
        this.ycx = pAGNativeAdLoadListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.ul
    public void onError(final int i2, final String str) {
        if (this.ycx == null) {
            return;
        }
        if (str == null) {
            str = "Unknown exception.";
        }
        yzp.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.ycx.zb.lud.1
            @Override // java.lang.Runnable
            public void run() {
                if (lud.this.ycx != null) {
                    lud.this.ycx.onError(i2, str);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
    public void onAdLoaded(final PAGNativeAd pAGNativeAd) {
        if (this.ycx == null) {
            return;
        }
        yzp.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.ycx.zb.lud.2
            @Override // java.lang.Runnable
            public void run() {
                if (lud.this.ycx != null) {
                    lud.this.ycx.onAdLoaded(pAGNativeAd);
                }
            }
        });
    }
}
