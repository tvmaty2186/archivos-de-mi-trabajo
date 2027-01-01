package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class xp {
    public final String a;
    public final int b;
    public final long c;
    public final List d;

    public xp(String str, int i2, long j, List list) {
        str.getClass();
        list.getClass();
        this.a = str;
        this.b = i2;
        this.c = j;
        this.d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xp)) {
            return false;
        }
        xp xpVar = (xp) obj;
        return Intrinsics.b(this.a, xpVar.a) && this.b == xpVar.b && this.c == xpVar.c && Intrinsics.b(this.d, xpVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + y02.c(ij6.d(this.b, this.a.hashCode() * 31, 31), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rule(name=");
        sb.append(this.a);
        sb.append(", priority=");
        sb.append(this.b);
        sb.append(", limit=");
        sb.append(this.c);
        sb.append(", fields=");
        return jl5.k(sb, this.d, ')');
    }
}
