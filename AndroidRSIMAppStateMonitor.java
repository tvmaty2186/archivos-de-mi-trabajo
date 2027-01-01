package com.crazymaple.im.core;

import android.app.ActivityManager;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import com.crazymaple.im.client.ClientLogger;
import defpackage.px8;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\u0003¨\u0006\f"}, d2 = {"Lcom/crazymaple/im/core/AndroidRSIMAppStateMonitor;", "Lcom/crazymaple/im/core/RSIMAppStateMonitor;", "<init>", "()V", "", "context", "Lcom/crazymaple/im/core/RSIMAppStateCallback;", "callback", "", "start", "(Ljava/lang/Object;Lcom/crazymaple/im/core/RSIMAppStateCallback;)V", "stop", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AndroidRSIMAppStateMonitor implements RSIMAppStateMonitor {
    public Application a;
    public ConnectivityManager b;
    public ActivityLifecycleAppStateTracker c;
    public AndroidRSIMAppStateMonitor$start$callbackToRegister$1 d;
    public AndroidRSIMAppStateMonitor$createScreenReceiver$1 e;
    public final Handler f = new Handler(Looper.getMainLooper());
    public Runnable g;

    public static boolean a(Application application) {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo;
        Object next;
        Object systemService = application.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        boolean z = false;
        if (activityManager == null) {
            return false;
        }
        int iMyPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        if (runningAppProcesses != null) {
            Iterator<T> it = runningAppProcesses.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((ActivityManager.RunningAppProcessInfo) next).pid != iMyPid);
            runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) next;
        } else {
            runningAppProcessInfo = null;
        }
        Integer numValueOf = runningAppProcessInfo != null ? Integer.valueOf(runningAppProcessInfo.importance) : null;
        if ((numValueOf != null && numValueOf.intValue() == 100) || (numValueOf != null && numValueOf.intValue() == 200)) {
            z = true;
        }
        ClientLogger.d("CMS_IM_LOG", "AndroidRSIMAppStateMonitor currentProcessImportance=" + numValueOf + ", isForeground=" + z);
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2, types: [android.content.BroadcastReceiver, com.crazymaple.im.core.AndroidRSIMAppStateMonitor$createScreenReceiver$1] */
    @Override // com.crazymaple.im.core.RSIMAppStateMonitor
    public synchronized void start(@NotNull Object context, @NotNull final RSIMAppStateCallback callback) {
        Application application;
        Object objM806constructorimpl;
        Application application2;
        try {
            context.getClass();
            callback.getClass();
            Context context2 = context instanceof Context ? (Context) context : null;
            Context applicationContext = context2 != null ? context2.getApplicationContext() : null;
            if (applicationContext instanceof Application) {
                application2 = (Application) applicationContext;
            } else {
                application = 0;
            }
            if (application == 0) {
                return;
            }
            if (this.a == application && this.c != null) {
                application = application2;
                ClientLogger.d("CMS_IM_LOG", "AndroidRSIMAppStateMonitor start skipped because already started");
                return;
            }
            application = application2;
            application = application2;
            stop();
            this.a = application;
            ActivityLifecycleAppStateTracker activityLifecycleAppStateTracker = new ActivityLifecycleAppStateTracker(callback, null, 0L, 6, null);
            application.registerActivityLifecycleCallbacks(activityLifecycleAppStateTracker);
            if (a(application)) {
                activityLifecycleAppStateTracker.initializeForeground("current process is foreground when monitor starts");
            }
            this.c = activityLifecycleAppStateTracker;
            ?? r11 = new BroadcastReceiver() { // from class: com.crazymaple.im.core.AndroidRSIMAppStateMonitor$createScreenReceiver$1
                @Override // android.content.BroadcastReceiver
                public void onReceive(@Nullable Context context3, @Nullable Intent intent) {
                    ActivityLifecycleAppStateTracker activityLifecycleAppStateTracker2;
                    if (Intrinsics.b(intent != null ? intent.getAction() : null, "android.intent.action.SCREEN_ON") && (activityLifecycleAppStateTracker2 = this.a.c) != null && activityLifecycleAppStateTracker2.getG()) {
                        callback.onScreenOn();
                    }
                }
            };
            application.registerReceiver(r11, new IntentFilter("android.intent.action.SCREEN_ON"));
            this.e = r11;
            Object systemService = application.getSystemService("connectivity");
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            this.b = connectivityManager;
            if (connectivityManager == null) {
                return;
            }
            AndroidNetworkAvailability.INSTANCE.initialize(connectivityManager);
            AndroidRSIMAppStateMonitor$start$callbackToRegister$1 androidRSIMAppStateMonitor$start$callbackToRegister$1 = new AndroidRSIMAppStateMonitor$start$callbackToRegister$1(this, callback);
            try {
                px8 px8Var = Result.Companion;
                connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).addCapability(16).build(), androidRSIMAppStateMonitor$start$callbackToRegister$1);
                objM806constructorimpl = Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(th));
            }
            if (Result.m813isSuccessimpl(objM806constructorimpl)) {
                this.d = androidRSIMAppStateMonitor$start$callbackToRegister$1;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.crazymaple.im.core.RSIMAppStateMonitor
    public synchronized void stop() {
        Unit unit;
        Object objM806constructorimpl;
        Unit unit2;
        Object objM806constructorimpl2;
        Unit unit3;
        try {
            Runnable runnable = this.g;
            if (runnable != null) {
                this.f.removeCallbacks(runnable);
            }
            this.g = null;
            ActivityLifecycleAppStateTracker activityLifecycleAppStateTracker = this.c;
            if (activityLifecycleAppStateTracker != null) {
                try {
                    px8 px8Var = Result.Companion;
                    Application application = this.a;
                    if (application != null) {
                        application.unregisterActivityLifecycleCallbacks(activityLifecycleAppStateTracker);
                        unit = Unit.a;
                    } else {
                        unit = null;
                    }
                    Result.m806constructorimpl(unit);
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    Result.m806constructorimpl(new Result.Failure(th));
                }
                activityLifecycleAppStateTracker.reset();
            }
            AndroidRSIMAppStateMonitor$createScreenReceiver$1 androidRSIMAppStateMonitor$createScreenReceiver$1 = this.e;
            if (androidRSIMAppStateMonitor$createScreenReceiver$1 != null) {
                try {
                    px8 px8Var3 = Result.Companion;
                    Application application2 = this.a;
                    if (application2 != null) {
                        application2.unregisterReceiver(androidRSIMAppStateMonitor$createScreenReceiver$1);
                        unit2 = Unit.a;
                    } else {
                        unit2 = null;
                    }
                    objM806constructorimpl = Result.m806constructorimpl(unit2);
                } catch (Throwable th2) {
                    px8 px8Var4 = Result.Companion;
                    objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(th2));
                }
                Result.m805boximpl(objM806constructorimpl);
            }
            AndroidRSIMAppStateMonitor$start$callbackToRegister$1 androidRSIMAppStateMonitor$start$callbackToRegister$1 = this.d;
            if (androidRSIMAppStateMonitor$start$callbackToRegister$1 != null) {
                try {
                    px8 px8Var5 = Result.Companion;
                    ConnectivityManager connectivityManager = this.b;
                    if (connectivityManager != null) {
                        connectivityManager.unregisterNetworkCallback(androidRSIMAppStateMonitor$start$callbackToRegister$1);
                        unit3 = Unit.a;
                    } else {
                        unit3 = null;
                    }
                    objM806constructorimpl2 = Result.m806constructorimpl(unit3);
                } catch (Throwable th3) {
                    px8 px8Var6 = Result.Companion;
                    objM806constructorimpl2 = Result.m806constructorimpl(new Result.Failure(th3));
                }
                Result.m805boximpl(objM806constructorimpl2);
            }
            this.c = null;
            this.e = null;
            this.d = null;
            this.b = null;
            this.a = null;
        } catch (Throwable th4) {
            throw th4;
        }
    }
}
