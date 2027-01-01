package com.facebook;

import com.facebook.internal.g1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class r {
    public static AuthenticationTokenClaims a(JSONObject jSONObject) throws JSONException {
        jSONObject.getClass();
        String string = jSONObject.getString(AuthenticationTokenClaims.JSON_KEY_JIT);
        String string2 = jSONObject.getString(AuthenticationTokenClaims.JSON_KEY_ISS);
        String string3 = jSONObject.getString(AuthenticationTokenClaims.JSON_KEY_AUD);
        String string4 = jSONObject.getString(AuthenticationTokenClaims.JSON_KEY_NONCE);
        long j = jSONObject.getLong(AuthenticationTokenClaims.JSON_KEY_EXP);
        long j2 = jSONObject.getLong(AuthenticationTokenClaims.JSON_KEY_IAT);
        String string5 = jSONObject.getString(AuthenticationTokenClaims.JSON_KEY_SUB);
        String strB = b("name", jSONObject);
        String strB2 = b(AuthenticationTokenClaims.JSON_KEY_GIVEN_NAME, jSONObject);
        String strB3 = b(AuthenticationTokenClaims.JSON_KEY_MIDDLE_NAME, jSONObject);
        String strB4 = b(AuthenticationTokenClaims.JSON_KEY_FAMILY_NAME, jSONObject);
        String strB5 = b("email", jSONObject);
        String strB6 = b(AuthenticationTokenClaims.JSON_KEY_PICTURE, jSONObject);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(AuthenticationTokenClaims.JSON_KEY_USER_FRIENDS);
        String strB7 = b(AuthenticationTokenClaims.JSON_KEY_USER_BIRTHDAY, jSONObject);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(AuthenticationTokenClaims.JSON_KEY_USER_AGE_RANGE);
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(AuthenticationTokenClaims.JSON_KEY_USER_HOMETOWN);
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject(AuthenticationTokenClaims.JSON_KEY_USER_LOCATION);
        String strB8 = b(AuthenticationTokenClaims.JSON_KEY_USER_GENDER, jSONObject);
        String strB9 = b(AuthenticationTokenClaims.JSON_KEY_USER_LINK, jSONObject);
        string.getClass();
        string2.getClass();
        string3.getClass();
        string4.getClass();
        string5.getClass();
        return new AuthenticationTokenClaims(string, string2, string3, string4, j, j2, string5, strB, strB2, strB3, strB4, strB5, strB6, jSONArrayOptJSONArray == null ? null : g1.A(jSONArrayOptJSONArray), strB7, jSONObjectOptJSONObject == null ? null : g1.h(jSONObjectOptJSONObject), jSONObjectOptJSONObject2 == null ? null : g1.i(jSONObjectOptJSONObject2), jSONObjectOptJSONObject3 != null ? g1.i(jSONObjectOptJSONObject3) : null, strB8, strB9);
    }

    public static String b(String str, JSONObject jSONObject) {
        jSONObject.getClass();
        if (jSONObject.has(str)) {
            return jSONObject.getString(str);
        }
        return null;
    }
}
