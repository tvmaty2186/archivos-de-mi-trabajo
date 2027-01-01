package com.bytedance.adsdk.ugeno.lud.dj;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb extends sya implements com.bytedance.adsdk.ugeno.ycx.zb {
    private String ea;

    public zb(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.lud.dj.sya
    public boolean ycx(Object... objArr) {
        Object obj;
        com.bytedance.adsdk.ugeno.zb.sya syaVarFby;
        com.bytedance.adsdk.ugeno.ycx.ycx ycxVarOk;
        Map<String, Object> map = this.lud;
        if (map == null || map.size() <= 0 || (obj = this.lud.get("name")) == null) {
            return false;
        }
        String strValueOf = String.valueOf(obj);
        if (TextUtils.isEmpty(strValueOf)) {
            return false;
        }
        Object obj2 = this.lud.get("state");
        if (obj2 != null) {
            this.ea = String.valueOf(obj2);
        }
        com.bytedance.adsdk.ugeno.zb.sya syaVar = this.zb;
        com.bytedance.adsdk.ugeno.zb.sya syaVarZb = syaVar.zb(syaVar);
        if (syaVarZb != null && (syaVarFby = syaVarZb.fby(strValueOf)) != null && (ycxVarOk = syaVarFby.ok(strValueOf)) != null) {
            ycxVarOk.ycx(this);
        }
        return false;
    }

    @Override // com.bytedance.adsdk.ugeno.ycx.zb
    public void zb() {
        com.bytedance.adsdk.ugeno.lud.ea eaVar;
        if ((TextUtils.equals(this.ea, CampaignEx.JSON_NATIVE_VIDEO_COMPLETE) || TextUtils.isEmpty(this.ea)) && (eaVar = this.ycx) != null) {
            eaVar.ycx(this.zb, this.lt, this.sya.zb(), this.sya);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.ycx.zb
    public void ycx() {
        com.bytedance.adsdk.ugeno.lud.ea eaVar;
        if ((TextUtils.equals(this.ea, "start") || TextUtils.isEmpty(this.ea)) && (eaVar = this.ycx) != null) {
            eaVar.ycx(this.zb, this.lt, this.sya.zb(), this.sya);
        }
    }
}
