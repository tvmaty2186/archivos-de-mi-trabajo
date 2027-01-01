package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class t61 implements m99 {
    public final int a;
    public final int[] b;
    public final long[] c;
    public final long[] d;
    public final long[] e;
    public final long f;

    public t61(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.b = iArr;
        this.c = jArr;
        this.d = jArr2;
        this.e = jArr3;
        int length = iArr.length;
        this.a = length;
        if (length <= 0) {
            this.f = 0L;
        } else {
            int i2 = length - 1;
            this.f = jArr2[i2] + jArr3[i2];
        }
    }

    @Override // defpackage.m99
    public final long getDurationUs() {
        return this.f;
    }

    @Override // defpackage.m99
    public final k99 getSeekPoints(long j) {
        long[] jArr = this.e;
        int iE = jya.e(jArr, j, true);
        long j2 = jArr[iE];
        long[] jArr2 = this.c;
        q99 q99Var = new q99(j2, jArr2[iE]);
        if (j2 >= j || iE == this.a - 1) {
            return new k99(q99Var, q99Var);
        }
        int i2 = iE + 1;
        return new k99(q99Var, new q99(jArr[i2], jArr2[i2]));
    }

    @Override // defpackage.m99
    public final boolean isSeekable() {
        return true;
    }

    public final String toString() {
        return "ChunkIndex(length=" + this.a + ", sizes=" + Arrays.toString(this.b) + ", offsets=" + Arrays.toString(this.c) + ", timeUs=" + Arrays.toString(this.e) + ", durationsUs=" + Arrays.toString(this.d) + ")";
    }
}
