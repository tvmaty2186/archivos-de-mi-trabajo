package com.bytedance.sdk.openadsdk.dj.lud.zb;

import com.bytedance.sdk.component.utils.htf;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ry extends sya {
    public long sya;
    public long ycx;
    public int zb;

    @Override // com.bytedance.sdk.openadsdk.dj.lud.zb.sya
    public void ycx(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.ycx);
            jSONObject.put("buffers_count", this.zb);
            jSONObject.put("total_duration", this.sya);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZPoDucB7lmiY1F01iA", "a+IsjCGpb8GFWPpSiBSs", "WuopoQyWesiOZdVXiRK0", 39);
            htf.sya("PlayBufferModel", th.getMessage());
        }
    }

    public void zb(long j) {
        this.sya = j;
    }

    public void ycx(int i2) {
        this.zb = i2;
    }

    public void ycx(long j) {
        this.ycx = j;
    }
}
