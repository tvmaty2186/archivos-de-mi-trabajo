package com.bytedance.adsdk.ugeno.lud.dj;

import android.content.Context;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ul extends sya {
    public ul(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.lud.dj.sya
    public boolean ycx(Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            int iYcx = com.bytedance.adsdk.ugeno.fby.sya.ycx(String.valueOf(objArr[0]), 0);
            Map<String, Object> map = this.lud;
            if (map == null || map.isEmpty()) {
                this.ycx.ycx(this.zb, this.lt, this.sya.zb(), this.sya);
            } else {
                Object obj = this.lud.get("type");
                if (iYcx == (obj != null ? com.bytedance.adsdk.ugeno.fby.sya.ycx(String.valueOf(obj), 0) : 0)) {
                    this.ycx.ycx(this.zb, this.lt, this.sya.zb(), this.sya);
                }
            }
        }
        return false;
    }
}
