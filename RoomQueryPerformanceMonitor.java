package com.newleaf.app.android.victor.database;

import android.os.Looper;
import android.os.SystemClock;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.js1;
import defpackage.px8;
import defpackage.tt8;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\f\u001a\u0002H\r\"\u0004\b\u0000\u0010\r2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\r0\u0012H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0013Ja\u0010\f\u001a\u0002H\r\"\u0004\b\u0000\u0010\r2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00122\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u00162\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\r0\u0012H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u0017H\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001f"}, d2 = {"Lcom/newleaf/app/android/victor/database/RoomQueryPerformanceMonitor;", "", "<init>", "()V", "SLOW_QUERY_THRESHOLD_MS", "", "EVENT_NAME", "", "MAX_REPORT_COUNT", "", "reportCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "monitor", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "tableName", "methodName", "daoMethod", "query", "Lkotlin/Function0;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "elapsedRealtime", "reporter", "Lkotlin/Function1;", "Lcom/newleaf/app/android/victor/database/SlowRoomQueryReport;", "", "monitor$common", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "reportSlowQuery", "report", "tryAcquireReportQuota", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RoomQueryPerformanceMonitor {

    @NotNull
    private static final String EVENT_NAME = "room_slow_query";
    private static final int MAX_REPORT_COUNT = 3;
    private static final long SLOW_QUERY_THRESHOLD_MS = 30;

    @NotNull
    public static final RoomQueryPerformanceMonitor INSTANCE = new RoomQueryPerformanceMonitor();

    @NotNull
    private static final AtomicInteger reportCount = new AtomicInteger(0);

    private RoomQueryPerformanceMonitor() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reportSlowQuery(SlowRoomQueryReport report) {
        if (tryAcquireReportQuota()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("table_name", report.getTableName());
            linkedHashMap.put("method_name", report.getMethodName());
            linkedHashMap.put("dao_method", report.getDaoMethod());
            linkedHashMap.put("duration_ms", Long.valueOf(report.getDurationMs()));
            linkedHashMap.put("thread_name", report.getThreadName());
            linkedHashMap.put("is_main_thread", Boolean.valueOf(Intrinsics.b(Looper.myLooper(), Looper.getMainLooper())));
            linkedHashMap.put("result", report.getResult());
            String exceptionType = report.getExceptionType();
            if (exceptionType != null) {
                linkedHashMap.put("exception_type", exceptionType);
            }
            tt8.a.m("m_performance_event", EVENT_NAME, linkedHashMap);
        }
    }

    private final boolean tryAcquireReportQuota() {
        AtomicInteger atomicInteger;
        int i2;
        do {
            atomicInteger = reportCount;
            i2 = atomicInteger.get();
            if (i2 >= 3) {
                return false;
            }
        } while (!atomicInteger.compareAndSet(i2, i2 + 1));
        return true;
    }

    public final <T> T monitor(@NotNull String tableName, @NotNull String methodName, @NotNull String daoMethod, @NotNull Function0<? extends T> query) {
        tableName.getClass();
        methodName.getClass();
        daoMethod.getClass();
        query.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            T t = (T) query.invoke();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            if (jElapsedRealtime2 >= SLOW_QUERY_THRESHOLD_MS) {
                try {
                    px8 px8Var = Result.Companion;
                    String name = Thread.currentThread().getName();
                    name.getClass();
                    reportSlowQuery(new SlowRoomQueryReport(tableName, methodName, daoMethod, jElapsedRealtime2, name, "success", null));
                    Result.m806constructorimpl(Unit.a);
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    js1.u(th);
                }
            }
            return t;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                if (jElapsedRealtime3 < SLOW_QUERY_THRESHOLD_MS) {
                    throw th3;
                }
                try {
                    px8 px8Var3 = Result.Companion;
                    String name2 = Thread.currentThread().getName();
                    name2.getClass();
                    reportSlowQuery(new SlowRoomQueryReport(tableName, methodName, daoMethod, jElapsedRealtime3, name2, "fail", th2.getClass().getSimpleName()));
                    Result.m806constructorimpl(Unit.a);
                    throw th3;
                } catch (Throwable th4) {
                    px8 px8Var4 = Result.Companion;
                    js1.u(th4);
                    throw th3;
                }
            }
        }
    }

    public final <T> T monitor$common(@NotNull String tableName, @NotNull String methodName, @NotNull String daoMethod, @NotNull Function0<Long> elapsedRealtime, @NotNull Function1<? super SlowRoomQueryReport, Unit> reporter, @NotNull Function0<? extends T> query) {
        tableName.getClass();
        methodName.getClass();
        daoMethod.getClass();
        elapsedRealtime.getClass();
        reporter.getClass();
        query.getClass();
        long jLongValue = ((Number) elapsedRealtime.invoke()).longValue();
        try {
            T t = (T) query.invoke();
            long jLongValue2 = ((Number) elapsedRealtime.invoke()).longValue() - jLongValue;
            if (jLongValue2 >= SLOW_QUERY_THRESHOLD_MS) {
                try {
                    px8 px8Var = Result.Companion;
                    String name = Thread.currentThread().getName();
                    name.getClass();
                    reporter.invoke(new SlowRoomQueryReport(tableName, methodName, daoMethod, jLongValue2, name, "success", null));
                    Result.m806constructorimpl(Unit.a);
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    js1.u(th);
                }
            }
            return t;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                long jLongValue3 = ((Number) elapsedRealtime.invoke()).longValue() - jLongValue;
                if (jLongValue3 < SLOW_QUERY_THRESHOLD_MS) {
                    throw th3;
                }
                try {
                    px8 px8Var3 = Result.Companion;
                    String name2 = Thread.currentThread().getName();
                    name2.getClass();
                    reporter.invoke(new SlowRoomQueryReport(tableName, methodName, daoMethod, jLongValue3, name2, "fail", th2.getClass().getSimpleName()));
                    Result.m806constructorimpl(Unit.a);
                    throw th3;
                } catch (Throwable th4) {
                    px8 px8Var4 = Result.Companion;
                    js1.u(th4);
                    throw th3;
                }
            }
        }
    }
}
