package com.facebook;

import android.content.Intent;
import android.content.SharedPreferences;
import defpackage.kc1;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class v0 {
    public static final g d = new g();
    public static volatile v0 e;
    public final kc1 a;
    public final h b;
    public Profile c;

    public v0(kc1 kc1Var, h hVar) {
        kc1Var.getClass();
        this.a = kc1Var;
        this.b = hVar;
    }

    public final void a(Profile profile, boolean z) {
        boolean zEquals;
        Profile profile2 = this.c;
        this.c = profile;
        if (z) {
            SharedPreferences sharedPreferences = (SharedPreferences) this.b.a;
            if (profile != null) {
                JSONObject jSONObject = profile.toJSONObject();
                if (jSONObject != null) {
                    sharedPreferences.edit().putString("com.facebook.ProfileManager.CachedProfile", jSONObject.toString()).apply();
                }
            } else {
                sharedPreferences.edit().remove("com.facebook.ProfileManager.CachedProfile").apply();
            }
        }
        if (profile2 == null) {
            zEquals = profile == null;
        } else {
            zEquals = profile2.equals(profile);
        }
        if (zEquals) {
            return;
        }
        Intent intent = new Intent("com.facebook.sdk.ACTION_CURRENT_PROFILE_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_PROFILE", profile2);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_PROFILE", profile);
        this.a.h(intent);
    }
}
