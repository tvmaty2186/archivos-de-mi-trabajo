package j$.time.chrono;

import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements j$.time.temporal.n, Serializable {
    public static final /* synthetic */ int e = 0;
    private static final long serialVersionUID = 57387258289L;
    public final k a;
    public final int b;
    public final int c;
    public final int d;

    static {
        j$.time.b.c(new Object[]{ChronoUnit.YEARS, ChronoUnit.MONTHS, ChronoUnit.DAYS});
    }

    public g(k kVar, int i2, int i3, int i4) {
        this.a = kVar;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (this.b == gVar.b && this.c == gVar.c && this.d == gVar.d && this.a.equals(gVar.a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ (Integer.rotateLeft(this.d, 16) + (Integer.rotateLeft(this.c, 8) + this.b));
    }

    @Override // j$.time.temporal.n
    public final Temporal t(Temporal temporal) {
        k kVar = (k) temporal.d(j$.time.temporal.p.b);
        if (kVar != null && !this.a.equals(kVar)) {
            j$.time.i.f("Chronology mismatch, expected: ", this.a.getId(), ", actual: ", kVar.getId());
            return null;
        }
        if (this.c == 0) {
            int i2 = this.b;
            if (i2 != 0) {
                temporal = temporal.b(i2, ChronoUnit.YEARS);
            }
        } else {
            j$.time.temporal.s sVarB = this.a.B(j$.time.temporal.a.MONTH_OF_YEAR);
            long j = (sVarB.a == sVarB.b && sVarB.c == sVarB.d && sVarB.d()) ? (sVarB.d - sVarB.a) + 1 : -1L;
            int i3 = this.b;
            if (j > 0) {
                temporal = temporal.b((((long) i3) * j) + ((long) this.c), ChronoUnit.MONTHS);
            } else {
                if (i3 != 0) {
                    temporal = temporal.b(i3, ChronoUnit.YEARS);
                }
                temporal = temporal.b(this.c, ChronoUnit.MONTHS);
            }
        }
        int i4 = this.d;
        return i4 != 0 ? temporal.b(i4, ChronoUnit.DAYS) : temporal;
    }

    public final String toString() {
        if (this.b == 0 && this.c == 0 && this.d == 0) {
            return this.a.toString() + " P0D";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.a.toString());
        sb.append(" P");
        int i2 = this.b;
        if (i2 != 0) {
            sb.append(i2);
            sb.append('Y');
        }
        int i3 = this.c;
        if (i3 != 0) {
            sb.append(i3);
            sb.append('M');
        }
        int i4 = this.d;
        if (i4 != 0) {
            sb.append(i4);
            sb.append('D');
        }
        return sb.toString();
    }

    public Object writeReplace() {
        return new d0((byte) 9, this);
    }
}
