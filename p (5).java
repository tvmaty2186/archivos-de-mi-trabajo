package j$.time.chrono;

import com.bytedance.sdk.openadsdk.api.reward.BackupConstant;
import j$.time.LocalDate;
import j$.time.temporal.Temporal;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public final class p extends d {
    private static final long serialVersionUID = -5207853542612002020L;
    public final transient n a;
    public final transient int b;
    public final transient int c;
    public final transient int d;

    public p(n nVar, long j) {
        int i2 = (int) j;
        nVar.c0();
        if (i2 < nVar.e || i2 >= nVar.f) {
            j$.time.i.a("Hijrah date out of range");
            throw null;
        }
        int iBinarySearch = Arrays.binarySearch(nVar.d, i2);
        iBinarySearch = iBinarySearch < 0 ? (-iBinarySearch) - 2 : iBinarySearch;
        int[] iArr = {nVar.e0(iBinarySearch), ((nVar.g + iBinarySearch) % 12) + 1, (i2 - nVar.d[iBinarySearch]) + 1};
        this.a = nVar;
        this.b = iArr[0];
        this.c = iArr[1];
        this.d = iArr[2];
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new d0((byte) 6, this);
    }

    @Override // j$.time.chrono.b
    public final boolean A() {
        return this.a.a0(this.b);
    }

    @Override // j$.time.chrono.b
    public final long M() {
        return this.a.f0(this.b, this.c, this.d);
    }

    @Override // j$.time.chrono.b
    public final ChronoLocalDateTime N(j$.time.l lVar) {
        return new f(this, lVar);
    }

    @Override // j$.time.chrono.b
    public final l Q() {
        return q.AH;
    }

    @Override // j$.time.chrono.d
    public final b S(long j) {
        return j == 0 ? this : e0(Math.addExact(this.b, (int) j), this.c, this.d);
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b
    public final b U(j$.time.temporal.n nVar) {
        return (p) super.U(nVar);
    }

    @Override // j$.time.chrono.b
    public final int X() {
        return this.a.i0(this.b, 12);
    }

    public final int Z() {
        return this.a.i0(this.b, this.c - 1) + this.d;
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b, j$.time.temporal.Temporal
    public final b b(long j, j$.time.temporal.q qVar) {
        return (p) super.b(j, qVar);
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b, j$.time.temporal.Temporal
    public final b c(long j, j$.time.temporal.q qVar) {
        return (p) super.c(j, qVar);
    }

    @Override // j$.time.chrono.d
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public final p I(long j) {
        return new p(this.a, M() + j);
    }

    @Override // j$.time.chrono.d
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public final p K(long j) {
        if (j == 0) {
            return this;
        }
        long j2 = (((long) this.b) * 12) + ((long) (this.c - 1)) + j;
        n nVar = this.a;
        long jFloorDiv = Math.floorDiv(j2, 12L);
        if (jFloorDiv >= nVar.e0(0) && jFloorDiv <= nVar.e0(nVar.d.length - 1) - 1) {
            return e0((int) jFloorDiv, ((int) Math.floorMod(j2, 12L)) + 1, this.d);
        }
        throw new j$.time.c("Invalid Hijrah year: " + jFloorDiv);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: e */
    public final Temporal m(LocalDate localDate) {
        return (p) super.m(localDate);
    }

    public final p e0(int i2, int i3, int i4) {
        int iG0 = this.a.g0(i2, i3);
        if (i4 > iG0) {
            i4 = iG0;
        }
        return new p(this.a, i2, i3, i4);
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (this.b == pVar.b && this.c == pVar.c && this.d == pVar.d && this.a.equals(pVar.a)) {
                return true;
            }
        }
        return false;
    }

    @Override // j$.time.chrono.d, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public final p a(long j, j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return (p) super.a(j, oVar);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
        this.a.B(aVar).b(j, aVar);
        int i2 = (int) j;
        switch (o.a[aVar.ordinal()]) {
            case 1:
                return e0(this.b, this.c, i2);
            case 2:
                return I(Math.min(i2, X()) - Z());
            case 3:
                return I((j - j(j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH)) * 7);
            case 4:
                return I(j - ((long) (((int) Math.floorMod(M() + 3, 7L)) + 1)));
            case 5:
                return I(j - j(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH));
            case 6:
                return I(j - j(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR));
            case 7:
                return new p(this.a, j);
            case 8:
                return I((j - j(j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR)) * 7);
            case 9:
                return e0(this.b, i2, this.d);
            case 10:
                return K(j - (((((long) this.b) * 12) + ((long) this.c)) - 1));
            case 11:
                if (this.b < 1) {
                    i2 = 1 - i2;
                }
                return e0(i2, this.c, this.d);
            case 12:
                return e0(i2, this.c, this.d);
            case 13:
                return e0(1 - this.b, this.c, this.d);
            default:
                throw new j$.time.temporal.r(j$.time.d.a("Unsupported field: ", oVar));
        }
    }

    @Override // j$.time.chrono.b
    public final k g() {
        return this.a;
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b
    public final int hashCode() {
        int i2 = this.b;
        int i3 = this.c;
        int i4 = this.d;
        this.a.getClass();
        return ((i2 & BackupConstant.CLOSE_NOT_SHOW_CODE) ^ 2100100019) ^ (((i2 << 11) + (i3 << 6)) + i4);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.o oVar) {
        int iZ;
        int iFloorMod;
        if (!(oVar instanceof j$.time.temporal.a)) {
            return oVar.S(this);
        }
        switch (o.a[((j$.time.temporal.a) oVar).ordinal()]) {
            case 1:
                iZ = this.d;
                return iZ;
            case 2:
                iZ = Z();
                return iZ;
            case 3:
                iFloorMod = (this.d - 1) / 7;
                iZ = iFloorMod + 1;
                return iZ;
            case 4:
                iFloorMod = (int) Math.floorMod(M() + 3, 7L);
                iZ = iFloorMod + 1;
                return iZ;
            case 5:
                iFloorMod = (this.d - 1) % 7;
                iZ = iFloorMod + 1;
                return iZ;
            case 6:
                iFloorMod = (Z() - 1) % 7;
                iZ = iFloorMod + 1;
                return iZ;
            case 7:
                return M();
            case 8:
                iFloorMod = (Z() - 1) / 7;
                iZ = iFloorMod + 1;
                return iZ;
            case 9:
                iZ = this.c;
                return iZ;
            case 10:
                return ((((long) this.b) * 12) + ((long) this.c)) - 1;
            case 11:
                iZ = this.b;
                return iZ;
            case 12:
                iZ = this.b;
                return iZ;
            case 13:
                return this.b <= 1 ? 0 : 1;
            default:
                throw new j$.time.temporal.r(j$.time.d.a("Unsupported field: ", oVar));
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
        int i2 = o.a[aVar.ordinal()];
        if (i2 == 1) {
            return j$.time.temporal.s.f(1L, this.a.g0(this.b, this.c));
        }
        if (i2 != 2) {
            return i2 != 3 ? this.a.B(aVar) : j$.time.temporal.s.f(1L, 5L);
        }
        return j$.time.temporal.s.f(1L, X());
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b
    public final b m(j$.time.temporal.l lVar) {
        return (p) super.m(lVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.Temporal
    public final Temporal b(long j, j$.time.temporal.q qVar) {
        return (p) super.b(j, qVar);
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b, j$.time.temporal.Temporal
    public final Temporal c(long j, j$.time.temporal.q qVar) {
        return (p) super.c(j, qVar);
    }

    public p(n nVar, int i2, int i3, int i4) {
        nVar.f0(i2, i3, i4);
        this.a = nVar;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }
}
