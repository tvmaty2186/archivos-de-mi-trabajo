package com.bytedance.sdk.openadsdk.dj.lud.zb;

import com.bytedance.sdk.component.utils.htf;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb extends sya {
    private int dj;
    private int sya;
    private long ycx;
    private long zb;

    @Override // com.bytedance.sdk.openadsdk.dj.lud.zb.sya
    public void ycx(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.ycx);
            jSONObject.put("total_duration", this.zb);
            jSONObject.put("vbtt_skip_type", this.sya);
            jSONObject.put("skip_reason", this.dj);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZPoDucB7lmiY1F01iA", "fuAplgKubfSLQ8dwgxWlJA==", "WuopoQyWesiOZdVXiRK0", 46);
            htf.sya("EndcardSkipModel", th.getMessage());
        }
    }

    public void zb(long j) {
        this.zb = j;
    }

    public void zb(int i2) {
        this.dj = i2;
    }

    public void ycx(int i2) {
        this.sya = i2;
    }

    public void ycx(long j) {
        this.ycx = j;
    }
}
