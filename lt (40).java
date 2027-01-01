package com.bytedance.sdk.openadsdk.core.model;

import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lt {
    private int ul;
    private String ycx = "";
    private String zb = "";
    private String sya = "";
    private String dj = "";
    private double lud = -1.0d;
    private int lt = -1;

    public double dj() {
        return this.lud;
    }

    public JSONObject fby() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("app_name", zb());
            jSONObject.put(CampaignEx.JSON_KEY_APP_SIZE, lt());
            jSONObject.put("comment_num", lud());
            jSONObject.put(DownloadModel.DOWNLOAD_URL, ycx());
            jSONObject.put(CampaignEx.JSON_KEY_PACKAGE_NAME, sya());
            jSONObject.put("score", dj());
            jSONObject.put("app_category", ul());
            return jSONObject;
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "ev49vA26Zg==", "T+EHpiySRsWKT9RJ", 101);
            com.bytedance.sdk.component.utils.htf.sya(e.toString(), new Object[0]);
            return jSONObject;
        }
    }

    public int lt() {
        return this.ul;
    }

    public int lud() {
        return this.lt;
    }

    public String sya() {
        return this.sya;
    }

    public String ul() {
        return this.dj;
    }

    public void ycx(double d) {
        if (d < 1.0d || d > 5.0d) {
            this.lud = -1.0d;
        } else {
            this.lud = d;
        }
    }

    public String zb() {
        return this.zb;
    }

    public void dj(String str) {
        this.dj = str;
    }

    public void sya(String str) {
        this.sya = str;
    }

    public void zb(String str) {
        this.zb = str;
    }

    public void zb(int i2) {
        this.ul = i2;
    }

    public void ycx(String str) {
        this.ycx = str;
    }

    public String ycx() {
        return this.ycx;
    }

    public void ycx(int i2) {
        if (i2 <= 0) {
            this.lt = -1;
        } else {
            this.lt = i2;
        }
    }
}
