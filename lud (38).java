package com.bytedance.sdk.openadsdk.core.ry.zb;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lud extends com.bytedance.adsdk.ugeno.zb.sya<FrameLayout> {
    public lud(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya
    /* JADX INFO: renamed from: sya, reason: merged with bridge method [inline-methods] */
    public FrameLayout ycx() {
        FrameLayout frameLayout = new FrameLayout(this.zb);
        com.bytedance.sdk.openadsdk.core.model.zb zbVar = new com.bytedance.sdk.openadsdk.core.model.zb();
        zbVar.ycx(true);
        PAGLogoView pAGLogoView = new PAGLogoView(this.zb);
        pAGLogoView.initData(zbVar);
        frameLayout.addView(pAGLogoView);
        return frameLayout;
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya
    public void zb() {
        super.zb();
    }
}
