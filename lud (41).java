package com.bytedance.sdk.openadsdk.core.settings;

import com.bytedance.sdk.component.utils.htf;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public interface lud {
    public static final zb<JSONObject> ycx = new zb<JSONObject>() { // from class: com.bytedance.sdk.openadsdk.core.settings.lud.1
        @Override // com.bytedance.sdk.openadsdk.core.settings.lud.zb
        /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
        public JSONObject zb(String str) {
            try {
                return new JSONObject(str);
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "ct0ogRe1Z8CTbtZJjSOlOFT9JIEMrnCD0Q==", "WPwolBe5", 18);
                htf.ycx("ISettingsDataRepository", "", e);
                return null;
            }
        }
    };
    public static final zb<Set<String>> zb = new zb<Set<String>>() { // from class: com.bytedance.sdk.openadsdk.core.settings.lud.2
        @Override // com.bytedance.sdk.openadsdk.core.settings.lud.zb
        /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
        public Set<String> zb(String str) {
            HashSet hashSet = new HashSet();
            try {
                JSONArray jSONArray = new JSONArray(str);
                int length = jSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    hashSet.add(jSONArray.getString(i2));
                }
                return hashSet;
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "ct0ogRe1Z8CTbtZJjSOlOFT9JIEMrnCD0g==", "WPwolBe5", 34);
                htf.ycx("ISettingsDataRepository", "", e);
                return hashSet;
            }
        }
    };

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface ycx {
        ycx ycx(String str);

        ycx ycx(String str, float f);

        ycx ycx(String str, int i2);

        ycx ycx(String str, long j);

        ycx ycx(String str, String str2);

        ycx ycx(String str, boolean z);

        void ycx();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface zb<T> {
        T zb(String str);
    }

    void ycx(JSONObject jSONObject);
}
