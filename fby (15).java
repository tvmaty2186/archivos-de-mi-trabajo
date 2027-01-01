package com.bytedance.sdk.openadsdk.ok.ycx;

import com.bytedance.sdk.openadsdk.core.kgy;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class fby extends com.bytedance.sdk.component.ycx.dj<JSONObject, JSONObject> {
    private final WeakReference<kgy> ycx;

    public fby(kgy kgyVar) {
        this.ycx = new WeakReference<>(kgyVar);
    }

    @Override // com.bytedance.sdk.component.ycx.dj
    public JSONObject ycx(String str, JSONObject jSONObject, com.bytedance.sdk.component.ycx.lud ludVar) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        WeakReference<kgy> weakReference = this.ycx;
        if (weakReference != null && weakReference.get() != null) {
            kgy kgyVar = this.ycx.get();
            com.bytedance.sdk.openadsdk.core.model.tn tnVarLud = kgyVar.lud();
            try {
                boolean z = true;
                int i2 = 0;
                if (jSONObject.optInt("finish", 1) != 1) {
                    z = false;
                }
                int iOptInt = jSONObject.optInt("reduce_duration", -1);
                int iYz = tnVarLud != null ? tnVarLud.yz() : 0;
                if (iOptInt >= 0 && iYz >= 0) {
                    iOptInt = Math.min(iOptInt, iYz);
                } else if (iOptInt < 0) {
                    iOptInt = iYz >= 0 ? iYz : 0;
                }
                if (z) {
                    kgyVar.sya(iOptInt);
                } else {
                    i2 = -1;
                }
                jSONObject2.put("code", i2);
                jSONObject2.put("reduce_duration", iOptInt);
                return jSONObject2;
            } catch (JSONException e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4YCojpS6iqQUfJkwpRC2Fk=", "cuA5kBG9atOJXNJ7hR+pO1PDKIELs20=", "UuA7mgi5", 57);
                com.bytedance.sdk.component.utils.htf.sya("InteractiveFinishMethod", e.getMessage());
            }
        }
        return jSONObject2;
    }

    public static void ycx(com.bytedance.sdk.component.ycx.syc sycVar, kgy kgyVar) {
        sycVar.ycx("interactiveFinish", new fby(kgyVar));
    }
}
