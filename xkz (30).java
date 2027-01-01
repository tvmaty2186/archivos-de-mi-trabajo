package com.bytedance.adsdk.ycx.zb.zb.ycx;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class xkz extends wie {
    public xkz() {
        super(com.bytedance.adsdk.ycx.zb.dj.sya.NOT_EQ);
    }

    @Override // com.bytedance.adsdk.ycx.zb.zb.ycx
    public Object ycx(Map<String, JSONObject> map) {
        Object objYcx = this.ycx.ycx(map);
        Object objYcx2 = this.zb.ycx(map);
        if (objYcx == null && objYcx2 == null) {
            return Boolean.FALSE;
        }
        if (objYcx == null && objYcx2 != null) {
            return Boolean.TRUE;
        }
        if (objYcx == null || objYcx2 != null) {
            return ((objYcx instanceof Number) && (objYcx2 instanceof Number)) ? Boolean.valueOf(!com.bytedance.adsdk.ycx.zb.lud.ycx.zb.ycx((Number) objYcx, (Number) objYcx2)) : Boolean.valueOf(!objYcx.equals(objYcx2));
        }
        return Boolean.TRUE;
    }
}
