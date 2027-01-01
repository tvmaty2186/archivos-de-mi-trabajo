package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class xn5 {
    public final boolean a;
    public final boolean b;
    public final int c;

    public xn5(int i2, boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xn5)) {
            return false;
        }
        xn5 xn5Var = (xn5) obj;
        return this.a == xn5Var.a && this.b == xn5Var.b && this.c == xn5Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + qub.a(Boolean.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("State(crashed=");
        sb.append(this.a);
        sb.append(", launching=");
        sb.append(this.b);
        sb.append(", launchCrashes=");
        return v10.g(sb, this.c, ')');
    }
}
