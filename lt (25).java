package com.bytedance.sdk.openadsdk.dj.ycx.ycx;

import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lt {
    private static int ycx = -1;

    public static boolean ycx(String str) {
        ycx ycxVar;
        if (str == null || (ycxVar = (ycx) com.bytedance.sdk.openadsdk.dv.lud.ycx("stats_new_log", ycx.ycx, new com.bytedance.sdk.openadsdk.dv.zb.ycx<ycx>() { // from class: com.bytedance.sdk.openadsdk.dj.ycx.ycx.lt.1
            @Override // com.bytedance.sdk.openadsdk.dv.zb.ycx
            /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
            public ycx zb(String str2) {
                return new ycx(str2);
            }
        })) == null) {
            return false;
        }
        return ycxVar.ycx(str);
    }

    public static boolean zb() {
        return ycx() == 3;
    }

    public static int ycx() {
        if (ycx == -1) {
            ycx = com.bytedance.sdk.openadsdk.dv.lud.ycx("send_log_type", 1);
        }
        return ycx;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        public static ycx ycx = new ycx();
        private int sya;
        private final HashSet<String> zb;

        public ycx(String str) {
            this.zb = new HashSet<>();
            this.sya = 0;
            try {
                JSONObject jSONObject = new JSONObject(str);
                this.sya = jSONObject.optInt("mode", this.sya);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("types");
                if (jSONArrayOptJSONArray != null) {
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                        this.zb.add(jSONArrayOptJSONArray.optString(i2));
                    }
                }
            } catch (Exception unused) {
            }
        }

        public boolean ycx(String str) {
            boolean zContains = this.zb.contains(str);
            int i2 = this.sya;
            if (i2 == 0 && zContains) {
                return true;
            }
            return 1 == i2 && !zContains;
        }

        public ycx() {
            this.zb = new HashSet<>();
            this.sya = 0;
        }
    }
}
