package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class nd1 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public nd1(int i2, int i3, int i4, int i5) {
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nd1)) {
            return false;
        }
        nd1 nd1Var = (nd1) obj;
        return this.a == nd1Var.a && this.b == nd1Var.b && this.c == nd1Var.c && this.d == nd1Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + ij6.d(this.c, ij6.d(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return js1.h(this.c, this.d, ", bottom=", ")", jl5.m(this.a, this.b, "ColorEdges(left=", ", top=", ", right="));
    }
}
