package com.bytedance.sdk.openadsdk.dj;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ul {
    private long dj;
    private long lud;
    private long sya;
    private long ycx;
    private long zb;

    public void dj(long j) {
        if (this.dj <= 0) {
            this.dj = j;
        }
    }

    public void lud(long j) {
        if (this.lud <= 0) {
            this.lud = j;
        }
    }

    public void sya(long j) {
        if (this.sya <= 0) {
            this.sya = j;
        }
    }

    public JSONObject ycx(JSONObject jSONObject) {
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "euoenQyrXc6NTw==", "XOs5tAePYciXft5QiQ==", 143);
                return jSONObject;
            }
        }
        long j = this.ycx;
        if (j > 0) {
            jSONObject.put("show_start", j);
            long j2 = this.zb;
            if (j2 > 0) {
                jSONObject.put("show_firstQuartile", j2);
                long j3 = this.sya;
                if (j3 > 0) {
                    jSONObject.put("show_mid", j3);
                    long j4 = this.dj;
                    if (j4 > 0) {
                        jSONObject.put("show_thirdQuartile", j4);
                        long j5 = this.lud;
                        if (j5 > 0) {
                            jSONObject.put("show_full", j5);
                        }
                    }
                }
            }
        }
        return jSONObject;
    }

    public void zb(long j) {
        if (this.zb <= 0) {
            this.zb = j;
        }
    }

    public JSONObject zb() {
        return ycx((JSONObject) null);
    }

    public boolean ycx() {
        return this.ycx > 0;
    }

    public void ycx(long j, float f) {
        if (f > 0.0f) {
            ycx(j);
        }
        double d = f;
        if (d >= 0.25d) {
            ycx(j);
            zb(j);
        }
        if (d >= 0.5d) {
            ycx(j);
            zb(j);
            sya(j);
        }
        if (d >= 0.75d) {
            ycx(j);
            zb(j);
            sya(j);
            dj(j);
        }
        if (f >= 1.0f) {
            ycx(j);
            zb(j);
            sya(j);
            dj(j);
            lud(j);
        }
    }

    public void ycx(long j) {
        if (this.ycx <= 0) {
            this.ycx = j;
        }
    }
}
