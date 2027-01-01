package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class wie {
    private ycx ycx;
    private ycx zb;

    public wie(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("easy_playable");
        if (jSONObjectOptJSONObject != null) {
            this.ycx = new ycx(jSONObjectOptJSONObject.optJSONObject("components"));
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("popup");
        if (jSONObjectOptJSONObject2 != null) {
            this.zb = new ycx(jSONObjectOptJSONObject2.optJSONObject("components"));
        }
    }

    public static ycx sya(tn tnVar) {
        wie wieVarNa;
        if (tnVar == null || (wieVarNa = tnVar.na()) == null) {
            return null;
        }
        return wieVarNa.ycx;
    }

    public static boolean ycx(tn tnVar, boolean z) {
        wie wieVarNa;
        if (tnVar == null || (wieVarNa = tnVar.na()) == null) {
            return false;
        }
        if (z) {
            ycx ycxVar = wieVarNa.zb;
            return ycxVar != null && ycxVar.ycx();
        }
        ycx ycxVar2 = wieVarNa.ycx;
        return ycxVar2 != null && ycxVar2.ycx();
    }

    public static ycx zb(tn tnVar) {
        wie wieVarNa;
        if (tnVar == null || (wieVarNa = tnVar.na()) == null) {
            return null;
        }
        return wieVarNa.zb;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        C0101ycx ycx;
        C0101ycx zb;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.model.wie$ycx$ycx, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public static class C0101ycx {
            String ycx;

            public C0101ycx(JSONObject jSONObject) {
                if (jSONObject == null) {
                    return;
                }
                this.ycx = jSONObject.optString("entry");
            }

            public boolean ycx() {
                return !TextUtils.isEmpty(this.ycx);
            }
        }

        public ycx(JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            if (jSONObject.has("vertical")) {
                this.ycx = new C0101ycx(jSONObject.optJSONObject("vertical"));
            }
            if (jSONObject.has("horizontal")) {
                this.zb = new C0101ycx(jSONObject.optJSONObject("horizontal"));
            }
        }

        public boolean ycx() {
            C0101ycx c0101ycx = this.zb;
            if (c0101ycx != null && c0101ycx.ycx()) {
                return true;
            }
            C0101ycx c0101ycx2 = this.ycx;
            return c0101ycx2 != null && c0101ycx2.ycx();
        }

        public String ycx(boolean z) {
            if (z) {
                C0101ycx c0101ycx = this.ycx;
                if (c0101ycx != null) {
                    return c0101ycx.ycx;
                }
                return "";
            }
            C0101ycx c0101ycx2 = this.zb;
            if (c0101ycx2 != null) {
                return c0101ycx2.ycx;
            }
            return "";
        }
    }

    public static boolean ycx(tn tnVar) {
        return ycx(tnVar, false);
    }
}
