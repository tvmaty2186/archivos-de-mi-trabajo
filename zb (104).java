package com.bytedance.sdk.openadsdk.core.model;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb {
    private String dj;
    private boolean lt;
    private String lud;
    private String sya;
    private String ycx;
    private String zb;

    public String dj() {
        return this.lud;
    }

    public boolean lt() {
        return this.lt;
    }

    public String lud() {
        return this.dj;
    }

    public String sya() {
        return this.sya;
    }

    public JSONObject ul() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(CampaignEx.JSON_KEY_PRIVACY_URL, this.sya);
            jSONObject.put("privacy_title", this.dj);
            jSONObject.put("text", this.zb);
            jSONObject.put(RewardPlus.ICON, this.ycx);
            return jSONObject;
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "euoBlAG5ZQ==", "T+EHhgyyRsWK", 73);
            return jSONObject;
        }
    }

    public void ycx(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.ycx = jSONObject.optString(RewardPlus.ICON);
        this.zb = jSONObject.optString("text");
        this.sya = jSONObject.optString(CampaignEx.JSON_KEY_PRIVACY_URL);
        this.dj = jSONObject.optString("privacy_title");
        this.lud = jSONObject.optString("iab_privacy_bar_text");
    }

    public String zb() {
        return this.zb;
    }

    public String ycx() {
        return this.ycx;
    }

    public void ycx(boolean z) {
        this.lt = z;
    }
}
