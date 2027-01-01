package io.adjoe.core.net;

import android.content.Context;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.internal.lifecycle.AppStateNotifier;
import io.adjoe.logger.JoeLogger;
import io.adjoe.sdk.studio.PlaytimeStudio;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b9 {
    public static final b9 a = new b9();
    public static volatile boolean b;

    public static void a() {
        try {
            AtomicBoolean atomicBoolean = d6.d;
            if (atomicBoolean.get()) {
                atomicBoolean.set(false);
                d6.e.clear();
            }
            k9.b.clear();
        } catch (Exception e) {
            JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("deinit step 'abortInFlightInit' failed: " + e.getMessage());
            logTrace.withTag(f7.a);
            logTrace.log();
        }
    }

    public static void b() {
        try {
            z4 z4Var = (z4) z3.G.getValue();
            z4Var.b = null;
            z4Var.c.clear();
            z4.f.clear();
        } catch (Exception e) {
            JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("deinit step 'clearEventManager' failed: " + e.getMessage());
            logTrace.withTag(f7.a);
            logTrace.log();
        }
        try {
            ((aa) ((q9) z3.D.getValue())).c = null;
        } catch (Exception e2) {
            JoeLogger.Log logTrace2 = ((JoeLogger) e7.a.getValue()).trace("deinit step 'clearCatalogListener' failed: " + e2.getMessage());
            logTrace2.withTag(f7.a);
            logTrace2.log();
        }
        try {
            ((aa) ((q9) z3.D.getValue())).getClass();
            ((z4) z3.G.getValue()).b = null;
        } catch (Exception e3) {
            JoeLogger.Log logTrace3 = ((JoeLogger) e7.a.getValue()).trace("deinit step 'clearEventListener' failed: " + e3.getMessage());
            logTrace3.withTag(f7.a);
            logTrace3.log();
        }
        try {
            LinkedHashSet linkedHashSet = v1.a;
            t1 t1Var = t1.a;
            Lazy lazy = g9.a;
            t1Var.getClass();
            ((JoExecutorScope) g9.a.getValue()).cpu(t1Var);
        } catch (Exception e4) {
            JoeLogger.Log logTrace4 = ((JoeLogger) e7.a.getValue()).trace("deinit step 'clearClickNotifier' failed: " + e4.getMessage());
            logTrace4.withTag(f7.a);
            logTrace4.log();
        }
    }

    public static void c() {
        try {
            d6.d.set(false);
            d6.b.set(false);
            d6.c.set(false);
            d6.e.clear();
            d6.a = false;
        } catch (Exception e) {
            JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("deinit step 'resetInitializationState' failed: " + e.getMessage());
            logTrace.withTag(f7.a);
            logTrace.log();
        }
    }

    public static void d() {
        try {
            ((j4) ((cd) z3.C.getValue())).a();
        } catch (Exception e) {
            JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("deinit step 'resetRegistrationFlow' failed: " + e.getMessage());
            logTrace.withTag(f7.a);
            logTrace.log();
        }
    }

    public static void e() {
        try {
            PlaytimeStudio.INSTANCE.resetInternal$playtime_productionRelease();
        } catch (Exception e) {
            JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("deinit step 'resetStudioState' failed: " + e.getMessage());
            logTrace.withTag(f7.a);
            logTrace.log();
        }
    }

    public static void f() {
        try {
            y yVar = y.b;
            if (yVar == null) {
                return;
            }
            if (Thread.getDefaultUncaughtExceptionHandler() == yVar) {
                Thread.setDefaultUncaughtExceptionHandler(yVar.a);
            }
            y.b = null;
        } catch (Exception e) {
            JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("deinit step 'restoreUncaughtExceptionHandler' failed: " + e.getMessage());
            logTrace.withTag(f7.a);
            logTrace.log();
        }
    }

    public static void g() {
        try {
            AppStateNotifier appStateNotifier = (AppStateNotifier) z3.J.getValue();
            g0 g0Var = appStateNotifier instanceof g0 ? (g0) appStateNotifier : null;
            if (g0Var != null) {
                g0Var.b();
            }
        } catch (Exception e) {
            JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("deinit step 'unregisterLifecycleCallbacks' failed: " + e.getMessage());
            logTrace.withTag(f7.a);
            logTrace.log();
        }
    }

    public static void a(Context context) {
        try {
            vg.a(context);
        } catch (Exception e) {
            JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("deinit step 'cancelBackgroundWork' failed: " + e.getMessage());
            logTrace.withTag(f7.a);
            logTrace.log();
        }
    }

    public static void b(Context context) {
        try {
            k9.a(context);
        } catch (Exception e) {
            JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("deinit step 'stopServices' failed: " + e.getMessage());
            logTrace.withTag(f7.a);
            logTrace.log();
        }
    }
}
