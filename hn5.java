package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class hn5 {
    public final ArrayList a;
    public final int b;
    public int c = 1;

    public hn5(ArrayList arrayList, int i2) {
        this.a = arrayList;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hn5)) {
            return false;
        }
        hn5 hn5Var = (hn5) obj;
        return this.a.equals(hn5Var.a) && this.b == hn5Var.b && this.c == hn5Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ij6.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StackSample(frames=");
        sb.append(this.a);
        sb.append(", byteCount=");
        sb.append(this.b);
        sb.append(", count=");
        return v10.g(sb, this.c, ')');
    }
}
