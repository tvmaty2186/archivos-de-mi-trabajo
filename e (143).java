package com.facebook;

import android.os.Bundle;
import com.facebook.internal.g1;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import kotlin.collections.EmptyList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    public static AccessToken a(Bundle bundle, AccessTokenSource accessTokenSource, Date date, String str) {
        Date dateN;
        String string;
        String string2 = bundle.getString(AccessToken.ACCESS_TOKEN_KEY);
        if (string2 == null || (dateN = g1.n(bundle, AccessToken.EXPIRES_IN_KEY, date)) == null || (string = bundle.getString(AccessToken.USER_ID_KEY)) == null) {
            return null;
        }
        return new AccessToken(string2, str, string, null, null, null, accessTokenSource, dateN, new Date(), g1.n(bundle, AccessToken.DATA_ACCESS_EXPIRATION_TIME, new Date(0L)), null, 1024, null);
    }

    public static AccessToken b(JSONObject jSONObject) throws JSONException {
        jSONObject.getClass();
        if (jSONObject.getInt("version") > 1) {
            g0.f("Unknown AccessToken serialization format.");
            return null;
        }
        String string = jSONObject.getString(BidResponsed.KEY_TOKEN);
        Date date = new Date(jSONObject.getLong("expires_at"));
        JSONArray jSONArray = jSONObject.getJSONArray("permissions");
        JSONArray jSONArray2 = jSONObject.getJSONArray("declined_permissions");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("expired_permissions");
        Date date2 = new Date(jSONObject.getLong("last_refresh"));
        String string2 = jSONObject.getString("source");
        string2.getClass();
        AccessTokenSource accessTokenSourceValueOf = AccessTokenSource.valueOf(string2);
        String string3 = jSONObject.getString("application_id");
        String string4 = jSONObject.getString(AccessToken.USER_ID_KEY);
        Date date3 = new Date(jSONObject.optLong(AccessToken.DATA_ACCESS_EXPIRATION_TIME, 0L));
        String strOptString = jSONObject.optString(AccessToken.GRAPH_DOMAIN, null);
        string.getClass();
        string3.getClass();
        string4.getClass();
        jSONArray.getClass();
        ArrayList arrayListA = g1.A(jSONArray);
        jSONArray2.getClass();
        return new AccessToken(string, string3, string4, arrayListA, g1.A(jSONArray2), jSONArrayOptJSONArray == null ? new ArrayList() : g1.A(jSONArrayOptJSONArray), accessTokenSourceValueOf, date, date2, date3, strOptString);
    }

    public static void c() {
        g gVar = m.f;
        AccessToken accessToken = gVar.j().c;
        if (accessToken != null) {
            gVar.j().d(new AccessToken(accessToken.getToken(), accessToken.getApplicationId(), accessToken.getUserId(), accessToken.getPermissions(), accessToken.getDeclinedPermissions(), accessToken.getExpiredPermissions(), accessToken.getSource(), new Date(), new Date(), accessToken.getDataAccessExpirationTime(), null, 1024, null), true);
        }
    }

    public static AccessToken d() {
        return m.f.j().c;
    }

    public static List e(Bundle bundle, String str) {
        bundle.getClass();
        ArrayList<String> stringArrayList = bundle.getStringArrayList(str);
        if (stringArrayList == null) {
            return EmptyList.INSTANCE;
        }
        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(stringArrayList));
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }

    public static boolean f() {
        AccessToken accessToken = m.f.j().c;
        return (accessToken == null || accessToken.isExpired()) ? false : true;
    }
}
