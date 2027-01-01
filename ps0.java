package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ps0 {
    public final double a;
    public final int b;
    public final String c;
    public final long d;
    public final List e;

    public ps0(double d, int i2, String str, long j, List list) {
        str.getClass();
        this.a = d;
        this.b = i2;
        this.c = str;
        this.d = j;
        this.e = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!ps0.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        ps0 ps0Var = (ps0) obj;
        return this.a == ps0Var.a && this.b == ps0Var.b && Intrinsics.b(this.c, ps0Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (((Double.hashCode(this.a) * 31) + this.b) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("isBroken - ");
        double d = this.a;
        sb.append(d);
        sb.append(" (");
        sb.append(d == 1.0d);
        sb.append("), adPhaseSequence - ");
        sb.append(this.b);
        sb.append(", adElementName - ");
        sb.append(this.c);
        sb.append(", durationMs - ");
        sb.append(this.d);
        return sb.toString();
    }
}
