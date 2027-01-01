package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.utils.dc;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya extends com.bytedance.sdk.openadsdk.core.lt.dj {
    public sya(Context context) {
        super(context);
        ycx();
    }

    public void ycx(int i2, tn tnVar) {
        if (tnVar.wnd() || (tnVar.mu() && tnVar.dv())) {
            dc.ycx((View) this, 0);
            com.bytedance.sdk.openadsdk.htf.zb.zb().ycx((int) dc.ycx(getContext(), i2, true), this, tnVar);
        }
    }

    private void ycx() {
        setVisibility(8);
        setId(com.bytedance.sdk.openadsdk.utils.wie.gxx);
    }
}
