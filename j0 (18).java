package com.facebook.login;

import android.os.Bundle;
import android.util.Base64;
import com.facebook.AccessToken;
import com.facebook.AccessTokenSource;
import com.facebook.AuthenticationToken;
import com.facebook.FacebookException;
import com.facebook.internal.g1;
import defpackage.cd1;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class j0 {
    public static AccessToken a(Bundle bundle, AccessTokenSource accessTokenSource, String str) {
        String string;
        bundle.getClass();
        str.getClass();
        Date dateN = g1.n(bundle, "com.facebook.platform.extra.EXPIRES_SECONDS_SINCE_EPOCH", new Date(0L));
        ArrayList<String> stringArrayList = bundle.getStringArrayList("com.facebook.platform.extra.PERMISSIONS");
        String string2 = bundle.getString("com.facebook.platform.extra.ACCESS_TOKEN");
        Date dateN2 = g1.n(bundle, "com.facebook.platform.extra.EXTRA_DATA_ACCESS_EXPIRATION_TIME", new Date(0L));
        if (string2 == null || string2.length() == 0 || (string = bundle.getString("com.facebook.platform.extra.USER_ID")) == null || string.length() == 0) {
            return null;
        }
        return new AccessToken(string2, str, string, stringArrayList, null, null, accessTokenSource, dateN, new Date(), dateN2, bundle.getString(AccessToken.GRAPH_DOMAIN));
    }

    public static AccessToken b(Collection collection, Bundle bundle, AccessTokenSource accessTokenSource, String str) {
        ArrayList arrayListE;
        ArrayList arrayListE2;
        bundle.getClass();
        str.getClass();
        Date dateN = g1.n(bundle, AccessToken.EXPIRES_IN_KEY, new Date());
        String string = bundle.getString(AccessToken.ACCESS_TOKEN_KEY);
        if (string != null) {
            Date dateN2 = g1.n(bundle, AccessToken.DATA_ACCESS_EXPIRATION_TIME, new Date(0L));
            String string2 = bundle.getString("granted_scopes");
            if (string2 != null && string2.length() > 0) {
                String[] strArr = (String[]) StringsKt__StringsKt.split$default(string2, new String[]{","}, false, 0, 6, null).toArray(new String[0]);
                collection = cd1.e(Arrays.copyOf(strArr, strArr.length));
            }
            Collection collection2 = collection;
            String string3 = bundle.getString("denied_scopes");
            if (string3 == null || string3.length() <= 0) {
                arrayListE = null;
            } else {
                String[] strArr2 = (String[]) StringsKt__StringsKt.split$default(string3, new String[]{","}, false, 0, 6, null).toArray(new String[0]);
                arrayListE = cd1.e(Arrays.copyOf(strArr2, strArr2.length));
            }
            String string4 = bundle.getString("expired_scopes");
            if (string4 == null || string4.length() <= 0) {
                arrayListE2 = null;
            } else {
                String[] strArr3 = (String[]) StringsKt__StringsKt.split$default(string4, new String[]{","}, false, 0, 6, null).toArray(new String[0]);
                arrayListE2 = cd1.e(Arrays.copyOf(strArr3, strArr3.length));
            }
            if (!g1.y(string)) {
                return new AccessToken(string, str, e(bundle.getString("signed_request")), collection2, arrayListE, arrayListE2, accessTokenSource, dateN, new Date(), dateN2, bundle.getString(AccessToken.GRAPH_DOMAIN));
            }
        }
        return null;
    }

    public static AuthenticationToken c(Bundle bundle, String str) {
        bundle.getClass();
        String string = bundle.getString("com.facebook.platform.extra.ID_TOKEN");
        if (string != null && string.length() != 0 && str != null && str.length() != 0) {
            try {
                return new AuthenticationToken(string, str);
            } catch (Exception e) {
                com.facebook.g0.f(e.getMessage());
            }
        }
        return null;
    }

    public static AuthenticationToken d(Bundle bundle, String str) {
        bundle.getClass();
        String string = bundle.getString(AuthenticationToken.AUTHENTICATION_TOKEN_KEY);
        if (string == null || string.length() == 0 || str == null || str.length() == 0) {
            return null;
        }
        try {
            return new AuthenticationToken(string, str);
        } catch (Exception e) {
            throw new FacebookException(e.getMessage(), e);
        }
    }

    public static String e(String str) {
        if (str == null || str.length() == 0) {
            com.facebook.g0.f(LoginMethodHandler.NO_SIGNED_REQUEST_ERROR_MESSAGE);
            return null;
        }
        try {
            String[] strArr = (String[]) StringsKt__StringsKt.split$default(str, new String[]{"."}, false, 0, 6, null).toArray(new String[0]);
            if (strArr.length == 2) {
                byte[] bArrDecode = Base64.decode(strArr[1], 0);
                bArrDecode.getClass();
                String string = new JSONObject(new String(bArrDecode, Charsets.UTF_8)).getString(AccessToken.USER_ID_KEY);
                string.getClass();
                return string;
            }
        } catch (UnsupportedEncodingException | JSONException unused) {
        }
        com.facebook.g0.f(LoginMethodHandler.NO_USER_ID_ERROR_MESSAGE);
        return null;
    }
}
