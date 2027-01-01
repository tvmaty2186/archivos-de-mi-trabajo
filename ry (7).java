package com.bytedance.sdk.openadsdk.ok.ycx;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.kgy;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ry extends com.bytedance.sdk.component.ycx.dj<JSONObject, JSONObject> {
    private final kgy ycx;

    public ry(kgy kgyVar) {
        this.ycx = kgyVar;
    }

    public static void ycx(com.bytedance.sdk.component.ycx.syc sycVar, kgy kgyVar) {
        sycVar.ycx("overlayRenderFinish", new ry(kgyVar));
    }

    @Override // com.bytedance.sdk.component.ycx.dj
    @Nullable
    public JSONObject ycx(String str, @NonNull JSONObject jSONObject, @NonNull com.bytedance.sdk.component.ycx.lud ludVar) throws Exception {
        this.ycx.syc();
        return null;
    }
}
