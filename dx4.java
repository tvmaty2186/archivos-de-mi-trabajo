package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class dx4 implements n99 {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final boolean d;

    public dx4(long[] jArr, long[] jArr2, long j) {
        jna.d(jArr.length == jArr2.length);
        int length = jArr2.length;
        boolean z = length > 0;
        this.d = z;
        if (!z || jArr2[0] <= 0) {
            this.a = jArr;
            this.b = jArr2;
        } else {
            int i2 = length + 1;
            long[] jArr3 = new long[i2];
            this.a = jArr3;
            long[] jArr4 = new long[i2];
            this.b = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length);
            System.arraycopy(jArr2, 0, jArr4, 1, length);
        }
        this.c = j;
    }

    @Override // defpackage.n99
    public final long getDurationUs() {
        return this.c;
    }

    @Override // defpackage.n99
    public final l99 getSeekPoints(long j) {
        if (!this.d) {
            r99 r99Var = r99.c;
            return new l99(r99Var, r99Var);
        }
        long[] jArr = this.b;
        int iE = iya.e(jArr, j, true);
        long j2 = jArr[iE];
        long[] jArr2 = this.a;
        r99 r99Var2 = new r99(j2, jArr2[iE]);
        if (j2 == j || iE == jArr.length - 1) {
            return new l99(r99Var2, r99Var2);
        }
        int i2 = iE + 1;
        return new l99(r99Var2, new r99(jArr[i2], jArr2[i2]));
    }

    @Override // defpackage.n99
    public final boolean isSeekable() {
        return this.d;
    }
}
