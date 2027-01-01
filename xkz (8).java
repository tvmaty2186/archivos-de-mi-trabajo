package com.bytedance.sdk.openadsdk.dj.lud.zb;

import com.bytedance.sdk.component.utils.htf;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class xkz extends sya {
    private final int dj;
    private final String lud;
    private final int sya;
    private long ycx;
    private long zb;

    public xkz(com.bykv.vk.openvk.ycx.ycx.ycx.sya.ycx ycxVar) {
        this.sya = ycxVar.ycx();
        this.dj = ycxVar.zb();
        this.lud = ycxVar.sya();
    }

    @Override // com.bytedance.sdk.openadsdk.dj.lud.zb.sya
    public void ycx(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.ycx);
            jSONObject.put("total_duration", this.zb);
            jSONObject.put("error_code", this.sya);
            jSONObject.put("extra_error_code", this.dj);
            jSONObject.put("error_message", this.lud);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZPoDucB7lmiY1F01iA", "a+IsjCaue8iSZ9hZiR0=", "WuopoQyWesiOZdVXiRK0", 49);
            htf.sya("PlayErrorModel", th.getMessage());
        }
    }

    public void zb(long j) {
        this.zb = j;
    }

    public void ycx(long j) {
        this.ycx = j;
    }
}
