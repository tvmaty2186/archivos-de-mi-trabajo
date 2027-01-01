package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class owb implements v99 {
    public final long a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;
    public final long[] f;

    public owb(long j, int i2, long j2, long j3, long[] jArr) {
        this.a = j;
        this.b = i2;
        this.c = j2;
        this.f = jArr;
        this.d = j3;
        this.e = j3 != -1 ? j + j3 : -1L;
    }

    @Override // defpackage.v99
    public final long a() {
        return this.e;
    }

    @Override // defpackage.n99
    public final long getDurationUs() {
        return this.c;
    }

    @Override // defpackage.n99
    public final l99 getSeekPoints(long j) {
        double d;
        double d2;
        boolean zIsSeekable = isSeekable();
        int i2 = this.b;
        long j2 = this.a;
        if (!zIsSeekable) {
            r99 r99Var = new r99(0L, j2 + ((long) i2));
            return new l99(r99Var, r99Var);
        }
        long jI = iya.i(j, 0L, this.c);
        double d3 = (jI * 100.0d) / this.c;
        double d4 = 0.0d;
        if (d3 <= 0.0d) {
            d = 256.0d;
        } else if (d3 >= 100.0d) {
            d = 256.0d;
            d4 = 256.0d;
        } else {
            int i3 = (int) d3;
            long[] jArr = this.f;
            jna.i(jArr);
            double d5 = jArr[i3];
            if (i3 == 99) {
                d = 256.0d;
                d2 = 256.0d;
            } else {
                d = 256.0d;
                d2 = jArr[i3 + 1];
            }
            d4 = ((d2 - d5) * (d3 - ((double) i3))) + d5;
        }
        long j3 = this.d;
        r99 r99Var2 = new r99(jI, j2 + iya.i(Math.round((d4 / d) * j3), i2, j3 - 1));
        return new l99(r99Var2, r99Var2);
    }

    @Override // defpackage.v99
    public final long getTimeUs(long j) {
        long j2 = j - this.a;
        if (!isSeekable() || j2 <= this.b) {
            return 0L;
        }
        long[] jArr = this.f;
        jna.i(jArr);
        double d = (j2 * 256.0d) / this.d;
        int iE = iya.e(jArr, (long) d, true);
        long j3 = this.c;
        long j4 = (((long) iE) * j3) / 100;
        long j5 = jArr[iE];
        int i2 = iE + 1;
        long j6 = (j3 * ((long) i2)) / 100;
        long j7 = iE == 99 ? 256L : jArr[i2];
        return Math.round((j5 == j7 ? 0.0d : (d - j5) / (j7 - j5)) * (j6 - j4)) + j4;
    }

    @Override // defpackage.n99
    public final boolean isSeekable() {
        return this.f != null;
    }
}
