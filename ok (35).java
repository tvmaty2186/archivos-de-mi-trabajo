package com.bytedance.adsdk.ugeno.lud.dj;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ok extends sya implements ea {
    private String ea;
    private String ok;

    public ok(Context context) {
        super(context);
    }

    private void zb(com.bytedance.adsdk.ugeno.zb.sya syaVar) {
        List<com.bytedance.adsdk.ugeno.zb.sya<View>> listJw;
        List<sya> listZb;
        if (syaVar == null) {
            return;
        }
        com.bytedance.adsdk.ugeno.lud.jw jwVarDuz = syaVar.duz();
        if (jwVarDuz != null && (listZb = jwVarDuz.zb("timer")) != null && !listZb.isEmpty()) {
            for (sya syaVar2 : listZb) {
                if (syaVar2 instanceof jc) {
                    jc jcVar = (jc) syaVar2;
                    if (TextUtils.isEmpty(this.ea) || TextUtils.equals(this.ea, jcVar.zb())) {
                        jcVar.ycx(this);
                    }
                }
            }
        }
        if (!(syaVar instanceof com.bytedance.adsdk.ugeno.zb.ycx) || (listJw = ((com.bytedance.adsdk.ugeno.zb.ycx) syaVar).jw()) == null || listJw.isEmpty()) {
            return;
        }
        Iterator<com.bytedance.adsdk.ugeno.zb.sya<View>> it = listJw.iterator();
        while (it.hasNext()) {
            zb(it.next());
        }
    }

    @Override // com.bytedance.adsdk.ugeno.lud.dj.sya
    public boolean ycx(Object... objArr) {
        Map<String, Object> map = this.lud;
        if (map != null && !map.isEmpty()) {
            Object obj = this.lud.get("name");
            if (obj != null) {
                this.ea = String.valueOf(obj);
            }
            Object obj2 = this.lud.get("state");
            if (obj2 != null) {
                this.ok = String.valueOf(obj2);
            }
        }
        com.bytedance.adsdk.ugeno.zb.sya syaVar = this.zb;
        com.bytedance.adsdk.ugeno.zb.sya syaVarZb = syaVar.zb(syaVar);
        if (syaVarZb == null) {
            return false;
        }
        zb(syaVarZb);
        return false;
    }

    @Override // com.bytedance.adsdk.ugeno.lud.dj.ea
    public void ycx(String str) {
        com.bytedance.adsdk.ugeno.lud.ea eaVar;
        if (TextUtils.equals(this.ok, "start") || TextUtils.isEmpty(this.ok)) {
            if ((TextUtils.isEmpty(this.ea) || TextUtils.equals(this.ea, str)) && (eaVar = this.ycx) != null) {
                eaVar.ycx(this.zb, this.lt, this.sya.zb(), this.sya);
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.lud.dj.ea
    public void zb(String str) {
        com.bytedance.adsdk.ugeno.lud.ea eaVar;
        if (TextUtils.equals(this.ok, CampaignEx.JSON_NATIVE_VIDEO_COMPLETE) || TextUtils.isEmpty(this.ok)) {
            if ((TextUtils.isEmpty(this.ea) || TextUtils.equals(this.ea, str)) && (eaVar = this.ycx) != null) {
                eaVar.ycx(this.zb, this.lt, this.sya.zb(), this.sya);
            }
        }
    }
}
