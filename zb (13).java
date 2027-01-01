package com.bytedance.sdk.openadsdk.dv;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public interface zb {
    public static final ycx<JSONObject> ycx = new ycx<JSONObject>() { // from class: com.bytedance.sdk.openadsdk.dv.zb.1
        @Override // com.bytedance.sdk.openadsdk.dv.zb.ycx
        /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
        public JSONObject zb(String str) {
            try {
                return new JSONObject(str);
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE58FsilP6yqM", "ct05hwKobMCZeNJNgwKpPFT8NNFS", "WPwolBe5", 18);
                return null;
            }
        }
    };

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface ycx<T> {
        T zb(String str);
    }
}
