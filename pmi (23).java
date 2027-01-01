package com.bytedance.adsdk.ycx.zb.zb.ycx;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class pmi extends wie {
    private static final ThreadLocal<StringBuilder> dj = new ThreadLocal<StringBuilder>() { // from class: com.bytedance.adsdk.ycx.zb.zb.ycx.pmi.1
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
        public StringBuilder initialValue() {
            return new StringBuilder();
        }
    };

    public pmi() {
        super(com.bytedance.adsdk.ycx.zb.dj.sya.PLUS);
    }

    @Override // com.bytedance.adsdk.ycx.zb.zb.ycx
    public Object ycx(Map<String, JSONObject> map) {
        Object objYcx;
        Object objYcx2 = this.ycx.ycx(map);
        if (objYcx2 == null || (objYcx = this.zb.ycx(map)) == null) {
            return null;
        }
        if (!(objYcx2 instanceof String) && !(objYcx instanceof String)) {
            return com.bytedance.adsdk.ycx.zb.lud.ycx.fby.ycx((Number) objYcx2, (Number) objYcx);
        }
        StringBuilder sb = dj.get();
        sb.append(objYcx2);
        sb.append(objYcx);
        String string = sb.toString();
        sb.setLength(0);
        return string;
    }
}
