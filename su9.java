package defpackage;

import android.os.Process;
import android.os.SystemClock;
import com.crazymaple.eventtracking.TrackingParamKeys;
import com.tapjoy.TapjoyConstants;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class su9 {
    public static boolean c;
    public static ScheduledThreadPoolExecutor e;
    public static volatile long j;
    public static final Object a = new Object();
    public static ArrayDeque b = new ArrayDeque();
    public static final Object d = new Object();
    public static final Lazy f = a.b(new ue9(15));
    public static final Lazy g = a.b(new ue9(16));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Lazy f4148h = a.b(new ue9(17));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile String f4149i = "";

    public static void a(LinkedHashMap linkedHashMap) {
        Object objH;
        linkedHashMap.put("snapshot_type", TapjoyConstants.TJC_THEME_LIGHT);
        linkedHashMap.put("snapshot_collection_mode", "sync");
        linkedHashMap.put("trigger_elapsed_ms", linkedHashMap.get("elapsed_ms"));
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(js5.a());
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        Object obj = objH;
        if (thM809exceptionOrNullimpl != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("performance_snapshot_error", thM809exceptionOrNullimpl.getClass().getSimpleName());
            obj = linkedHashMap2;
        }
        linkedHashMap.putAll((LinkedHashMap) obj);
    }

    public static LinkedHashMap b(String str) {
        long j2;
        if (f4149i.length() <= 0 || j <= 0) {
            synchronized (a) {
                try {
                    if (f4149i.length() == 0 || j <= 0) {
                        j = SystemClock.elapsedRealtime();
                        f4149i = System.currentTimeMillis() + "-" + Process.myPid() + "-" + j;
                    }
                    j2 = j;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            j2 = j;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("startup_session_id", f4149i);
        linkedHashMap.put("phase", "ad_delay_init_ab");
        linkedHashMap.put("stage", str);
        linkedHashMap.put("type", "snapshot");
        linkedHashMap.put("elapsed_ms", Long.valueOf(j2 > 0 ? SystemClock.elapsedRealtime() - j2 : -1L));
        linkedHashMap.put("pid", Integer.valueOf(Process.myPid()));
        linkedHashMap.put("tid", Integer.valueOf(Process.myTid()));
        linkedHashMap.put("thread_name", Thread.currentThread().getName());
        return linkedHashMap;
    }

    public static LinkedHashMap c(boolean z, String str, Boolean bool, int i2, boolean z2) {
        String str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("ad_delay_init_group", Integer.valueOf(z ? 1 : 0));
        linkedHashMap.put("ad_init_trigger", str);
        linkedHashMap.put("ad_sdk_switch", bool);
        if (Intrinsics.b(bool, Boolean.TRUE)) {
            str2 = "cms";
        } else if (Intrinsics.b(bool, Boolean.FALSE)) {
            str2 = "original";
        } else {
            if (bool != null) {
                l2c.g();
                return null;
            }
            str2 = "unknown";
        }
        yz0.t(linkedHashMap, "ad_sdk_type", str2, i2, "admob_init_state");
        linkedHashMap.put("cms_ad_sdk_init", Boolean.valueOf(z2));
        return linkedHashMap;
    }

    public static void d(String str, LinkedHashMap linkedHashMap) {
        try {
            try {
                e(str, linkedHashMap);
            } catch (Throwable unused) {
                px8 px8Var = Result.Companion;
                Result.m806constructorimpl(Unit.a);
            }
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
    }

    public static void e(String str, LinkedHashMap linkedHashMap) {
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        boolean z = true;
        if (str.equals("launch_star")) {
            if (!linkedHashMap2.containsKey(TrackingParamKeys.FRONT_BACK_TYPE)) {
                linkedHashMap2.put(TrackingParamKeys.FRONT_BACK_TYPE, Integer.valueOf(os6.a.h() ? 1 : 2));
            }
            if (!linkedHashMap2.containsKey(TrackingParamKeys.APP_PROCESS_ID)) {
                linkedHashMap2.put(TrackingParamKeys.APP_PROCESS_ID, Integer.valueOf(Process.myPid()));
            }
        }
        ru9 ru9Var = new ru9(str, linkedHashMap2, System.currentTimeMillis());
        synchronized (a) {
            try {
                if (c) {
                    if (b.size() >= 128) {
                        b.removeFirst();
                    }
                    b.addLast(ru9Var);
                } else {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            return;
        }
        f(kotlin.collections.a.b(ru9Var));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0012 A[Catch: all -> 0x006e, TRY_LEAVE, TryCatch #2 {, blocks: (B:4:0x0003, B:6:0x0007, B:17:0x0041, B:16:0x0036, B:12:0x0012, B:13:0x0024), top: B:35:0x0003, inners: #1 }] */
    public static void f(Collection collection) {
        Object objM806constructorimpl;
        Pair pair;
        Object objH;
        synchronized (d) {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = e;
            if (scheduledThreadPoolExecutor == null) {
                scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new zo(9));
                scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(true);
                e = scheduledThreadPoolExecutor;
            } else {
                if (scheduledThreadPoolExecutor.isShutdown()) {
                    scheduledThreadPoolExecutor = null;
                }
                if (scheduledThreadPoolExecutor == null) {
                    scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new zo(9));
                    scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(true);
                    e = scheduledThreadPoolExecutor;
                }
            }
            try {
                px8 px8Var = Result.Companion;
                scheduledThreadPoolExecutor.execute(new fr7(collection, scheduledThreadPoolExecutor));
                objM806constructorimpl = Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(th));
            }
            pair = new Pair(scheduledThreadPoolExecutor, Result.m809exceptionOrNullimpl(objM806constructorimpl));
        }
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = (ScheduledThreadPoolExecutor) pair.component1();
        if (((Throwable) pair.component2()) != null) {
            g(scheduledThreadPoolExecutor2);
            try {
                objH = Result.m806constructorimpl(Unit.a);
            } catch (Throwable th2) {
                px8 px8Var3 = Result.Companion;
                objH = y02.h(th2);
            }
            Result.m805boximpl(objH);
        }
    }

    public static void g(ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        synchronized (d) {
            try {
                if (e == scheduledThreadPoolExecutor && scheduledThreadPoolExecutor.getQueue().isEmpty()) {
                    e = null;
                    scheduledThreadPoolExecutor.shutdown();
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
