package com.bytedance.sdk.openadsdk.component.fby;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.dj.lud.zb.syc;
import com.bytedance.sdk.openadsdk.dj.ul;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb extends com.bytedance.sdk.openadsdk.core.syc.dj.ycx {
    public zb(Context context, ViewGroup viewGroup, tn tnVar) {
        super(context, viewGroup, tnVar, null);
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.ycx
    public void dy() {
        syc.ycx ycxVar = new syc.ycx();
        ycxVar.zb(lt());
        ycxVar.dj(jw());
        ycxVar.sya(ul());
        ycxVar.dj(fby());
        com.bytedance.sdk.openadsdk.dj.lud.ycx.ycx.lud(this.ul, ycxVar);
    }

    public void ycx(syc.ycx ycxVar) {
        com.bytedance.sdk.openadsdk.dj.lud.ycx.ycx.ycx(this.ul, ycxVar, (ul) null);
    }
}
