package com.bytedance.sdk.openadsdk.component.sya;

import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.dj.jc;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx implements com.bytedance.sdk.openadsdk.ycx.sya.zb {
    private final tn dj;
    private final PAGInterstitialAdInteractionListener ycx;
    private final AtomicBoolean zb = new AtomicBoolean(false);
    private final AtomicBoolean sya = new AtomicBoolean(false);

    public ycx(PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener, com.bytedance.sdk.openadsdk.core.model.ycx ycxVar) {
        this.ycx = pAGInterstitialAdInteractionListener;
        this.dj = ycxVar != null ? ycxVar.ul() : null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
    public void onAdClicked() {
        PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener = this.ycx;
        if (pAGInterstitialAdInteractionListener != null) {
            pAGInterstitialAdInteractionListener.onAdClicked();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.ycx.sya.zb
    public void ycx() {
        boolean zCompareAndSet = this.zb.compareAndSet(false, true);
        AtomicBoolean atomicBoolean = this.sya;
        if (!zCompareAndSet) {
            jc.ycx("show_callback_repeat", atomicBoolean.get(), this.zb.get(), this.dj);
            return;
        }
        jc.ycx("show_callback", atomicBoolean.get(), this.zb.get(), this.dj);
        htf.ycx("BVA", "full video onAdShow");
        PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener = this.ycx;
        if (pAGInterstitialAdInteractionListener != null) {
            pAGInterstitialAdInteractionListener.onAdShowed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.ycx.sya.zb
    public void zb() {
        boolean zCompareAndSet = this.sya.compareAndSet(false, true);
        AtomicBoolean atomicBoolean = this.sya;
        if (!zCompareAndSet) {
            jc.ycx("close_callback_repeat", atomicBoolean.get(), this.zb.get(), this.dj);
            return;
        }
        jc.ycx("close_callback", atomicBoolean.get(), this.zb.get(), this.dj);
        htf.ycx("BVA", "full video onAdClose");
        PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener = this.ycx;
        if (pAGInterstitialAdInteractionListener != null) {
            pAGInterstitialAdInteractionListener.onAdDismissed();
        }
    }
}
