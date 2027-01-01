package com.newleaf.app.android.victor.common;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.appcompat.app.AppCompatActivity;
import com.newleaf.app.android.victor.MainActivity;
import com.newleaf.app.android.victor.VictorApplication;
import com.newleaf.app.android.victor.manager.k;
import defpackage.e0;
import defpackage.fl9;
import defpackage.g58;
import defpackage.g8;
import defpackage.jl5;
import defpackage.lt8;
import defpackage.os6;
import defpackage.rv;
import defpackage.su9;
import defpackage.vc8;
import defpackage.xxa;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements fl9 {
    public static long e;
    public static boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f1928h;
    public static long m;
    public static boolean n;
    public static volatile boolean o;
    public static final h a = new h();
    public static final Lazy b = kotlin.a.b(new vc8(16));
    public static final Handler c = new Handler(Looper.getMainLooper());
    public static ReportStartupTimeHelper$StartupState d = ReportStartupTimeHelper$StartupState.IDLE;
    public static long f = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static long f1929i = -1;
    public static String j = "";
    public static String k = "unknown";
    public static final HashMap l = new HashMap();
    public static final f p = new Runnable() { // from class: com.newleaf.app.android.victor.common.f
        @Override // java.lang.Runnable
        public final void run() {
            if (h.d == ReportStartupTimeHelper$StartupState.STARTED && os6.a.i()) {
                h.d = ReportStartupTimeHelper$StartupState.TIMEOUT;
                g8 g8Var = g8.a;
                g8.b.remove(h.a);
                if (h.g) {
                    return;
                }
                boolean zB = Intrinsics.b(h.k, "unknown");
                if (Intrinsics.b(h.k, "unknown")) {
                    h.k = "normal";
                }
                Object obj = su9.a;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("startup_stage", "timeout");
                linkedHashMap.put("FirstFrameTime", -1L);
                linkedHashMap.put("HomeStartTime", -1L);
                linkedHashMap.put("UserHallFirstFrameTime", -1L);
                linkedHashMap.put("IsUserHallColdStart", Boolean.valueOf((zB || h.n) ? false : true));
                linkedHashMap.put("IsPushPullUp", Boolean.valueOf(Intrinsics.b(h.k, "push") || Intrinsics.b(h.k, "push_full_intent")));
                linkedHashMap.put("jumpType", "timeout");
                linkedHashMap.put("launchSource", h.k);
                linkedHashMap.put("startupState", "timeout");
                Unit unit = Unit.a;
                su9.d("launch_star", linkedHashMap);
                h.g = true;
            }
        }
    };

    public static void b(String str) {
        if (((Boolean) b.getValue()).booleanValue()) {
            Object obj = su9.a;
            LinkedHashMap linkedHashMapO = jl5.o("log", str);
            Unit unit = Unit.a;
            su9.d("app_startup_log", linkedHashMapO);
        }
    }

    public static void c() {
        g("deeplink");
    }

    public static void d(String str) {
        if (g || d == ReportStartupTimeHelper$StartupState.TIMEOUT) {
            return;
        }
        if (Intrinsics.b(k, "unknown")) {
            k = "normal";
        }
        boolean z = true;
        g = true;
        if (m == 0 && e > 0) {
            m = SystemClock.elapsedRealtime() - e;
        }
        long jElapsedRealtime = e > 0 ? SystemClock.elapsedRealtime() - e : -1L;
        Object obj = su9.a;
        LinkedHashMap linkedHashMapO = jl5.o("startup_stage", "launch_finished");
        linkedHashMapO.put("FirstFrameTime", Long.valueOf(f1929i));
        linkedHashMapO.put("UserHallFirstFrameTime", Long.valueOf(n ? -1L : f1929i));
        linkedHashMapO.put("IsUserHallColdStart", Boolean.valueOf(!n));
        if (!Intrinsics.b(k, "push") && !Intrinsics.b(k, "push_full_intent")) {
            z = false;
        }
        linkedHashMapO.put("IsPushPullUp", Boolean.valueOf(z));
        linkedHashMapO.put("HomeStartTime", Long.valueOf(jElapsedRealtime));
        linkedHashMapO.put("FirstFrameActivity", j);
        Boolean bool = (Boolean) b.getValue();
        bool.booleanValue();
        linkedHashMapO.put("isFirstLaunch", bool);
        linkedHashMapO.put("jumpType", str);
        linkedHashMapO.put("logIn", Boolean.valueOf(xxa.a.f2145h));
        Activity activityD = os6.a.d();
        linkedHashMapO.put("taskId", activityD != null ? Integer.valueOf(activityD.getTaskId()) : null);
        linkedHashMapO.put("launchSource", k);
        String lowerCase = "FINISHED".toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        linkedHashMapO.put("startupState", lowerCase);
        Unit unit = Unit.a;
        su9.d("launch_star", linkedHashMapO);
        d = ReportStartupTimeHelper$StartupState.FINISHED;
        c.removeCallbacks(p);
    }

    public static void f(int i2) {
        if (o) {
            return;
        }
        o = true;
        k.k.getClass();
        g58 g58Var = com.newleaf.app.android.victor.util.g.b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        if (g58Var.a("push_trace_question_switch", false).booleanValue()) {
            LinkedHashMap linkedHashMapO = jl5.o("_action", "process");
            linkedHashMapO.put("start_type", Integer.valueOf(i2));
            lt8.a.v0("m_custom_event", "process_survival_stat", linkedHashMapO);
        }
    }

    public static void g(String str) {
        if (!Intrinsics.b(Looper.myLooper(), Looper.getMainLooper())) {
            c.post(new e0(str, 4));
            return;
        }
        if (d == ReportStartupTimeHelper$StartupState.IDLE || e <= 0 || SystemClock.elapsedRealtime() - e > 30000 || Intrinsics.b(k, "push") || Intrinsics.b(k, "push_full_intent")) {
            return;
        }
        String str2 = k;
        if (str.equals("push") || Intrinsics.b(k, "unknown") || Intrinsics.b(k, "normal")) {
            k = str;
        }
        if (!g || Intrinsics.b(k, str2)) {
            return;
        }
        Object obj = su9.a;
        LinkedHashMap linkedHashMapO = jl5.o("startup_stage", "launch_source_corrected");
        linkedHashMapO.put("launchSource", k);
        String lowerCase = d.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        linkedHashMapO.put("startupState", lowerCase);
        Unit unit = Unit.a;
        su9.d("launch_star", linkedHashMapO);
    }

    public final void e(VictorApplication victorApplication) {
        d = ReportStartupTimeHelper$StartupState.STARTED;
        e = SystemClock.elapsedRealtime();
        synchronized (su9.a) {
            su9.b.clear();
            su9.c = true;
            Unit unit = Unit.a;
        }
        f = -1L;
        f1929i = -1L;
        j = "";
        k = "unknown";
        g = false;
        f1928h = false;
        m = 0L;
        l.clear();
        g8.b.add(this);
        Handler handler = c;
        f fVar = p;
        handler.removeCallbacks(fVar);
        handler.postDelayed(fVar, 15000L);
        rv.S("Application", "App now startUp");
    }

    @Override // defpackage.fl9
    public final void onActivityCreated(Activity activity) {
        activity.getClass();
    }

    @Override // defpackage.fl9
    public final void onActivityDestroyed(Activity activity) {
        activity.getClass();
    }

    @Override // defpackage.fl9
    public final void onActivityPaused(Activity activity) {
        activity.getClass();
    }

    @Override // defpackage.fl9
    public final void onActivityResumed(Activity activity) {
        Bundle extras;
        activity.getClass();
        if (d != ReportStartupTimeHelper$StartupState.STARTED) {
            return;
        }
        if (f == -1) {
            f = SystemClock.elapsedRealtime();
            if (!(activity instanceof MainActivity) && !activity.getClass().getSimpleName().equals("SplashActivity")) {
                n = true;
            }
        }
        if (activity instanceof MainActivity) {
            if (n && f1929i == -1) {
                n = false;
            }
            Intent intent = activity.getIntent();
            if (intent != null && (extras = intent.getExtras()) != null && (extras.containsKey("google.message_id") || extras.containsKey("fcm") || extras.containsKey("push") || extras.containsKey("notification"))) {
                g("push");
            }
            if (f1929i == -1 && e > 0) {
                j = activity.getClass().getSimpleName();
                f1929i = SystemClock.elapsedRealtime() - e;
            }
            AppCompatActivity appCompatActivity = (AppCompatActivity) activity;
            appCompatActivity.getSupportFragmentManager().U(new g(appCompatActivity), true);
            g8.b.remove(this);
        }
    }

    @Override // defpackage.fl9
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        activity.getClass();
        bundle.getClass();
    }

    @Override // defpackage.fl9
    public final void onActivityStarted(Activity activity) {
        activity.getClass();
    }

    @Override // defpackage.fl9
    public final void onActivityStopped(Activity activity) {
        activity.getClass();
    }
}
