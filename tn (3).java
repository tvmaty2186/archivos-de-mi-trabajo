package com.bytedance.sdk.openadsdk.ok.ycx;

import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.core.ifb;
import com.bytedance.sdk.openadsdk.core.kgy;
import com.bytedance.sdk.openadsdk.utils.yzp;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class tn extends com.bytedance.sdk.component.ycx.dj<JSONObject, JSONObject> {
    private String dj;
    private com.bytedance.sdk.openadsdk.core.model.tn sya;
    private com.bytedance.sdk.component.jw.fby ycx;
    private kgy zb;

    public tn(com.bytedance.sdk.component.jw.fby fbyVar, String str, kgy kgyVar, com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        this.ycx = fbyVar;
        this.dj = str;
        this.zb = kgyVar;
        this.sya = tnVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.bytedance.sdk.component.ycx.dj
    public JSONObject ycx(String str, JSONObject jSONObject, com.bytedance.sdk.component.ycx.lud ludVar) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        String str2 = this.dj;
        str2.getClass();
        switch (str2) {
            case "getCurrentVisibleState":
                com.bytedance.sdk.openadsdk.core.model.tn tnVar = this.sya;
                if (tnVar != null) {
                    jSONObject2.put("visibleState", !ifb.ycx(this.ycx, 20, tnVar.tz(), false) ? 1 : 0);
                }
                return jSONObject2;
            case "closeWebview":
                yzp.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.ok.ycx.tn.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (tn.this.ycx != null) {
                            tn.this.ycx.setVisibility(8);
                            ViewGroup viewGroup = (ViewGroup) tn.this.ycx.getParent();
                            if (viewGroup != null) {
                                viewGroup.removeView(tn.this.ycx);
                            }
                        }
                    }
                });
                jSONObject2.put("success", true);
                return jSONObject2;
            case "makeVisible":
                if (this.ycx == null) {
                    jSONObject2.put("success", false);
                    return jSONObject2;
                }
                jSONObject2.put("success", true);
                yzp.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.ok.ycx.tn.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (tn.this.ycx != null) {
                            tn.this.ycx.setVisibility(0);
                        }
                    }
                });
                return jSONObject2;
            default:
                return jSONObject2;
        }
    }

    public static void ycx(com.bytedance.sdk.component.ycx.syc sycVar, com.bytedance.sdk.component.jw.fby fbyVar, kgy kgyVar, com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        sycVar.ycx("closeWebview", new tn(fbyVar, "closeWebview", kgyVar, tnVar));
        sycVar.ycx("makeVisible", new tn(fbyVar, "makeVisible", kgyVar, tnVar));
        sycVar.ycx("getCurrentVisibleState", new tn(fbyVar, "getCurrentVisibleState", kgyVar, tnVar));
    }
}
