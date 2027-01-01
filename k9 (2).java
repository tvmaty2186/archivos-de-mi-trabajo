package io.adjoe.core.net;

import android.content.Context;
import android.content.Intent;
import defpackage.qub;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.internal.InitType;
import io.adjoe.internal.lifecycle.AppStateNotifier;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.adjoe.monitoring.AsyncTimer;
import io.adjoe.monitoring.MetricName;
import io.adjoe.monitoring.SDKMonitor;
import io.adjoe.sdk.PlaytimeException;
import io.adjoe.sdk.PlaytimeInitialisationListener;
import io.adjoe.sdk.PlaytimeOptions;
import io.adjoe.sdk.internal.DeviceStatusService;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class k9 {
    public static final LogTag a = f7.p;
    public static final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public static volatile s4 c;

    public static void a(Context context, String str, PlaytimeOptions playtimeOptions, InitType initType, PlaytimeInitialisationListener playtimeInitialisationListener, AsyncTimer asyncTimer) {
        context.getClass();
        initType.getClass();
        AppStateNotifier appStateNotifier = (AppStateNotifier) z3.J.getValue();
        g0 g0Var = appStateNotifier instanceof g0 ? (g0) appStateNotifier : null;
        if (g0Var != null) {
            g0Var.a();
        }
        if (asyncTimer == null) {
            asyncTimer = initType == InitType.AUTO ? ((SDKMonitor) z3.N.getValue()).startAsyncTimer(MetricName.PLAYTIME_AUTO_INIT) : ((SDKMonitor) z3.N.getValue()).startAsyncTimer(MetricName.PLAYTIME_INIT);
        }
        AsyncTimer asyncTimer2 = asyncTimer;
        if (!d6.d.compareAndSet(false, true)) {
            JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("Already initializing. Queueing init request.");
            logDebug.withTag(a);
            logDebug.log();
            b.add(new h9(str, playtimeOptions, playtimeInitialisationListener, initType, asyncTimer2));
            return;
        }
        z3.a(context);
        String packageName = context.getPackageName();
        LogTag logTag = bd.a;
        try {
            if (!Cif.a(packageName)) {
                bd.c.set(packageName);
            }
            bd.b.set(context.getPackageName());
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Exception while setting up package name"), new LogTag[]{bd.a}, e);
        }
        if (!bd.a()) {
            JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("Init() Method should only run on the main process");
            logInfo.withTag(f7.p);
            logInfo.log();
            if (playtimeInitialisationListener != null) {
                playtimeInitialisationListener.onInitialisationError(PlaytimeException.Errors.INIT_NOT_RUN_IN_MAIN.m669getThrowable());
            }
            d6.d.set(false);
            d6.e.clear();
            asyncTimer2.cancel();
            a();
            return;
        }
        d6.e.add(new j9(playtimeInitialisationListener));
        cf cfVar = (cf) z3.Z.getValue();
        h6 h6Var = new h6(context, cfVar, initType, asyncTimer2);
        boolean z = initType == InitType.AUTO;
        LogTag logTag2 = io.adjoe.sdk.internal.o.a;
        h6Var.e = System.nanoTime();
        if (!d6.c.get()) {
            cfVar.a("aj", UUID.randomUUID().toString());
        }
        try {
            Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            if (!(defaultUncaughtExceptionHandler instanceof y)) {
                y yVar = new y(defaultUncaughtExceptionHandler);
                Thread.setDefaultUncaughtExceptionHandler(yVar);
                y.b = yVar;
            }
        } catch (Exception e2) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Error in setupReporting"), new LogTag[]{f7.u}, e2);
        }
        e6 e6Var = e6.a;
        Lazy lazy = g9.a;
        e6Var.getClass();
        Lazy lazy2 = g9.a;
        ((JoExecutorScope) lazy2.getValue()).cpu(e6Var);
        ((JoExecutorScope) lazy2.getValue()).io(new g6(h6Var));
        ((JoExecutorScope) lazy2.getValue()).io(new f6(h6Var, z, playtimeOptions, str));
    }

    public static void a() {
        h9 h9Var = (h9) b.poll();
        if (h9Var != null) {
            a(z3.a(), h9Var.a, h9Var.b, h9Var.d, h9Var.c, h9Var.e);
        }
    }

    public static /* synthetic */ void a(Context context, String str, PlaytimeOptions playtimeOptions, InitType initType, PlaytimeInitialisationListener playtimeInitialisationListener, int i2) {
        if ((i2 & 4) != 0) {
            playtimeOptions = new PlaytimeOptions();
        }
        PlaytimeOptions playtimeOptions2 = playtimeOptions;
        if ((i2 & 16) != 0) {
            playtimeInitialisationListener = null;
        }
        a(context, str, playtimeOptions2, initType, playtimeInitialisationListener, (AsyncTimer) null);
    }

    public static final void a(PlaytimeOptions playtimeOptions, InitType initType, Function0 function0, Function1 function1) {
        String str;
        initType.getClass();
        function0.getClass();
        function1.getClass();
        Context contextA = z3.a();
        if (playtimeOptions == null || (str = playtimeOptions.sdkHash) == null) {
            str = (String) ((cf) z3.Z.getValue()).a("h", String.class, null);
        }
        String strA = ((r6) z3.f.getValue()).a.a();
        if (playtimeOptions != null) {
            playtimeOptions.wrapper = strA;
        }
        a(contextA, str, playtimeOptions, initType, new i9(function0, function1), 32);
    }

    public static void a(Context context) {
        context.getClass();
        try {
            try {
                s4 s4Var = c;
                if (s4Var != null) {
                    context.getApplicationContext().unbindService(s4Var);
                }
            } catch (Throwable th) {
                c = null;
                throw th;
            }
        } catch (Exception e) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Failed to unbind DeviceStatusService");
            logWarn.withTag(f7.x);
            logWarn.withError(e);
            logWarn.log();
        }
        c = null;
        try {
            context.stopService(new Intent(context, (Class<?>) DeviceStatusService.class));
        } catch (Exception e2) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Failed to stop DeviceStatusService"), new LogTag[]{f7.x}, e2);
        }
    }
}
