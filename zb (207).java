package com.bytedance.adsdk.ugeno.dj;

import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.lt;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb {
    public static String ycx(String str, JSONObject jSONObject) {
        ycx ycxVarSya;
        ycx.InterfaceC0047ycx interfaceC0047ycxYcx;
        if (!TextUtils.isEmpty(str) && jSONObject != null) {
            try {
                if (str.startsWith("${") && str.endsWith("}") && (ycxVarSya = lt.ycx().sya()) != null && (interfaceC0047ycxYcx = ycxVarSya.ycx(str.substring(2, str.length() - 1))) != null) {
                    return (String) interfaceC0047ycxYcx.ycx(jSONObject);
                }
            } catch (Throwable unused) {
            }
        }
        return str;
    }

    public static Object ycx(Object obj, JSONObject jSONObject) {
        if (obj == null) {
            return null;
        }
        String strValueOf = String.valueOf(obj);
        if (TextUtils.isEmpty(strValueOf)) {
            return null;
        }
        return (strValueOf.startsWith("${") && strValueOf.endsWith("}")) ? ycx(strValueOf, jSONObject) : obj;
    }
}
