package com.bytedance.sdk.openadsdk.component.reward.sya.ycx;

import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.tapjoy.TJAdUnitConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dj {
    private float dj;
    private int ea;
    private String fby;
    private String jc;
    private JSONObject jw;
    private float lt;
    private float lud;
    private String sya;
    private float ul;
    private int ycx;
    private boolean zb = true;

    public static dj zb(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        dj djVar = new dj();
        djVar.zb(jSONObject.optString("url"));
        djVar.ycx(jSONObject.optInt("materialPosition"));
        djVar.zb(jSONObject.optInt("showType"));
        djVar.ycx(jSONObject.optBoolean("lpClickable", true));
        float fZb = dc.zb(pmi.ycx(), (float) jSONObject.optDouble("x"));
        float fZb2 = dc.zb(pmi.ycx(), (float) jSONObject.optDouble("y"));
        float fZb3 = dc.zb(pmi.ycx(), (float) jSONObject.optDouble(TJAdUnitConstants.String.WIDTH));
        float fZb4 = dc.zb(pmi.ycx(), (float) jSONObject.optDouble(TJAdUnitConstants.String.HEIGHT));
        djVar.ycx(fZb);
        djVar.zb(fZb2);
        djVar.sya(fZb3);
        djVar.dj(fZb4);
        djVar.sya(jSONObject.optString("tag"));
        djVar.ycx(jSONObject.optString("sessionID"));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("materialDict");
        if (jSONObjectOptJSONObject != null) {
            djVar.ycx(jSONObjectOptJSONObject);
        }
        return djVar;
    }

    public boolean dj() {
        return this.zb;
    }

    public float fby() {
        return this.lt;
    }

    public String jc() {
        return this.fby;
    }

    public float jw() {
        return this.ul;
    }

    public float lt() {
        return this.dj;
    }

    public String lud() {
        return this.sya;
    }

    public int sya() {
        return this.ycx;
    }

    public float ul() {
        return this.lud;
    }

    public boolean ycx(float f, float f2) {
        if (f < lt()) {
            return false;
        }
        if (f > fby() + lt() || f2 < ul()) {
            return false;
        }
        return f2 <= jw() + ul();
    }

    public void dj(float f) {
        this.ul = f;
    }

    public void sya(float f) {
        this.lt = f;
    }

    public void sya(String str) {
        this.fby = str;
    }

    public void ycx(int i2) {
        this.ea = i2;
    }

    public void ycx(String str) {
        this.jc = str;
    }

    public void ycx(boolean z) {
        this.zb = z;
    }

    public void ycx(float f) {
        this.dj = f;
    }

    public void ycx(JSONObject jSONObject) {
        this.jw = jSONObject;
    }

    public int ycx() {
        return this.ea;
    }

    public void zb(int i2) {
        this.ycx = i2;
    }

    public void zb(String str) {
        this.sya = str;
    }

    public void zb(float f) {
        this.lud = f;
    }

    public String zb() {
        return this.jc;
    }
}
