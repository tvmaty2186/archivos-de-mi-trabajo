package com.bytedance.sdk.openadsdk.dj.ycx.ycx;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class fby {
    public static final fby ycx = new fby();
    private static final com.bytedance.sdk.openadsdk.dv.zb.ycx<fby> zb = new com.bytedance.sdk.openadsdk.dv.zb.ycx<fby>() { // from class: com.bytedance.sdk.openadsdk.dj.ycx.ycx.fby.1
        @Override // com.bytedance.sdk.openadsdk.dv.zb.ycx
        /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
        public fby zb(String str) {
            return new fby(str);
        }
    };
    private final ycx dj;
    private final ycx lud;
    private final ycx sya;

    public fby(String str) {
        ycx ycxVar = new ycx(1, 50);
        this.sya = ycxVar;
        ycx ycxVar2 = new ycx(1, 50);
        this.dj = ycxVar2;
        ycx ycxVar3 = new ycx(3, 50);
        this.lud = ycxVar3;
        try {
            JSONObject jSONObject = new JSONObject(str);
            ycxVar.ycx(jSONObject.optJSONObject("al_hi"));
            ycxVar2.ycx(jSONObject.optJSONObject("al_no"));
            ycxVar3.ycx(jSONObject.optJSONObject("st_no"));
        } catch (JSONException unused) {
        }
    }

    private static fby dj() {
        return (fby) com.bytedance.sdk.openadsdk.dv.lud.ycx("olog_config", ycx, zb);
    }

    public static com.bytedance.sdk.component.lt.ycx.dj.zb.ycx sya() {
        return dj().lud.ycx();
    }

    public static com.bytedance.sdk.component.lt.ycx.dj.zb.ycx ycx() {
        return dj().sya.ycx();
    }

    public static com.bytedance.sdk.component.lt.ycx.dj.zb.ycx zb() {
        return dj().dj.ycx();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        public int ycx;
        public int zb;

        public ycx(int i2, int i3) {
            this.ycx = i2;
            this.zb = i3;
        }

        public String toString() {
            return super.toString();
        }

        public void ycx(JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            this.ycx = jSONObject.optInt("m_c_c", this.ycx);
            this.zb = jSONObject.optInt("b_u_m_c", this.zb);
        }

        public com.bytedance.sdk.component.lt.ycx.dj.zb.ycx ycx() {
            return com.bytedance.sdk.component.lt.ycx.dj.zb.ycx.ycx(this.ycx, this.zb);
        }
    }

    private fby() {
        this.sya = new ycx(1, 50);
        this.dj = new ycx(1, 50);
        this.lud = new ycx(3, 50);
    }
}
