package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class m43 {
    public final String a;
    public final String b;
    public final boolean c;
    public final boolean d;
    public final int e;

    public m43(int i2, String str, String str2, boolean z, boolean z2) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = z2;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m43)) {
            return false;
        }
        m43 m43Var = (m43) obj;
        return Intrinsics.b(this.a, m43Var.a) && this.b.equals(m43Var.b) && this.c == m43Var.c && this.d == m43Var.d && this.e == m43Var.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + qub.a(qub.a(y02.d(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Column(name=");
        sb.append(this.a);
        sb.append(", type=");
        sb.append(this.b);
        sb.append(", notNull=");
        sb.append(this.c);
        sb.append(", hasDefault=");
        sb.append(this.d);
        sb.append(", primaryKeyPosition=");
        return v10.g(sb, this.e, ')');
    }
}
