package com.bytedance.sdk.openadsdk.ok.ycx;

import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.core.ifb;
import com.bytedance.sdk.openadsdk.core.kgy;
import com.bytedance.sdk.openadsdk.utils.yzp;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dv extends com.bytedance.sdk.component.ycx.pmi<JSONObject, JSONObject> {
    public static final HashSet<String> ycx = new HashSet<>(Arrays.asList("closeWebview", "makeVisible", "getCurrentVisibleState"));
    private com.bytedance.sdk.openadsdk.core.model.tn dj;
    private kgy sya;
    private com.bytedance.sdk.component.jw.fby zb;

    public dv(com.bytedance.sdk.component.jw.fby fbyVar, kgy kgyVar, com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        this.zb = fbyVar;
        this.sya = kgyVar;
        this.dj = tnVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.bytedance.sdk.component.ycx.dj
    public JSONObject ycx(String str, JSONObject jSONObject, com.bytedance.sdk.component.ycx.lud ludVar) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        str.getClass();
        switch (str) {
            case "getCurrentVisibleState":
                com.bytedance.sdk.openadsdk.core.model.tn tnVar = this.dj;
                if (tnVar != null) {
                    jSONObject2.put("visibleState", !ifb.ycx(this.zb, 20, tnVar.tz(), false) ? 1 : 0);
                }
                return jSONObject2;
            case "closeWebview":
                yzp.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.ok.ycx.dv.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (dv.this.zb != null) {
                            dv.this.zb.setVisibility(8);
                            ViewGroup viewGroup = (ViewGroup) dv.this.zb.getParent();
                            if (viewGroup != null) {
                                viewGroup.removeView(dv.this.zb);
                            }
                        }
                    }
                });
                jSONObject2.put("success", true);
                return jSONObject2;
            case "makeVisible":
                if (this.zb == null) {
                    jSONObject2.put("success", false);
                    return jSONObject2;
                }
                jSONObject2.put("success", true);
                yzp.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.ok.ycx.dv.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (dv.this.zb != null) {
                            dv.this.zb.setVisibility(0);
                        }
                    }
                });
                return jSONObject2;
            default:
                return jSONObject2;
        }
    }

    public static void ycx(com.bytedance.sdk.component.ycx.syc sycVar, com.bytedance.sdk.component.jw.fby fbyVar, kgy kgyVar, com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        sycVar.ycx(ycx, new dv(fbyVar, kgyVar, tnVar));
    }
}
