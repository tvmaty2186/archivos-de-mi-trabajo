package io.adjoe.monitoring;

import com.google.android.gms.ads.RequestConfiguration;
import defpackage.j2b;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.foundation.C3007a;
import io.adjoe.foundation.l1;
import io.adjoe.foundation.o1;
import io.adjoe.foundation.w1;
import io.adjoe.internal.lifecycle.AppStateNotifier;
import io.adjoe.johttp.JoHttp;
import io.adjoe.storage.Storage;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u001c\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00192\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lio/adjoe/monitoring/SDKMonitor;", "", "Lio/adjoe/storage/Storage;", "storage", "Lio/adjoe/johttp/JoHttp;", "joHttp", "Lio/adjoe/monitoring/SDKMonitoringMetadataProvider;", "metadataProvider", "Lio/adjoe/internal/lifecycle/AppStateNotifier;", "appStateNotifier", "Lio/adjoe/executor/JoExecutorScope;", "executorScope", "Lio/adjoe/monitoring/SDKMonitoringRemoteConfigProvider;", "remoteConfigProvider", "<init>", "(Lio/adjoe/storage/Storage;Lio/adjoe/johttp/JoHttp;Lio/adjoe/monitoring/SDKMonitoringMetadataProvider;Lio/adjoe/internal/lifecycle/AppStateNotifier;Lio/adjoe/executor/JoExecutorScope;Lio/adjoe/monitoring/SDKMonitoringRemoteConfigProvider;)V", "Lio/adjoe/monitoring/MetricName;", "metricName", "", "durationNanos", "", "isError", "", "recordMetric", "(Lio/adjoe/monitoring/MetricName;JZ)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/Function0;", "block", "measure", "(Lio/adjoe/monitoring/MetricName;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Lio/adjoe/monitoring/AsyncTimer;", "startAsyncTimer", "(Lio/adjoe/monitoring/MetricName;)Lio/adjoe/monitoring/AsyncTimer;", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SDKMonitor {
    public final Lazy a;

    public SDKMonitor(@NotNull Storage storage, @NotNull JoHttp joHttp, @NotNull SDKMonitoringMetadataProvider sDKMonitoringMetadataProvider, @NotNull AppStateNotifier appStateNotifier, @NotNull JoExecutorScope joExecutorScope, @NotNull SDKMonitoringRemoteConfigProvider sDKMonitoringRemoteConfigProvider) {
        storage.getClass();
        joHttp.getClass();
        sDKMonitoringMetadataProvider.getClass();
        appStateNotifier.getClass();
        joExecutorScope.getClass();
        sDKMonitoringRemoteConfigProvider.getClass();
        this.a = a.b(new l1(storage, joHttp, sDKMonitoringMetadataProvider, appStateNotifier, joExecutorScope, sDKMonitoringRemoteConfigProvider));
    }

    public static /* synthetic */ void recordMetric$default(SDKMonitor sDKMonitor, MetricName metricName, long j, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        sDKMonitor.recordMetric(metricName, j, z);
    }

    public final <T> T measure(@NotNull MetricName metricName, @NotNull Function0<? extends T> block) throws Exception {
        metricName.getClass();
        block.getClass();
        w1 w1Var = (w1) this.a.getValue();
        w1Var.getClass();
        metricName.getClass();
        if (metricName == null) {
            j2b.h("Metric name not set");
            return null;
        }
        long jNanoTime = System.nanoTime();
        long j = 0;
        try {
            T t = (T) block.invoke();
            long jNanoTime2 = System.nanoTime();
            w1.a(w1Var, metricName, (jNanoTime == 0 || jNanoTime2 == 0) ? 0L : jNanoTime2 - jNanoTime, false);
            return t;
        } catch (Exception e) {
            long jNanoTime3 = System.nanoTime();
            if (jNanoTime != 0 && jNanoTime3 != 0) {
                j = jNanoTime3 - jNanoTime;
            }
            w1.a(w1Var, metricName, j, true);
            throw e;
        }
    }

    public final void recordMetric(@NotNull MetricName metricName, long durationNanos, boolean isError) {
        metricName.getClass();
        w1.a((w1) this.a.getValue(), metricName, durationNanos, isError);
    }

    @NotNull
    public final AsyncTimer startAsyncTimer(@NotNull MetricName metricName) {
        metricName.getClass();
        w1 w1Var = (w1) this.a.getValue();
        w1Var.getClass();
        metricName.getClass();
        return new C3007a(metricName, w1Var.a, new o1(w1Var));
    }
}
