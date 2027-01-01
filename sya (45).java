package com.bytedance.sdk.openadsdk.ok.ycx;

import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.kgy;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya extends com.bytedance.sdk.component.ycx.sya<JSONObject, JSONObject> {
    private final WeakReference<kgy> ycx;

    public sya(kgy kgyVar) {
        this.ycx = new WeakReference<>(kgyVar);
    }

    @Override // com.bytedance.sdk.component.ycx.sya
    public void ycx(@NonNull JSONObject jSONObject, @NonNull com.bytedance.sdk.component.ycx.lud ludVar) throws Exception {
        kgy kgyVar = this.ycx.get();
        if (kgyVar == null) {
            sya();
        } else {
            kgyVar.ul(jSONObject);
        }
    }

    public static void ycx(com.bytedance.sdk.component.ycx.syc sycVar, final kgy kgyVar) {
        sycVar.ycx("newClickEvent", new com.bytedance.sdk.component.ycx.sya.zb() { // from class: com.bytedance.sdk.openadsdk.ok.ycx.sya.1
            @Override // com.bytedance.sdk.component.ycx.sya.zb
            public com.bytedance.sdk.component.ycx.sya ycx() {
                return new sya(kgyVar);
            }
        });
    }
}
