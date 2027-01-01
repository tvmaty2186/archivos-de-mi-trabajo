package com.bytedance.sdk.openadsdk.dj.lud.zb;

import com.bytedance.sdk.component.utils.htf;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ok extends sya {
    private long dj;
    private boolean lud;
    private long sya;
    private String ycx;
    private long zb;

    public void sya(long j) {
        this.dj = j;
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
            jSONObject.put("local_cache", this.dj);
            jSONObject.put("use_global_cache", this.lud);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZPoDucB7lmiY1F01iA", "d+EskTW1bcKPecJejxSzO3bhKZAP", "WuopoQyWesiOZdVXiRK0", 65);
            htf.sya("LoadVideoSuccessModel", th.getMessage());
        }
    }

    public void zb(long j) {
        this.sya = j;
    }

    public void ycx(long j) {
        this.zb = j;
    }

    public void ycx(String str) {
        this.ycx = str;
    }

    public void ycx(boolean z) {
        this.lud = z;
    }
}
