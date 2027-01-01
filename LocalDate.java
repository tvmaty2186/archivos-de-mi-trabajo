package j$.time;

import com.bytedance.sdk.openadsdk.api.reward.BackupConstant;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.adjoe.utils.widget.bottomsheet.AdjoeBottomSheetConstant;
import j$.time.chrono.ChronoLocalDateTime;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public final class LocalDate implements Temporal, j$.time.temporal.l, j$.time.chrono.b, Serializable {
    public static final LocalDate d = i0(-999999999, 1, 1);
    public static final LocalDate e = i0(999999999, 12, 31);
    private static final long serialVersionUID = 2942565459149668126L;
    public final int a;
    public final short b;
    public final short c;

    static {
        i0(1970, 1, 1);
    }

    public LocalDate(int i2, int i3, int i4) {
        this.a = i2;
        this.b = (short) i3;
        this.c = (short) i4;
    }

    public static LocalDate D(int i2, int i3, int i4) {
        int i5 = 28;
        if (i4 > 28) {
            if (i3 != 2) {
                i5 = (i3 == 4 || i3 == 6 || i3 == 9 || i3 == 11) ? 30 : 31;
            } else if (j$.time.chrono.r.c.a0(i2)) {
                i5 = 29;
            }
            if (i4 > i5) {
                if (i4 == 29) {
                    i.c("Invalid date 'February 29' as '", i2, "' is not a leap year");
                    return null;
                }
                throw new c("Invalid date '" + n.K(i3).name() + " " + i4 + "'");
            }
        }
        return new LocalDate(i2, i3, i4);
    }

    public static LocalDate I(TemporalAccessor temporalAccessor) {
        Objects.requireNonNull(temporalAccessor, "temporal");
        LocalDate localDate = (LocalDate) temporalAccessor.d(j$.time.temporal.p.f);
        if (localDate != null) {
            return localDate;
        }
        i.f("Unable to obtain LocalDate from TemporalAccessor: ", temporalAccessor, " of type ", temporalAccessor.getClass().getName());
        return null;
    }

    public static LocalDate h0(a aVar) {
        Instant instantOfEpochMilli = Instant.ofEpochMilli(System.currentTimeMillis());
        ZoneId zoneId = aVar.a;
        Objects.requireNonNull(instantOfEpochMilli, "instant");
        Objects.requireNonNull(zoneId, "zone");
        return j0(Math.floorDiv(instantOfEpochMilli.getEpochSecond() + ((long) zoneId.D().d(instantOfEpochMilli).b), 86400L));
    }

    public static LocalDate i0(int i2, int i3, int i4) {
        j$.time.temporal.a.YEAR.c0(i2);
        j$.time.temporal.a.MONTH_OF_YEAR.c0(i3);
        j$.time.temporal.a.DAY_OF_MONTH.c0(i4);
        return D(i2, i3, i4);
    }

    public static LocalDate j0(long j) {
        long j2;
        j$.time.temporal.a.EPOCH_DAY.c0(j);
        long j3 = 719468 + j;
        if (j3 < 0) {
            long j4 = ((j + 719469) / 146097) - 1;
            j2 = j4 * 400;
            j3 += (-j4) * 146097;
        } else {
            j2 = 0;
        }
        long j5 = ((j3 * 400) + 591) / 146097;
        long j6 = j3 - ((j5 / 400) + (((j5 / 4) + (j5 * 365)) - (j5 / 100)));
        if (j6 < 0) {
            j5--;
            j6 = j3 - ((j5 / 400) + (((j5 / 4) + (365 * j5)) - (j5 / 100)));
        }
        int i2 = (int) j6;
        int i3 = ((i2 * 5) + 2) / AdjoeBottomSheetConstant.WINDOW_BACKGROUND_ALPHA;
        int i4 = ((i3 + 2) % 12) + 1;
        int i5 = (i2 - (((i3 * 306) + 5) / 10)) + 1;
        long j7 = j5 + j2 + ((long) (i3 / 10));
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        return new LocalDate(aVar.b.a(j7, aVar), i4, i5);
    }

    public static LocalDate k0(int i2, int i3) {
        long j = i2;
        j$.time.temporal.a.YEAR.c0(j);
        j$.time.temporal.a.DAY_OF_YEAR.c0(i3);
        boolean zA0 = j$.time.chrono.r.c.a0(j);
        if (i3 == 366 && !zA0) {
            i.c("Invalid date 'DayOfYear 366' as '", i2, "' is not a leap year");
            return null;
        }
        n nVarK = n.K(((i3 - 1) / 31) + 1);
        if (i3 > (nVarK.D(zA0) + nVarK.t(zA0)) - 1) {
            nVarK = n.a[(nVarK.ordinal() + 13) % 12];
        }
        return new LocalDate(i2, nVarK.getValue(), (i3 - nVarK.t(zA0)) + 1);
    }

    public static LocalDate q0(int i2, int i3, int i4) {
        if (i3 == 2) {
            i4 = Math.min(i4, j$.time.chrono.r.c.a0((long) i2) ? 29 : 28);
        } else if (i3 == 4 || i3 == 6 || i3 == 9 || i3 == 11) {
            i4 = Math.min(i4, 30);
        }
        return new LocalDate(i2, i3, i4);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new u((byte) 3, this);
    }

    @Override // j$.time.chrono.b
    public final boolean A() {
        return j$.time.chrono.r.c.a0(this.a);
    }

    public final int K(j$.time.temporal.o oVar) {
        switch (h.a[((j$.time.temporal.a) oVar).ordinal()]) {
            case 1:
                return this.c;
            case 2:
                return Z();
            case 3:
                return ((this.c - 1) / 7) + 1;
            case 4:
                int i2 = this.a;
                return i2 >= 1 ? i2 : 1 - i2;
            case 5:
                return S().getValue();
            case 6:
                return ((this.c - 1) % 7) + 1;
            case 7:
                return ((Z() - 1) % 7) + 1;
            case 8:
                throw new j$.time.temporal.r("Invalid field 'EpochDay' for get() method, use getLong() instead");
            case 9:
                return ((Z() - 1) / 7) + 1;
            case 10:
                return this.b;
            case 11:
                throw new j$.time.temporal.r("Invalid field 'ProlepticMonth' for get() method, use getLong() instead");
            case 12:
                return this.a;
            case 13:
                return this.a >= 1 ? 1 : 0;
            default:
                throw new j$.time.temporal.r(d.a("Unsupported field: ", oVar));
        }
    }

    @Override // j$.time.chrono.b
    public final long M() {
        long j;
        long j2 = this.a;
        long j3 = this.b;
        long j4 = 365 * j2;
        if (j2 >= 0) {
            j = ((j2 + 399) / 400) + (((3 + j2) / 4) - ((99 + j2) / 100)) + j4;
        } else {
            j = j4 - ((j2 / (-400)) + ((j2 / (-4)) - (j2 / (-100))));
        }
        long j5 = (((367 * j3) - 362) / 12) + j + ((long) (this.c - 1));
        if (j3 > 2) {
            j5 = !A() ? j5 - 2 : j5 - 1;
        }
        return j5 - 719528;
    }

    @Override // j$.time.chrono.b
    public final ChronoLocalDateTime N(l lVar) {
        return LocalDateTime.K(this, lVar);
    }

    @Override // j$.time.chrono.b
    public final j$.time.chrono.l Q() {
        return this.a >= 1 ? j$.time.chrono.s.CE : j$.time.chrono.s.BCE;
    }

    public final e S() {
        return e.t(((int) Math.floorMod(M() + 3, 7L)) + 1);
    }

    @Override // j$.time.chrono.b
    public final j$.time.chrono.b U(j$.time.temporal.n nVar) {
        if (nVar != null) {
            t tVar = (t) nVar;
            return n0((((long) tVar.a) * 12) + ((long) tVar.b)).m0(tVar.c);
        }
        Objects.requireNonNull(nVar, "amountToAdd");
        return (LocalDate) ((t) nVar).t(this);
    }

    @Override // j$.time.chrono.b
    public final int X() {
        return A() ? 366 : 365;
    }

    @Override // j$.time.chrono.b, java.lang.Comparable
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public final int compareTo(j$.time.chrono.b bVar) {
        return bVar instanceof LocalDate ? t((LocalDate) bVar) : super.compareTo(bVar);
    }

    public final int Z() {
        return (n.K(this.b).t(A()) + this.c) - 1;
    }

    public LocalDateTime atStartOfDay() {
        return LocalDateTime.K(this, l.g);
    }

    public final long c0() {
        return ((((long) this.a) * 12) + ((long) this.b)) - 1;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object d(f fVar) {
        return fVar == j$.time.temporal.p.f ? this : super.d(fVar);
    }

    public final boolean d0(j$.time.chrono.b bVar) {
        if (bVar instanceof LocalDate) {
            return t((LocalDate) bVar) < 0;
        }
        return M() < bVar.M();
    }

    public final int e0() {
        short s = this.b;
        if (s != 2) {
            return (s == 4 || s == 6 || s == 9 || s == 11) ? 30 : 31;
        }
        return A() ? 29 : 28;
    }

    @Override // j$.time.chrono.b
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LocalDate) && t((LocalDate) obj) == 0;
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public final LocalDate c(long j, j$.time.temporal.q qVar) {
        long j2;
        if (j == Long.MIN_VALUE) {
            this = b(Long.MAX_VALUE, qVar);
            j2 = 1;
        } else {
            j2 = -j;
        }
        return this.b(j2, qVar);
    }

    @Override // j$.time.chrono.b
    public final j$.time.chrono.k g() {
        return j$.time.chrono.r.c;
    }

    public final long g0(LocalDate localDate) {
        return (((localDate.c0() * 32) + ((long) localDate.c)) - ((c0() * 32) + ((long) this.c))) / 32;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int h(j$.time.temporal.o oVar) {
        return oVar instanceof j$.time.temporal.a ? K(oVar) : super.h(oVar);
    }

    @Override // j$.time.chrono.b
    public final int hashCode() {
        int i2 = this.a;
        short s = this.b;
        return (i2 & BackupConstant.CLOSE_NOT_SHOW_CODE) ^ (((i2 << 11) + (s << 6)) + this.c);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return oVar.S(this);
        }
        if (oVar == j$.time.temporal.a.EPOCH_DAY) {
            return M();
        }
        return oVar == j$.time.temporal.a.PROLEPTIC_MONTH ? c0() : K(oVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.s l(j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return oVar.D(this);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
        if (!aVar.isDateBased()) {
            throw new j$.time.temporal.r(d.a("Unsupported field: ", oVar));
        }
        int i2 = h.a[aVar.ordinal()];
        if (i2 == 1) {
            return j$.time.temporal.s.f(1L, e0());
        }
        if (i2 == 2) {
            return j$.time.temporal.s.f(1L, X());
        }
        if (i2 == 3) {
            return j$.time.temporal.s.f(1L, (n.K(this.b) != n.FEBRUARY || A()) ? 5L : 4L);
        }
        if (i2 != 4) {
            return aVar.b;
        }
        return this.a <= 0 ? j$.time.temporal.s.f(1L, C.NANOS_PER_SECOND) : j$.time.temporal.s.f(1L, 999999999L);
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public final LocalDate b(long j, j$.time.temporal.q qVar) {
        if (!(qVar instanceof ChronoUnit)) {
            return (LocalDate) qVar.t(this, j);
        }
        switch (h.b[((ChronoUnit) qVar).ordinal()]) {
            case 1:
                return m0(j);
            case 2:
                return o0(j);
            case 3:
                return n0(j);
            case 4:
                return p0(j);
            case 5:
                return p0(Math.multiplyExact(j, 10L));
            case 6:
                return p0(Math.multiplyExact(j, 100L));
            case 7:
                return p0(Math.multiplyExact(j, 1000L));
            case 8:
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return a(Math.addExact(j(aVar), j), aVar);
            default:
                i.d("Unsupported unit: ", qVar);
                return null;
        }
    }

    public final LocalDate m0(long j) {
        if (j == 0) {
            return this;
        }
        long j2 = ((long) this.c) + j;
        if (j2 > 0) {
            if (j2 <= 28) {
                return new LocalDate(this.a, this.b, (int) j2);
            }
            if (j2 <= 59) {
                long jE0 = e0();
                if (j2 <= jE0) {
                    return new LocalDate(this.a, this.b, (int) j2);
                }
                short s = this.b;
                if (s < 12) {
                    return new LocalDate(this.a, s + 1, (int) (j2 - jE0));
                }
                j$.time.temporal.a.YEAR.c0(this.a + 1);
                return new LocalDate(this.a + 1, 1, (int) (j2 - jE0));
            }
        }
        return j0(Math.addExact(M(), j));
    }

    public final LocalDate n0(long j) {
        if (j == 0) {
            return this;
        }
        long j2 = (((long) this.a) * 12) + ((long) (this.b - 1)) + j;
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        return q0(aVar.b.a(Math.floorDiv(j2, 12L), aVar), ((int) Math.floorMod(j2, 12L)) + 1, this.c);
    }

    @Override // j$.time.temporal.Temporal
    public final long o(Temporal temporal, j$.time.temporal.q qVar) {
        LocalDate localDateI = I(temporal);
        if (!(qVar instanceof ChronoUnit)) {
            return qVar.between(this, localDateI);
        }
        switch (h.b[((ChronoUnit) qVar).ordinal()]) {
            case 1:
                return localDateI.M() - M();
            case 2:
                return (localDateI.M() - M()) / 7;
            case 3:
                return g0(localDateI);
            case 4:
                return g0(localDateI) / 12;
            case 5:
                return g0(localDateI) / 120;
            case 6:
                return g0(localDateI) / 1200;
            case 7:
                return g0(localDateI) / 12000;
            case 8:
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return localDateI.j(aVar) - j(aVar);
            default:
                i.d("Unsupported unit: ", qVar);
                return 0L;
        }
    }

    public final LocalDate o0(long j) {
        return m0(Math.multiplyExact(j, 7L));
    }

    public final LocalDate p0(long j) {
        if (j == 0) {
            return this;
        }
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        return q0(aVar.b.a(((long) this.a) + j, aVar), this.b, this.c);
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    public final LocalDate a(long j, j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return (LocalDate) oVar.Z(this, j);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
        aVar.c0(j);
        switch (h.a[aVar.ordinal()]) {
            case 1:
                int i2 = (int) j;
                if (this.c != i2) {
                    return i0(this.a, this.b, i2);
                }
                return this;
            case 2:
                int i3 = (int) j;
                if (Z() != i3) {
                    return k0(this.a, i3);
                }
                return this;
            case 3:
                return o0(j - j(j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH));
            case 4:
                if (this.a < 1) {
                    j = 1 - j;
                }
                return t0((int) j);
            case 5:
                return m0(j - ((long) S().getValue()));
            case 6:
                return m0(j - j(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH));
            case 7:
                return m0(j - j(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR));
            case 8:
                return j0(j);
            case 9:
                return o0(j - j(j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR));
            case 10:
                int i4 = (int) j;
                if (this.b != i4) {
                    j$.time.temporal.a.MONTH_OF_YEAR.c0(i4);
                    return q0(this.a, i4, this.c);
                }
                return this;
            case 11:
                return n0(j - c0());
            case 12:
                return t0((int) j);
            case 13:
                if (j(j$.time.temporal.a.ERA) != j) {
                    return t0(1 - this.a);
                }
                return this;
            default:
                throw new j$.time.temporal.r(d.a("Unsupported field: ", oVar));
        }
    }

    @Override // j$.time.chrono.b
    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final LocalDate m(j$.time.temporal.l lVar) {
        return lVar instanceof LocalDate ? (LocalDate) lVar : (LocalDate) lVar.f(this);
    }

    public final int t(LocalDate localDate) {
        int i2 = this.a - localDate.a;
        return (i2 == 0 && (i2 = this.b - localDate.b) == 0) ? this.c - localDate.c : i2;
    }

    public final LocalDate t0(int i2) {
        if (this.a == i2) {
            return this;
        }
        j$.time.temporal.a.YEAR.c0(i2);
        return q0(i2, this.b, this.c);
    }

    @Override // j$.time.chrono.b
    public final String toString() {
        int i2 = this.a;
        short s = this.b;
        short s2 = this.c;
        int iAbs = Math.abs(i2);
        StringBuilder sb = new StringBuilder(10);
        if (iAbs >= 1000) {
            if (i2 > 9999) {
                sb.append('+');
            }
            sb.append(i2);
        } else if (i2 < 0) {
            sb.append(i2 - 10000);
            sb.deleteCharAt(1);
        } else {
            sb.append(i2 + 10000);
            sb.deleteCharAt(0);
        }
        sb.append(s < 10 ? "-0" : "-");
        sb.append((int) s);
        sb.append(s2 < 10 ? "-0" : "-");
        sb.append((int) s2);
        return sb.toString();
    }
}
