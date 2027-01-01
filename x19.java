package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class x19 {
    public final long a;
    public final String b;
    public final String c;
    public final int d;

    public x19(long j, String str, String str2, int i2) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x19)) {
            return false;
        }
        x19 x19Var = (x19) obj;
        return this.a == x19Var.a && Intrinsics.b(this.b, x19Var.b) && this.c.equals(x19Var.c) && this.d == x19Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + y02.d(y02.d(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RstvPlayerEntry(uid=");
        sb.append(this.a);
        sb.append(", bookId=");
        sb.append(this.b);
        do3.p(this.d, ", guidanceLink=", this.c, ", rewardType=", sb);
        sb.append(")");
        return sb.toString();
    }
}
