package j$.time.chrono;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public final class f implements ChronoLocalDateTime, Temporal, j$.time.temporal.l, Serializable {
    private static final long serialVersionUID = 4556003607393004514L;
    public final transient b a;
    public final transient j$.time.l b;

    public f(b bVar, j$.time.l lVar) {
        Objects.requireNonNull(lVar, "time");
        this.a = bVar;
        this.b = lVar;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public static f t(k kVar, Temporal temporal) {
        f fVar = (f) temporal;
        if (kVar.equals(fVar.g())) {
            return fVar;
        }
        j$.time.i.e("Chronology mismatch, required: ", kVar.getId(), fVar.g().getId());
        return null;
    }

    private Object writeReplace() {
        return new d0((byte) 2, this);
    }

    @Override // j$.time.chrono.ChronoLocalDateTime, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public final f b(long j, j$.time.temporal.q qVar) {
        if (!(qVar instanceof ChronoUnit)) {
            return t(this.a.g(), qVar.t(this, j));
        }
        switch (e.a[((ChronoUnit) qVar).ordinal()]) {
            case 1:
                return I(this.a, 0L, 0L, 0L, j);
            case 2:
                f fVarS = S(this.a.b(j / 86400000000L, (j$.time.temporal.q) ChronoUnit.DAYS), this.b);
                return fVarS.I(fVarS.a, 0L, 0L, 0L, (j % 86400000000L) * 1000);
            case 3:
                f fVarS2 = S(this.a.b(j / 86400000, (j$.time.temporal.q) ChronoUnit.DAYS), this.b);
                return fVarS2.I(fVarS2.a, 0L, 0L, 0L, (j % 86400000) * 1000000);
            case 4:
                return I(this.a, 0L, 0L, j, 0L);
            case 5:
                return I(this.a, 0L, j, 0L, 0L);
            case 6:
                return I(this.a, j, 0L, 0L, 0L);
            case 7:
                f fVarS3 = S(this.a.b(j / 256, (j$.time.temporal.q) ChronoUnit.DAYS), this.b);
                return fVarS3.I(fVarS3.a, (j % 256) * 12, 0L, 0L, 0L);
            default:
                return S(this.a.b(j, qVar), this.b);
        }
    }

    @Override // j$.time.chrono.ChronoLocalDateTime
    public final ChronoZonedDateTime H(ZoneId zoneId) {
        return j.D(zoneId, null, this);
    }

    public final f I(b bVar, long j, long j2, long j3, long j4) {
        long j5 = j | j2 | j3 | j4;
        j$.time.l lVar = this.b;
        if (j5 == 0) {
            return S(bVar, lVar);
        }
        long j6 = j / 24;
        long j7 = ((j2 % 1440) * 60000000000L) + ((j3 % 86400) * C.NANOS_PER_SECOND) + (j4 % 86400000000000L);
        long jI0 = lVar.i0();
        long j8 = ((j % 24) * 3600000000000L) + j7 + jI0;
        long jFloorDiv = Math.floorDiv(j8, 86400000000000L) + j6 + (j2 / 1440) + (j3 / 86400) + (j4 / 86400000000000L);
        long jFloorMod = Math.floorMod(j8, 86400000000000L);
        return S(bVar.b(jFloorDiv, (j$.time.temporal.q) ChronoUnit.DAYS), jFloorMod == jI0 ? this.b : j$.time.l.Z(jFloorMod));
    }

    @Override // j$.time.chrono.ChronoLocalDateTime, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public final f a(long j, j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return t(this.a.g(), oVar.Z(this, j));
        }
        boolean zD0 = ((j$.time.temporal.a) oVar).d0();
        b bVar = this.a;
        return zD0 ? S(bVar, this.b.a(j, oVar)) : S(bVar.a(j, oVar), this.b);
    }

    public final f S(Temporal temporal, j$.time.l lVar) {
        b bVar = this.a;
        return (bVar == temporal && this.b == lVar) ? this : new f(d.t(bVar.g(), temporal), lVar);
    }

    @Override // j$.time.chrono.ChronoLocalDateTime, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: e */
    public final ChronoLocalDateTime m(LocalDate localDate) {
        return S(localDate, this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ChronoLocalDateTime) && compareTo((ChronoLocalDateTime) obj) == 0;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int h(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) oVar).d0() ? this.b.h(oVar) : this.a.h(oVar);
        }
        return l(oVar).a(j(oVar), oVar);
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
    public final j$.time.l k() {
        return this.b;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.s l(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            return (((j$.time.temporal.a) oVar).d0() ? this.b : this.a).l(oVar);
        }
        return oVar.D(this);
    }

    @Override // j$.time.chrono.ChronoLocalDateTime
    public final b n() {
        return this.a;
    }

    @Override // j$.time.temporal.Temporal
    public final long o(Temporal temporal, j$.time.temporal.q qVar) {
        Objects.requireNonNull(temporal, "endExclusive");
        ChronoLocalDateTime chronoLocalDateTimeP = g().P(temporal);
        if (!(qVar instanceof ChronoUnit)) {
            Objects.requireNonNull(qVar, "unit");
            return qVar.between(this, chronoLocalDateTimeP);
        }
        ChronoUnit chronoUnit = (ChronoUnit) qVar;
        ChronoUnit chronoUnit2 = ChronoUnit.DAYS;
        if (chronoUnit.compareTo(chronoUnit2) >= 0) {
            b bVarN = chronoLocalDateTimeP.n();
            if (chronoLocalDateTimeP.k().compareTo(this.b) < 0) {
                bVarN = bVarN.c(1L, (j$.time.temporal.q) chronoUnit2);
            }
            return this.a.o(bVarN, qVar);
        }
        j$.time.temporal.a aVar = j$.time.temporal.a.EPOCH_DAY;
        long j = chronoLocalDateTimeP.j(aVar) - this.a.j(aVar);
        switch (e.a[chronoUnit.ordinal()]) {
            case 1:
                j = Math.multiplyExact(j, 86400000000000L);
                break;
            case 2:
                j = Math.multiplyExact(j, 86400000000L);
                break;
            case 3:
                j = Math.multiplyExact(j, 86400000L);
                break;
            case 4:
                j = Math.multiplyExact(j, 86400L);
                break;
            case 5:
                j = Math.multiplyExact(j, 1440L);
                break;
            case 6:
                j = Math.multiplyExact(j, 24L);
                break;
            case 7:
                j = Math.multiplyExact(j, 2L);
                break;
        }
        return Math.addExact(j, this.b.o(chronoLocalDateTimeP.k(), qVar));
    }

    public final String toString() {
        return this.a.toString() + RequestConfiguration.MAX_AD_CONTENT_RATING_T + this.b.toString();
    }

    @Override // j$.time.chrono.ChronoLocalDateTime, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: e */
    public final Temporal m(LocalDate localDate) {
        return S(localDate, this.b);
    }
}
