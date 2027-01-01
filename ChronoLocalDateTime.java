package j$.time.chrono;

import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.chrono.b;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public interface ChronoLocalDateTime<D extends b> extends Temporal, j$.time.temporal.l, Comparable<ChronoLocalDateTime<?>> {
    ChronoZonedDateTime H(ZoneId zoneId);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: R */
    default int compareTo(ChronoLocalDateTime chronoLocalDateTime) {
        int iCompareTo = n().compareTo(chronoLocalDateTime.n());
        return (iCompareTo == 0 && (iCompareTo = k().compareTo(chronoLocalDateTime.k())) == 0) ? ((a) g()).getId().compareTo(chronoLocalDateTime.g().getId()) : iCompareTo;
    }

    @Override // j$.time.temporal.Temporal
    ChronoLocalDateTime a(long j, j$.time.temporal.o oVar);

    @Override // j$.time.temporal.Temporal
    ChronoLocalDateTime b(long j, j$.time.temporal.q qVar);

    @Override // j$.time.temporal.Temporal
    default ChronoLocalDateTime c(long j, j$.time.temporal.q qVar) {
        return f.t(g(), super.c(j, qVar));
    }

    @Override // j$.time.temporal.TemporalAccessor
    default Object d(j$.time.f fVar) {
        if (fVar == j$.time.temporal.p.a || fVar == j$.time.temporal.p.e || fVar == j$.time.temporal.p.d) {
            return null;
        }
        if (fVar == j$.time.temporal.p.g) {
            return k();
        }
        if (fVar == j$.time.temporal.p.b) {
            return g();
        }
        return fVar == j$.time.temporal.p.c ? ChronoUnit.NANOS : fVar.l(this);
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: e */
    default ChronoLocalDateTime m(LocalDate localDate) {
        return f.t(g(), localDate.f(this));
    }

    @Override // j$.time.temporal.l
    default Temporal f(Temporal temporal) {
        return temporal.a(n().M(), j$.time.temporal.a.EPOCH_DAY).a(k().i0(), j$.time.temporal.a.NANO_OF_DAY);
    }

    default k g() {
        return n().g();
    }

    j$.time.l k();

    b n();

    default Instant toInstant(ZoneOffset zoneOffset) {
        return Instant.ofEpochSecond(y(zoneOffset), k().d);
    }

    default long y(ZoneOffset zoneOffset) {
        Objects.requireNonNull(zoneOffset, "offset");
        return ((n().M() * 86400) + ((long) k().j0())) - ((long) zoneOffset.b);
    }
}
