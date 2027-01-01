package j$.time.chrono;

import j$.time.Instant;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.chrono.b;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public interface ChronoZonedDateTime<D extends b> extends Temporal, Comparable<ChronoZonedDateTime<?>> {
    ChronoZonedDateTime G(ZoneId zoneId);

    ZoneId L();

    @Override // j$.time.temporal.Temporal
    ChronoZonedDateTime a(long j, j$.time.temporal.o oVar);

    @Override // j$.time.temporal.Temporal
    ChronoZonedDateTime b(long j, j$.time.temporal.q qVar);

    default long b0() {
        return ((n().M() * 86400) + ((long) k().j0())) - ((long) p().b);
    }

    @Override // j$.time.temporal.Temporal
    default ChronoZonedDateTime c(long j, j$.time.temporal.q qVar) {
        return j.t(g(), super.c(j, qVar));
    }

    @Override // j$.time.temporal.TemporalAccessor
    default Object d(j$.time.f fVar) {
        if (fVar == j$.time.temporal.p.e || fVar == j$.time.temporal.p.a) {
            return L();
        }
        if (fVar == j$.time.temporal.p.d) {
            return p();
        }
        if (fVar == j$.time.temporal.p.g) {
            return k();
        }
        if (fVar == j$.time.temporal.p.b) {
            return g();
        }
        return fVar == j$.time.temporal.p.c ? ChronoUnit.NANOS : fVar.l(this);
    }

    default k g() {
        return n().g();
    }

    @Override // j$.time.temporal.TemporalAccessor
    default int h(j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return super.h(oVar);
        }
        int i2 = h.a[((j$.time.temporal.a) oVar).ordinal()];
        if (i2 != 1) {
            return i2 != 2 ? z().h(oVar) : p().b;
        }
        throw new j$.time.temporal.r("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
    }

    @Override // j$.time.temporal.TemporalAccessor
    default long j(j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return oVar.S(this);
        }
        int i2 = h.a[((j$.time.temporal.a) oVar).ordinal()];
        if (i2 != 1) {
            return i2 != 2 ? z().j(oVar) : p().b;
        }
        return b0();
    }

    default j$.time.l k() {
        return z().k();
    }

    @Override // j$.time.temporal.TemporalAccessor
    default j$.time.temporal.s l(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            return (oVar == j$.time.temporal.a.INSTANT_SECONDS || oVar == j$.time.temporal.a.OFFSET_SECONDS) ? ((j$.time.temporal.a) oVar).b : z().l(oVar);
        }
        return oVar.D(this);
    }

    @Override // j$.time.temporal.Temporal
    default ChronoZonedDateTime m(j$.time.temporal.l lVar) {
        return j.t(g(), lVar.f(this));
    }

    default b n() {
        return z().n();
    }

    ZoneOffset p();

    ChronoZonedDateTime q(ZoneId zoneId);

    default Instant toInstant() {
        return Instant.ofEpochSecond(b0(), k().d);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    default int compareTo(ChronoZonedDateTime chronoZonedDateTime) {
        int iCompare = Long.compare(b0(), chronoZonedDateTime.b0());
        return (iCompare == 0 && (iCompare = k().d - chronoZonedDateTime.k().d) == 0 && (iCompare = z().compareTo(chronoZonedDateTime.z())) == 0 && (iCompare = L().getId().compareTo(chronoZonedDateTime.L().getId())) == 0) ? ((a) g()).getId().compareTo(chronoZonedDateTime.g().getId()) : iCompare;
    }

    ChronoLocalDateTime z();
}
