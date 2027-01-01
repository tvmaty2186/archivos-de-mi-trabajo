package com.bytedance.sdk.openadsdk.core.model;

import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ry {
    private int sya;
    private String ycx;
    private String zb;

    @Nullable
    public JSONObject dj() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("u", this.ycx);
            jSONObject.put("ft", this.sya);
            jSONObject.put("fu", this.zb);
            return jSONObject;
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "f+sohS+1Z8w=", "T+EHpiyS", 47);
            return null;
        }
    }

    public int sya() {
        return this.sya;
    }

    public String ycx() {
        return this.ycx;
    }

    public String zb() {
        return this.zb;
    }

    public void ycx(String str) {
        this.ycx = str;
    }

    public void zb(String str) {
        this.zb = str;
    }

    public void ycx(int i2) {
        this.sya = i2;
    }
}
