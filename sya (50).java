package com.bytedance.sdk.openadsdk.dj.ycx.ycx;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.entity.b;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya {
    public boolean dj;
    private final HashMap<String, ycx> jw;
    public boolean lt;
    public long lud;
    public long sya;
    public boolean ycx;
    public boolean zb;
    private static final sya ul = new sya();
    private static final com.bytedance.sdk.openadsdk.dv.zb.ycx<sya> fby = new com.bytedance.sdk.openadsdk.dv.zb.ycx<sya>() { // from class: com.bytedance.sdk.openadsdk.dj.ycx.ycx.sya.1
        @Override // com.bytedance.sdk.openadsdk.dv.zb.ycx
        /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
        public sya zb(String str) {
            return new sya(str);
        }
    };

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class zb {
        public String lud;
        public long ycx = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
        public int zb = 50;
        public long sya = 604800000;
        public boolean dj = false;
        public int lt = 5;
        public int ul = 5;
        public long fby = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;

        public zb(String str) {
            this.lud = str;
        }

        public String toString() {
            return super.toString();
        }

        public void ycx(JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            this.ycx = jSONObject.optLong("u_d_t", this.ycx);
            this.zb = jSONObject.optInt("u_m_c", this.zb);
            this.sya = jSONObject.optLong("e_t", this.sya);
            this.dj = jSONObject.optBoolean("ena", this.dj);
            this.lt = jSONObject.optInt("n_e_b_u_n_d_c", this.lt);
            this.ul = jSONObject.optInt("b_s_e_c", this.ul);
            this.fby = jSONObject.optLong("b_s_d_t", this.fby);
        }
    }

    public sya(String str) {
        this.jw = new HashMap<>();
        this.sya = 86400000L;
        this.lud = 3000L;
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.ycx = jSONObject.optBoolean("ena_mon", this.ycx);
            this.zb = jSONObject.optBoolean("ena_wal", this.zb);
            this.sya = jSONObject.optLong("mon_u_i_ms", this.sya);
            this.dj = jSONObject.optBoolean("ena_dy_adj", this.dj);
            this.lud = jSONObject.optLong("p_u_r_d_t", this.lud);
            this.lt = jSONObject.optBoolean("s_e_u_t_p", this.lt);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ins_confs");
            if (jSONArrayOptJSONArray != null) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                    ycx ycxVar = new ycx(jSONArrayOptJSONArray.getJSONObject(i2));
                    this.jw.put(ycxVar.zb, ycxVar);
                }
            }
        } catch (JSONException unused) {
        }
    }

    @NonNull
    public static ycx ycx() {
        ycx ycxVarYcx = zb().ycx(b.JSON_KEY_ADS);
        return ycxVarYcx != null ? ycxVarYcx : ycx.ycx;
    }

    public static sya zb() {
        sya syaVar = ul;
        sya syaVar2 = (sya) com.bytedance.sdk.openadsdk.dv.lud.ycx("event_logger_config", syaVar, fby);
        return syaVar2 != null ? syaVar2 : syaVar;
    }

    @Nullable
    private ycx ycx(String str) {
        return this.jw.get(str);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        public static final ycx ycx = new ycx();
        private final zb dj;
        private final zb lud;
        private final zb sya;
        public String zb;

        public ycx(JSONObject jSONObject) {
            zb zbVar = new zb("applog");
            this.sya = zbVar;
            zb zbVar2 = new zb("stats");
            this.dj = zbVar2;
            zb zbVar3 = new zb("track");
            this.lud = zbVar3;
            try {
                this.zb = jSONObject.getString("name");
                zbVar.ycx(jSONObject.optJSONObject("applog"));
                zbVar2.ycx(jSONObject.optJSONObject("stats"));
                zbVar3.ycx(jSONObject.optJSONObject("track"));
            } catch (JSONException unused) {
            }
        }

        @NonNull
        public zb sya() {
            return this.lud;
        }

        public String toString() {
            return super.toString();
        }

        @NonNull
        public zb ycx() {
            return this.sya;
        }

        @NonNull
        public zb zb() {
            return this.dj;
        }

        public ycx() {
            this.sya = new zb("applog");
            this.dj = new zb("stats");
            this.lud = new zb("track");
        }
    }

    public sya() {
        this.jw = new HashMap<>();
        this.sya = 86400000L;
        this.lud = 3000L;
    }
}
