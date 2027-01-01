package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class oty {
    private static volatile String ycx;

    public static int ycx(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            return context.getApplicationInfo().icon;
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "b9oMhROVZ8GPf8NUgAI=", "XOs5tBOsZc6DS8NUgx+JK1Tg", 36);
            return 0;
        }
    }

    public static String ycx() {
        if (!TextUtils.isEmpty(ycx)) {
            return ycx;
        }
        String str = Build.MODEL;
        ycx = str;
        return str;
    }
}
