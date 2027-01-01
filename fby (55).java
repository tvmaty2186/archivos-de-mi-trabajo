package com.bytedance.adsdk.ycx.zb.zb.ycx;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class fby extends wie {
    public fby() {
        super(com.bytedance.adsdk.ycx.zb.dj.sya.LT_EQ);
    }

    @Override // com.bytedance.adsdk.ycx.zb.zb.ycx
    public Object ycx(Map<String, JSONObject> map) {
        Object objYcx;
        Object objYcx2 = this.ycx.ycx(map);
        if (objYcx2 == null || (objYcx = this.zb.ycx(map)) == null) {
            return null;
        }
        return Boolean.valueOf(!((Boolean) com.bytedance.adsdk.ycx.zb.lud.ycx.sya.ycx(objYcx2, (Number) objYcx)).booleanValue());
    }
}
