package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class uh {
    public static void ycx(Context context, boolean z, JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.tn tnVar, String str, int i2, WebView webView, com.bytedance.sdk.openadsdk.core.widget.lt ltVar) {
        int i3;
        boolean z2;
        int iOptInt = jSONObject.optInt("landingStyle");
        String strOptString = jSONObject.optString("url");
        String strOptString2 = jSONObject.optString("fallback_url");
        String strOptString3 = jSONObject.optString("title", "");
        boolean z3 = jSONObject.optInt("only_loading", 0) == 1;
        try {
            jSONObject.put("is_activity", z);
            i3 = 1;
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "cf0vsQa5eeuJRNx3mRyw", "VP4omyK4RcaOTudcixSMIVXlPg==", 44);
            i3 = 1;
        }
        com.bytedance.sdk.openadsdk.dj.sya.ycx(tnVar, str, i3, jSONObject);
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        if (iOptInt != 0) {
            if (iOptInt == 1 || iOptInt == 8) {
                com.bytedance.sdk.openadsdk.dy.ycx.zb zbVar = new com.bytedance.sdk.openadsdk.dy.ycx.zb();
                zbVar.ycx(com.bytedance.sdk.openadsdk.dj.zb.ycx.zb);
                zbVar.ycx(tnVar);
                zbVar.zb(str);
                zbVar.ycx(-1);
                zbVar.ycx(false);
                zbVar.zb(tnVar.liq());
                com.bytedance.sdk.openadsdk.dj.sya.ycx(zbVar);
                z2 = true;
                com.bytedance.sdk.openadsdk.utils.dv.ycx(context, strOptString, tnVar, com.bytedance.sdk.openadsdk.dj.zb.ycx.zb, true);
            } else if (iOptInt == 2) {
                if (!com.bytedance.sdk.openadsdk.utils.dv.ycx(context, strOptString, tnVar, str)) {
                    com.bytedance.sdk.openadsdk.dy.ycx.zb zbVar2 = new com.bytedance.sdk.openadsdk.dy.ycx.zb();
                    zbVar2.ycx(com.bytedance.sdk.openadsdk.dj.zb.ycx.zb);
                    zbVar2.ycx(tnVar);
                    zbVar2.zb(str);
                    zbVar2.ycx(-1);
                    zbVar2.ycx(false);
                    zbVar2.zb(tnVar.liq());
                    com.bytedance.sdk.openadsdk.dj.sya.ycx(zbVar2);
                    HashMap map = new HashMap();
                    map.put("deeplink_url", strOptString);
                    map.put("fallback_url", strOptString2);
                    map.put("jsb_deeplink", 1);
                    com.bytedance.sdk.openadsdk.dj.sya.ycx(tnVar, str, "open_fallback_url", map);
                    com.bytedance.sdk.openadsdk.utils.dv.ycx(context, strOptString2, tnVar, com.bytedance.sdk.openadsdk.dj.zb.ycx.zb, true);
                }
            } else if (iOptInt == 3) {
                htf htfVar = new htf(tnVar);
                htfVar.ycx(strOptString3);
                htfVar.ycx(z3);
                yzp.ycx(context, strOptString, tnVar, i2, str, false, htfVar);
            } else {
                z2 = false;
            }
            if (ltVar == null && z2) {
                ltVar.ycx();
                return;
            }
        }
        if (webView != null) {
            webView.loadUrl(strOptString);
            com.bytedance.sdk.openadsdk.dj.sya.ycx(tnVar, str, 2, (JSONObject) null);
        } else {
            com.bytedance.sdk.openadsdk.dj.sya.ycx(tnVar, str, -1, (JSONObject) null);
        }
        z2 = true;
        if (ltVar == null) {
        }
    }
}
