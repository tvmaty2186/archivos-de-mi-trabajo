package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class au8 {
    public final int a;
    public final int b;
    public final boolean c;

    public au8(int i2, int i3, boolean z) {
        this.a = i2;
        this.b = i3;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof au8)) {
            return false;
        }
        au8 au8Var = (au8) obj;
        return this.a == au8Var.a && this.b == au8Var.b && this.c == au8Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ij6.d(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return js1.l(jl5.m(this.a, this.b, "ReportReasonSelectionChange(previousPosition=", ", selectedPosition=", ", selectedOther="), this.c, ")");
    }
}
