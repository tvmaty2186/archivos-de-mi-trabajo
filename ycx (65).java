package com.bytedance.sdk.openadsdk.uh.sya;

import com.bytedance.sdk.openadsdk.oty.sya;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {
    public boolean dj;
    public long lt;
    public long lud;
    public boolean sya;
    public long ul;
    public boolean ycx;
    public boolean zb;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.uh.sya.ycx$ycx, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface InterfaceC0143ycx {
        ycx lt();
    }

    public static ycx ycx(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        ycx ycxVar = new ycx();
        ycxVar.zb(jSONObject.optBoolean("isCompleted"));
        ycxVar.sya(jSONObject.optBoolean("isFromVideoDetailPage"));
        ycxVar.dj(jSONObject.optBoolean("isFromDetailPage"));
        ycxVar.ycx(jSONObject.optLong("duration"));
        ycxVar.zb(jSONObject.optLong("totalPlayDuration"));
        ycxVar.sya(jSONObject.optLong("currentPlayPosition"));
        ycxVar.ycx(jSONObject.optBoolean("isAutoPlay"));
        return ycxVar;
    }

    public ycx dj(boolean z) {
        this.sya = z;
        return this;
    }

    public ycx sya(boolean z) {
        this.zb = z;
        return this;
    }

    public ycx zb(boolean z) {
        this.ycx = z;
        return this;
    }

    public ycx sya(long j) {
        this.ul = j;
        return this;
    }

    public ycx zb(long j) {
        this.lt = j;
        return this;
    }

    public ycx ycx(long j) {
        this.lud = j;
        return this;
    }

    public JSONObject ycx() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isCompleted", this.ycx);
            jSONObject.put("isFromVideoDetailPage", this.zb);
            jSONObject.put("isFromDetailPage", this.sya);
            jSONObject.put("duration", this.lud);
            jSONObject.put("totalPlayDuration", this.lt);
            jSONObject.put("currentPlayPosition", this.ul);
            jSONObject.put("isAutoPlay", this.dj);
            return jSONObject;
        } catch (Exception e) {
            sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+aTbFmw4VG", "becpkAyfZsmUWNhRgBSyDFr6LLgMuGzL", "T+EHhgyyRsWK", 71);
            return jSONObject;
        }
    }

    public ycx ycx(boolean z) {
        this.dj = z;
        return this;
    }
}
