package com.bytedance.sdk.openadsdk.core.model;

import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class xz {
    private String dj;
    private ycx lt;
    private JSONObject lud;
    private String sya;
    private String ycx;
    private String zb;

    public static xz ycx(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        xz xzVar = new xz();
        xzVar.ycx = jSONObject.optString("id");
        xzVar.dj = jSONObject.optString("data");
        xzVar.sya = jSONObject.optString("url");
        xzVar.zb = jSONObject.optString("md5");
        xzVar.lud = jSONObject.optJSONObject("custom_components");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("preload");
        if (jSONObjectOptJSONObject != null) {
            xzVar.lt = ycx.ycx(jSONObjectOptJSONObject);
        }
        return xzVar;
    }

    public String dj() {
        return this.dj;
    }

    public ycx lt() {
        return this.lt;
    }

    public JSONObject lud() {
        return this.lud;
    }

    public String sya() {
        return this.sya;
    }

    public String zb() {
        return this.zb;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        private JSONArray sya;
        private JSONArray ycx;
        private JSONArray zb;

        public static ycx ycx(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("image");
            ycx ycxVar = new ycx();
            ycxVar.ycx(jSONArrayOptJSONArray);
            ycxVar.zb(jSONObject.optJSONArray("fetch"));
            ycxVar.sya(jSONObject.optJSONArray("script"));
            return ycxVar;
        }

        public JSONArray sya() {
            return this.sya;
        }

        public JSONArray zb() {
            return this.zb;
        }

        public void sya(JSONArray jSONArray) {
            this.sya = jSONArray;
        }

        public void zb(JSONArray jSONArray) {
            this.zb = jSONArray;
        }

        public void ycx(JSONArray jSONArray) {
            this.ycx = jSONArray;
        }

        public JSONArray ycx() {
            return this.ycx;
        }
    }

    public String ycx() {
        return this.ycx;
    }
}
