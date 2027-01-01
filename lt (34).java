package com.bytedance.sdk.openadsdk.core.ry.lt;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.component.utils.pmi;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.uh;
import com.bytedance.sdk.openadsdk.utils.oby;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lt {
    private final String ycx = "UGenV3OpenLinks";
    private final String zb = "landingStyle";
    private final String sya = "url";
    private final String dj = "fallbackUrl";

    public void ycx(Context context, boolean z, tn tnVar, String str, Map<String, Object> map, com.bytedance.sdk.openadsdk.core.widget.lt ltVar) {
        int i2;
        if (map == null || map.isEmpty()) {
            return;
        }
        try {
            Object obj = map.get("landingStyle");
            Object obj2 = map.get("url");
            Object obj3 = map.get("fallbackUrl");
            if (obj != null) {
                try {
                    i2 = Integer.parseInt(String.valueOf(obj));
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDfJs35BY0k6f", "bskomzXvRteFRPtUghqz", "VP4omyK4RcaOTudcixSMIVXlPg==", 36);
                    i2 = -1;
                }
            } else {
                i2 = -1;
            }
            if (ycx(i2, obj2 != null ? String.valueOf(obj2) : null, obj3 != null ? String.valueOf(obj3) : null)) {
                uh.ycx(context, z, ycx(map), tnVar, str, oby.ycx(str), null, ltVar);
            }
        } catch (Throwable th2) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDfJs35BY0k6f", "bskomzXvRteFRPtUghqz", "VP4omyK4RcaOTudcixSMIVXlPg==", 65);
            htf.sya("UGenV3OpenLinks", th2.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x001f  */
    /* JADX WARN: Code duplicated, block: B:19:0x0025 A[RETURN] */
    private boolean ycx(int i2, String str, String str2) {
        if (i2 == 1) {
            if (!pmi.ycx(str)) {
                return false;
            }
        } else if (i2 != 2) {
            if (i2 == 3) {
                if (!pmi.ycx(str)) {
                    return false;
                }
            }
        } else if ((TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) || !pmi.ycx(str2)) {
            return false;
        }
        return true;
    }

    private JSONObject ycx(Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            try {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    Object value = entry.getValue();
                    if (value != null) {
                        jSONObject.put(entry.getKey(), String.valueOf(value));
                    }
                }
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDfJs35BY0k6f", "bskomzXvRteFRPtUghqz", "Vu89xymvZsk=", 103);
            }
        }
        return jSONObject;
    }
}
