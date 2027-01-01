package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class xe6 {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public xe6(Object obj, int i2, int i3, long j, int i4) {
        this.a = obj;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = i4;
    }

    public final xe6 a(Object obj) {
        if (this.a.equals(obj)) {
            return this;
        }
        return new xe6(obj, this.b, this.c, this.d, this.e);
    }

    public final boolean b() {
        return this.b != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xe6)) {
            return false;
        }
        xe6 xe6Var = (xe6) obj;
        return this.a.equals(xe6Var.a) && this.b == xe6Var.b && this.c == xe6Var.c && this.d == xe6Var.d && this.e == xe6Var.e;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() + 527) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public xe6(Object obj, long j) {
        this(obj, -1, -1, j, -1);
    }

    public xe6(Object obj, long j, int i2) {
        this(obj, -1, -1, j, i2);
    }

    public xe6(Object obj) {
        this(obj, -1L);
    }
}
