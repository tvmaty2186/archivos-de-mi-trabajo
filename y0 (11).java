package com.facebook;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.st1;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class y0 {
    public static final y0 a = new y0();
    public static final AtomicBoolean b = new AtomicBoolean(false);
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public static final x0 d = new x0(true, "com.facebook.sdk.AutoInitEnabled");
    public static final x0 e = new x0(true, "com.facebook.sdk.AutoLogAppEventsEnabled");
    public static final x0 f = new x0(true, "com.facebook.sdk.AdvertiserIDCollectionEnabled");
    public static final x0 g = new x0(false, "auto_event_setup_enabled");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final x0 f955h = new x0(true, "com.facebook.sdk.MonitorEnabled");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static SharedPreferences f956i;

    public static final boolean b() {
        if (st1.a.contains(y0.class)) {
            return false;
        }
        try {
            a.e();
            return f.a();
        } catch (Throwable th) {
            st1.a(y0.class, th);
            return false;
        }
    }

    public static final boolean c() {
        if (st1.a.contains(y0.class)) {
            return false;
        }
        try {
            y0 y0Var = a;
            y0Var.e();
            return y0Var.a();
        } catch (Throwable th) {
            st1.a(y0.class, th);
            return false;
        }
    }

    public static final Boolean i() {
        String str = "";
        if (!st1.a.contains(y0.class)) {
            try {
                a.k();
                try {
                    SharedPreferences sharedPreferences = f956i;
                    if (sharedPreferences == null) {
                        Intrinsics.h("userSettingPref");
                        throw null;
                    }
                    String string = sharedPreferences.getString(e.b, "");
                    if (string != null) {
                        str = string;
                    }
                    if (str.length() > 0) {
                        return Boolean.valueOf(new JSONObject(str).getBoolean("value"));
                    }
                } catch (JSONException unused) {
                    j0 j0Var = j0.a;
                }
            } catch (Throwable th) {
                st1.a(y0.class, th);
                return null;
            }
        }
        return null;
    }

    public final boolean a() {
        Set set = st1.a;
        if (set.contains(this)) {
            return false;
        }
        try {
            HashMap mapC = com.facebook.internal.c0.c();
            if (mapC != null && !mapC.isEmpty()) {
                Boolean bool = (Boolean) mapC.get("auto_log_app_events_enabled");
                Boolean bool2 = (Boolean) mapC.get("auto_log_app_events_default");
                if (bool != null) {
                    return bool.booleanValue();
                }
                Boolean bool3 = null;
                if (!set.contains(this)) {
                    try {
                        Boolean boolI = i();
                        if (boolI != null || (boolI = f()) != null) {
                            bool3 = boolI;
                        }
                    } catch (Throwable th) {
                        st1.a(this, th);
                    }
                }
                if (bool3 != null) {
                    return bool3.booleanValue();
                }
                if (bool2 != null) {
                    return bool2.booleanValue();
                }
                return true;
            }
            return e.a();
        } catch (Throwable th2) {
            st1.a(this, th2);
            return false;
        }
    }

    public final void d() {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            x0 x0Var = g;
            j(x0Var);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            if (x0Var.c == null || jCurrentTimeMillis - x0Var.d >= 604800000) {
                x0Var.c = null;
                x0Var.d = 0L;
                if (c.compareAndSet(false, true)) {
                    j0.d().execute(new Runnable() { // from class: com.facebook.w0
                        @Override // java.lang.Runnable
                        public final void run() {
                            com.facebook.internal.a0 a0VarK;
                            long j = jCurrentTimeMillis;
                            if (st1.a.contains(y0.class)) {
                                return;
                            }
                            try {
                                if (y0.f.a() && (a0VarK = com.facebook.internal.c0.k(j0.b(), false)) != null && a0VarK.j) {
                                    com.facebook.internal.d dVarE = com.facebook.appevents.g.e(j0.a());
                                    String strA = (dVarE == null || dVarE.a() == null) ? null : dVarE.a();
                                    if (strA != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putString("advertiser_id", strA);
                                        bundle.putString("fields", "auto_event_setup_enabled");
                                        String str = q0.j;
                                        q0 q0VarR = g.r(null, MBridgeConstans.DYNAMIC_VIEW_WX_APP, null);
                                        q0VarR.d = bundle;
                                        JSONObject jSONObject = q0VarR.c().b;
                                        if (jSONObject != null) {
                                            x0 x0Var2 = y0.g;
                                            x0Var2.c = Boolean.valueOf(jSONObject.optBoolean("auto_event_setup_enabled", false));
                                            x0Var2.d = j;
                                            y0.a.l(x0Var2);
                                        }
                                    }
                                }
                                y0.c.set(false);
                            } catch (Throwable th) {
                                st1.a(y0.class, th);
                            }
                        }
                    });
                }
            }
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008c A[Catch: all -> 0x0095, NameNotFoundException -> 0x0099, TRY_LEAVE, TryCatch #4 {NameNotFoundException -> 0x0099, all -> 0x0095, blocks: (B:32:0x0073, B:34:0x008c), top: B:48:0x0073, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0073 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void e() {
        Bundle bundle;
        Set set = st1.a;
        if (set.contains(this)) {
            return;
        }
        try {
            if (j0.p.get()) {
                if (b.compareAndSet(false, true)) {
                    SharedPreferences sharedPreferences = j0.a().getSharedPreferences("com.facebook.sdk.USER_SETTINGS", 0);
                    sharedPreferences.getClass();
                    f956i = sharedPreferences;
                    x0[] x0VarArr = {e, f, d};
                    if (!set.contains(this)) {
                        for (int i2 = 0; i2 < 3; i2++) {
                            try {
                                x0 x0Var = x0VarArr[i2];
                                if (x0Var == g) {
                                    d();
                                } else if (x0Var.c == null) {
                                    j(x0Var);
                                    if (x0Var.c == null) {
                                        g(x0Var);
                                    }
                                } else {
                                    l(x0Var);
                                }
                            } catch (Throwable th) {
                                st1.a(this, th);
                                d();
                                if (!st1.a.contains(this)) {
                                    try {
                                        Context contextA = j0.a();
                                        ApplicationInfo applicationInfo = contextA.getPackageManager().getApplicationInfo(contextA.getPackageName(), 128);
                                        applicationInfo.getClass();
                                        bundle = applicationInfo.metaData;
                                        if (bundle != null) {
                                            bundle.containsKey("com.facebook.sdk.AdvertiserIDCollectionEnabled");
                                            b();
                                        }
                                    } catch (PackageManager.NameNotFoundException unused) {
                                    } catch (Throwable th2) {
                                        st1.a(this, th2);
                                    }
                                }
                                h();
                            }
                        }
                    }
                    d();
                    if (!st1.a.contains(this)) {
                        Context contextA2 = j0.a();
                        ApplicationInfo applicationInfo2 = contextA2.getPackageManager().getApplicationInfo(contextA2.getPackageName(), 128);
                        applicationInfo2.getClass();
                        bundle = applicationInfo2.metaData;
                        if (bundle != null) {
                            bundle.containsKey("com.facebook.sdk.AdvertiserIDCollectionEnabled");
                            b();
                        }
                    }
                    h();
                }
            }
        } catch (Throwable th3) {
            st1.a(this, th3);
        }
    }

    public final Boolean f() {
        if (!st1.a.contains(this)) {
            try {
                k();
                try {
                    Context contextA = j0.a();
                    ApplicationInfo applicationInfo = contextA.getPackageManager().getApplicationInfo(contextA.getPackageName(), 128);
                    applicationInfo.getClass();
                    Bundle bundle = applicationInfo.metaData;
                    if (bundle != null) {
                        x0 x0Var = e;
                        if (bundle.containsKey(x0Var.b)) {
                            return Boolean.valueOf(applicationInfo.metaData.getBoolean(x0Var.b));
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    j0 j0Var = j0.a;
                }
            } catch (Throwable th) {
                st1.a(this, th);
                return null;
            }
        }
        return null;
    }

    public final void g(x0 x0Var) {
        String str = x0Var.b;
        if (st1.a.contains(this)) {
            return;
        }
        try {
            k();
            try {
                Context contextA = j0.a();
                ApplicationInfo applicationInfo = contextA.getPackageManager().getApplicationInfo(contextA.getPackageName(), 128);
                applicationInfo.getClass();
                Bundle bundle = applicationInfo.metaData;
                if (bundle == null || !bundle.containsKey(str)) {
                    return;
                }
                x0Var.c = Boolean.valueOf(applicationInfo.metaData.getBoolean(str, x0Var.a));
                return;
            } catch (PackageManager.NameNotFoundException unused) {
                j0 j0Var = j0.a;
                return;
            }
        } catch (Throwable th) {
            st1.a(this, th);
        }
        st1.a(this, th);
    }

    public final void h() {
        int i2;
        int i3;
        if (st1.a.contains(this)) {
            return;
        }
        try {
            if (b.get() && j0.p.get()) {
                Context contextA = j0.a();
                int i4 = (d.a() ? 1 : 0) | ((e.a() ? 1 : 0) << 1) | ((f.a() ? 1 : 0) << 2) | ((f955h.a() ? 1 : 0) << 3);
                SharedPreferences sharedPreferences = f956i;
                if (sharedPreferences == null) {
                    Intrinsics.h("userSettingPref");
                    throw null;
                }
                int i5 = 0;
                int i6 = sharedPreferences.getInt("com.facebook.sdk.USER_SETTINGS_BITMASK", 0);
                if (i6 != i4) {
                    SharedPreferences sharedPreferences2 = f956i;
                    if (sharedPreferences2 == null) {
                        Intrinsics.h("userSettingPref");
                        throw null;
                    }
                    sharedPreferences2.edit().putInt("com.facebook.sdk.USER_SETTINGS_BITMASK", i4).apply();
                    try {
                        ApplicationInfo applicationInfo = contextA.getPackageManager().getApplicationInfo(contextA.getPackageName(), 128);
                        applicationInfo.getClass();
                        if (applicationInfo.metaData != null) {
                            String[] strArr = {"com.facebook.sdk.AutoInitEnabled", "com.facebook.sdk.AutoLogAppEventsEnabled", "com.facebook.sdk.AdvertiserIDCollectionEnabled", "com.facebook.sdk.MonitorEnabled"};
                            boolean[] zArr = {true, true, true, true};
                            i3 = 0;
                            i2 = 0;
                            while (i5 < 4) {
                                try {
                                    i2 |= (applicationInfo.metaData.containsKey(strArr[i5]) ? 1 : 0) << i5;
                                    i3 |= (applicationInfo.metaData.getBoolean(strArr[i5], zArr[i5]) ? 1 : 0) << i5;
                                    i5++;
                                } catch (PackageManager.NameNotFoundException unused) {
                                    i5 = i3;
                                    i3 = i5;
                                    i5 = i2;
                                    com.facebook.appevents.n nVar = new com.facebook.appevents.n(contextA);
                                    Bundle bundle = new Bundle();
                                    bundle.putInt("usage", i5);
                                    bundle.putInt("initial", i3);
                                    bundle.putInt("previous", i6);
                                    bundle.putInt("current", i4);
                                    nVar.a(bundle);
                                }
                            }
                            i5 = i2;
                        } else {
                            i3 = 0;
                        }
                    } catch (PackageManager.NameNotFoundException unused2) {
                        i2 = 0;
                    }
                    com.facebook.appevents.n nVar2 = new com.facebook.appevents.n(contextA);
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt("usage", i5);
                    bundle2.putInt("initial", i3);
                    bundle2.putInt("previous", i6);
                    bundle2.putInt("current", i4);
                    nVar2.a(bundle2);
                }
            }
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    public final void j(x0 x0Var) {
        String str = "";
        if (st1.a.contains(this)) {
            return;
        }
        try {
            k();
            try {
                SharedPreferences sharedPreferences = f956i;
                if (sharedPreferences == null) {
                    Intrinsics.h("userSettingPref");
                    throw null;
                }
                String string = sharedPreferences.getString(x0Var.b, "");
                if (string != null) {
                    str = string;
                }
                if (str.length() > 0) {
                    JSONObject jSONObject = new JSONObject(str);
                    x0Var.c = Boolean.valueOf(jSONObject.getBoolean("value"));
                    x0Var.d = jSONObject.getLong("last_timestamp");
                }
            } catch (JSONException unused) {
                j0 j0Var = j0.a;
            }
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    public final void k() {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            if (b.get()) {
            } else {
                throw new FacebookSdkNotInitializedException("The UserSettingManager has not been initialized successfully");
            }
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    public final void l(x0 x0Var) {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            k();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("value", x0Var.c);
                jSONObject.put("last_timestamp", x0Var.d);
                SharedPreferences sharedPreferences = f956i;
                if (sharedPreferences == null) {
                    Intrinsics.h("userSettingPref");
                    throw null;
                }
                sharedPreferences.edit().putString(x0Var.b, jSONObject.toString()).apply();
                h();
            } catch (Exception unused) {
                j0 j0Var = j0.a;
            }
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }
}
