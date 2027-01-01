package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import com.bytedance.sdk.openadsdk.TTClientBidding;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
class uh implements TTClientBidding {
    private final fby ycx;

    public uh(Context context, com.bytedance.sdk.openadsdk.core.model.ycx ycxVar) {
        this.ycx = new fby(context, ycxVar);
    }

    @Override // com.bytedance.sdk.openadsdk.TTClientBidding
    public void loss(Double d, String str, String str2) {
        this.ycx.loss(d, str, str2);
    }

    @Override // com.bytedance.sdk.openadsdk.TTClientBidding
    public void win(Double d) {
        this.ycx.win(d);
    }

    public fby ycx() {
        return this.ycx;
    }

    public void zb() {
        this.ycx.ycx();
    }
}
