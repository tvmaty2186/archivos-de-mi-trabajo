package io.adjoe.logging;

import android.content.Context;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.foundation.A0;
import io.adjoe.foundation.AbstractC3014d0;
import io.adjoe.foundation.C0;
import io.adjoe.foundation.C3041r0;
import io.adjoe.foundation.C3045t0;
import io.adjoe.foundation.C3047u0;
import io.adjoe.foundation.C3051w0;
import io.adjoe.foundation.C3053x0;
import io.adjoe.foundation.C3055y0;
import io.adjoe.foundation.I0;
import io.adjoe.foundation.W0;
import io.adjoe.foundation.X0;
import io.adjoe.foundation.Y0;
import io.adjoe.foundation.Z0;
import io.adjoe.foundation.a1;
import io.adjoe.foundation.b1;
import io.adjoe.foundation.d1;
import io.adjoe.foundation.e1;
import io.adjoe.foundation.h1;
import io.adjoe.foundation.i1;
import io.adjoe.internal.lifecycle.AppStateNotifier;
import io.adjoe.johttp.JoHttp;
import io.adjoe.joshi.Joshi;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogConfig;
import io.adjoe.utils.ActivityTracker;
import io.adjoe.utils.ShakeDetector;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lio/adjoe/logging/SDKLoggingService;", "", "Lio/adjoe/joshi/Joshi;", "joshi", "Lio/adjoe/johttp/JoHttp;", "joHttp", "Landroid/content/Context;", "appContext", "Lio/adjoe/executor/JoExecutorScope;", "executorScope", "Lio/adjoe/internal/lifecycle/AppStateNotifier;", "appStateNotifier", "Lio/adjoe/logging/SDKLoggingRemoteConfigProvider;", "sdkLoggingRemoteConfigProvider", "Lio/adjoe/logging/SDKLoggingMetadataProvider;", "sdkLoggingMetadataProvider", "Lio/adjoe/logger/LogConfig;", "logConfig", "Lio/adjoe/utils/ActivityTracker;", "activityTracker", "<init>", "(Lio/adjoe/joshi/Joshi;Lio/adjoe/johttp/JoHttp;Landroid/content/Context;Lio/adjoe/executor/JoExecutorScope;Lio/adjoe/internal/lifecycle/AppStateNotifier;Lio/adjoe/logging/SDKLoggingRemoteConfigProvider;Lio/adjoe/logging/SDKLoggingMetadataProvider;Lio/adjoe/logger/LogConfig;Lio/adjoe/utils/ActivityTracker;)V", "Lio/adjoe/logger/JoeLogger$LogItem;", "logItem", "", "recordLog", "(Lio/adjoe/logger/JoeLogger$LogItem;)V", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SDKLoggingService {
    public final Joshi a;
    public final JoHttp b;
    public final Context c;
    public final JoExecutorScope d;
    public final AppStateNotifier e;
    public final SDKLoggingRemoteConfigProvider f;
    public final SDKLoggingMetadataProvider g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LogConfig f3079h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ActivityTracker f3080i;
    public final Lazy j;
    public volatile C3051w0 k;
    public final Lazy l;
    public final Lazy m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;

    public SDKLoggingService(@NotNull Joshi joshi, @NotNull JoHttp joHttp, @NotNull Context context, @NotNull JoExecutorScope joExecutorScope, @NotNull AppStateNotifier appStateNotifier, @NotNull SDKLoggingRemoteConfigProvider sDKLoggingRemoteConfigProvider, @NotNull SDKLoggingMetadataProvider sDKLoggingMetadataProvider, @Nullable LogConfig logConfig, @NotNull ActivityTracker activityTracker) {
        joshi.getClass();
        joHttp.getClass();
        context.getClass();
        joExecutorScope.getClass();
        appStateNotifier.getClass();
        sDKLoggingRemoteConfigProvider.getClass();
        sDKLoggingMetadataProvider.getClass();
        activityTracker.getClass();
        this.a = joshi;
        this.b = joHttp;
        this.c = context;
        this.d = joExecutorScope;
        this.e = appStateNotifier;
        this.f = sDKLoggingRemoteConfigProvider;
        this.g = sDKLoggingMetadataProvider;
        this.f3079h = logConfig;
        this.f3080i = activityTracker;
        this.j = a.b(new b1(this));
        this.l = a.b(new d1(this));
        this.m = a.b(new Y0(this));
        this.n = a.b(new e1(this));
        this.o = a.b(new X0(this));
        this.p = a.b(new a1(this));
        this.q = a.b(new Z0(this));
        this.r = a.b(new i1(this));
        appStateNotifier.onStateChange(new W0(this));
    }

    public static final C3041r0 access$getLogBackendSender(SDKLoggingService sDKLoggingService) {
        return (C3041r0) sDKLoggingService.o.getValue();
    }

    public static final C3047u0 access$getLogDiskWriter(SDKLoggingService sDKLoggingService) {
        return (C3047u0) sDKLoggingService.m.getValue();
    }

    public static final C3053x0 access$getLogEscalationWatcher(SDKLoggingService sDKLoggingService) {
        return (C3053x0) sDKLoggingService.q.getValue();
    }

    public static final C3055y0 access$getLogFileExporter(SDKLoggingService sDKLoggingService) {
        return (C3055y0) sDKLoggingService.p.getValue();
    }

    public static final A0 access$getLogFileRotator(SDKLoggingService sDKLoggingService) {
        return (A0) sDKLoggingService.j.getValue();
    }

    public static final C0 access$getLogFileStore(SDKLoggingService sDKLoggingService) {
        return (C0) sDKLoggingService.l.getValue();
    }

    public static final I0 access$getLogRepository(SDKLoggingService sDKLoggingService) {
        return (I0) sDKLoggingService.n.getValue();
    }

    public static final ShakeDetector access$getShakeDetector(SDKLoggingService sDKLoggingService) {
        return (ShakeDetector) sDKLoggingService.r.getValue();
    }

    public static final C3051w0 access$resolveLogEncryptor(SDKLoggingService sDKLoggingService) {
        C3051w0 c3051w0;
        C3051w0 c3051w1 = sDKLoggingService.k;
        if (c3051w1 != null) {
            return c3051w1;
        }
        if (!sDKLoggingService.f.getEnableSoftwareLogging()) {
            return null;
        }
        synchronized (sDKLoggingService) {
            c3051w0 = sDKLoggingService.k;
            if (c3051w0 == null) {
                C3051w0 c3051w2 = new C3051w0(AbstractC3014d0.a(sDKLoggingService.c));
                sDKLoggingService.k = c3051w2;
                c3051w0 = c3051w2;
            }
        }
        return c3051w0;
    }

    public final void recordLog(@NotNull JoeLogger.LogItem logItem) {
        logItem.getClass();
        C3047u0 c3047u0 = (C3047u0) this.m.getValue();
        h1 h1Var = new h1(this);
        c3047u0.getClass();
        logItem.getClass();
        c3047u0.d.io(new C3045t0(c3047u0, logItem, h1Var));
    }

    public /* synthetic */ SDKLoggingService(Joshi joshi, JoHttp joHttp, Context context, JoExecutorScope joExecutorScope, AppStateNotifier appStateNotifier, SDKLoggingRemoteConfigProvider sDKLoggingRemoteConfigProvider, SDKLoggingMetadataProvider sDKLoggingMetadataProvider, LogConfig logConfig, ActivityTracker activityTracker, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(joshi, joHttp, context, joExecutorScope, appStateNotifier, sDKLoggingRemoteConfigProvider, sDKLoggingMetadataProvider, (i2 & 128) != 0 ? null : logConfig, activityTracker);
    }
}
