package com.bytedance.adsdk.ycx;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class dj implements com.bytedance.adsdk.ugeno.dj.ycx {
    @Override // com.bytedance.adsdk.ugeno.dj.ycx
    public com.bytedance.adsdk.ugeno.dj.ycx.InterfaceC0047ycx ycx(String str) {
        return ycx.ycx(str);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx implements com.bytedance.adsdk.ugeno.dj.ycx.InterfaceC0047ycx {
        private com.bytedance.adsdk.ycx.zb.ycx ycx;
        private String zb;

        private ycx(String str) {
            this.zb = str;
            this.ycx = com.bytedance.adsdk.ycx.zb.ycx.ycx(str);
        }

        @Override // com.bytedance.adsdk.ugeno.dj.ycx.InterfaceC0047ycx
        public Object ycx(JSONObject jSONObject) {
            com.bytedance.adsdk.ycx.zb.ycx ycxVar = this.ycx;
            if (ycxVar == null) {
                return this.zb;
            }
            Object objYcx = ycxVar.ycx(jSONObject);
            if (objYcx instanceof String) {
                return objYcx;
            }
            if (objYcx instanceof com.bytedance.adsdk.ycx.zb.ycx.ycx) {
                return String.valueOf(wwx.ycx((com.bytedance.adsdk.ycx.zb.ycx.ycx) objYcx));
            }
            if (objYcx == null || !objYcx.getClass().isArray()) {
                return String.valueOf(objYcx);
            }
            try {
                return new JSONArray(objYcx).toString();
            } catch (JSONException unused) {
                return String.valueOf(objYcx);
            }
        }

        public static ycx ycx(String str) {
            return new ycx(str);
        }
    }
}
