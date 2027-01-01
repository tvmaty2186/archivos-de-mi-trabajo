package io.adjoe.foundation;

import io.adjoe.monitoring.AsyncTimer;
import io.adjoe.monitoring.MetricName;
import io.adjoe.monitoring.model.MetricRecord;
import io.adjoe.utils.IdGenerator;
import io.adjoe.utils.TimeKt;

/* JADX INFO: renamed from: io.adjoe.foundation.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class C3007a implements AsyncTimer {
    public final MetricName a;
    public final o1 b;
    public final long c;
    public Long d;

    public C3007a(MetricName metricName, L0 l0, o1 o1Var) {
        metricName.getClass();
        l0.getClass();
        o1Var.getClass();
        this.a = metricName;
        this.b = o1Var;
        this.c = System.nanoTime();
    }

    @Override // io.adjoe.monitoring.AsyncTimer
    public final void cancel() {
        if (isFinished()) {
            return;
        }
        this.d = Long.valueOf(System.nanoTime());
    }

    @Override // io.adjoe.monitoring.AsyncTimer
    public final void finish(boolean z) {
        if (isFinished()) {
            return;
        }
        long jNanoTime = System.nanoTime();
        this.d = Long.valueOf(jNanoTime);
        long j = jNanoTime - this.c;
        MetricName metricName = this.a;
        metricName.getClass();
        this.b.invoke(new MetricRecord(IdGenerator.INSTANCE.generateRandomId(), metricName.getMetric(), j, z, TimeKt.now()));
    }

    @Override // io.adjoe.monitoring.AsyncTimer
    public final long getElapsedNanos() {
        Long l = this.d;
        return (l != null ? l.longValue() : System.nanoTime()) - this.c;
    }

    @Override // io.adjoe.monitoring.AsyncTimer
    public final boolean isFinished() {
        return this.d != null;
    }
}
