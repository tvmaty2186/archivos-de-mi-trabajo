package com.bytedance.sdk.openadsdk.core.ry.zb.dj;

import android.content.Context;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx extends com.bytedance.adsdk.ugeno.jc.zb.ycx {
    private final com.bytedance.adsdk.ugeno.jc.zb.ycx ycx;

    public ycx(Context context) {
        super(context);
        com.bytedance.adsdk.ugeno.jc.zb.ycx ycxVar = new com.bytedance.adsdk.ugeno.jc.zb.ycx(context);
        this.ycx = ycxVar;
        addView(ycxVar, new FrameLayout.LayoutParams(-1, -1));
    }

    public com.bytedance.adsdk.ugeno.jc.zb.ycx getPlayableView() {
        return this.ycx;
    }
}
