package com.bytedance.sdk.openadsdk.core.model;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class wwx {
    private String ycx = "horizontal";
    private int zb = 1;
    private int sya = 1;
    private int dj = 0;
    private int lud = 0;
    private int lt = 0;
    private int ul = 0;
    private int fby = 5000;
    private int jw = 500;
    private int jc = 0;

    public static wwx ycx(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new wwx();
        }
        wwx wwxVar = new wwx();
        wwxVar.ycx = jSONObject.optString("direction", "horizontal");
        wwxVar.zb = jSONObject.optInt("auto_loop", 1);
        wwxVar.sya = jSONObject.optInt("allow_manual_loop", 1);
        wwxVar.dj = jSONObject.optInt("unlimited_loop", 0);
        wwxVar.lud = jSONObject.optInt("left_margin", 0);
        wwxVar.lt = jSONObject.optInt("right_margin", 0);
        wwxVar.ul = jSONObject.optInt("ad_margin", 0);
        wwxVar.fby = jSONObject.optInt("loop_interval_time", 5000);
        wwxVar.jw = jSONObject.optInt("flip_speed", 500);
        wwxVar.jc = jSONObject.optInt("stop_auto_loop", 0);
        return wwxVar;
    }

    public int dj() {
        return this.dj;
    }

    public int fby() {
        return this.fby;
    }

    public int jc() {
        return this.jc;
    }

    public int jw() {
        return this.jw;
    }

    public int lt() {
        return this.lt;
    }

    public int lud() {
        return this.lud;
    }

    public int sya() {
        return this.sya;
    }

    public int ul() {
        return this.ul;
    }

    public int zb() {
        return this.zb;
    }

    public String ycx() {
        return this.ycx;
    }
}
