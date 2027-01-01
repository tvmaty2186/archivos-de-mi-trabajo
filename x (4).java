package j$.time.chrono;

import j$.time.LocalDate;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public final class x implements l, Serializable {
    public static final x d;
    public static final x[] e;
    private static final long serialVersionUID = 1466499369062886794L;
    public final transient int a;
    public final transient LocalDate b;
    public final transient String c;

    static {
        x xVar = new x(-1, LocalDate.i0(1868, 1, 1), "Meiji");
        d = xVar;
        e = new x[]{xVar, new x(0, LocalDate.i0(1912, 7, 30), "Taisho"), new x(1, LocalDate.i0(1926, 12, 25), "Showa"), new x(2, LocalDate.i0(1989, 1, 8), "Heisei"), new x(3, LocalDate.i0(2019, 5, 1), "Reiwa")};
    }

    public x(int i2, LocalDate localDate, String str) {
        this.a = i2;
        this.b = localDate;
        this.c = str;
    }

    public static x r(LocalDate localDate) {
        if (localDate.d0(w.d)) {
            j$.time.i.a("JapaneseDate before Meiji 6 are not supported");
            return null;
        }
        for (int length = e.length - 1; length >= 0; length--) {
            x xVar = e[length];
            if (localDate.compareTo(xVar.b) >= 0) {
                return xVar;
            }
        }
        return null;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public static x t(int i2) {
        int i3 = i2 + 1;
        if (i3 >= 0) {
            x[] xVarArr = e;
            if (i3 < xVarArr.length) {
                return xVarArr[i3];
            }
        }
        j$.time.i.b("Invalid era: ", i2);
        return null;
    }

    private Object writeReplace() {
        return new d0((byte) 5, this);
    }

    @Override // j$.time.chrono.l
    public final int getValue() {
        return this.a;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.s l(j$.time.temporal.o oVar) {
        j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
        return oVar == aVar ? u.c.B(aVar) : super.l(oVar);
    }

    public final x s() {
        x[] xVarArr = e;
        if (this == xVarArr[xVarArr.length - 1]) {
            return null;
        }
        return t(this.a + 1);
    }

    public final String toString() {
        return this.c;
    }
}
