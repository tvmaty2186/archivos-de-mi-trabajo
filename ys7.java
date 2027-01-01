package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ys7 {
    public final String a;
    public final String b;
    public final long c;
    public final int d;

    public ys7(int i2, long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ys7)) {
            return false;
        }
        ys7 ys7Var = (ys7) obj;
        return this.a.equals(ys7Var.a) && this.b.equals(ys7Var.b) && this.c == ys7Var.c && this.d == ys7Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + y02.c(y02.d(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbO = dv9.o("PlayStatisticsIncrement(bookId=", this.a, ", chapterId=", this.b, ", milliseconds=");
        yz0.r(sbO, this.c, ", rewardMultiplier=", this.d);
        sbO.append(")");
        return sbO.toString();
    }
}
