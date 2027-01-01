package defpackage;

import com.newleaf.app.android.victor.notification.BackToReportWorker;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class oo7 extends g87 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oo7(long j) {
        super(BackToReportWorker.class);
        TimeUnit timeUnit = TimeUnit.MINUTES;
        timeUnit.getClass();
        evb evbVar = (evb) this.c;
        long millis = timeUnit.toMillis(j);
        evbVar.getClass();
        if (millis < 900000) {
            vy5.c().getClass();
        }
        long j2 = millis < 900000 ? 900000L : millis;
        long j3 = millis < 900000 ? 900000L : millis;
        if (j2 < 900000) {
            vy5.c().getClass();
        }
        evbVar.f2720h = j2 >= 900000 ? j2 : 900000L;
        if (j3 < 300000) {
            vy5.c().getClass();
        }
        if (j3 > evbVar.f2720h) {
            vy5.c().getClass();
        }
        evbVar.f2721i = jg8.e(j3, 300000L, evbVar.f2720h);
    }

    @Override // defpackage.g87
    public final cvb d() {
        if (this.a && ((evb) this.c).j.d) {
            zg0.p("Cannot set backoff criteria on an idle mode job");
            return null;
        }
        evb evbVar = (evb) this.c;
        if (!evbVar.q) {
            return new po7((UUID) this.b, evbVar, (Set) this.d);
        }
        zg0.p("PeriodicWorkRequests cannot be expedited");
        return null;
    }

    @Override // defpackage.g87
    public final g87 g() {
        return this;
    }
}
