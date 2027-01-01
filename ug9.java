package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ug9 {
    public static final ug9 d = new ug9(in7.c(4278190080L), vc7.b, 0.0f);
    public final long a;
    public final long b;
    public final float c;

    public ug9(long j, long j2, float f) {
        this.a = j;
        this.b = j2;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ug9)) {
            return false;
        }
        ug9 ug9Var = (ug9) obj;
        return kd1.b(this.a, ug9Var.a) && vc7.a(this.b, ug9Var.b) && this.c == ug9Var.c;
    }

    public final int hashCode() {
        int i2 = kd1.j;
        ipa ipaVar = jpa.b;
        return Float.hashCode(this.c) + y02.c(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Shadow(color=");
        sb.append((Object) kd1.h(this.a));
        sb.append(", offset=");
        sb.append((Object) vc7.f(this.b));
        sb.append(", blurRadius=");
        return ij6.p(sb, this.c, ')');
    }
}
