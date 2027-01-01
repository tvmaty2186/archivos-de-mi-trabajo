package defpackage;

import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class gd2 extends w2 implements ScheduledFuture {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ScheduledFuture f2850h;

    public gd2(fd2 fd2Var) {
        this.f2850h = fd2Var.a(new oz6(this, 21));
    }

    @Override // defpackage.w2
    public final void b() {
        ScheduledFuture scheduledFuture = this.f2850h;
        Object obj = this.a;
        scheduledFuture.cancel((obj instanceof q2) && ((q2) obj).a);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.f2850h.compareTo(delayed);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f2850h.getDelay(timeUnit);
    }
}
