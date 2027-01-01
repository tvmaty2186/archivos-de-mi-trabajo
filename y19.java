package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class y19 {
    public final long a;
    public final int b;
    public final int c;

    public y19(int i2, int i3, long j) {
        this.a = j;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y19)) {
            return false;
        }
        y19 y19Var = (y19) obj;
        return this.a == y19Var.a && this.b == y19Var.b && this.c == y19Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ij6.d(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RstvPlayerReward(uid=");
        sb.append(this.a);
        sb.append(", rewardType=");
        sb.append(this.b);
        return v10.i(sb, ", rewardValue=", this.c, ")");
    }
}
