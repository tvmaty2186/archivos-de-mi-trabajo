package com.bytedance.sdk.component.ycx;

import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ry {
    private final Map<String, Object> ycx = new ConcurrentHashMap();

    private ry() {
    }

    public ry ycx(String str, Object obj) {
        if (!TextUtils.isEmpty(str) && obj != null) {
            this.ycx.put(str, obj);
        }
        return this;
    }

    public String zb() {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, Object> entry : this.ycx.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            return jSONObject.toString();
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VqjtZ", "ce87lFGWeuqTTQ==", "T+EHhgyyWtOSQ9la", 37);
            return "";
        }
    }

    public static ry ycx() {
        return new ry();
    }
}
