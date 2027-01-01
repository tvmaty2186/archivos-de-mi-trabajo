package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class mj9 {
    public final Object a;
    public final long b;
    public final long c;
    public final String d;

    public mj9(long j, long j2, Object obj, String str) {
        this.a = obj;
        this.b = j;
        this.c = j2;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mj9)) {
            return false;
        }
        mj9 mj9Var = (mj9) obj;
        return Intrinsics.b(this.a, mj9Var.a) && this.b == mj9Var.b && this.c == mj9Var.c && this.d.equals(mj9Var.d);
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.d.hashCode() + y02.c(y02.c((obj == null ? 0 : obj.hashCode()) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SharedDataEntry(value=");
        sb.append(this.a);
        sb.append(", revision=");
        sb.append(this.b);
        ij6.y(sb, this.c, ", updatedAt=", ", source=");
        return dv9.l(sb, this.d, ")");
    }
}
