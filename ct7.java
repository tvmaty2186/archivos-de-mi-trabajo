package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ct7 {
    public final String a;
    public final String b;
    public final long c;
    public final List d;
    public final long e;
    public final ss7 f;

    public ct7(String str, String str2, long j, List list, long j2, ss7 ss7Var) {
        str.getClass();
        list.getClass();
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = list;
        this.e = j2;
        this.f = ss7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ct7)) {
            return false;
        }
        ct7 ct7Var = (ct7) obj;
        return Intrinsics.b(this.a, ct7Var.a) && this.b.equals(ct7Var.b) && this.c == ct7Var.c && Intrinsics.b(this.d, ct7Var.d) && this.e == ct7Var.e && this.f.equals(ct7Var.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + y02.c(dv9.a(y02.c(y02.d(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbO = dv9.o("PlayStatisticsReportBatch(userId=", this.a, ", bookId=", this.b, ", batchSequence=");
        sbO.append(this.c);
        sbO.append(", increments=");
        sbO.append(this.d);
        ij6.y(sbO, this.e, ", deadline=", ", activity=");
        sbO.append(this.f);
        sbO.append(")");
        return sbO.toString();
    }
}
