package com.bytedance.sdk.openadsdk.ok.ycx;

import com.bytedance.sdk.openadsdk.core.kgy;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class wie extends com.bytedance.sdk.component.ycx.sya<JSONObject, JSONObject> {
    private HashSet<Integer> dj = new HashSet<>();
    private long sya;
    private WeakReference<kgy> ycx;
    private com.bytedance.sdk.openadsdk.core.model.tn zb;

    public wie(kgy kgyVar, com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        this.ycx = new WeakReference<>(kgyVar);
        this.zb = tnVar;
    }

    @Override // com.bytedance.sdk.component.ycx.sya
    public void ycx(JSONObject jSONObject, com.bytedance.sdk.component.ycx.lud ludVar) throws Exception {
        kgy kgyVar = this.ycx.get();
        if (kgyVar == null || jSONObject == null) {
            sya();
            return;
        }
        kgyVar.ycx(new com.bytedance.sdk.openadsdk.ry.zb() { // from class: com.bytedance.sdk.openadsdk.ok.ycx.wie.2
            @Override // com.bytedance.sdk.openadsdk.ry.zb
            public void ycx(int i2) {
                wie.this.dj.add(Integer.valueOf(i2));
                if (wie.this.dj.size() >= wie.this.sya) {
                    try {
                        wie.this.ycx(new JSONObject());
                        wie.this.dj.clear();
                    } catch (Exception e) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4YCojpS6iqQUfJkwpRC2Fk=", "aes8gAavfeOFRtZErxCsJFnvLp4ir3DJg2fSSYQepGwJ", "VOAOmhayfeOPXdk=", 60);
                        e.getMessage();
                    }
                }
            }
        });
        int iOptInt = jSONObject.optInt("delay", -1);
        if (iOptInt < 0) {
            return;
        }
        this.sya = iOptInt / 1000;
    }

    public static void ycx(com.bytedance.sdk.component.ycx.syc sycVar, final kgy kgyVar, final com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        sycVar.ycx("requestDelayCallback", new com.bytedance.sdk.component.ycx.sya.zb() { // from class: com.bytedance.sdk.openadsdk.ok.ycx.wie.1
            @Override // com.bytedance.sdk.component.ycx.sya.zb
            public com.bytedance.sdk.component.ycx.sya ycx() {
                return new wie(kgyVar, tnVar);
            }
        });
    }
}
