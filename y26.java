package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class y26 implements a38 {
    public final z26 a;
    public int b;
    public Class c;

    public y26(z26 z26Var) {
        this.a = z26Var;
    }

    @Override // defpackage.a38
    public final void a() {
        this.a.v(this);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof y26) {
            y26 y26Var = (y26) obj;
            if (this.b == y26Var.b && this.c == y26Var.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = this.b * 31;
        Class cls = this.c;
        return i2 + (cls != null ? cls.hashCode() : 0);
    }

    public final String toString() {
        return "Key{size=" + this.b + "array=" + this.c + '}';
    }
}
