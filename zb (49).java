package com.bytedance.sdk.openadsdk.ycx.zb.ycx;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.jc.htf;
import com.bytedance.sdk.openadsdk.core.jc.thx;
import com.bytedance.sdk.openadsdk.core.model.tn;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb extends sya {
    public zb(@NonNull Context context, tn tnVar, AdSlot adSlot) {
        super(context, tnVar, adSlot);
    }

    @Override // com.bytedance.sdk.openadsdk.ycx.zb.ycx.sya
    public void ycx() {
        htf htfVar = new htf(((sya) this).fby, this.zb, ((sya) this).jw, this.ea, false);
        this.jc = htfVar;
        this.ycx.ycx(htfVar.getVideoController());
        sya();
    }

    public com.bytedance.sdk.openadsdk.uh.sya.ycx zb() {
        thx thxVar = this.jc;
        if (thxVar != null) {
            return ((htf) thxVar).getVideoModel();
        }
        return null;
    }
}
