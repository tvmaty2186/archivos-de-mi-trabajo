package com.bytedance.sdk.openadsdk.component.reward;

import android.os.SystemClock;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.utils.oby;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ok {
    private long dj;
    private boolean lt;
    private boolean lud;
    private long sya;
    private final JSONObject ul;
    private final ycx ycx;
    private long zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface ycx {
        void ycx(int i2, boolean z);
    }

    public ok(ycx ycxVar) {
        this.lud = true;
        this.ycx = ycxVar;
        JSONObject jSONObject = (JSONObject) com.bytedance.sdk.openadsdk.dv.lud.ycx("reward_callback_backup", (Object) null, com.bytedance.sdk.openadsdk.dv.zb.ycx);
        this.ul = jSONObject;
        if (jSONObject == null) {
            return;
        }
        this.lud = false;
    }

    public void dj() {
        JSONObject jSONObject;
        if (this.ycx != null) {
            long jElapsedRealtime = (this.dj + (this.sya > 0 ? SystemClock.elapsedRealtime() - this.sya : 0L)) / 1000;
            if (this.lud || (jSONObject = this.ul) == null || "off".equals(jSONObject.optString("type"))) {
                return;
            }
            boolean zEquals = "force".equals(this.ul.optString("type"));
            JSONObject jSONObject2 = this.ul;
            if (zEquals) {
                if (jElapsedRealtime >= jSONObject2.optInt("value", -1)) {
                    this.lt = true;
                    this.ycx.ycx(1, true);
                    return;
                }
                return;
            }
            if ("normal".equals(jSONObject2.optString("type"))) {
                int iOptInt = this.ul.optInt("value", -1);
                if (iOptInt < 0 && jElapsedRealtime >= this.zb) {
                    this.lt = false;
                    this.ycx.ycx(1, false);
                } else {
                    if (iOptInt < 0 || jElapsedRealtime < iOptInt) {
                        return;
                    }
                    this.lt = false;
                    this.ycx.ycx(1, false);
                }
            }
        }
    }

    public void sya() {
        this.lud = true;
    }

    public void ycx() {
        if (!this.lud && this.sya > 0) {
            this.dj = (SystemClock.elapsedRealtime() - this.sya) + this.dj;
            this.sya = 0L;
        }
    }

    public void zb() {
        if (this.lud) {
            return;
        }
        this.sya = SystemClock.elapsedRealtime();
    }

    public void ycx(long j) {
        if (j <= this.zb) {
            return;
        }
        this.zb = Math.min(30L, j);
    }

    public static void ycx(tn tnVar, boolean z, final int i2) {
        com.bytedance.sdk.openadsdk.dj.sya.ycx(System.currentTimeMillis(), tnVar, oby.ycx(tnVar), z ? "reward_callback" : "reward_fail_callback", new com.bytedance.sdk.openadsdk.dy.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.component.reward.ok.1
            @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
            public JSONObject ycx() {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("reason", i2);
                    return jSONObject;
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVk=", "aes6lBG4SsaMRtVcjxqDIF7tJpAR+Dg=", "XOs5pQK7Q9SPRPNcmBA=", 67);
                    return null;
                }
            }
        });
    }
}
