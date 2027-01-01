package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class gd6 {
    public final long a;

    static {
        new gd6(new sp3());
        jya.J(0);
        jya.J(1);
        jya.J(2);
        jya.J(3);
        jya.J(4);
        jya.J(5);
        jya.J(6);
    }

    public gd6(sp3 sp3Var) {
        int i2 = jya.a;
        this.a = sp3Var.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gd6) && this.a == ((gd6) obj).a;
    }

    public final int hashCode() {
        long j = this.a;
        return ((int) (j ^ (j >>> 32))) * 29791;
    }
}
