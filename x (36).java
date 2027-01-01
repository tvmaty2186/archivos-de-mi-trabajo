package com.facebook.internal;

import android.content.Context;
import android.content.SharedPreferences;
import defpackage.fa0;
import defpackage.j2b;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class x implements Runnable {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ Context b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ x(Context context, String str, String str2) {
        this.b = context;
        this.c = str;
        this.d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JSONObject jSONObject;
        int i2 = this.a;
        String str = this.d;
        String str2 = this.c;
        Context context = this.b;
        switch (i2) {
            case 0:
                JSONObject jSONObjectA = y.a();
                if (jSONObjectA.length() != 0) {
                    y.d(str2, jSONObjectA);
                    context.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).edit().putString(str, jSONObjectA.toString()).apply();
                    y.d = Long.valueOf(System.currentTimeMillis());
                }
                y.e();
                y.a.set(false);
                break;
            default:
                c0 c0Var = c0.a;
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.internal.preferences.APP_SETTINGS", 0);
                a0 a0VarE = null;
                String string = sharedPreferences.getString(str2, null);
                if (!g1.y(string)) {
                    if (string == null) {
                        j2b.h("Required value was null.");
                    } else {
                        try {
                            jSONObject = new JSONObject(string);
                        } catch (JSONException unused) {
                            com.facebook.j0 j0Var = com.facebook.j0.a;
                            jSONObject = null;
                        }
                        if (jSONObject != null) {
                            a0VarE = c0.e(str, jSONObject);
                        }
                    }
                }
                JSONObject jSONObjectA2 = c0.a();
                c0.e(str, jSONObjectA2);
                sharedPreferences.edit().putString(str2, jSONObjectA2.toString()).apply();
                if (a0VarE != null) {
                    String str3 = a0VarE.l;
                    if (!c0.f && str3 != null && str3.length() > 0) {
                        c0.f = true;
                    }
                }
                JSONObject jSONObjectA3 = y.a();
                com.facebook.j0.a().getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).edit().putString(String.format("com.facebook.internal.APP_GATEKEEPERS.%s", Arrays.copyOf(new Object[]{str}, 1)), jSONObjectA3.toString()).apply();
                y.d(str, jSONObjectA3);
                fa0.h();
                c0.d.set(c0.c.containsKey(str) ? FetchedAppSettingsManager$FetchAppSettingState.SUCCESS : FetchedAppSettingsManager$FetchAppSettingState.ERROR);
                c0Var.j();
                break;
        }
    }

    public /* synthetic */ x(String str, Context context, String str2) {
        this.c = str;
        this.b = context;
        this.d = str2;
    }
}
