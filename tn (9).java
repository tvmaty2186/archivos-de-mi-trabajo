package com.bytedance.sdk.component.utils;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class tn {
    private static zb ycx;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static abstract class ycx {
        public abstract JSONObject ycx();

        public final String zb() {
            try {
                return ycx().toString();
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "aMoGuQy7bsKSDvZfnwWyKVj6HZQRvWTUp0/ZWJ4QtCdJ", "XOs5sBW5Z9OwS8VcgQI=", 30);
                return "";
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface zb {
        void ycx(String str, boolean z, ycx ycxVar);
    }

    public static void ycx(String str, ycx ycxVar) {
        zb zbVar = ycx;
        if (zbVar == null) {
            return;
        }
        zbVar.ycx(str, false, ycxVar);
    }

    public static void ycx(zb zbVar) {
        ycx = zbVar;
    }
}
