package com.aliyun.sls.android.producer.utils;

import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Looper;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"PrivateApi"})
public final class ContextUtils {
    private static Class<?> sActivityThread;
    private static Application sApplication;

    static {
        try {
            sActivityThread = Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
        }
    }

    private ContextUtils() {
    }

    @SuppressLint({"PrivateApi"})
    public static synchronized Object getActivityThread() {
        try {
            Class<?> cls = sActivityThread;
            if (cls == null) {
                return null;
            }
            Method method = cls.getMethod("currentActivityThread", null);
            method.setAccessible(true);
            Thread.currentThread().getId();
            Looper.getMainLooper().getThread().getId();
            return method.invoke(null, null);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public static synchronized Application getApplication() {
        Application application = sApplication;
        if (application != null) {
            return application;
        }
        if (sActivityThread == null) {
            return null;
        }
        Object activityThread = getActivityThread();
        if (activityThread == null) {
            return null;
        }
        try {
            Method method = activityThread.getClass().getMethod("getApplication", null);
            method.setAccessible(true);
            Application application2 = (Application) method.invoke(activityThread, null);
            sApplication = application2;
            return application2;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static /* synthetic */ void lambda$getActivityThread$0(Object[] objArr, Method method, Object obj) {
        try {
            try {
                objArr[0] = method.invoke(null, null);
                obj.notify();
            } catch (Throwable unused) {
                obj.notify();
            }
        } catch (Throwable unused2) {
        }
    }
}
