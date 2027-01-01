package com.bytedance.sdk.openadsdk.dy.ycx;

import android.text.TextUtils;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lud {
    public static void ycx(final String str, final String str2, final int i2, final String str3, final String str4, final List<String> list) {
        com.bytedance.sdk.openadsdk.dy.dj.ycx(str, false, new com.bytedance.sdk.openadsdk.dy.zb() { // from class: com.bytedance.sdk.openadsdk.dy.ycx.lud.1
            @Override // com.bytedance.sdk.openadsdk.dy.zb
            public sya ycx() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("url", str2);
                if (!TextUtils.isEmpty(str4)) {
                    jSONObject.put("error_url", str4);
                }
                List list2 = list;
                if (list2 != null && !list2.isEmpty()) {
                    jSONObject.put("back_up_url", list.toString());
                }
                jSONObject.put("error_code", i2);
                jSONObject.put("error_msg", str3);
                return dj.zb().ycx(str).zb(jSONObject.toString());
            }
        });
    }

    public static void zb(final String str, final String str2, final int i2, final String str3, final String str4, final List<String> list) {
        com.bytedance.sdk.openadsdk.dy.dj.ycx(str, false, new com.bytedance.sdk.openadsdk.dy.zb() { // from class: com.bytedance.sdk.openadsdk.dy.ycx.lud.2
            @Override // com.bytedance.sdk.openadsdk.dy.zb
            public sya ycx() throws Exception {
                JSONObject jSONObject = new JSONObject();
                String str5 = str2;
                String string = "";
                if (str5 == null) {
                    str5 = "";
                }
                jSONObject.put("url", str5);
                String str6 = str4;
                if (str6 == null) {
                    str6 = "";
                }
                jSONObject.put("web_sence", str6);
                List list2 = list;
                if (list2 != null && !list2.isEmpty()) {
                    string = new JSONArray((Collection) list).toString();
                }
                jSONObject.put("back_up_url", string);
                jSONObject.put("error_code", i2);
                jSONObject.put("error_msg", str3);
                return dj.zb().ycx(str).zb(jSONObject.toString());
            }
        });
    }
}
