package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class ne6 {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public ne6(ne6 ne6Var) {
        this.a = ne6Var.a;
        this.b = ne6Var.b;
        this.c = ne6Var.c;
        this.d = ne6Var.d;
        this.e = ne6Var.e;
    }

    public final boolean a() {
        return this.b != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ne6)) {
            return false;
        }
        ne6 ne6Var = (ne6) obj;
        return this.a.equals(ne6Var.a) && this.b == ne6Var.b && this.c == ne6Var.c && this.d == ne6Var.d && this.e == ne6Var.e;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() + 527) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public ne6(Object obj, long j) {
        this(obj, -1, -1, j, -1);
    }

    public ne6(Object obj, int i2, int i3, long j, int i4) {
        this.a = obj;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = i4;
    }
}
