package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class sy2 {
    public final long a;
    public final Map b;

    public sy2(long j, Map map) {
        this.a = j;
        this.b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sy2)) {
            return false;
        }
        sy2 sy2Var = (sy2) obj;
        return d33.e(this.a, sy2Var.a) && this.b.equals(sy2Var.b);
    }

    public final int hashCode() {
        c33 c33Var = d33.b;
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CallData(executionTime=");
        sb.append((Object) d33.l(this.a));
        sb.append(", headers=");
        return jl5.l(sb, this.b, ')');
    }
}
