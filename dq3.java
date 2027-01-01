package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class dq3 implements Comparable {
    public int a;
    public int b;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        dq3 dq3Var = (dq3) obj;
        int i2 = this.b;
        int i3 = dq3Var.b;
        return i2 != i3 ? i2 - i3 : this.a - dq3Var.a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Order{order=");
        sb.append(this.b);
        sb.append(", index=");
        return v10.g(sb, this.a, '}');
    }
}
