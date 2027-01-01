package j$.time.chrono;

import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public final class f0 extends a implements Serializable {
    public static final f0 c = new f0();
    private static final long serialVersionUID = 2775954514031616474L;

    static {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        map.put("en", new String[]{"BB", "BE"});
        map.put("th", new String[]{"BB", "BE"});
        map2.put("en", new String[]{"B.B.", "B.E."});
        map2.put("th", new String[]{"พ.ศ.", "ปีก่อนคริสต์กาลที่"});
        map3.put("en", new String[]{"Before Buddhist", "Budhhist Era"});
        map3.put("th", new String[]{"พุทธศักราช", "ปีก่อนคริสต์กาลที่"});
    }

    private f0() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.chrono.k
    public final j$.time.temporal.s B(j$.time.temporal.a aVar) {
        int i2 = e0.a[aVar.ordinal()];
        if (i2 == 1) {
            j$.time.temporal.s sVar = j$.time.temporal.a.PROLEPTIC_MONTH.b;
            return j$.time.temporal.s.f(sVar.a + 6516, sVar.d + 6516);
        }
        if (i2 == 2) {
            j$.time.temporal.s sVar2 = j$.time.temporal.a.YEAR.b;
            return j$.time.temporal.s.g(1L, (-(sVar2.a + 543)) + 1, sVar2.d + 543);
        }
        if (i2 != 3) {
            return aVar.b;
        }
        j$.time.temporal.s sVar3 = j$.time.temporal.a.YEAR.b;
        return j$.time.temporal.s.f(sVar3.a + 543, sVar3.d + 543);
    }

    @Override // j$.time.chrono.k
    public final List C() {
        return j$.time.b.c(i0.values());
    }

    @Override // j$.time.chrono.k
    public final l E(int i2) {
        if (i2 == 0) {
            return i0.BEFORE_BE;
        }
        if (i2 == 1) {
            return i0.BE;
        }
        j$.time.i.b("Invalid era: ", i2);
        return null;
    }

    @Override // j$.time.chrono.k
    public final int F(l lVar, int i2) {
        if (lVar instanceof i0) {
            return lVar == i0.BE ? i2 : 1 - i2;
        }
        throw new ClassCastException("Era must be BuddhistEra");
    }

    @Override // j$.time.chrono.k
    public final b J(TemporalAccessor temporalAccessor) {
        return temporalAccessor instanceof h0 ? (h0) temporalAccessor : new h0(LocalDate.I(temporalAccessor));
    }

    @Override // j$.time.chrono.k
    public final b O() {
        return new h0(LocalDate.I(LocalDate.h0(new j$.time.a(ZoneId.systemDefault()))));
    }

    @Override // j$.time.chrono.k
    public final b T(int i2, int i3, int i4) {
        return new h0(LocalDate.i0(i2 - 543, i3, i4));
    }

    @Override // j$.time.chrono.a, j$.time.chrono.k
    public final b V(Map map, j$.time.format.e0 e0Var) {
        return (h0) super.V(map, e0Var);
    }

    @Override // j$.time.chrono.k
    public final ChronoZonedDateTime W(Instant instant, ZoneId zoneId) {
        return j.I(this, instant, zoneId);
    }

    @Override // j$.time.chrono.k
    public final boolean a0(long j) {
        return r.c.a0(j - 543);
    }

    @Override // j$.time.chrono.k
    public final String getId() {
        return "ThaiBuddhist";
    }

    @Override // j$.time.chrono.k
    public final b r(long j) {
        return new h0(LocalDate.j0(j));
    }

    @Override // j$.time.chrono.k
    public final String v() {
        return "buddhist";
    }

    public Object writeReplace() {
        return new d0((byte) 1, this);
    }

    @Override // j$.time.chrono.k
    public final b x(int i2, int i3) {
        return new h0(LocalDate.k0(i2 - 543, i3));
    }
}
