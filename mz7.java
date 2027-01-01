package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class mz7 {
    public final int a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public mz7(int i2, int i3, int i4, long j, int i5) {
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = j;
        this.e = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mz7)) {
            return false;
        }
        mz7 mz7Var = (mz7) obj;
        return this.a == mz7Var.a && this.b == mz7Var.b && this.c == mz7Var.c && this.d == mz7Var.d && this.e == mz7Var.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + y02.c(ij6.d(this.c, ij6.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbM = jl5.m(this.a, this.b, "LotteryPropRefreshSnapshot(type=", ", scope=", ", status=");
        sbM.append(this.c);
        sbM.append(", remainingSeconds=");
        sbM.append(this.d);
        return v10.i(sbM, ", remainingQuantity=", this.e, ")");
    }
}
