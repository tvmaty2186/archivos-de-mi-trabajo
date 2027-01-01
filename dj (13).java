package com.bytedance.sdk.openadsdk.oty.zb;

import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.bytedance.sdk.openadsdk.utils.yzp;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dj {
    public static void ycx(final tn tnVar, final ycx ycxVar, final lud.ycx ycxVar2) {
        tnVar.yfd();
        yzp.zb(new com.bytedance.sdk.component.fby.zb.sya("mrc_report") { // from class: com.bytedance.sdk.openadsdk.oty.zb.dj.1
            @Override // java.lang.Runnable
            public void run() {
                if (tnVar.eel()) {
                    boolean zUhs = tnVar.uhs();
                    tn tnVar2 = tnVar;
                    if (zUhs) {
                        com.bytedance.sdk.openadsdk.core.xkz.zb.sya.ycx(tnVar2.skm(), new com.bytedance.sdk.openadsdk.core.xkz.zb.sya.zb("show_urls", tnVar));
                    } else {
                        com.bytedance.sdk.openadsdk.dj.sya.ycx(tnVar2);
                    }
                }
                String strYcx = oby.ycx(tnVar);
                final JSONObject jSONObject = new JSONObject();
                ycx ycxVar3 = ycxVar;
                JSONObject jSONObjectYcx = null;
                if (ycxVar3 != null) {
                    try {
                        jSONObject.put("root_view", ycx.ycx(ycxVar3));
                        lud.ycx ycxVar4 = ycxVar2;
                        if (ycxVar4 != null) {
                            int i2 = ycxVar4.ycx;
                            if (i2 != -1) {
                                jSONObject.put("dynamic_show_type", i2);
                            }
                            int i3 = ycxVar2.zb;
                            if (i3 != -1) {
                                jSONObjectYcx = com.bytedance.sdk.openadsdk.dj.sya.ycx(i3 + 1);
                            }
                        }
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5gDoStQoCCHAA==", "a88KuDGfTNGFRMNwjR+hL178acQ=", "Sfsj", 45);
                    }
                }
                final JSONObject jSONObject2 = jSONObjectYcx;
                com.bytedance.sdk.openadsdk.dj.sya.ycx(System.currentTimeMillis(), tnVar, strYcx, "mrc_show", new com.bytedance.sdk.openadsdk.dy.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.oty.zb.dj.1.1
                    @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
                    public JSONObject sya() {
                        return jSONObject;
                    }

                    @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
                    public JSONObject ycx() {
                        return jSONObject2;
                    }
                });
            }
        });
    }
}
