package com.bytedance.sdk.openadsdk.core.syc.sya;

import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.model.tn;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb {
    public static void ycx(tn tnVar, long j, long j2) {
        if (tnVar != null) {
            if (av.sya(tnVar) || av.zb(tnVar)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("loadzip_success_time", j);
                    jSONObject.put("unzip_success_time", j2);
                } catch (JSONException e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CSRBrMn14xLzlyOHaU=", "a+IsjAK+ZcKlXNJTmA==", "VOAegAC/bNST", 53);
                    htf.ycx("PlayableEvent", "onSuccess json error", e);
                }
                com.bytedance.sdk.openadsdk.dj.sya.zb(tnVar, "playable_preload", "preload_success", jSONObject);
            }
        }
    }

    public static void ycx(tn tnVar) {
        if (av.zb(tnVar)) {
            com.bytedance.sdk.openadsdk.dj.sya.zb(tnVar, "playable_preload", "preload_start", (JSONObject) null);
        }
    }

    public static void ycx(tn tnVar, int i2, String str) {
        if (tnVar != null) {
            if (av.sya(tnVar) || av.zb(tnVar)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("error_code", i2);
                    jSONObject.put("error_reason", str);
                } catch (JSONException e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CSRBrMn14xLzlyOHaU=", "a+IsjAK+ZcKlXNJTmA==", "VOALlAqw", 69);
                    htf.ycx("PlayableEvent", "onFail json error", e);
                }
                com.bytedance.sdk.openadsdk.dj.sya.zb(tnVar, "playable_preload", "preload_fail", jSONObject);
            }
        }
    }
}
