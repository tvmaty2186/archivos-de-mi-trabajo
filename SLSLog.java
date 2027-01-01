package com.aliyun.sls.android.core;

import android.util.Log;
import defpackage.do3;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class SLSLog {
    private static final String TAG = "SLSAndroid";
    private static int level = 4;

    public static void d(String str, Object obj) {
        if (level <= 3) {
            format(str, obj);
        }
    }

    public static void e(String str, Object obj) {
        if (level <= 6) {
            Log.e(TAG, format(str, obj));
        }
    }

    private static String format(String str, Object obj) {
        return do3.j("module: ", str, ", ", toString(obj));
    }

    public static void i(String str, Object obj) {
        if (level <= 4) {
            Log.i(TAG, format(str, obj));
        }
    }

    public static void setLevel(int i2) {
        level = i2;
    }

    public static String toString(Object obj) {
        if (obj == null) {
            return "null";
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof Number) {
            return obj.toString();
        }
        return obj instanceof Boolean ? String.valueOf(obj) : obj.toString();
    }

    public static void v(String str, Object obj) {
        if (level <= 2) {
            format(str, obj);
        }
    }

    public static void w(String str, Object obj) {
        if (level <= 5) {
            format(str, obj);
        }
    }

    public static String format(String str, Object... objArr) {
        return String.format(str, objArr);
    }
}
