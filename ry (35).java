package com.bytedance.adsdk.ugeno.core;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ry {
    private ry dj;
    private ry lud;
    private JSONObject sya;
    private com.bytedance.adsdk.ugeno.zb.sya ycx;
    private int zb;

    public ry dj() {
        return this.dj;
    }

    public JSONObject sya() {
        return this.sya;
    }

    public String toString() {
        return "UGenEvent{mWidget=" + this.ycx + ", mEventType=" + this.zb + ", mEvent=" + this.sya + '}';
    }

    public com.bytedance.adsdk.ugeno.zb.sya ycx() {
        return this.ycx;
    }

    public int zb() {
        return this.zb;
    }

    public void ycx(com.bytedance.adsdk.ugeno.zb.sya syaVar) {
        this.ycx = syaVar;
    }

    public void zb(ry ryVar) {
        this.lud = ryVar;
    }

    public void ycx(int i2) {
        this.zb = i2;
    }

    public void ycx(JSONObject jSONObject) {
        this.sya = jSONObject;
    }

    public void ycx(ry ryVar) {
        this.dj = ryVar;
    }
}
