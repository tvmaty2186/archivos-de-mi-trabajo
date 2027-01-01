package com.bytedance.sdk.openadsdk.core;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lud {
    public static void ycx(com.bytedance.sdk.openadsdk.core.model.tn tnVar, String str, int i2, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("type", i2);
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "eOEjgwauffOSS9RWiQM=", "VOAIgwayfQ==", 27);
        }
        com.bytedance.sdk.openadsdk.dj.sya.zb(tnVar, str, "convert_track", jSONObject);
    }
}
