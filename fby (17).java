package com.bytedance.sdk.openadsdk.dj.lud.zb;

import com.bytedance.sdk.component.utils.htf;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class fby extends sya {
    private int dj;
    private long sya;
    private final com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya ycx;
    private long zb;

    public fby(com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar) {
        this.ycx = syaVar;
    }

    @Override // com.bytedance.sdk.openadsdk.dj.lud.zb.sya
    public void ycx(ycx ycxVar) throws Throwable {
        if (this.ycx.hf()) {
            String strLud = this.ycx.lud();
            String strWie = this.ycx.wie();
            File fileZb = com.bykv.vk.openvk.ycx.ycx.zb.dj.zb.zb(strLud, strWie);
            File fileSya = com.bykv.vk.openvk.ycx.ycx.zb.dj.zb.sya(strLud, strWie);
            if (fileSya.exists()) {
                fileZb = fileSya;
            }
            try {
                ycxVar.dj().put("moov_box_pos", com.bykv.vk.openvk.ycx.ycx.ycx.ul.dj.ycx(fileZb));
            } catch (JSONException e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZPoDucB7lmiY1F01iA", "fesokTOwaN6tRdNYgA==", "WesrmhG5W8KQRcVJqQelJk8=", 74);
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
            jSONObject.put("video_start_duration", this.zb);
            jSONObject.put("video_cache_size", this.sya);
            jSONObject.put("is_auto_play", this.dj);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZPoDucB7lmiY1F01iA", "fesokTOwaN6tRdNYgA==", "WuopoQyWesiOZdVXiRK0", 54);
            htf.sya("FeedPlayModel", th.getMessage());
        }
    }

    public void ycx(long j) {
        this.zb = j;
    }
}
