package com.iab.omid.library.vungle.utils;

import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class d {
    public static void a(String str, Exception exc) {
        if ((!com.iab.omid.library.vungle.a.a.booleanValue() || TextUtils.isEmpty(str)) && exc == null) {
            return;
        }
        Log.e("OMIDLIB", str, exc);
    }

    public static void b(String str) {
        if (!com.iab.omid.library.vungle.a.a.booleanValue() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.e("OMIDLIB", str);
    }

    public static void c(String str) {
        if (!com.iab.omid.library.vungle.a.a.booleanValue() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.i("OMIDLIB", str);
    }

    public static void d(String str) {
        if (com.iab.omid.library.vungle.a.a.booleanValue()) {
            TextUtils.isEmpty(str);
        }
    }

    public static void a(String str) {
        if (com.iab.omid.library.vungle.a.a.booleanValue()) {
            TextUtils.isEmpty(str);
        }
    }
}
