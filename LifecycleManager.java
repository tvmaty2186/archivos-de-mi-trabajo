package com.alibaba.netspeed.network;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.unity3d.services.core.fid.Constants;
import defpackage.ii2;
import defpackage.q78;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class LifecycleManager {
    private static volatile Handler MAIN_HANDLER = null;
    private static final String TAG = "LifecycleManager";
    private static volatile boolean sInitialized = false;
    private static volatile boolean sLifecycleAvailable = false;
    private static Object sLifecycleObserver;

    private static boolean checkLifecycleAvailable() {
        try {
            q78 q78Var = ProcessLifecycleOwner.Companion;
            try {
                try {
                    ProcessLifecycleOwner.class.getMethod("get", null);
                } catch (NoSuchMethodException unused) {
                    Log.a(TAG, "ProcessLifecycleOwner has no get()/getInstance() method");
                    return false;
                }
            } catch (NoSuchMethodException unused2) {
                ProcessLifecycleOwner.class.getMethod(Constants.GET_INSTANCE, null);
            }
            sLifecycleAvailable = true;
            Log.a(TAG, "Lifecycle components available, will use automatic detection");
            return true;
        } catch (ClassNotFoundException unused3) {
            Log.a(TAG, "Lifecycle components not available, fallback to manual mode");
            return false;
        }
    }

    public static void init() {
        if (sInitialized) {
            return;
        }
        if (!checkLifecycleAvailable()) {
            sInitialized = true;
            return;
        }
        if (MAIN_HANDLER == null) {
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper == null) {
                Log.b(TAG, "Main looper is null, cannot initialize lifecycle detection");
                sLifecycleAvailable = false;
                sInitialized = true;
                return;
            } else {
                synchronized (LifecycleManager.class) {
                    try {
                        if (MAIN_HANDLER == null) {
                            MAIN_HANDLER = new Handler(mainLooper);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            registerLifecycleObserver();
            sInitialized = true;
        } else {
            Log.a(TAG, "Not on main thread, posting to main thread");
            MAIN_HANDLER.post(new ii2(5));
        }
    }

    public static boolean isLifecycleDetectionEnabled() {
        return sLifecycleAvailable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void registerLifecycleObserver() {
        Object objInvoke;
        String str;
        String str2;
        try {
            try {
                Log.a(TAG, "Starting to register lifecycle observer");
                sLifecycleObserver = AppLifecycleObserver.class.getDeclaredConstructor(null).newInstance(null);
                Log.a(TAG, "Observer instance created successfully");
                q78 q78Var = ProcessLifecycleOwner.Companion;
                Log.a(TAG, "ProcessLifecycleOwner class loaded");
                try {
                    try {
                        objInvoke = ProcessLifecycleOwner.class.getMethod("get", null).invoke(null, null);
                        str = "get()";
                        Log.a(TAG, "Using get() method (Lifecycle 2.4.0+)");
                    } catch (NoSuchMethodException unused) {
                        Log.b(TAG, "Neither get() nor getInstance() method found in ProcessLifecycleOwner");
                        return;
                    }
                } catch (NoSuchMethodException unused2) {
                    objInvoke = ProcessLifecycleOwner.class.getMethod(Constants.GET_INSTANCE, null).invoke(null, null);
                    str = "getInstance()";
                    Log.a(TAG, "Using getInstance() method (Lifecycle 2.3.x)");
                }
                if (objInvoke == null) {
                    Log.b(TAG, "ProcessLifecycleOwner instance is null (method: " + str + ")");
                    return;
                }
                Log.a(TAG, "Got ProcessLifecycleOwner instance via ".concat(str));
                Object objInvoke2 = ProcessLifecycleOwner.class.getMethod("getLifecycle", null).invoke(objInvoke, null);
                if (objInvoke2 == null) {
                    Log.b(TAG, "Lifecycle object is null");
                    return;
                }
                Log.a(TAG, "Got Lifecycle object");
                try {
                    objInvoke2.getClass().getMethod("addObserver", LifecycleObserver.class).invoke(objInvoke2, sLifecycleObserver);
                    Log.c(TAG, "Lifecycle observer registered successfully");
                } catch (InvocationTargetException e) {
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        str2 = cause.getClass().getSimpleName() + " - " + cause.getMessage();
                    } else {
                        str2 = "null";
                    }
                    Log.b(TAG, "InvocationTargetException cause: ".concat(str2));
                    if (cause != null) {
                        cause.printStackTrace();
                    }
                    throw e;
                }
            } catch (NoSuchMethodException e2) {
                Log.b(TAG, "Method not found: " + e2.getMessage());
                sLifecycleAvailable = false;
            }
        } catch (ClassNotFoundException e3) {
            Log.b(TAG, "Class not found: " + e3.getMessage());
            sLifecycleAvailable = false;
        } catch (Throwable th) {
            Log.b(TAG, "Failed to register lifecycle observer: " + th.getClass().getSimpleName() + " - " + th.getMessage());
            sLifecycleAvailable = false;
        }
    }
}
