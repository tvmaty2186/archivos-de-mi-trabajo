package com.bytedance.adsdk.ugeno.lud.zb;

import android.view.View;
import com.bytedance.adsdk.ugeno.lud.jw;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class lud extends ycx {
    public lud(com.bytedance.adsdk.ugeno.zb.sya syaVar, String str, com.bytedance.adsdk.ugeno.lud.lt.ycx ycxVar) {
        super(syaVar, str, ycxVar);
    }

    private void ycx(com.bytedance.adsdk.ugeno.zb.sya syaVar, String str) {
        List<com.bytedance.adsdk.ugeno.zb.sya<View>> listJw;
        if (syaVar == null) {
            return;
        }
        jw jwVarDuz = syaVar.duz();
        if (jwVarDuz != null) {
            jwVarDuz.ycx(str);
        }
        if (!(syaVar instanceof com.bytedance.adsdk.ugeno.zb.ycx) || (listJw = ((com.bytedance.adsdk.ugeno.zb.ycx) syaVar).jw()) == null || listJw.isEmpty()) {
            return;
        }
        Iterator<com.bytedance.adsdk.ugeno.zb.sya<View>> it = listJw.iterator();
        while (it.hasNext()) {
            ycx(it.next(), str);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.lud.zb.ycx
    public void zb() {
    }

    @Override // com.bytedance.adsdk.ugeno.lud.zb.ycx
    public void ycx() {
        String strValueOf;
        Object obj;
        Map<String, Object> map = this.lt;
        if (map != null && map.size() > 0 && (obj = this.lt.get("name")) != null) {
            strValueOf = String.valueOf(obj);
        } else {
            strValueOf = "";
        }
        com.bytedance.adsdk.ugeno.zb.sya syaVar = this.sya;
        com.bytedance.adsdk.ugeno.zb.sya syaVarZb = syaVar.zb(syaVar);
        if (syaVarZb == null) {
            return;
        }
        ycx(syaVarZb, strValueOf);
    }
}
