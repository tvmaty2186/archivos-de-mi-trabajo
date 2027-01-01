package com.bytedance.sdk.openadsdk.core.ry.lt.ycx;

import com.bytedance.sdk.openadsdk.core.model.tn;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zb {
    protected tn ycx;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        public static zb ycx(tn tnVar, com.bytedance.sdk.openadsdk.core.ry.lt.ycx ycxVar) {
            if (tnVar == null) {
                return null;
            }
            int iTz = tnVar.tz();
            if (iTz == 1) {
                return new com.bytedance.sdk.openadsdk.core.ry.lt.ycx.ycx(tnVar, ycxVar);
            }
            if (iTz == 3) {
                return new dj(tnVar, ycxVar);
            }
            if (iTz == 7 || iTz == 8) {
                return new lud(tnVar, ycxVar);
            }
            return null;
        }
    }

    public zb(tn tnVar) {
        this.ycx = tnVar;
    }

    public abstract String ycx();

    public abstract JSONObject zb();

    public void ycx(JSONObject jSONObject) {
    }
}
