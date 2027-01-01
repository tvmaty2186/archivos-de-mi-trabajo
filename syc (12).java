package com.bytedance.sdk.openadsdk.core.model;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class syc {
    private final int ycx;
    private final int zb;

    public syc(JSONObject jSONObject) {
        this.ycx = jSONObject.optInt("auto_click", 0);
        this.zb = jSONObject.optInt("hidden_bar", 0);
    }

    public static boolean ycx(tn tnVar) {
        if (tnVar == null || !tnVar.wnd() || tnVar.kyd() == null) {
            return false;
        }
        return tnVar.kyd().zb();
    }

    public boolean zb() {
        return this.zb == 1;
    }

    public int ycx() {
        return this.ycx;
    }
}
