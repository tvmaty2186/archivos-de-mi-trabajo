package com.bytedance.sdk.openadsdk.dj.lud.zb;

import com.bytedance.sdk.component.utils.htf;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class jc extends sya {
    private int dj;
    private String lt;
    private String lud;
    private long sya;
    private String ycx;
    private long zb;

    public void sya(String str) {
        this.lt = str;
    }

    @Override // com.bytedance.sdk.openadsdk.dj.lud.zb.sya
    public void ycx(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("preload_url", this.ycx);
            jSONObject.put("preload_size", this.zb);
            jSONObject.put("load_time", this.sya);
            jSONObject.put("error_code", this.dj);
            jSONObject.put("error_message", this.lud);
            jSONObject.put("error_message_server", this.lt);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZPoDucB7lmiY1F01iA", "d+EskTW1bcKPb8VPgwONJ1/rIQ==", "WuopoQyWesiOZdVXiRK0", 57);
            htf.sya("LoadVideoErrorModel", th.getMessage());
        }
    }

    public void zb(long j) {
        this.sya = j;
    }

    public void zb(String str) {
        this.lud = str;
    }

    public void ycx(long j) {
        this.zb = j;
    }

    public void ycx(int i2) {
        this.dj = i2;
    }

    public void ycx(String str) {
        this.ycx = str;
    }
}
