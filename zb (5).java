package com.bytedance.ycx.ycx.zb;

import android.app.Application;
import android.os.Build;
import android.text.TextUtils;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb {
    private static String ycx;

    private static String dj() {
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, null);
            if (objInvoke instanceof String) {
                return (String) objInvoke;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private static String sya() {
        if (Build.VERSION.SDK_INT < 28) {
            return null;
        }
        try {
            return Application.getProcessName();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String ycx() {
        String strZb = zb();
        return (TextUtils.isEmpty(strZb) || !strZb.contains(":")) ? strZb : strZb.replace(":", "_");
    }

    public static String zb() {
        if (!TextUtils.isEmpty(ycx)) {
            return ycx;
        }
        String strSya = sya();
        ycx = strSya;
        if (!TextUtils.isEmpty(strSya)) {
            return ycx;
        }
        String strDj = dj();
        ycx = strDj;
        return !TextUtils.isEmpty(strDj) ? ycx : ycx;
    }
}
