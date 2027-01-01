package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class jmb implements n99 {
    public final hmb a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public jmb(hmb hmbVar, int i2, long j, long j2) {
        this.a = hmbVar;
        this.b = i2;
        this.c = j;
        long j3 = (j2 - j) / ((long) hmbVar.c);
        this.d = j3;
        this.e = iya.D(j3 * ((long) i2), 1000000L, hmbVar.b);
    }

    @Override // defpackage.n99
    public final long getDurationUs() {
        return this.e;
    }

    @Override // defpackage.n99
    public final l99 getSeekPoints(long j) {
        hmb hmbVar = this.a;
        long j2 = ((long) hmbVar.b) * j;
        int i2 = this.b;
        long j3 = this.d - 1;
        long jI = iya.i(j2 / (((long) i2) * 1000000), 0L, j3);
        int i3 = hmbVar.c;
        long j4 = this.c;
        long jD = iya.D(jI * ((long) i2), 1000000L, hmbVar.b);
        r99 r99Var = new r99(jD, (((long) i3) * jI) + j4);
        if (jD >= j || jI == j3) {
            return new l99(r99Var, r99Var);
        }
        long j5 = jI + 1;
        return new l99(r99Var, new r99(iya.D(j5 * ((long) i2), 1000000L, hmbVar.b), (((long) i3) * j5) + j4));
    }

    @Override // defpackage.n99
    public final boolean isSeekable() {
        return true;
    }
}
