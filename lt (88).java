package com.bytedance.adsdk.ugeno.lud.zb;

import android.text.TextUtils;
import com.tapjoy.TJAdUnitConstants;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class lt extends ycx {
    public lt(com.bytedance.adsdk.ugeno.zb.sya syaVar, String str, com.bytedance.adsdk.ugeno.lud.lt.ycx ycxVar) {
        super(syaVar, str, ycxVar);
    }

    private void ycx(com.bytedance.adsdk.ugeno.zb.sya syaVar) {
        Object obj;
        if (syaVar == null) {
            return;
        }
        for (String str : this.lt.keySet()) {
            if (!TextUtils.isEmpty(str) && !TextUtils.equals(str, "id") && (obj = this.lt.get(str)) != null) {
                syaVar.ycx(str, String.valueOf(obj));
            }
        }
        syaVar.ycx(this.lt.containsKey(TJAdUnitConstants.String.WIDTH), this.lt.containsKey(TJAdUnitConstants.String.HEIGHT));
        syaVar.zb();
    }

    @Override // com.bytedance.adsdk.ugeno.lud.zb.ycx
    public void ycx() {
        Map<String, Object> map = this.lt;
        if (map == null || map.size() <= 0) {
            return;
        }
        Object obj = this.lt.get("id");
        if (obj == null) {
            ycx(this.sya);
            return;
        }
        String strValueOf = String.valueOf(obj);
        boolean zIsEmpty = TextUtils.isEmpty(strValueOf);
        com.bytedance.adsdk.ugeno.zb.sya syaVar = this.sya;
        if (zIsEmpty) {
            ycx(syaVar);
            return;
        }
        com.bytedance.adsdk.ugeno.zb.sya syaVarZb = syaVar.zb(syaVar);
        if (syaVarZb == null) {
            return;
        }
        ycx(syaVarZb.lud(strValueOf));
    }
}
