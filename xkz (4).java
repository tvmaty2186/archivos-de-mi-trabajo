package com.bytedance.sdk.openadsdk.component.reward;

import com.bytedance.sdk.openadsdk.AdSlot;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class xkz implements Runnable {
    boolean ycx;
    AdSlot zb;

    public xkz(boolean z, AdSlot adSlot) {
        this.ycx = z;
        this.zb = adSlot;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.ycx) {
            if (com.bytedance.sdk.openadsdk.utils.zb.sya()) {
                pmi.ycx(com.bytedance.sdk.openadsdk.core.pmi.ycx()).ycx(this.zb);
                return;
            } else {
                wie.ycx(com.bytedance.sdk.openadsdk.core.pmi.ycx()).ycx(this.zb);
                return;
            }
        }
        if (com.bytedance.sdk.openadsdk.utils.zb.sya()) {
            ul.ycx(com.bytedance.sdk.openadsdk.core.pmi.ycx()).ycx(this.zb);
        } else {
            lt.ycx(com.bytedance.sdk.openadsdk.core.pmi.ycx()).ycx(this.zb);
        }
    }
}
