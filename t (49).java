package com.vungle.ads.internal.util;

import android.util.Log;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class t {
    public static void a(String str, String str2, Throwable th) {
        str.getClass();
        str2.getClass();
        th.getClass();
        if (u.a) {
            StringBuilder sb = new StringBuilder();
            str2.getClass();
            sb.append(u.b.replace(str2, "xxx.xxx.xxx.xxx"));
            sb.append("; error: ");
            sb.append(th.getLocalizedMessage());
            Log.e(str, sb.toString());
        }
    }

    public static void b(String str, String str2) {
        str.getClass();
        str2.getClass();
        if (u.a) {
            str2.getClass();
            Log.e(str, u.b.replace(str2, "xxx.xxx.xxx.xxx"));
        }
    }

    public static void c(String str, String str2) {
        str.getClass();
        str2.getClass();
        if (u.a) {
            str2.getClass();
            u.b.replace(str2, "xxx.xxx.xxx.xxx");
        }
    }

    public static int a(String str, String str2) {
        str.getClass();
        str2.getClass();
        if (!u.a) {
            return -1;
        }
        str2.getClass();
        return Log.d(str, u.b.replace(str2, "xxx.xxx.xxx.xxx"));
    }

    public static void a(String str) {
        str.getClass();
        if (u.a) {
            str.getClass();
            Log.i("VungleWebClient", u.b.replace(str, "xxx.xxx.xxx.xxx"));
        }
    }

    public static void a(String str, Function0 function0) {
        str.getClass();
        function0.getClass();
        if (u.a) {
            String str2 = (String) function0.invoke();
            str2.getClass();
            u.b.replace(str2, "xxx.xxx.xxx.xxx");
        }
    }
}
