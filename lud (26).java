package com.bytedance.sdk.openadsdk.ok.ycx;

import com.bytedance.sdk.openadsdk.core.kgy;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lud extends com.bytedance.sdk.component.ycx.pmi<JSONObject, JSONObject> {
    public static final HashSet<String> ycx = new HashSet<>(Arrays.asList("getTemplateInfo", "initRenderFinish", "requestPauseVideo", "videoFrameChanged"));
    private final kgy zb;

    public lud(kgy kgyVar) {
        this.zb = kgyVar;
    }

    private void dj() {
        kgy kgyVar = this.zb;
        if (kgyVar != null) {
            kgyVar.jw();
        }
    }

    private String sya() {
        kgy kgyVar = this.zb;
        return kgyVar != null ? kgyVar.lud(false) : "";
    }

    private void zb(JSONObject jSONObject) {
        kgy kgyVar;
        if (jSONObject == null || (kgyVar = this.zb) == null) {
            return;
        }
        kgyVar.lud(jSONObject);
    }

    @Override // com.bytedance.sdk.component.ycx.dj
    public JSONObject ycx(String str, JSONObject jSONObject, com.bytedance.sdk.component.ycx.lud ludVar) throws Exception {
        str.getClass();
        switch (str) {
            case "initRenderFinish":
                dj();
                return null;
            case "videoFrameChanged":
                zb(jSONObject);
                return null;
            case "getTemplateInfo":
                return new JSONObject(sya());
            case "requestPauseVideo":
                ycx(jSONObject);
                return null;
            default:
                return null;
        }
    }

    public static void ycx(com.bytedance.sdk.component.ycx.syc sycVar, kgy kgyVar) {
        sycVar.ycx(ycx, new lud(kgyVar));
    }

    private void ycx(JSONObject jSONObject) {
        kgy kgyVar;
        if (jSONObject == null || (kgyVar = this.zb) == null) {
            return;
        }
        kgyVar.dj(jSONObject);
    }
}
