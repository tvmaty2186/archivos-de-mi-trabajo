package com.bytedance.sdk.openadsdk.ok.ycx;

import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.kgy;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx extends com.bytedance.sdk.component.ycx.sya<JSONObject, JSONObject> {
    private final WeakReference<kgy> ycx;

    public ycx(kgy kgyVar) {
        this.ycx = new WeakReference<>(kgyVar);
    }

    @Override // com.bytedance.sdk.component.ycx.sya
    public void ycx(@NonNull JSONObject jSONObject, @NonNull com.bytedance.sdk.component.ycx.lud ludVar) throws Exception {
        kgy kgyVar = this.ycx.get();
        if (kgyVar == null) {
            sya();
        } else {
            kgyVar.ycx(jSONObject, new com.bytedance.sdk.openadsdk.ry.dj() { // from class: com.bytedance.sdk.openadsdk.ok.ycx.ycx.2
                @Override // com.bytedance.sdk.openadsdk.ry.dj
                public void ycx(boolean z, com.bytedance.sdk.openadsdk.core.model.ycx ycxVar) {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        if (!z) {
                            ycx.this.ycx(jSONObject2);
                        } else {
                            jSONObject2.put("creatives", kgy.ycx(ycxVar));
                            ycx.this.ycx(jSONObject2);
                        }
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4YCojpS6iqQUfJkwpRC2Fk=", "f+EKkBedbdSmWNhQohS0P1T8JrQQpWfErU/DVYMV5Ho=", "VOAMkS+zaMOFTg==", 76);
                    }
                }
            });
        }
    }

    public static void ycx(com.bytedance.sdk.component.ycx.syc sycVar, final kgy kgyVar) {
        sycVar.ycx("getNetworkData", new com.bytedance.sdk.component.ycx.sya.zb() { // from class: com.bytedance.sdk.openadsdk.ok.ycx.ycx.1
            @Override // com.bytedance.sdk.component.ycx.sya.zb
            public com.bytedance.sdk.component.ycx.sya ycx() {
                return new ycx(kgyVar);
            }
        });
    }
}
