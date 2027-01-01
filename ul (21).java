package com.bytedance.sdk.openadsdk.ok.ycx;

import com.bytedance.sdk.openadsdk.core.kgy;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ul extends com.bytedance.sdk.component.ycx.dj<JSONObject, JSONObject> {
    private final WeakReference<kgy> ycx;

    public ul(kgy kgyVar) {
        this.ycx = new WeakReference<>(kgyVar);
    }

    @Override // com.bytedance.sdk.component.ycx.dj
    public JSONObject ycx(String str, JSONObject jSONObject, com.bytedance.sdk.component.ycx.lud ludVar) throws Exception {
        kgy kgyVar = this.ycx.get();
        if (kgyVar != null) {
            kgyVar.ycx();
        }
        return new JSONObject();
    }

    public static void ycx(com.bytedance.sdk.component.ycx.syc sycVar, kgy kgyVar) {
        sycVar.ycx("instantPageLoad", new ul(kgyVar));
    }
}
