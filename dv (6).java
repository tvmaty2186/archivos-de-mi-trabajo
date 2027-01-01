package com.bytedance.sdk.openadsdk.core.model;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dv {
    private final int dj;
    private final int sya;
    private final int ycx;
    private final int zb;

    public dv(JSONObject jSONObject) {
        this.ycx = jSONObject.optInt("max_time", 0);
        this.zb = jSONObject.optInt("auto_skip_time", -1);
        this.sya = jSONObject.optInt("show_after_inactivity", 10);
        this.dj = jSONObject.optInt("user_wait_time", 10);
    }

    public int sya() {
        return this.dj;
    }

    public int ycx() {
        return this.ycx;
    }

    public int zb() {
        return this.sya;
    }
}
