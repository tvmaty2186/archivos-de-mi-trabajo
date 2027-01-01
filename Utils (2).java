package com.aliyun.sls.android.producer.utils;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class Utils {

    @SuppressLint({"StaticFieldLeak"})
    private static Context context;

    private Utils() {
    }

    public static boolean checkInternetPermission(Context context2) {
        return context2 != null && context2.getPackageManager().checkPermission("android.permission.INTERNET", context2.getPackageName()) == 0;
    }

    public static Context getContext() {
        if (context == null) {
            context = ContextUtils.getApplication();
        }
        return context;
    }

    public static void setContext(Context context2) {
        context = context2 != null ? context2.getApplicationContext() : null;
    }
}
