package j$.time.chrono;

import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public final class z extends a implements Serializable {
    public static final z c = new z();
    private static final long serialVersionUID = 1039765215346859963L;

    private z() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.chrono.k
    public final j$.time.temporal.s B(j$.time.temporal.a aVar) {
        int i2 = y.a[aVar.ordinal()];
        if (i2 == 1) {
            j$.time.temporal.s sVar = j$.time.temporal.a.PROLEPTIC_MONTH.b;
            return j$.time.temporal.s.f(sVar.a - 22932, sVar.d - 22932);
        }
        if (i2 == 2) {
            j$.time.temporal.s sVar2 = j$.time.temporal.a.YEAR.b;
            return j$.time.temporal.s.g(1L, sVar2.d - 1911, (-sVar2.a) + 1912);
        }
        if (i2 != 3) {
            return aVar.b;
        }
        j$.time.temporal.s sVar3 = j$.time.temporal.a.YEAR.b;
        return j$.time.temporal.s.f(sVar3.a - 1911, sVar3.d - 1911);
    }

    @Override // j$.time.chrono.k
    public final List C() {
        return j$.time.b.c(c0.values());
    }

    @Override // j$.time.chrono.k
    public final l E(int i2) {
        if (i2 == 0) {
            return c0.BEFORE_ROC;
        }
        if (i2 == 1) {
            return c0.ROC;
        }
        j$.time.i.b("Invalid era: ", i2);
        return null;
    }

    @Override // j$.time.chrono.k
    public final int F(l lVar, int i2) {
        if (lVar instanceof c0) {
            return lVar == c0.ROC ? i2 : 1 - i2;
        }
        throw new ClassCastException("Era must be MinguoEra");
    }

    @Override // j$.time.chrono.k
    public final b J(TemporalAccessor temporalAccessor) {
        return temporalAccessor instanceof b0 ? (b0) temporalAccessor : new b0(LocalDate.I(temporalAccessor));
    }

    @Override // j$.time.chrono.k
    public final b O() {
        return new b0(LocalDate.I(LocalDate.h0(new j$.time.a(ZoneId.systemDefault()))));
    }

    @Override // j$.time.chrono.k
    public final b T(int i2, int i3, int i4) {
        return new b0(LocalDate.i0(i2 + 1911, i3, i4));
    }

    @Override // j$.time.chrono.a, j$.time.chrono.k
    public final b V(Map map, j$.time.format.e0 e0Var) {
        return (b0) super.V(map, e0Var);
    }

    @Override // j$.time.chrono.k
    public final ChronoZonedDateTime W(Instant instant, ZoneId zoneId) {
        return j.I(this, instant, zoneId);
    }

    @Override // j$.time.chrono.k
    public final boolean a0(long j) {
        return r.c.a0(j + 1911);
    }

    @Override // j$.time.chrono.k
    public final String getId() {
        return "Minguo";
    }

    @Override // j$.time.chrono.k
    public final b r(long j) {
        return new b0(LocalDate.j0(j));
    }

    @Override // j$.time.chrono.k
    public final String v() {
        return "roc";
    }

    public Object writeReplace() {
        return new d0((byte) 1, this);
    }

    @Override // j$.time.chrono.k
    public final b x(int i2, int i3) {
        return new b0(LocalDate.k0(i2 + 1911, i3));
    }
}
