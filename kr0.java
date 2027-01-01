package defpackage;

import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class kr0 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public kr0(Rect rect) {
        rect.getClass();
        int i2 = rect.left;
        int i3 = rect.top;
        int i4 = rect.right;
        int i5 = rect.bottom;
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = i5;
        if (i2 > i4) {
            gha.i(jl5.e(i2, i4, "Left must be less than or equal to right, left: ", ", right: "));
            throw null;
        }
        if (i3 <= i5) {
            return;
        }
        gha.i(jl5.e(i3, i5, "top must be less than or equal to bottom, top: ", ", bottom: "));
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kr0.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        kr0 kr0Var = (kr0) obj;
        return this.a == kr0Var.a && this.b == kr0Var.b && this.c == kr0Var.c && this.d == kr0Var.d;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(kr0.class.getSimpleName());
        sb.append(" { [");
        sb.append(this.a);
        sb.append(',');
        sb.append(this.b);
        sb.append(',');
        sb.append(this.c);
        sb.append(',');
        return js1.k(sb, "] }", this.d);
    }
}
