package com.bytedance.sdk.openadsdk.core.model;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class hf {
    private String dj = "Next Ad";
    private int sya;
    private int ycx;
    private int zb;

    public static hf ycx(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        hf hfVar = new hf();
        try {
            int iMax = Math.max(jSONObject.optInt("endcard_show_time", 0), 0);
            int iOptInt = jSONObject.optInt("is_allow_pause", 0);
            int iOptInt2 = jSONObject.optInt(CampaignEx.JSON_KEY_LANDING_TYPE, 0);
            String strOptString = jSONObject.optString("endcard_next_ad_text", "Next Ad");
            hfVar.sya(iMax);
            hfVar.zb(iOptInt);
            hfVar.ycx(strOptString);
            hfVar.ycx(iOptInt2);
            return hfVar;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "dvshgQqdbfSDT9lY", "WPwolBe5RNKMXt58iCKjLVXr", 75);
            return hfVar;
        }
    }

    public int dj() {
        return this.ycx;
    }

    public String sya() {
        return this.dj;
    }

    public int zb() {
        return this.zb;
    }

    public void sya(int i2) {
        this.ycx = i2;
    }

    public void zb(int i2) {
        this.zb = i2;
    }

    public void ycx(int i2) {
        this.sya = i2;
    }

    public void ycx(String str) {
        this.dj = str;
    }

    public int ycx() {
        return this.sya;
    }
}
