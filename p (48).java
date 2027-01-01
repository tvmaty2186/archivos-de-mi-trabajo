package com.facebook;

import android.content.Intent;
import android.content.SharedPreferences;
import com.facebook.internal.g1;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class p {
    public static void a(AuthenticationToken authenticationToken) {
        boolean zEquals;
        t tVarN = t.d.n();
        AuthenticationToken authenticationToken2 = tVarN.c;
        tVarN.c = authenticationToken;
        SharedPreferences sharedPreferences = (SharedPreferences) tVarN.b.a;
        if (authenticationToken != null) {
            try {
                sharedPreferences.edit().putString("com.facebook.AuthenticationManager.CachedAuthenticationToken", authenticationToken.toJSONObject$facebook_core_release().toString()).apply();
            } catch (JSONException unused) {
            }
        } else {
            sharedPreferences.edit().remove("com.facebook.AuthenticationManager.CachedAuthenticationToken").apply();
            g1.c(j0.a());
        }
        if (authenticationToken2 == null) {
            zEquals = authenticationToken == null;
        } else {
            zEquals = authenticationToken2.equals(authenticationToken);
        }
        if (zEquals) {
            return;
        }
        Intent intent = new Intent(j0.a(), (Class<?>) AuthenticationTokenManager$CurrentAuthenticationTokenChangedBroadcastReceiver.class);
        intent.setAction("com.facebook.sdk.ACTION_CURRENT_AUTHENTICATION_TOKEN_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_AUTHENTICATION_TOKEN", authenticationToken2);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_AUTHENTICATION_TOKEN", authenticationToken);
        tVarN.a.h(intent);
    }
}
