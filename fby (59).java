package com.bytedance.adsdk.ugeno.lud.dj;

import android.content.Context;
import defpackage.k5c;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class fby extends sya {
    private int ea;
    private int ok;
    private int ry;

    public fby(Context context) {
        super(context);
        this.ea = -1;
        this.ok = -1;
        this.ry = -1;
    }

    @Override // com.bytedance.adsdk.ugeno.lud.dj.sya
    public boolean ycx(Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            int iYcx = com.bytedance.adsdk.ugeno.fby.sya.ycx(String.valueOf(objArr[0]), -1);
            int iYcx2 = com.bytedance.adsdk.ugeno.fby.sya.ycx(String.valueOf(objArr[1]), -1);
            int iYcx3 = com.bytedance.adsdk.ugeno.fby.sya.ycx(String.valueOf(objArr[2]), -1);
            Map<String, Object> map = this.lud;
            if (map == null || map.isEmpty()) {
                HashMap map2 = new HashMap();
                k5c.z(iYcx, map2, "fromIndex", iYcx2, "toIndex");
                map2.put("type", Integer.valueOf(iYcx3));
                Iterator<com.bytedance.adsdk.ugeno.lud.lt.ycx> it = this.sya.zb().iterator();
                while (it.hasNext()) {
                    it.next().zb(map2);
                }
                this.ycx.ycx(this.zb, this.lt, this.sya.zb(), this.sya);
            } else {
                Object obj = this.lud.get("fromIndex");
                if (obj != null) {
                    this.ea = com.bytedance.adsdk.ugeno.fby.sya.ycx(String.valueOf(obj), -1);
                }
                if (this.lud.get("toIndex") != null) {
                    this.ok = com.bytedance.adsdk.ugeno.fby.sya.ycx(String.valueOf(this.lud.get("toIndex")), -1);
                }
                if (this.lud.get("type") != null) {
                    this.ry = com.bytedance.adsdk.ugeno.fby.sya.ycx(String.valueOf(this.lud.get("type")), -1);
                }
                if (iYcx == this.ea && iYcx2 == this.ok && iYcx3 == this.ry) {
                    this.ycx.ycx(this.zb, this.lt, this.sya.zb(), this.sya);
                }
            }
        }
        return false;
    }
}
