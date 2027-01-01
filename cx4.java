package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class cx4 implements m99 {
    public final g06 a;
    public final g06 b;
    public long c;

    public cx4(long[] jArr, long[] jArr2, long j) {
        bxb.h(jArr.length == jArr2.length);
        int length = jArr2.length;
        if (length <= 0 || jArr2[0] <= 0) {
            this.a = new g06(length);
            this.b = new g06(length);
        } else {
            int i2 = length + 1;
            g06 g06Var = new g06(i2);
            this.a = g06Var;
            g06 g06Var2 = new g06(i2);
            this.b = g06Var2;
            g06Var.a(0L);
            g06Var2.a(0L);
        }
        this.a.b(jArr);
        this.b.b(jArr2);
        this.c = j;
    }

    @Override // defpackage.m99
    public final long getDurationUs() {
        return this.c;
    }

    @Override // defpackage.m99
    public final k99 getSeekPoints(long j) {
        g06 g06Var = this.b;
        if (g06Var.b == 0) {
            q99 q99Var = q99.c;
            return new k99(q99Var, q99Var);
        }
        int iB = jya.b(g06Var, j);
        long jC = g06Var.c(iB);
        g06 g06Var2 = this.a;
        q99 q99Var2 = new q99(jC, g06Var2.c(iB));
        if (jC == j || iB == g06Var.b - 1) {
            return new k99(q99Var2, q99Var2);
        }
        int i2 = iB + 1;
        return new k99(q99Var2, new q99(g06Var.c(i2), g06Var2.c(i2)));
    }

    @Override // defpackage.m99
    public final boolean isSeekable() {
        return this.b.b > 0;
    }
}
