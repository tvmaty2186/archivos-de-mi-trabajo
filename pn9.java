package defpackage;

import java.util.Locale;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class pn9 {
    public final long a;
    public final long b;
    public final int c;

    public pn9(long j, long j2, int i2) {
        bxb.h(j < j2);
        this.a = j;
        this.b = j2;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && pn9.class == obj.getClass()) {
            pn9 pn9Var = (pn9) obj;
            if (this.a == pn9Var.a && this.b == pn9Var.b && this.c == pn9Var.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c));
    }

    public final String toString() {
        int i2 = jya.a;
        Locale locale = Locale.US;
        StringBuilder sbR = ij6.r(this.a, "Segment: startTimeMs=", ", endTimeMs=");
        sbR.append(this.b);
        sbR.append(", speedDivisor=");
        sbR.append(this.c);
        return sbR.toString();
    }
}
