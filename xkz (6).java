package com.bytedance.sdk.openadsdk.ok.ycx;

import com.bytedance.sdk.openadsdk.core.kgy;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class xkz extends com.bytedance.sdk.component.ycx.pmi<JSONObject, JSONObject> {
    private static final HashSet<String> ycx = new HashSet<>(Arrays.asList("popupShow", "popupDismiss", "changeCountdownStatus", "getCurrentCountdownStatus", "popupRenderDidFinish"));
    private final kgy zb;

    public xkz(kgy kgyVar) {
        this.zb = kgyVar;
    }

    @Override // com.bytedance.sdk.component.ycx.dj
    public JSONObject ycx(String str, JSONObject jSONObject, com.bytedance.sdk.component.ycx.lud ludVar) throws Exception {
        str.getClass();
        switch (str) {
            case "popupDismiss":
                this.zb.pmi();
                return null;
            case "popupShow":
                this.zb.wie();
                return null;
            case "getCurrentCountdownStatus":
                return this.zb.uh();
            case "popupRenderDidFinish":
                this.zb.htf();
                return null;
            case "changeCountdownStatus":
                this.zb.ry(jSONObject);
                return null;
            default:
                return null;
        }
    }

    public static void ycx(com.bytedance.sdk.component.ycx.syc sycVar, kgy kgyVar) {
        sycVar.ycx(ycx, new xkz(kgyVar));
    }
}
