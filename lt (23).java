package com.bytedance.sdk.openadsdk.dj.lud.zb;

import android.os.SystemClock;
import com.applovin.sdk.AppLovinEventTypes;
import com.bytedance.sdk.component.utils.htf;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lt extends sya {
    private int dj = 0;
    private long sya;
    private final com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya ycx;
    private long zb;

    public lt(com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar) {
        this.ycx = syaVar;
    }

    @Override // com.bytedance.sdk.openadsdk.dj.lud.zb.sya
    public void ycx(ycx ycxVar) {
        super.ycx(ycxVar);
        JSONObject jSONObjectDj = ycxVar.dj();
        if (com.bytedance.sdk.openadsdk.dv.lud.ycx("re_vi_en_le", 0) != 1) {
            return;
        }
        File file = new File(this.ycx.lud(), this.ycx.wie());
        if (file.exists()) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                jSONObjectDj.put(AppLovinEventTypes.USER_COMPLETED_LEVEL, com.bykv.vk.openvk.ycx.ycx.ycx.ul.dj.ycx(file.getAbsolutePath()));
                jSONObjectDj.put("level_cost_time", SystemClock.elapsedRealtime() - jElapsedRealtime);
            } catch (JSONException e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZPoDucB7lmiY1F01iA", "fesokSyqbNWtRdNYgA==", "WesrmhG5W8KQRcVJqQelJk8=", 80);
            }
        }
    }

    public void zb(long j) {
        this.sya = j;
    }

    public void ycx(int i2) {
        this.dj = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.dj.lud.zb.sya
    public void ycx(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("total_duration", this.zb);
            jSONObject.put("buffers_time", this.sya);
            jSONObject.put("video_backup", this.dj);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZPoDucB7lmiY1F01iA", "fesokSyqbNWtRdNYgA==", "WuopoQyWesiOZdVXiRK0", 58);
            htf.sya("FeedOverModel", th.getMessage());
        }
    }

    public void ycx(long j) {
        this.zb = j;
    }
}
