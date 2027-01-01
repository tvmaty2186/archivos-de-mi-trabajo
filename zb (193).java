package com.bytedance.adsdk.ugeno.lud.zb;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb extends ycx {
    private List<com.bytedance.adsdk.ugeno.lud.ycx.dj> jw;

    public zb(com.bytedance.adsdk.ugeno.zb.sya syaVar, String str, com.bytedance.adsdk.ugeno.lud.lt.ycx ycxVar) {
        super(syaVar, str, ycxVar);
        this.jw = new CopyOnWriteArrayList();
    }

    @Override // com.bytedance.adsdk.ugeno.lud.zb.ycx
    public void ycx() {
        Object obj;
        com.bytedance.adsdk.ugeno.lud.ycx.sya syaVarYcx;
        Map<String, Object> map = this.lt;
        if (map == null || map.size() <= 0 || (obj = this.lt.get("name")) == null) {
            return;
        }
        String strValueOf = String.valueOf(obj);
        com.bytedance.adsdk.ugeno.lud.ycx.ycx ycxVarNji = this.sya.nji();
        if (ycxVarNji == null || (syaVarYcx = ycxVarNji.ycx(strValueOf)) == null) {
            return;
        }
        syaVarYcx.ycx(strValueOf);
    }
}
