package j$.time.chrono;

import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public final class u extends a implements Serializable {
    public static final u c = new u();
    private static final long serialVersionUID = 459996390165777884L;

    private u() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.chrono.k
    public final j$.time.temporal.s B(j$.time.temporal.a aVar) {
        switch (t.a[aVar.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                j$.time.i.d("Unsupported field: ", aVar);
                return null;
            case 5:
                x[] xVarArr = x.e;
                int i2 = xVarArr[xVarArr.length - 1].b.a;
                int iMin = 1000000000 - xVarArr[xVarArr.length - 1].b.a;
                int i3 = xVarArr[0].b.a;
                int i4 = 1;
                while (true) {
                    x[] xVarArr2 = x.e;
                    if (i4 >= xVarArr2.length) {
                        return j$.time.temporal.s.g(1L, iMin, 999999999 - i2);
                    }
                    x xVar = xVarArr2[i4];
                    iMin = Math.min(iMin, (xVar.b.a - i3) + 1);
                    i3 = xVar.b.a;
                    i4++;
                }
                break;
            case 6:
                x xVar2 = x.d;
                long j = j$.time.temporal.a.DAY_OF_YEAR.b.c;
                long jMin = j;
                for (x xVar3 : x.e) {
                    long jMin2 = Math.min(jMin, (xVar3.b.X() - xVar3.b.Z()) + 1);
                    jMin = xVar3.s() != null ? Math.min(jMin2, xVar3.s().b.Z() - 1) : jMin2;
                }
                return j$.time.temporal.s.g(1L, jMin, j$.time.temporal.a.DAY_OF_YEAR.b.d);
            case 7:
                return j$.time.temporal.s.f(w.d.a, 999999999L);
            case 8:
                long j2 = x.d.a;
                x[] xVarArr3 = x.e;
                return j$.time.temporal.s.f(j2, xVarArr3[xVarArr3.length - 1].a);
            default:
                return aVar.b;
        }
    }

    @Override // j$.time.chrono.k
    public final List C() {
        x[] xVarArr = x.e;
        return j$.time.b.c((x[]) Arrays.copyOf(xVarArr, xVarArr.length));
    }

    @Override // j$.time.chrono.k
    public final l E(int i2) {
        return x.t(i2);
    }

    @Override // j$.time.chrono.k
    public final int F(l lVar, int i2) {
        if (!(lVar instanceof x)) {
            throw new ClassCastException("Era must be JapaneseEra");
        }
        int i3 = ((x) lVar).b.a;
        int i4 = (i3 + i2) - 1;
        if (i2 == 1 || (i4 >= -999999999 && i4 <= 999999999 && i4 >= i3 && lVar == x.r(LocalDate.i0(i4, 1, 1)))) {
            return i4;
        }
        j$.time.i.a("Invalid yearOfEra value");
        return 0;
    }

    @Override // j$.time.chrono.k
    public final b J(TemporalAccessor temporalAccessor) {
        return temporalAccessor instanceof w ? (w) temporalAccessor : new w(LocalDate.I(temporalAccessor));
    }

    @Override // j$.time.chrono.k
    public final b O() {
        return new w(LocalDate.I(LocalDate.h0(new j$.time.a(ZoneId.systemDefault()))));
    }

    @Override // j$.time.chrono.k
    public final b T(int i2, int i3, int i4) {
        return new w(LocalDate.i0(i2, i3, i4));
    }

    @Override // j$.time.chrono.a, j$.time.chrono.k
    public final b V(Map map, j$.time.format.e0 e0Var) {
        return (w) super.V(map, e0Var);
    }

    @Override // j$.time.chrono.k
    public final ChronoZonedDateTime W(Instant instant, ZoneId zoneId) {
        return j.I(this, instant, zoneId);
    }

    @Override // j$.time.chrono.a
    public final b Z(Map map, j$.time.format.e0 e0Var) {
        w wVarD0;
        j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
        Long l = (Long) map.get(aVar);
        x xVarT = l != null ? x.t(B(aVar).a(l.longValue(), aVar)) : null;
        j$.time.temporal.a aVar2 = j$.time.temporal.a.YEAR_OF_ERA;
        Long l2 = (Long) map.get(aVar2);
        int iA = l2 != null ? B(aVar2).a(l2.longValue(), aVar2) : 0;
        if (xVarT == null && l2 != null && !map.containsKey(j$.time.temporal.a.YEAR) && e0Var != j$.time.format.e0.STRICT) {
            x[] xVarArr = x.e;
            xVarT = ((x[]) Arrays.copyOf(xVarArr, xVarArr.length))[((x[]) Arrays.copyOf(xVarArr, xVarArr.length)).length - 1];
        }
        if (l2 != null && xVarT != null) {
            j$.time.temporal.a aVar3 = j$.time.temporal.a.MONTH_OF_YEAR;
            if (map.containsKey(aVar3)) {
                j$.time.temporal.a aVar4 = j$.time.temporal.a.DAY_OF_MONTH;
                if (map.containsKey(aVar4)) {
                    map.remove(aVar);
                    map.remove(aVar2);
                    if (e0Var == j$.time.format.e0.LENIENT) {
                        return new w(LocalDate.i0((xVarT.b.a + iA) - 1, 1, 1)).Z(Math.subtractExact(((Long) map.remove(aVar3)).longValue(), 1L), ChronoUnit.MONTHS).Z(Math.subtractExact(((Long) map.remove(aVar4)).longValue(), 1L), ChronoUnit.DAYS);
                    }
                    int iA2 = B(aVar3).a(((Long) map.remove(aVar3)).longValue(), aVar3);
                    int iA3 = B(aVar4).a(((Long) map.remove(aVar4)).longValue(), aVar4);
                    if (e0Var != j$.time.format.e0.SMART) {
                        LocalDate localDate = w.d;
                        LocalDate localDateI0 = LocalDate.i0((xVarT.b.a + iA) - 1, iA2, iA3);
                        if (!localDateI0.d0(xVarT.b) && xVarT == x.r(localDateI0)) {
                            return new w(xVarT, iA, localDateI0);
                        }
                        j$.time.i.a("year, month, and day not valid for Era");
                        return null;
                    }
                    if (iA < 1) {
                        j$.time.i.b("Invalid YearOfEra: ", iA);
                        return null;
                    }
                    int i2 = (xVarT.b.a + iA) - 1;
                    try {
                        wVarD0 = new w(LocalDate.i0(i2, iA2, iA3));
                    } catch (j$.time.c unused) {
                        wVarD0 = new w(LocalDate.i0(i2, iA2, 1)).d0(new j$.time.f(5));
                    }
                    if (wVarD0.b == xVarT || wVarD0.h(j$.time.temporal.a.YEAR_OF_ERA) <= 1 || iA <= 1) {
                        return wVarD0;
                    }
                    throw new j$.time.c("Invalid YearOfEra for Era: " + xVarT + " " + iA);
                }
            }
            j$.time.temporal.a aVar5 = j$.time.temporal.a.DAY_OF_YEAR;
            if (map.containsKey(aVar5)) {
                map.remove(aVar);
                map.remove(aVar2);
                if (e0Var == j$.time.format.e0.LENIENT) {
                    return new w(LocalDate.k0((xVarT.b.a + iA) - 1, 1)).Z(Math.subtractExact(((Long) map.remove(aVar5)).longValue(), 1L), ChronoUnit.DAYS);
                }
                int iA4 = B(aVar5).a(((Long) map.remove(aVar5)).longValue(), aVar5);
                LocalDate localDate2 = w.d;
                LocalDate localDate3 = xVarT.b;
                int i3 = localDate3.a;
                LocalDate localDateK0 = iA == 1 ? LocalDate.k0(i3, (localDate3.Z() + iA4) - 1) : LocalDate.k0((i3 + iA) - 1, iA4);
                if (!localDateK0.d0(xVarT.b) && xVarT == x.r(localDateK0)) {
                    return new w(xVarT, iA, localDateK0);
                }
                j$.time.i.a("Invalid parameters");
            }
        }
        return null;
    }

    @Override // j$.time.chrono.k
    public final boolean a0(long j) {
        return r.c.a0(j);
    }

    @Override // j$.time.chrono.k
    public final String getId() {
        return "Japanese";
    }

    @Override // j$.time.chrono.k
    public final b r(long j) {
        return new w(LocalDate.j0(j));
    }

    @Override // j$.time.chrono.k
    public final String v() {
        return "japanese";
    }

    public Object writeReplace() {
        return new d0((byte) 1, this);
    }

    @Override // j$.time.chrono.k
    public final b x(int i2, int i3) {
        return new w(LocalDate.k0(i2, i3));
    }
}
