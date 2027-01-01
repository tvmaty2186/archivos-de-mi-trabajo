package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class b80 extends qu1 {
    public final String a;
    public final int b;
    public final List c;

    public b80(String str, int i2, List list) {
        this.a = str;
        this.b = i2;
        this.c = list;
    }

    @Override // defpackage.qu1
    public final List b() {
        return this.c;
    }

    @Override // defpackage.qu1
    public final int c() {
        return this.b;
    }

    @Override // defpackage.qu1
    public final String d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof qu1) {
            b80 b80Var = (b80) ((qu1) obj);
            if (this.a.equals(b80Var.a) && this.b == b80Var.b && this.c.equals(b80Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Thread{name=");
        sb.append(this.a);
        sb.append(", importance=");
        sb.append(this.b);
        sb.append(", frames=");
        return dv9.m(sb, this.c, "}");
    }
}
