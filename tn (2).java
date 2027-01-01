package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class tn {
    public static final String[] sya = {"api16-access-ttp.tiktokpangle.us", "api16-access-ttp-b.tiktokpangle.us", "api16-access-ttp.tiktokpangle-b.us", "api16-access-ttp-b.tiktokpangle-b.us"};
    public static int ycx = Integer.MIN_VALUE;
    public static int zb = Integer.MIN_VALUE;

    public static void ycx(com.bytedance.sdk.component.jw.fby fbyVar, String str) {
        if (TextUtils.isEmpty(str) || fbyVar == null) {
            return;
        }
        try {
            JSONObject jSONObject = (JSONObject) com.bytedance.sdk.openadsdk.dv.lud.ycx("pag_additional_headers", (Object) null, com.bytedance.sdk.openadsdk.dv.zb.ycx);
            HashMap map = new HashMap();
            boolean zOptBoolean = false;
            if (jSONObject != null) {
                zOptBoolean = jSONObject.optBoolean("enable", false);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("header_value");
                if (jSONObjectOptJSONObject != null) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        String strOptString = jSONObjectOptJSONObject.optString(next);
                        if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(strOptString)) {
                            map.put(next, strOptString);
                        }
                    }
                }
            }
            if (!zOptBoolean) {
                HashMap map2 = new HashMap();
                map2.put("Referer", TTAdConstant.REQUEST_HEAD_REFERER);
                fbyVar.ycx(str, map2);
            } else if (map.isEmpty()) {
                fbyVar.a_(str);
            } else {
                fbyVar.ycx(str, map);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "des5oBe1ZdQ=", "V+EskTauZfCJXt9viRelOg==", 160);
            HashMap map3 = new HashMap();
            map3.put("Referer", TTAdConstant.REQUEST_HEAD_REFERER);
            fbyVar.ycx(str, map3);
        }
    }

    public static synchronized void zb() {
        if (zb == 0) {
            return;
        }
        zb = 0;
        com.bytedance.sdk.openadsdk.core.jc.zb(0);
    }

    public static synchronized void ycx(String str) {
        if (str == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            try {
                try {
                    String[] strArr = sya;
                    if (i2 >= strArr.length) {
                        break;
                    }
                    if (str.contains(strArr[i2])) {
                        int i3 = ycx + 1;
                        ycx = i3;
                        com.bytedance.sdk.openadsdk.core.jc.ycx(i3);
                        break;
                    }
                    i2++;
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "des5oBe1ZdQ=", "UuAuhwa9esKkRdpchR+JJl/rNQ==", 64);
                    th.getMessage();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (str.contains("/api/ad/union/sdk/settings/") || str.contains("/api/ad/union/sdk/strategies/adn")) {
            if (zb == Integer.MIN_VALUE) {
                zb = com.bytedance.sdk.openadsdk.core.jc.lt();
            }
            int i4 = zb + 1;
            zb = i4;
            if (i4 >= 3) {
                final String strOby = com.bytedance.sdk.openadsdk.core.settings.ea.zb().oby();
                final int i5 = zb;
                com.bytedance.sdk.openadsdk.core.settings.ea.zb().ag();
                zb = 0;
                com.bytedance.sdk.openadsdk.dy.dj.ycx("clear_domain", false, new com.bytedance.sdk.openadsdk.dy.zb() { // from class: com.bytedance.sdk.openadsdk.utils.tn.1
                    @Override // com.bytedance.sdk.openadsdk.dy.zb
                    public com.bytedance.sdk.openadsdk.dy.ycx.sya ycx() throws Exception {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("domain", strOby);
                            jSONObject.put("times", i5);
                        } catch (Exception e) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "des5oBe1ZdTEGw==", "XOs5uQy7WtOBXsQ=", 86);
                        }
                        return com.bytedance.sdk.openadsdk.dy.ycx.dj.zb().ycx("clear_domain").zb(jSONObject.toString());
                    }
                });
            }
            com.bytedance.sdk.openadsdk.core.jc.zb(zb);
        }
    }

    public static String ycx() {
        if (ycx == Integer.MIN_VALUE) {
            ycx = com.bytedance.sdk.openadsdk.core.jc.lud();
        }
        if (ycx < 0) {
            ycx = 0;
        }
        String[] strArr = sya;
        try {
            return strArr[ycx % strArr.length];
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "des5oBe1ZdQ=", "XOs5uQy/aMukRdpchR8=", 46);
            return strArr[0];
        }
    }
}
