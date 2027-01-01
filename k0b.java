package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class k0b implements u99 {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final long d;
    public final int e;

    public k0b(long[] jArr, long[] jArr2, long j, long j2, int i2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j2;
        this.e = i2;
    }

    @Override // defpackage.u99
    public final long a() {
        return this.d;
    }

    @Override // defpackage.u99
    public final int f() {
        return this.e;
    }

    @Override // defpackage.m99
    public final long getDurationUs() {
        return this.c;
    }

    @Override // defpackage.m99
    public final k99 getSeekPoints(long j) {
        long[] jArr = this.a;
        int iE = jya.e(jArr, j, true);
        long j2 = jArr[iE];
        long[] jArr2 = this.b;
        q99 q99Var = new q99(j2, jArr2[iE]);
        if (j2 >= j || iE == jArr.length - 1) {
            return new k99(q99Var, q99Var);
        }
        int i2 = iE + 1;
        return new k99(q99Var, new q99(jArr[i2], jArr2[i2]));
    }

    @Override // defpackage.u99
    public final long getTimeUs(long j) {
        return this.a[jya.e(this.b, j, true)];
    }

    @Override // defpackage.m99
    public final boolean isSeekable() {
        return true;
    }
}
