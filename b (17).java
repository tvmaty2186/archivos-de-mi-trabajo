package j$.time.chrono;

import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public interface b extends Temporal, j$.time.temporal.l, Comparable {
    default boolean A() {
        return g().a0(j(j$.time.temporal.a.YEAR));
    }

    default long M() {
        return j(j$.time.temporal.a.EPOCH_DAY);
    }

    default ChronoLocalDateTime N(j$.time.l lVar) {
        return new f(this, lVar);
    }

    default l Q() {
        return g().E(h(j$.time.temporal.a.ERA));
    }

    b U(j$.time.temporal.n nVar);

    default int X() {
        return A() ? 366 : 365;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: Y */
    default int compareTo(b bVar) {
        int iCompare = Long.compare(M(), bVar.M());
        if (iCompare != 0) {
            return iCompare;
        }
        return ((a) g()).getId().compareTo(bVar.g().getId());
    }

    @Override // j$.time.temporal.Temporal
    b a(long j, j$.time.temporal.o oVar);

    @Override // j$.time.temporal.Temporal
    b b(long j, j$.time.temporal.q qVar);

    @Override // j$.time.temporal.Temporal
    default b c(long j, j$.time.temporal.q qVar) {
        return d.t(g(), super.c(j, qVar));
    }

    @Override // j$.time.temporal.TemporalAccessor
    default Object d(j$.time.f fVar) {
        if (fVar == j$.time.temporal.p.a || fVar == j$.time.temporal.p.e || fVar == j$.time.temporal.p.d || fVar == j$.time.temporal.p.g) {
            return null;
        }
        if (fVar == j$.time.temporal.p.b) {
            return g();
        }
        return fVar == j$.time.temporal.p.c ? ChronoUnit.DAYS : fVar.l(this);
    }

    boolean equals(Object obj);

    @Override // j$.time.temporal.l
    default Temporal f(Temporal temporal) {
        return temporal.a(M(), j$.time.temporal.a.EPOCH_DAY);
    }

    k g();

    int hashCode();

    @Override // j$.time.temporal.TemporalAccessor
    default boolean i(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) oVar).isDateBased();
        }
        return oVar != null && oVar.t(this);
    }

    b m(j$.time.temporal.l lVar);

    @Override // j$.time.temporal.Temporal
    long o(Temporal temporal, j$.time.temporal.q qVar);

    String toString();
}
