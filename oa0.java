package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class oa0 implements n99 {
    public final /* synthetic */ int a;
    public final long b;
    public final Object c;

    public oa0(long j, long j2) {
        this.a = 2;
        this.b = j;
        r99 r99Var = j2 == 0 ? r99.c : new r99(0L, j2);
        this.c = new l99(r99Var, r99Var);
    }

    @Override // defpackage.n99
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

    @Override // defpackage.n99
    public final l99 getSeekPoints(long j) {
        int i2 = this.a;
        int i3 = 1;
        Object obj = this.c;
        switch (i2) {
            case 0:
                qa0 qa0Var = (qa0) obj;
                l99 l99VarB = qa0Var.g[0].b(j);
                while (true) {
                    w61[] w61VarArr = qa0Var.g;
                    if (i3 >= w61VarArr.length) {
                        return l99VarB;
                    }
                    l99 l99VarB2 = w61VarArr[i3].b(j);
                    if (l99VarB2.a.b < l99VarB.a.b) {
                        l99VarB = l99VarB2;
                    }
                    i3++;
                }
                break;
            case 1:
                wp3 wp3Var = (wp3) obj;
                jna.i((j72) wp3Var.l);
                j72 j72Var = (j72) wp3Var.l;
                long[] jArr = (long[]) j72Var.b;
                long[] jArr2 = (long[]) j72Var.c;
                int iE = iya.e(jArr, iya.i((((long) wp3Var.f) * j) / 1000000, 0L, wp3Var.k - 1), false);
                long j2 = iE == -1 ? 0L : jArr[iE];
                long j3 = iE != -1 ? jArr2[iE] : 0L;
                int i4 = wp3Var.f;
                long j4 = (j2 * 1000000) / ((long) i4);
                long j5 = this.b;
                r99 r99Var = new r99(j4, j3 + j5);
                if (j4 == j || iE == jArr.length - 1) {
                    return new l99(r99Var, r99Var);
                }
                int i5 = iE + 1;
                return new l99(r99Var, new r99((jArr[i5] * 1000000) / ((long) i4), j5 + jArr2[i5]));
            default:
                return (l99) obj;
        }
    }

    @Override // defpackage.n99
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
    public oa0(long j) {
        this(j, 0L);
        this.a = 2;
    }

    public /* synthetic */ oa0(Object obj, long j, int i2) {
        this.a = i2;
        this.c = obj;
        this.b = j;
    }
}
