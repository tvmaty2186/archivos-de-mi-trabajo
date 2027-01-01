package com.bytedance.adsdk.ugeno.lud.sya;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.bytedance.adsdk.ugeno.lud.lt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb extends com.bytedance.adsdk.ugeno.lud.zb.ycx {
    public zb(com.bytedance.adsdk.ugeno.zb.sya syaVar, String str, lt.ycx ycxVar) {
        super(syaVar, str, ycxVar);
    }

    @Override // com.bytedance.adsdk.ugeno.lud.zb.ycx
    public void ycx() {
        if (this.sya == null) {
            return;
        }
        Object obj = this.lt.get(RequestParameters.POSITION);
        int iYcx = obj != null ? com.bytedance.adsdk.ugeno.fby.sya.ycx(String.valueOf(obj), 0) : 0;
        com.bytedance.adsdk.ugeno.zb.sya syaVar = this.sya;
        com.bytedance.adsdk.ugeno.zb.sya syaVarZb = syaVar.zb(syaVar);
        if (syaVarZb == null) {
            return;
        }
        com.bytedance.adsdk.ugeno.zb.sya syaVarLt = syaVarZb.lt("SwiperView");
        if (syaVarLt instanceof com.bytedance.adsdk.ugeno.sya) {
            ((com.bytedance.adsdk.ugeno.sya) syaVarLt).ycx(iYcx);
        }
    }
}
