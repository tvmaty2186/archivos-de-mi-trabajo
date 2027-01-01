package com.bytedance.adsdk.ugeno.core;

import android.content.Context;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ea {
    private Map<String, Object> dj;
    private JSONObject sya;
    private Context ycx;
    private JSONObject zb;

    public void ycx(Context context) {
        this.ycx = context;
    }

    public void zb(JSONObject jSONObject) {
        this.sya = jSONObject;
    }

    public void ycx(JSONObject jSONObject) {
        this.zb = jSONObject;
    }

    public Map<String, Object> zb() {
        return this.dj;
    }

    public JSONObject ycx() {
        return this.sya;
    }

    public void ycx(Map<String, Object> map) {
        this.dj = map;
    }
}
