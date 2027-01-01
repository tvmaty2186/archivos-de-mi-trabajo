package com.bytedance.sdk.openadsdk.component.reward;

import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardItem;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.model.tn;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ea implements com.bytedance.sdk.openadsdk.ycx.lud.ycx {
    private final AtomicBoolean dj;
    private final tn lt;
    private final AtomicBoolean lud;
    private final AtomicBoolean sya;
    private final PAGRewardedAdInteractionListener ycx;
    private final PAGRewardedAdInteractionCallback zb;

    public ea(PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener, com.bytedance.sdk.openadsdk.core.model.ycx ycxVar) {
        this.sya = new AtomicBoolean(false);
        this.dj = new AtomicBoolean(false);
        this.lud = new AtomicBoolean(false);
        this.ycx = pAGRewardedAdInteractionListener;
        this.zb = null;
        this.lt = ycxVar != null ? ycxVar.ul() : null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
    public void onAdClicked() {
        PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener = this.ycx;
        if (pAGRewardedAdInteractionListener != null) {
            pAGRewardedAdInteractionListener.onAdClicked();
            return;
        }
        PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback = this.zb;
        if (pAGRewardedAdInteractionCallback != null) {
            pAGRewardedAdInteractionCallback.onAdClicked();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.ycx.lud.ycx
    public void ycx() {
        this.sya.get();
        boolean zCompareAndSet = this.sya.compareAndSet(false, true);
        AtomicBoolean atomicBoolean = this.dj;
        if (!zCompareAndSet) {
            com.bytedance.sdk.openadsdk.dj.jc.ycx("show_callback_repeat", atomicBoolean.get(), this.sya.get(), this.lt);
            return;
        }
        com.bytedance.sdk.openadsdk.dj.jc.ycx("show_callback", atomicBoolean.get(), this.sya.get(), this.lt);
        com.bytedance.sdk.component.utils.htf.ycx("BVA", "reward video onAdShow");
        PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener = this.ycx;
        if (pAGRewardedAdInteractionListener != null) {
            pAGRewardedAdInteractionListener.onAdShowed();
            return;
        }
        PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback = this.zb;
        if (pAGRewardedAdInteractionCallback != null) {
            pAGRewardedAdInteractionCallback.onAdShowed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.ycx.lud.ycx
    public void zb() {
        this.dj.get();
        boolean zCompareAndSet = this.dj.compareAndSet(false, true);
        AtomicBoolean atomicBoolean = this.dj;
        if (!zCompareAndSet) {
            com.bytedance.sdk.openadsdk.dj.jc.ycx("close_callback_repeat", atomicBoolean.get(), this.sya.get(), this.lt);
            return;
        }
        com.bytedance.sdk.openadsdk.dj.jc.ycx("close_callback", atomicBoolean.get(), this.sya.get(), this.lt);
        com.bytedance.sdk.component.utils.htf.ycx("BVA", "reward video onAdClose");
        PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener = this.ycx;
        if (pAGRewardedAdInteractionListener != null) {
            pAGRewardedAdInteractionListener.onAdDismissed();
            return;
        }
        PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback = this.zb;
        if (pAGRewardedAdInteractionCallback != null) {
            pAGRewardedAdInteractionCallback.onAdDismissed();
        }
    }

    public ea(PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback, com.bytedance.sdk.openadsdk.core.model.ycx ycxVar) {
        this.sya = new AtomicBoolean(false);
        this.dj = new AtomicBoolean(false);
        this.lud = new AtomicBoolean(false);
        this.zb = pAGRewardedAdInteractionCallback;
        this.ycx = null;
        this.lt = ycxVar != null ? ycxVar.ul() : null;
    }

    @Override // com.bytedance.sdk.openadsdk.ycx.lud.ycx
    public void ycx(boolean z, int i2, String str, int i3, String str2) {
        if (this.lud.compareAndSet(false, true)) {
            com.bytedance.sdk.component.utils.htf.ycx("BVA", "reward video onRewardVerify");
            PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener = this.ycx;
            if (pAGRewardedAdInteractionListener != null) {
                if (z) {
                    pAGRewardedAdInteractionListener.onUserEarnedReward(new PAGRewardItem(i2, str));
                    return;
                } else {
                    pAGRewardedAdInteractionListener.onUserEarnedRewardFail(i3, str2);
                    return;
                }
            }
            PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback = this.zb;
            if (pAGRewardedAdInteractionCallback != null) {
                if (z) {
                    pAGRewardedAdInteractionCallback.onUserEarnedReward(new PAGRewardItem(i2, str));
                } else {
                    pAGRewardedAdInteractionCallback.onUserEarnedRewardFail(new PAGErrorModel(i3, str2));
                }
            }
        }
    }
}
