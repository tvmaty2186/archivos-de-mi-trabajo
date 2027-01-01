package com.bytedance.sdk.component.ycx;

import android.text.TextUtils;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
class uh {
    private static boolean ycx;

    public static String ycx(Throwable th) {
        JSONObject jSONObject = new JSONObject();
        int i2 = th instanceof dy ? ((dy) th).ycx : 0;
        try {
            jSONObject.put("code", i2);
            jSONObject.put("__code", i2);
            jSONObject.put("__msg", (th == null || th.getMessage() == null) ? "" : th.getMessage());
            return jSONObject.toString();
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VqjtZ", "aOs/nAKwYN2FYtJRnBSy", "XOs5sBGuZtWyT8RNgx+zLQ==", 27);
            return ij6.j(i2, i2, "{\"code\":", ",\"__code\":", ",\"__msg\":\"unknown json error\"}");
        }
    }

    public static String ycx(String str, boolean z) {
        String strD;
        if (TextUtils.isEmpty(str)) {
            return "{\"code\":1,\"__code\":1,\"__msg\":\"Success\"}";
        }
        if (ycx && !z) {
            strD = jl5.d(1, 1, str);
        } else {
            strD = "";
        }
        String strConcat = "{\"code\":1,\"__code\":1,\"__msg\":\"Success\",\"__data\":".concat(String.valueOf(str));
        if (!strD.isEmpty()) {
            return dv9.k(strConcat, ",", strD, "}");
        }
        return strConcat.concat("}");
    }

    public static String ycx() {
        return "";
    }

    public static void ycx(boolean z) {
        ycx = z;
    }
}
