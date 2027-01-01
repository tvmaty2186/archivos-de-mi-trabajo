package defpackage;

import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class imb implements m99 {
    public final hmb a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public imb(hmb hmbVar, int i2, long j, long j2) {
        this.a = hmbVar;
        this.b = i2;
        this.c = j;
        long j3 = (j2 - j) / ((long) hmbVar.c);
        this.d = j3;
        this.e = b(j3);
    }

    public final long b(long j) {
        long j2 = j * ((long) this.b);
        long j3 = this.a.b;
        int i2 = jya.a;
        return jya.W(j2, 1000000L, j3, RoundingMode.DOWN);
    }

    @Override // defpackage.m99
    public final long getDurationUs() {
        return this.e;
    }

    @Override // defpackage.m99
    public final k99 getSeekPoints(long j) {
        hmb hmbVar = this.a;
        long j2 = (((long) hmbVar.b) * j) / (((long) this.b) * 1000000);
        long j3 = this.d - 1;
        long jI = jya.i(j2, 0L, j3);
        int i2 = hmbVar.c;
        long j4 = this.c;
        long jB = b(jI);
        q99 q99Var = new q99(jB, (((long) i2) * jI) + j4);
        if (jB >= j || jI == j3) {
            return new k99(q99Var, q99Var);
        }
        long j5 = jI + 1;
        return new k99(q99Var, new q99(b(j5), (((long) i2) * j5) + j4));
    }

    @Override // defpackage.m99
    public final boolean isSeekable() {
        return true;
    }
}
