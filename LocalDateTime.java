package j$.time;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import j$.time.chrono.ChronoLocalDateTime;
import j$.time.chrono.ChronoZonedDateTime;
import j$.time.format.DateTimeFormatter;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public final class LocalDateTime implements Temporal, j$.time.temporal.l, ChronoLocalDateTime<LocalDate>, Serializable {
    public static final LocalDateTime c = K(LocalDate.d, l.e);
    public static final LocalDateTime d = K(LocalDate.e, l.f);
    private static final long serialVersionUID = 6207766400415563566L;
    public final LocalDate a;
    public final l b;

    public LocalDateTime(LocalDate localDate, l lVar) {
        this.a = localDate;
        this.b = lVar;
    }

    public static LocalDateTime D(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof LocalDateTime) {
            return (LocalDateTime) temporalAccessor;
        }
        if (temporalAccessor instanceof ZonedDateTime) {
            return ((ZonedDateTime) temporalAccessor).a;
        }
        if (temporalAccessor instanceof OffsetDateTime) {
            return ((OffsetDateTime) temporalAccessor).toLocalDateTime();
        }
        try {
            return new LocalDateTime(LocalDate.I(temporalAccessor), l.I(temporalAccessor));
        } catch (c e) {
            i.g("Unable to obtain LocalDateTime from TemporalAccessor: ", temporalAccessor, temporalAccessor.getClass().getName(), e);
            return null;
        }
    }

    public static LocalDateTime K(LocalDate localDate, l lVar) {
        Objects.requireNonNull(localDate, "date");
        Objects.requireNonNull(lVar, "time");
        return new LocalDateTime(localDate, lVar);
    }

    public static LocalDateTime S(long j, int i2, ZoneOffset zoneOffset) {
        Objects.requireNonNull(zoneOffset, "offset");
        long j2 = i2;
        j$.time.temporal.a.NANO_OF_SECOND.c0(j2);
        long j3 = j + ((long) zoneOffset.b);
        return new LocalDateTime(LocalDate.j0(Math.floorDiv(j3, 86400L)), l.Z((((long) ((int) Math.floorMod(j3, 86400L))) * C.NANOS_PER_SECOND) + j2));
    }

    public static LocalDateTime parse(CharSequence charSequence, DateTimeFormatter dateTimeFormatter) {
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        return (LocalDateTime) dateTimeFormatter.b(charSequence, new f(1));
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new u((byte) 5, this);
    }

    @Override // j$.time.chrono.ChronoLocalDateTime
    public final ChronoZonedDateTime H(ZoneId zoneId) {
        return ZonedDateTime.I(this, zoneId, null);
    }

    public final boolean I(ChronoLocalDateTime chronoLocalDateTime) {
        if (chronoLocalDateTime instanceof LocalDateTime) {
            return t((LocalDateTime) chronoLocalDateTime) < 0;
        }
        long jM = this.a.M();
        long jM2 = chronoLocalDateTime.n().M();
        if (jM >= jM2) {
            return jM == jM2 && this.b.i0() < chronoLocalDateTime.k().i0();
        }
        return true;
    }

    @Override // j$.time.chrono.ChronoLocalDateTime, java.lang.Comparable
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public final int compareTo(ChronoLocalDateTime chronoLocalDateTime) {
        return chronoLocalDateTime instanceof LocalDateTime ? t((LocalDateTime) chronoLocalDateTime) : super.compareTo(chronoLocalDateTime);
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public final LocalDateTime b(long j, j$.time.temporal.q qVar) {
        if (!(qVar instanceof ChronoUnit)) {
            return (LocalDateTime) qVar.t(this, j);
        }
        switch (j.a[((ChronoUnit) qVar).ordinal()]) {
            case 1:
                return d0(this.a, 0L, 0L, 0L, j);
            case 2:
                LocalDateTime localDateTimeF0 = f0(this.a.m0(j / 86400000000L), this.b);
                return localDateTimeF0.d0(localDateTimeF0.a, 0L, 0L, 0L, (j % 86400000000L) * 1000);
            case 3:
                LocalDateTime localDateTimeF1 = f0(this.a.m0(j / 86400000), this.b);
                return localDateTimeF1.d0(localDateTimeF1.a, 0L, 0L, 0L, (j % 86400000) * 1000000);
            case 4:
                return c0(j);
            case 5:
                return d0(this.a, 0L, j, 0L, 0L);
            case 6:
                return d0(this.a, j, 0L, 0L, 0L);
            case 7:
                LocalDateTime localDateTimeF2 = f0(this.a.m0(j / 256), this.b);
                return localDateTimeF2.d0(localDateTimeF2.a, (j % 256) * 12, 0L, 0L, 0L);
            default:
                return f0(this.a.b(j, qVar), this.b);
        }
    }

    @Override // j$.time.temporal.Temporal
    public final ChronoLocalDateTime c(long j, j$.time.temporal.q qVar) {
        long j2;
        if (j == Long.MIN_VALUE) {
            this = b(Long.MAX_VALUE, qVar);
            j2 = 1;
        } else {
            j2 = -j;
        }
        return this.b(j2, qVar);
    }

    public final LocalDateTime c0(long j) {
        return d0(this.a, 0L, 0L, j, 0L);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object d(f fVar) {
        return fVar == j$.time.temporal.p.f ? this.a : super.d(fVar);
    }

    public final LocalDateTime d0(LocalDate localDate, long j, long j2, long j3, long j4) {
        long j5 = j | j2 | j3 | j4;
        l lVar = this.b;
        if (j5 == 0) {
            return f0(localDate, lVar);
        }
        long j6 = j / 24;
        long j7 = ((j2 % 1440) * 60000000000L) + ((j3 % 86400) * C.NANOS_PER_SECOND) + (j4 % 86400000000000L);
        long jI0 = lVar.i0();
        long j8 = ((j % 24) * 3600000000000L) + j7 + jI0;
        long jFloorDiv = Math.floorDiv(j8, 86400000000000L) + j6 + (j2 / 1440) + (j3 / 86400) + (j4 / 86400000000000L);
        long jFloorMod = Math.floorMod(j8, 86400000000000L);
        return f0(localDate.m0(jFloorDiv), jFloorMod == jI0 ? this.b : l.Z(jFloorMod));
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: e */
    public final ChronoLocalDateTime m(LocalDate localDate) {
        return f0(localDate, this.b);
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public final LocalDateTime a(long j, j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return (LocalDateTime) oVar.Z(this, j);
        }
        boolean zD0 = ((j$.time.temporal.a) oVar).d0();
        LocalDate localDate = this.a;
        return zD0 ? f0(localDate, this.b.a(j, oVar)) : f0(localDate.a(j, oVar), this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocalDateTime) {
            LocalDateTime localDateTime = (LocalDateTime) obj;
            if (this.a.equals(localDateTime.a) && this.b.equals(localDateTime.b)) {
                return true;
            }
        }
        return false;
    }

    public final LocalDateTime f0(LocalDate localDate, l lVar) {
        return (this.a == localDate && this.b == lVar) ? this : new LocalDateTime(localDate, lVar);
    }

    public String format(DateTimeFormatter dateTimeFormatter) {
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        return dateTimeFormatter.a(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int h(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) oVar).d0() ? this.b.h(oVar) : this.a.h(oVar);
        }
        return super.h(oVar);
    }

    public final int hashCode() {
        return this.b.hashCode() ^ this.a.hashCode();
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean i(j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return oVar != null && oVar.t(this);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
        return aVar.isDateBased() || aVar.d0();
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) oVar).d0() ? this.b.j(oVar) : this.a.j(oVar);
        }
        return oVar.S(this);
    }

    @Override // j$.time.chrono.ChronoLocalDateTime
    public final l k() {
        return this.b;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.s l(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) oVar).d0() ? this.b.l(oVar) : this.a.l(oVar);
        }
        return oVar.D(this);
    }

    @Override // j$.time.chrono.ChronoLocalDateTime
    public final j$.time.chrono.b n() {
        return this.a;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00bf  */
    @Override // j$.time.temporal.Temporal
    public final long o(Temporal temporal, j$.time.temporal.q qVar) {
        long jMultiplyExact;
        long j;
        LocalDateTime localDateTimeD = D(temporal);
        if (!(qVar instanceof ChronoUnit)) {
            return qVar.between(this, localDateTimeD);
        }
        ChronoUnit chronoUnit = (ChronoUnit) qVar;
        if (chronoUnit.compareTo(ChronoUnit.DAYS) >= 0) {
            LocalDate localDateM0 = localDateTimeD.a;
            LocalDate localDate = this.a;
            boolean z = false;
            if (localDate != null) {
                localDateM0.getClass();
                if (localDateM0.t(localDate) > 0) {
                    z = true;
                }
            } else if (localDateM0.M() > localDate.M()) {
                z = true;
            }
            if (z && localDateTimeD.b.compareTo(this.b) < 0) {
                localDateM0 = localDateM0.m0(-1L);
            } else if (localDateM0.d0(this.a) && localDateTimeD.b.compareTo(this.b) > 0) {
                localDateM0 = localDateM0.m0(1L);
            }
            return this.a.o(localDateM0, qVar);
        }
        LocalDate localDate2 = this.a;
        LocalDate localDate3 = localDateTimeD.a;
        localDate2.getClass();
        long jM = localDate3.M() - localDate2.M();
        if (jM == 0) {
            return this.b.o(localDateTimeD.b, qVar);
        }
        long jI0 = localDateTimeD.b.i0() - this.b.i0();
        if (jM > 0) {
            jMultiplyExact = jM - 1;
            j = jI0 + 86400000000000L;
        } else {
            jMultiplyExact = jM + 1;
            j = jI0 - 86400000000000L;
        }
        switch (j.a[chronoUnit.ordinal()]) {
            case 1:
                jMultiplyExact = Math.multiplyExact(jMultiplyExact, 86400000000000L);
                break;
            case 2:
                jMultiplyExact = Math.multiplyExact(jMultiplyExact, 86400000000L);
                j /= 1000;
                break;
            case 3:
                jMultiplyExact = Math.multiplyExact(jMultiplyExact, 86400000L);
                j /= 1000000;
                break;
            case 4:
                jMultiplyExact = Math.multiplyExact(jMultiplyExact, 86400L);
                j /= C.NANOS_PER_SECOND;
                break;
            case 5:
                jMultiplyExact = Math.multiplyExact(jMultiplyExact, 1440L);
                j /= 60000000000L;
                break;
            case 6:
                jMultiplyExact = Math.multiplyExact(jMultiplyExact, 24L);
                j /= 3600000000000L;
                break;
            case 7:
                jMultiplyExact = Math.multiplyExact(jMultiplyExact, 2L);
                j /= 43200000000000L;
                break;
        }
        return Math.addExact(jMultiplyExact, j);
    }

    public final int t(LocalDateTime localDateTime) {
        int iT = this.a.t(localDateTime.a);
        return iT == 0 ? this.b.compareTo(localDateTime.b) : iT;
    }

    public final String toString() {
        return this.a.toString() + RequestConfiguration.MAX_AD_CONTENT_RATING_T + this.b.toString();
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: e */
    public final Temporal m(LocalDate localDate) {
        return f0(localDate, this.b);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal c(long j, j$.time.temporal.q qVar) {
        long j2;
        if (j == Long.MIN_VALUE) {
            this = b(Long.MAX_VALUE, qVar);
            j2 = 1;
        } else {
            j2 = -j;
        }
        return this.b(j2, qVar);
    }
}
