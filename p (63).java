package com.applovin.impl.sdk;

import android.text.TextUtils;
import android.util.Log;
import com.applovin.impl.c5;
import com.applovin.impl.z2;
import defpackage.do3;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class p {
    private static boolean b;
    private final l a;

    public p(l lVar) {
        this.a = lVar;
        a("SDK Session Begin");
    }

    private void a(String str) {
        z2 z2Var = new z2();
        z2Var.a().a(str).a();
        g("AppLovinSdk", z2Var.toString());
    }

    public static void b(String str, String str2, Throwable th) {
        l lVar = l.F0;
        if (lVar == null) {
            return;
        }
        lVar.Q();
        if (a()) {
            l.F0.Q().a(str, str2, th);
        }
    }

    public static void c(String str, String str2, Throwable th) {
        if (!b || a()) {
            Log.e("AppLovinSdk", do3.j("[", str, "] ", str2), th);
        }
    }

    public static void e(String str, String str2) {
        g(str, str2);
    }

    public static void g(String str, String str2) {
        if (b) {
            a();
        }
    }

    public static void h(String str, String str2) {
        c(str, str2, null);
    }

    public static void i(String str, String str2) {
        if (!b || a()) {
            Log.i("AppLovinSdk", "[" + str + "] " + str2);
        }
    }

    public static void j(String str, String str2) {
        if (b) {
            a();
        }
    }

    public static void l(String str, String str2) {
        l lVar = l.F0;
        if (lVar == null) {
            return;
        }
        lVar.Q();
        if (a()) {
            l.F0.Q().k(str, str2);
        }
    }

    public void d(String str, String str2) {
        Log.i("AppLovinSdk", "[" + str + "] " + str2);
    }

    public void f(String str, String str2) {
        int iIntValue;
        if (a(this.a) && !TextUtils.isEmpty(str2) && (iIntValue = ((Integer) this.a.a(c5.r)).intValue()) > 0) {
            int length = str2.length();
            int i2 = ((length + iIntValue) - 1) / iIntValue;
            for (int i3 = 0; i3 < i2; i3++) {
                int i4 = i3 * iIntValue;
                a(str, str2.substring(i4, Math.min(length, i4 + iIntValue)));
            }
        }
    }

    public void k(String str, String str2) {
        d(str, str2, null);
    }

    public void b(String str, String str2) {
        a(str, str2, null);
    }

    public static void c(String str, String str2) {
        b(str, str2, null);
    }

    public static void a(boolean z) {
        b = z;
    }

    public void a(String str, String str2) {
    }

    public void a(String str, Throwable th) {
        for (Throwable th2 : th.getSuppressed()) {
            b(str, th2.toString());
        }
    }

    public void d(String str, String str2, Throwable th) {
    }

    public void a(String str, String str2, Throwable th) {
        Log.e("AppLovinSdk", do3.j("[", str, "] ", str2), th);
    }

    public static boolean a() {
        return a(l.F0);
    }

    public static boolean a(l lVar) {
        return lVar != null && lVar.q0().c();
    }
}
