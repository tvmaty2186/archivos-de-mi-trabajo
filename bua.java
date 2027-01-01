package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class bua {
    public final int a;
    public final long b;
    public final String c;
    public final int d;

    public bua(int i2, long j, String str, int i3) {
        this.a = i2;
        this.b = j;
        this.c = str;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bua)) {
            return false;
        }
        bua buaVar = (bua) obj;
        return this.a == buaVar.a && this.b == buaVar.b && this.c.equals(buaVar.c) && this.d == buaVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + y02.d(y02.c(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LimitedDiscountBean(limitedDiscountState=");
        sb.append(this.a);
        sb.append(", limitedDiscountEndTime=");
        sb.append(this.b);
        do3.p(this.d, ", limitedDiscountRateText=", this.c, ", originalUnlockCoins=", sb);
        sb.append(")");
        return sb.toString();
    }
}
