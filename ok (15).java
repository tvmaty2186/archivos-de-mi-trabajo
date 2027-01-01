package com.bytedance.sdk.openadsdk.core.jc;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ok {
    public static void ycx(String str, int i2, String str2, String str3, String str4, com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        if (TextUtils.isEmpty(str2)) {
            str2 = com.bytedance.sdk.openadsdk.core.jw.ycx(i2);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("render_source", str);
            com.bytedance.sdk.openadsdk.core.model.tn.ycx ycxVarJp = tnVar.jp();
            if (ycxVarJp != null) {
                jSONObject.put("tpl_id", ycxVarJp.dj());
                if ("Web".equals(str)) {
                    if (ycxVarJp.ok()) {
                        jSONObject.put("engine_version", "v3");
                    } else {
                        jSONObject.put("engine_version", "v1");
                    }
                }
            } else if (tnVar.nc() != null) {
                jSONObject.put("tpl_id", tnVar.nc().ycx());
                if ("Web".equals(str)) {
                    jSONObject.put("engine_version", "v3");
                }
            }
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "fvY9hwaveuKWT9lJoRCuKVzrPw==", "VOAfkA24bNWmS95R", 46);
        }
        com.bytedance.sdk.openadsdk.dy.dj.ycx().ycx(com.bytedance.sdk.openadsdk.dy.ycx.dj.zb().ycx(ycx(str3)).sya(str4).lud(tnVar != null ? tnVar.ac() : "").zb(i2).zb(jSONObject.toString()).lt(str2));
    }

    private static int ycx(String str) {
        str.getClass();
        switch (str) {
            case "banner_ad":
                return 1;
            case "rewarded_video":
                return 7;
            case "open_ad":
                return 3;
            case "fullscreen_interstitial_ad":
                return 8;
            case "interaction":
                return 2;
            default:
                return 5;
        }
    }
}
