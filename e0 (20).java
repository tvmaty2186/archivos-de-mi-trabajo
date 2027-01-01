package com.facebook;

import com.facebook.internal.g1;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.net.HttpURLConnection;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class e0 {
    public static FacebookRequestError a(JSONObject jSONObject, Object obj, HttpURLConnection httpURLConnection) {
        String strOptString;
        int iOptInt;
        String str;
        boolean zOptBoolean;
        String strOptString2;
        String strOptString3;
        String str2 = TtmlNode.TAG_BODY;
        jSONObject.getClass();
        try {
            if (jSONObject.has("code")) {
                int i2 = jSONObject.getInt("code");
                Object objS = g1.s(TtmlNode.TAG_BODY, "FACEBOOK_NON_JSON_RESULT", jSONObject);
                if (objS == null || !(objS instanceof JSONObject)) {
                    str2 = TtmlNode.TAG_BODY;
                } else {
                    boolean z = true;
                    int iOptInt2 = -1;
                    if (((JSONObject) objS).has("error")) {
                        JSONObject jSONObject2 = (JSONObject) g1.s("error", null, (JSONObject) objS);
                        String strOptString4 = jSONObject2 != null ? jSONObject2.optString("type", null) : null;
                        strOptString = jSONObject2 != null ? jSONObject2.optString("message", null) : null;
                        int iOptInt3 = jSONObject2 != null ? jSONObject2.optInt("code", -1) : -1;
                        iOptInt2 = jSONObject2 != null ? jSONObject2.optInt("error_subcode", -1) : -1;
                        strOptString3 = jSONObject2 != null ? jSONObject2.optString("error_user_msg", null) : null;
                        iOptInt = iOptInt2;
                        iOptInt2 = iOptInt3;
                        str = strOptString4;
                        strOptString2 = jSONObject2 != null ? jSONObject2.optString("error_user_title", null) : null;
                        zOptBoolean = jSONObject2 != null ? jSONObject2.optBoolean("is_transient", false) : false;
                    } else if (((JSONObject) objS).has("error_code") || ((JSONObject) objS).has("error_msg") || ((JSONObject) objS).has("error_reason")) {
                        String strOptString5 = ((JSONObject) objS).optString("error_reason", null);
                        strOptString = ((JSONObject) objS).optString("error_msg", null);
                        iOptInt2 = ((JSONObject) objS).optInt("error_code", -1);
                        iOptInt = ((JSONObject) objS).optInt("error_subcode", -1);
                        str = strOptString5;
                        zOptBoolean = false;
                        strOptString2 = null;
                        strOptString3 = null;
                    } else {
                        z = false;
                        zOptBoolean = false;
                        iOptInt = -1;
                        str = null;
                        strOptString2 = null;
                        strOptString = null;
                        strOptString3 = null;
                    }
                    if (z) {
                        return new FacebookRequestError(i2, iOptInt2, iOptInt, str, strOptString, strOptString2, strOptString3, (JSONObject) objS, jSONObject, obj, httpURLConnection, null, zOptBoolean, null);
                    }
                }
                FacebookRequestError.HTTP_RANGE_SUCCESS.getClass();
                if (i2 > 299 || 200 > i2) {
                    return new FacebookRequestError(i2, -1, -1, null, null, null, null, jSONObject.has(str2) ? (JSONObject) g1.s(str2, "FACEBOOK_NON_JSON_RESULT", jSONObject) : null, jSONObject, obj, httpURLConnection, null, false, null);
                }
            }
        } catch (JSONException unused) {
        }
        return null;
    }

    public final synchronized com.facebook.internal.o b() {
        com.facebook.internal.a0 a0VarB = com.facebook.internal.c0.b(j0.b());
        if (a0VarB == null) {
            return com.facebook.internal.o.g.g();
        }
        return a0VarB.f911h;
    }
}
