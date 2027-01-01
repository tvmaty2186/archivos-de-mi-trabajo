package com.bytedance.sdk.openadsdk.ycx.dj;

import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.yzp;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx implements PAGAppOpenAdLoadListener {
    private final PAGAppOpenAdLoadListener ycx;

    public ycx(PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener) {
        this.ycx = pAGAppOpenAdLoadListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.ul
    public void onError(final int i2, final String str) {
        if (this.ycx == null) {
            return;
        }
        if (str == null) {
            str = "Unknown exception.";
        }
        yzp.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.ycx.dj.ycx.1
            @Override // java.lang.Runnable
            public void run() {
                if (ycx.this.ycx != null) {
                    ycx.this.ycx.onError(i2, str);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
    public void onAdLoaded(final PAGAppOpenAd pAGAppOpenAd) {
        if (this.ycx == null) {
            return;
        }
        yzp.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.ycx.dj.ycx.2
            @Override // java.lang.Runnable
            public void run() {
                if (ycx.this.ycx != null) {
                    ycx.this.ycx.onAdLoaded(pAGAppOpenAd);
                }
            }
        });
    }
}
