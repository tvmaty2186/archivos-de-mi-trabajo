package j$.time.chrono;

import j$.time.LocalDate;
import j$.time.temporal.Temporal;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public final class b0 extends d {
    private static final long serialVersionUID = 1300372329181994526L;
    public final transient LocalDate a;

    public b0(LocalDate localDate) {
        Objects.requireNonNull(localDate, "isoDate");
        this.a = localDate;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new d0((byte) 7, this);
    }

    @Override // j$.time.chrono.d
    public final b I(long j) {
        return d0(this.a.m0(j));
    }

    @Override // j$.time.chrono.d
    public final b K(long j) {
        return d0(this.a.n0(j));
    }

    @Override // j$.time.chrono.b
    public final long M() {
        return this.a.M();
    }

    @Override // j$.time.chrono.b
    public final ChronoLocalDateTime N(j$.time.l lVar) {
        return new f(this, lVar);
    }

    @Override // j$.time.chrono.b
    public final l Q() {
        return Z() >= 1 ? c0.ROC : c0.BEFORE_ROC;
    }

    @Override // j$.time.chrono.d
    public final b S(long j) {
        return d0(this.a.p0(j));
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b
    public final b U(j$.time.temporal.n nVar) {
        return (b0) super.U(nVar);
    }

    public final int Z() {
        return this.a.a - 1911;
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b, j$.time.temporal.Temporal
    public final b b(long j, j$.time.temporal.q qVar) {
        return (b0) super.b(j, qVar);
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b, j$.time.temporal.Temporal
    public final b c(long j, j$.time.temporal.q qVar) {
        return (b0) super.c(j, qVar);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0049  */
    /* JADX WARN: Code duplicated, block: B:18:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x005d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x006a  */
    /* JADX WARN: Code duplicated, block: B:24:0x007b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0088  */
    /* JADX WARN: Code duplicated, block: B:28:0x0091  */
    /* JADX WARN: Code duplicated, block: B:29:0x0094  */
    @Override // j$.time.chrono.d, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public final b0 a(long j, j$.time.temporal.o oVar) {
        int iA;
        int i2;
        int i3;
        if (!(oVar instanceof j$.time.temporal.a)) {
            return (b0) super.a(j, oVar);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
        if (j(aVar) == j) {
            return this;
        }
        int[] iArr = a0.a;
        int i4 = iArr[aVar.ordinal()];
        if (i4 == 4) {
            iA = z.c.B(aVar).a(j, aVar);
            i2 = iArr[aVar.ordinal()];
            if (i2 != 4) {
                LocalDate localDate = this.a;
                if (Z() >= 1) {
                    i3 = iA + 1911;
                } else {
                    i3 = 1912 - iA;
                }
                return d0(localDate.t0(i3));
            }
            if (i2 != 6) {
                return d0(this.a.t0(iA + 1911));
            }
            if (i2 == 7) {
                return d0(this.a.t0(1912 - Z()));
            }
        } else {
            if (i4 == 5) {
                z.c.B(aVar).b(j, aVar);
                long jZ = ((long) Z()) * 12;
                LocalDate localDate2 = this.a;
                return d0(localDate2.n0(j - ((jZ + ((long) localDate2.b)) - 1)));
            }
            if (i4 == 6 || i4 == 7) {
                iA = z.c.B(aVar).a(j, aVar);
                i2 = iArr[aVar.ordinal()];
                if (i2 != 4) {
                    LocalDate localDate3 = this.a;
                    if (Z() >= 1) {
                        i3 = iA + 1911;
                    } else {
                        i3 = 1912 - iA;
                    }
                    return d0(localDate3.t0(i3));
                }
                if (i2 != 6) {
                    return d0(this.a.t0(iA + 1911));
                }
                if (i2 == 7) {
                    return d0(this.a.t0(1912 - Z()));
                }
            }
        }
        return d0(this.a.a(j, oVar));
    }

    public final b0 d0(LocalDate localDate) {
        return localDate.equals(this.a) ? this : new b0(localDate);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: e */
    public final Temporal m(LocalDate localDate) {
        return (b0) super.m(localDate);
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b0) {
            return this.a.equals(((b0) obj).a);
        }
        return false;
    }

    @Override // j$.time.chrono.b
    public final k g() {
        return z.c;
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b
    public final int hashCode() {
        z.c.getClass();
        return this.a.hashCode() ^ (-1990173233);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return oVar.S(this);
        }
        int i2 = a0.a[((j$.time.temporal.a) oVar).ordinal()];
        if (i2 == 4) {
            int iZ = Z();
            if (iZ < 1) {
                iZ = 1 - iZ;
            }
            return iZ;
        }
        if (i2 == 5) {
            return ((((long) Z()) * 12) + ((long) this.a.b)) - 1;
        }
        if (i2 == 6) {
            return Z();
        }
        if (i2 != 7) {
            return this.a.j(oVar);
        }
        return Z() < 1 ? 0 : 1;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.s l(j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return oVar.D(this);
        }
        if (!i(oVar)) {
            throw new j$.time.temporal.r(j$.time.d.a("Unsupported field: ", oVar));
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
        int i2 = a0.a[aVar.ordinal()];
        if (i2 == 1 || i2 == 2 || i2 == 3) {
            return this.a.l(oVar);
        }
        if (i2 != 4) {
            return z.c.B(aVar);
        }
        j$.time.temporal.s sVar = j$.time.temporal.a.YEAR.b;
        return j$.time.temporal.s.f(1L, Z() <= 0 ? (-sVar.a) + 1912 : sVar.d - 1911);
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b
    public final b m(j$.time.temporal.l lVar) {
        return (b0) super.m(lVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.Temporal
    public final Temporal b(long j, j$.time.temporal.q qVar) {
        return (b0) super.b(j, qVar);
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b, j$.time.temporal.Temporal
    public final Temporal c(long j, j$.time.temporal.q qVar) {
        return (b0) super.c(j, qVar);
    }
}
