package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class na0 implements m99 {
    public final /* synthetic */ int a;
    public final long b;
    public final Object c;

    public na0(long j, long j2) {
        this.a = 2;
        this.b = j;
        q99 q99Var = j2 == 0 ? q99.c : new q99(0L, j2);
        this.c = new k99(q99Var, q99Var);
    }

    @Override // defpackage.m99
    public final long getDurationUs() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return ((wp3) this.c).c();
            default:
                return this.b;
        }
    }

    @Override // defpackage.m99
    public final k99 getSeekPoints(long j) {
        int i2 = this.a;
        int i3 = 1;
        Object obj = this.c;
        switch (i2) {
            case 0:
                pa0 pa0Var = (pa0) obj;
                k99 k99VarB = pa0Var.f3866i[0].b(j);
                while (true) {
                    v61[] v61VarArr = pa0Var.f3866i;
                    if (i3 >= v61VarArr.length) {
                        return k99VarB;
                    }
                    k99 k99VarB2 = v61VarArr[i3].b(j);
                    if (k99VarB2.a.b < k99VarB.a.b) {
                        k99VarB = k99VarB2;
                    }
                    i3++;
                }
                break;
            case 1:
                wp3 wp3Var = (wp3) obj;
                bxb.n((b72) wp3Var.l);
                b72 b72Var = (b72) wp3Var.l;
                long[] jArr = (long[]) b72Var.b;
                long[] jArr2 = (long[]) b72Var.c;
                int iE = jya.e(jArr, jya.i((((long) wp3Var.f) * j) / 1000000, 0L, wp3Var.k - 1), false);
                long j2 = iE == -1 ? 0L : jArr[iE];
                long j3 = iE != -1 ? jArr2[iE] : 0L;
                int i4 = wp3Var.f;
                long j4 = (j2 * 1000000) / ((long) i4);
                long j5 = this.b;
                q99 q99Var = new q99(j4, j3 + j5);
                if (j4 == j || iE == jArr.length - 1) {
                    return new k99(q99Var, q99Var);
                }
                int i5 = iE + 1;
                return new k99(q99Var, new q99((jArr[i5] * 1000000) / ((long) i4), j5 + jArr2[i5]));
            default:
                return (k99) obj;
        }
    }

    @Override // defpackage.m99
    public final boolean isSeekable() {
        switch (this.a) {
            case 0:
                return true;
            case 1:
                return true;
            default:
                return false;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public na0(long j) {
        this(j, 0L);
        this.a = 2;
    }

    public /* synthetic */ na0(Object obj, long j, int i2) {
        this.a = i2;
        this.c = obj;
        this.b = j;
    }
}
