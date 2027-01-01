package com.bytedance.sdk.openadsdk.dj.zb;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya implements zb {
    zb ycx;

    @Override // com.bytedance.sdk.openadsdk.dj.zb.zb
    public void ycx(JSONObject jSONObject, long j) throws JSONException {
        zb zbVar = this.ycx;
        if (zbVar != null) {
            zbVar.ycx(jSONObject, j);
        }
        if (j <= 0) {
            j = System.currentTimeMillis();
        }
        jSONObject.put("event_ts", j);
    }
}
