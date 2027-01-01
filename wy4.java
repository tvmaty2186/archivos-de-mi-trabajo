package defpackage;

import android.graphics.Insets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class wy4 {
    public static final wy4 e = new wy4(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public wy4(int i2, int i3, int i4, int i5) {
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = i5;
    }

    public static wy4 a(wy4 wy4Var, wy4 wy4Var2) {
        return b(Math.max(wy4Var.a, wy4Var2.a), Math.max(wy4Var.b, wy4Var2.b), Math.max(wy4Var.c, wy4Var2.c), Math.max(wy4Var.d, wy4Var2.d));
    }

    public static wy4 b(int i2, int i3, int i4, int i5) {
        return (i2 == 0 && i3 == 0 && i4 == 0 && i5 == 0) ? e : new wy4(i2, i3, i4, i5);
    }

    public static wy4 c(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets d() {
        return vy4.a(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || wy4.class != obj.getClass()) {
            return false;
        }
        wy4 wy4Var = (wy4) obj;
        return this.d == wy4Var.d && this.a == wy4Var.a && this.c == wy4Var.c && this.b == wy4Var.b;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Insets{left=");
        sb.append(this.a);
        sb.append(", top=");
        sb.append(this.b);
        sb.append(", right=");
        sb.append(this.c);
        sb.append(", bottom=");
        return v10.g(sb, this.d, '}');
    }
}
