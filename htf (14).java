package com.bytedance.sdk.component.utils;

import android.text.TextUtils;
import android.util.Log;
import defpackage.v10;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class htf {
    private static boolean ycx = false;
    private static String zb = "";

    public static void sya(String str, Object... objArr) {
        if (ycx && objArr != null) {
            Log.e(zb(str), ycx(objArr));
        }
    }

    private static String ycx(Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Object obj : objArr) {
            if (obj != null) {
                sb.append(obj.toString());
            } else {
                sb.append(" null ");
            }
            sb.append(" ");
        }
        return sb.toString();
    }

    private static String zb(String str) {
        return TextUtils.isEmpty(zb) ? str : ycx(v10.j(new StringBuilder("["), zb, "]-[", str, "]"));
    }

    public static void sya(String str, String str2) {
        if (ycx && str2 != null) {
            Log.e(zb(str), str2);
        }
    }

    public static void zb(String str, String str2) {
        if (ycx && str2 != null) {
            Log.i(zb(str), str2);
        }
    }

    public static void zb(String str, Object... objArr) {
        if (ycx && objArr != null) {
            Log.i(zb(str), ycx(objArr));
        }
    }

    public static void zb() {
        ycx = false;
    }

    public static void ycx(String str, String str2) {
        if (ycx && str2 != null) {
            zb(str);
        }
    }

    public static void ycx(String str, Object... objArr) {
        if (ycx && objArr != null) {
            zb(str);
            ycx(objArr);
        }
    }

    public static void ycx(String str, String str2, Throwable th) {
        if (ycx) {
            if (str2 == null && th == null) {
                return;
            }
            Log.e(zb(str), str2, th);
        }
    }

    public static void ycx(String str) {
        zb = str;
    }

    public static void ycx() {
        ycx = true;
    }
}
