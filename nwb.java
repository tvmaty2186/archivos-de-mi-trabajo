package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class nwb implements u99 {
    public final long a;
    public final int b;
    public final long c;
    public final int d;
    public final long e;
    public final long f;
    public final long[] g;

    public nwb(long j, int i2, long j2, int i3, long j3, long[] jArr) {
        this.a = j;
        this.b = i2;
        this.c = j2;
        this.d = i3;
        this.e = j3;
        this.g = jArr;
        this.f = j3 != -1 ? j + j3 : -1L;
    }

    @Override // defpackage.u99
    public final long a() {
        return this.f;
    }

    @Override // defpackage.u99
    public final int f() {
        return this.d;
    }

    @Override // defpackage.m99
    public final long getDurationUs() {
        return this.c;
    }

    @Override // defpackage.m99
    public final k99 getSeekPoints(long j) {
        double d;
        double d2;
        boolean zIsSeekable = isSeekable();
        int i2 = this.b;
        long j2 = this.a;
        if (!zIsSeekable) {
            q99 q99Var = new q99(0L, j2 + ((long) i2));
            return new k99(q99Var, q99Var);
        }
        long jI = jya.i(j, 0L, this.c);
        double d3 = (jI * 100.0d) / this.c;
        double d4 = 0.0d;
        if (d3 <= 0.0d) {
            d = 256.0d;
        } else if (d3 >= 100.0d) {
            d = 256.0d;
            d4 = 256.0d;
        } else {
            int i3 = (int) d3;
            long[] jArr = this.g;
            bxb.n(jArr);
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
        long j3 = this.e;
        q99 q99Var2 = new q99(jI, j2 + jya.i(Math.round((d4 / d) * j3), i2, j3 - 1));
        return new k99(q99Var2, q99Var2);
    }

    @Override // defpackage.u99
    public final long getTimeUs(long j) {
        long j2 = j - this.a;
        if (!isSeekable() || j2 <= this.b) {
            return 0L;
        }
        long[] jArr = this.g;
        bxb.n(jArr);
        double d = (j2 * 256.0d) / this.e;
        int iE = jya.e(jArr, (long) d, true);
        long j3 = this.c;
        long j4 = (((long) iE) * j3) / 100;
        long j5 = jArr[iE];
        int i2 = iE + 1;
        long j6 = (j3 * ((long) i2)) / 100;
        long j7 = iE == 99 ? 256L : jArr[i2];
        return Math.round((j5 == j7 ? 0.0d : (d - j5) / (j7 - j5)) * (j6 - j4)) + j4;
    }

    @Override // defpackage.m99
    public final boolean isSeekable() {
        return this.g != null;
    }
}
