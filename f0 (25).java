package com.vungle.ads.internal.network;

import android.os.Build;
import com.vungle.ads.BuildConfig;
import defpackage.dv9;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class f0 {
    public static String a = a();
    public static String b;
    public static String c;

    public static String a() {
        return dv9.l(new StringBuilder(), "Amazon".equals(Build.MANUFACTURER) ? "VungleAmazon/" : "VungleDroid/", BuildConfig.VERSION_NAME);
    }

    public static String b() {
        return b;
    }

    public static void c(String str) {
        str.getClass();
        a = str;
    }

    public static String d() {
        return a;
    }

    public static void b(String str) {
        c = str;
    }

    public static String c() {
        return c;
    }

    public static void a(String str) {
        b = str;
    }
}
