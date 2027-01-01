package j$.time.temporal;

import j$.time.LocalDate;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public interface Temporal extends TemporalAccessor {
    Temporal a(long j, o oVar);

    Temporal b(long j, q qVar);

    default Temporal c(long j, q qVar) {
        long j2;
        if (j == Long.MIN_VALUE) {
            this = b(Long.MAX_VALUE, qVar);
            j2 = 1;
        } else {
            j2 = -j;
        }
        return this.b(j2, qVar);
    }

    /* JADX INFO: renamed from: e */
    default Temporal m(LocalDate localDate) {
        return localDate.f(this);
    }

    long o(Temporal temporal, q qVar);
}
