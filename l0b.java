package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class l0b implements v99 {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final long d;

    public l0b(long[] jArr, long[] jArr2, long j, long j2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j2;
    }

    @Override // defpackage.v99
    public final long a() {
        return this.d;
    }

    @Override // defpackage.n99
    public final long getDurationUs() {
        return this.c;
    }

    @Override // defpackage.n99
    public final l99 getSeekPoints(long j) {
        long[] jArr = this.a;
        int iE = iya.e(jArr, j, true);
        long j2 = jArr[iE];
        long[] jArr2 = this.b;
        r99 r99Var = new r99(j2, jArr2[iE]);
        if (j2 >= j || iE == jArr.length - 1) {
            return new l99(r99Var, r99Var);
        }
        int i2 = iE + 1;
        return new l99(r99Var, new r99(jArr[i2], jArr2[i2]));
    }

    @Override // defpackage.v99
    public final long getTimeUs(long j) {
        return this.a[iya.e(this.b, j, true)];
    }

    @Override // defpackage.n99
    public final boolean isSeekable() {
        return true;
    }
}
