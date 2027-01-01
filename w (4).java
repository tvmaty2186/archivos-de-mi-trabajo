package j$.time.chrono;

import j$.time.LocalDate;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public final class w extends d {
    public static final LocalDate d = LocalDate.i0(1873, 1, 1);
    private static final long serialVersionUID = -305327627230580483L;
    public final transient LocalDate a;
    public final transient x b;
    public final transient int c;

    public w(LocalDate localDate) {
        if (localDate.d0(d)) {
            j$.time.i.a("JapaneseDate before Meiji 6 is not supported");
            throw null;
        }
        x xVarR = x.r(localDate);
        this.b = xVarR;
        this.c = (localDate.a - xVarR.b.a) + 1;
        this.a = localDate;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new d0((byte) 4, this);
    }

    @Override // j$.time.chrono.d
    public final b I(long j) {
        return e0(this.a.m0(j));
    }

    @Override // j$.time.chrono.d
    public final b K(long j) {
        return e0(this.a.n0(j));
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
        return this.b;
    }

    @Override // j$.time.chrono.d
    public final b S(long j) {
        return e0(this.a.p0(j));
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b
    public final b U(j$.time.temporal.n nVar) {
        return (w) super.U(nVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // j$.time.chrono.b
    public final int X() {
        int iX;
        x xVarS = this.b.s();
        if (xVarS != null) {
            LocalDate localDate = xVarS.b;
            if (localDate.a == this.a.a) {
                iX = localDate.Z() - 1;
            } else {
                iX = this.a.X();
            }
        } else {
            iX = this.a.X();
        }
        return this.c == 1 ? iX - (this.b.b.Z() - 1) : iX;
    }

    public final w Z(long j, ChronoUnit chronoUnit) {
        return (w) super.b(j, (j$.time.temporal.q) chronoUnit);
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b, j$.time.temporal.Temporal
    public final b b(long j, j$.time.temporal.q qVar) {
        return (w) super.b(j, qVar);
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b, j$.time.temporal.Temporal
    public final b c(long j, j$.time.temporal.q qVar) {
        return (w) super.c(j, qVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public final w a(long j, j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return (w) super.a(j, oVar);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
        if (j(aVar) == j) {
            return this;
        }
        int[] iArr = v.a;
        int i2 = iArr[aVar.ordinal()];
        if (i2 == 3 || i2 == 8 || i2 == 9) {
            u uVar = u.c;
            int iA = uVar.B(aVar).a(j, aVar);
            int i3 = iArr[aVar.ordinal()];
            if (i3 == 3) {
                return e0(this.a.t0(uVar.F(this.b, iA)));
            }
            if (i3 == 8) {
                return e0(this.a.t0(uVar.F(x.t(iA), this.c)));
            }
            if (i3 == 9) {
                return e0(this.a.t0(iA));
            }
        }
        return e0(this.a.a(j, oVar));
    }

    public final w d0(j$.time.f fVar) {
        return (w) super.m(fVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: e */
    public final Temporal m(LocalDate localDate) {
        return (w) super.m(localDate);
    }

    public final w e0(LocalDate localDate) {
        return localDate.equals(this.a) ? this : new w(localDate);
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof w) {
            return this.a.equals(((w) obj).a);
        }
        return false;
    }

    @Override // j$.time.chrono.b
    public final k g() {
        return u.c;
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b
    public final int hashCode() {
        u.c.getClass();
        return this.a.hashCode() ^ (-688086063);
    }

    @Override // j$.time.chrono.b, j$.time.temporal.TemporalAccessor
    public final boolean i(j$.time.temporal.o oVar) {
        if (oVar == j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH || oVar == j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR || oVar == j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH || oVar == j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR) {
            return false;
        }
        if (oVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) oVar).isDateBased();
        }
        return oVar != null && oVar.t(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return oVar.S(this);
        }
        switch (v.a[((j$.time.temporal.a) oVar).ordinal()]) {
            case 2:
                int i2 = this.c;
                LocalDate localDate = this.a;
                return i2 == 1 ? (localDate.Z() - this.b.b.Z()) + 1 : localDate.Z();
            case 3:
                return this.c;
            case 4:
            case 5:
            case 6:
            case 7:
                throw new j$.time.temporal.r(j$.time.d.a("Unsupported field: ", oVar));
            case 8:
                return this.b.a;
            default:
                return this.a.j(oVar);
        }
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
        int i2 = v.a[aVar.ordinal()];
        if (i2 == 1) {
            return j$.time.temporal.s.f(1L, this.a.e0());
        }
        if (i2 == 2) {
            return j$.time.temporal.s.f(1L, X());
        }
        if (i2 != 3) {
            return u.c.B(aVar);
        }
        x xVar = this.b;
        int i3 = xVar.b.a;
        x xVarS = xVar.s();
        return xVarS != null ? j$.time.temporal.s.f(1L, (xVarS.b.a - i3) + 1) : j$.time.temporal.s.f(1L, 999999999 - i3);
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b
    public final b m(j$.time.temporal.l lVar) {
        return (w) super.m(lVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.Temporal
    public final Temporal b(long j, j$.time.temporal.q qVar) {
        return (w) super.b(j, qVar);
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b, j$.time.temporal.Temporal
    public final Temporal c(long j, j$.time.temporal.q qVar) {
        return (w) super.c(j, qVar);
    }

    public w(x xVar, int i2, LocalDate localDate) {
        if (!localDate.d0(d)) {
            this.b = xVar;
            this.c = i2;
            this.a = localDate;
            return;
        }
        j$.time.i.a("JapaneseDate before Meiji 6 is not supported");
        throw null;
    }
}
