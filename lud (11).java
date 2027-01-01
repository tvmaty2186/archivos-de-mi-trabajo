package com.bytedance.sdk.openadsdk.component;

import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.dj.jc;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lud implements com.bytedance.sdk.openadsdk.ycx.dj.zb {
    private final tn ycx;
    private final PAGAppOpenAdInteractionListener zb;
    private final AtomicBoolean sya = new AtomicBoolean(false);
    private final AtomicBoolean dj = new AtomicBoolean(false);

    public lud(PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener, tn tnVar) {
        this.ycx = tnVar;
        this.zb = pAGAppOpenAdInteractionListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
    public void onAdClicked() {
        htf.ycx("BVA", "onAdClicked");
        PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener = this.zb;
        if (pAGAppOpenAdInteractionListener != null) {
            pAGAppOpenAdInteractionListener.onAdClicked();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.ycx.dj.zb
    public void sya() {
        boolean andSet = this.sya.getAndSet(true);
        AtomicBoolean atomicBoolean = this.sya;
        if (andSet) {
            jc.ycx("close_callback_repeat", atomicBoolean.get(), this.dj.get(), this.ycx);
            return;
        }
        jc.ycx("close_callback", atomicBoolean.get(), this.dj.get(), this.ycx);
        PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener = this.zb;
        if (pAGAppOpenAdInteractionListener != null) {
            pAGAppOpenAdInteractionListener.onAdDismissed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.ycx.dj.zb
    public void ycx() {
        boolean zCompareAndSet = this.dj.compareAndSet(false, true);
        AtomicBoolean atomicBoolean = this.sya;
        if (!zCompareAndSet) {
            jc.ycx("show_callback_repeat", atomicBoolean.get(), this.dj.get(), this.ycx);
            return;
        }
        jc.ycx("show_callback", atomicBoolean.get(), this.dj.get(), this.ycx);
        htf.ycx("BVA", "onAdShow");
        PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener = this.zb;
        if (pAGAppOpenAdInteractionListener != null) {
            pAGAppOpenAdInteractionListener.onAdShowed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.ycx.dj.zb
    public void zb() {
        htf.ycx("BVA", "onAdSkip");
        boolean andSet = this.sya.getAndSet(true);
        AtomicBoolean atomicBoolean = this.sya;
        if (andSet) {
            jc.ycx("close_callback_repeat", atomicBoolean.get(), this.dj.get(), this.ycx);
            return;
        }
        jc.ycx("close_callback", atomicBoolean.get(), this.dj.get(), this.ycx);
        PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener = this.zb;
        if (pAGAppOpenAdInteractionListener != null) {
            pAGAppOpenAdInteractionListener.onAdDismissed();
        }
    }
}
