package com.newleaf.app.android.victor.notification;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.crazymaple.common.base.AppConfig;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.newleaf.app.android.victor.common.h;
import com.newleaf.app.android.victor.util.g;
import defpackage.aa4;
import defpackage.db;
import defpackage.fv5;
import defpackage.g58;
import defpackage.id8;
import defpackage.lt8;
import defpackage.os6;
import defpackage.rv;
import defpackage.s;
import defpackage.tt8;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/newleaf/app/android/victor/notification/BackToReportWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BackToReportWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackToReportWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
    }

    public static void a() {
        try {
            Runtime runtime = Runtime.getRuntime();
            long jMaxMemory = runtime.maxMemory();
            if (jMaxMemory < 1) {
                jMaxMemory = 1;
            }
            long jFreeMemory = runtime.totalMemory() - runtime.freeMemory();
            if (jFreeMemory < 0) {
                jFreeMemory = 0;
            }
            aa4 aa4Var = tt8.a;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("usedHeapMB", Long.valueOf(jFreeMemory / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED));
            linkedHashMap.put("maxHeapMB", Long.valueOf(jMaxMemory / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED));
            Unit unit = Unit.a;
            aa4Var.m("m_custom_event", "app_memory_usage", linkedHashMap);
        } catch (Throwable unused) {
        }
    }

    public static boolean b() {
        g gVar = g.a;
        g58 g58Var = g.b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        if (g58Var.a("low_memory_kill_app", false).booleanValue()) {
            g58 g58Var2 = g.b;
            if (g58Var2 == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            int iIntValue = g58Var2.b(60, "kill_app_mintues").intValue();
            long j = ((long) (iIntValue > 0 ? iIntValue : 60)) * ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
            long jLongValue = ((Number) g.E(0L, AppConfig.SP_KEY_APP_BACKGROUND_ENTER_TIME)).longValue();
            if (jLongValue > 0) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (jLongValue < 0 || jLongValue > jElapsedRealtime) {
                    g.X(0L, AppConfig.SP_KEY_APP_BACKGROUND_ENTER_TIME);
                    return false;
                }
                long j2 = jElapsedRealtime - jLongValue;
                String str = lt8.a.l;
                boolean z = str == null || str.length() == 0;
                boolean zG = os6.a.g();
                if (!z && zG && j2 >= j) {
                    g.X("background_timeout", "pending_process_kill_reason");
                    g.X(Long.valueOf(j2), "pending_process_kill_stay_ms");
                    g.X(Long.valueOf(SystemClock.elapsedRealtime()), "pending_process_kill_elapsed_time");
                    new Handler(Looper.getMainLooper()).postDelayed(new s(7), DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean c() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        g gVar = g.a;
        long j = 0;
        long jLongValue = ((Number) g.E(0L, AppConfig.SP_KEY_APP_BACKGROUND_ENTER_TIME)).longValue();
        long jLongValue2 = ((Number) g.E(0L, "back_to_report_last_enter_time")).longValue();
        long jLongValue3 = ((Number) g.E(0L, "back_to_report_last_report_time")).longValue();
        if (jLongValue < 0 || jLongValue > jElapsedRealtime) {
            g.X(0L, AppConfig.SP_KEY_APP_BACKGROUND_ENTER_TIME);
            return false;
        }
        if (jLongValue3 < 0 || jLongValue3 > jElapsedRealtime) {
            g.X(0L, "back_to_report_last_report_time");
            g.X(0L, "back_to_report_last_enter_time");
        } else {
            j = jLongValue3;
        }
        boolean z = jLongValue > 0 && jLongValue != jLongValue2;
        boolean z2 = jElapsedRealtime - j >= 3600000;
        if (!z && !z2) {
            return false;
        }
        g.X(Long.valueOf(jLongValue), "back_to_report_last_enter_time");
        g.X(Long.valueOf(jElapsedRealtime), "back_to_report_last_report_time");
        return true;
    }

    @Override // androidx.work.Worker
    public final fv5 doWork() {
        try {
            if (AppConfig.INSTANCE.isInitApp() && c()) {
                lt8.a.b();
                a();
            }
            if (b()) {
                return fv5.a();
            }
            try {
                h hVar = h.a;
                h.f(2);
                id8.a(new db(this, 29));
            } catch (Throwable th) {
                rv.C("BackToReportWorker", "runPushTask error=" + th);
            }
        } catch (Throwable th2) {
            rv.C("BackToReportWorker", "BackToReportWorker doWork error=" + th2);
        }
        return fv5.a();
    }
}
