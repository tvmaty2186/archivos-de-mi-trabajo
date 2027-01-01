package defpackage;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.c2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ub2 extends yb2 implements Comparable {
    public final int e;
    public final boolean f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f4277h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4278i;
    public final int j;
    public final int k;
    public final int l;
    public final boolean m;

    /* JADX WARN: Multi-variable type inference failed */
    public ub2(int i2, uga ugaVar, int i3, pb2 pb2Var, int i4, String str, String str2) {
        int iB;
        super(i2, ugaVar, i3);
        int i5 = 0;
        this.f = tg0.j(i4, false);
        int i6 = this.d.e;
        int i7 = pb2Var.r;
        ImmutableList immutableList = pb2Var.p;
        int i8 = i6 & (~i7);
        this.g = (i8 & 1) != 0;
        this.f4277h = (i8 & 2) != 0;
        ImmutableList immutableListOf = str2 != null ? ImmutableList.of(str2) : immutableList.isEmpty() ? ImmutableList.of("") : immutableList;
        int i9 = 0;
        while (true) {
            if (i9 >= immutableListOf.size()) {
                iB = 0;
                i9 = Integer.MAX_VALUE;
                break;
            } else {
                iB = cc2.b(this.d, (String) immutableListOf.get(i9), false);
                if (iB > 0) {
                    break;
                } else {
                    i9++;
                }
            }
        }
        this.f4278i = i9;
        this.j = iB;
        int i10 = str2 != null ? 1088 : 0;
        int i11 = this.d.f;
        c2 c2Var = cc2.f424i;
        int iBitCount = (i11 == 0 || i11 != i10) ? Integer.bitCount(i10 & i11) : Integer.MAX_VALUE;
        this.k = iBitCount;
        this.m = (1088 & this.d.f) != 0;
        int iB2 = cc2.b(this.d, str, cc2.e(str) == null);
        this.l = iB2;
        boolean z = iB > 0 || (immutableList.isEmpty() && iBitCount > 0) || this.g || (this.f4277h && iB2 > 0);
        if (tg0.j(i4, pb2Var.z) && z) {
            i5 = 1;
        }
        this.e = i5;
    }

    @Override // defpackage.yb2
    public final int a() {
        return this.e;
    }

    @Override // defpackage.yb2
    public final /* bridge */ /* synthetic */ boolean b(yb2 yb2Var) {
        return false;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final int compareTo(ub2 ub2Var) {
        ri1 ri1VarD = ri1.a.e(this.f, ub2Var.f).d(Integer.valueOf(this.f4278i), Integer.valueOf(ub2Var.f4278i), c2.natural().reverse());
        int i2 = ub2Var.j;
        int i3 = this.j;
        ri1 ri1VarA = ri1VarD.a(i3, i2);
        int i4 = ub2Var.k;
        int i5 = this.k;
        ri1 ri1VarA2 = ri1VarA.a(i5, i4).e(this.g, ub2Var.g).d(Boolean.valueOf(this.f4277h), Boolean.valueOf(ub2Var.f4277h), i3 == 0 ? c2.natural() : c2.natural().reverse()).a(this.l, ub2Var.l);
        if (i5 == 0) {
            ri1VarA2 = ri1VarA2.f(this.m, ub2Var.m);
        }
        return ri1VarA2.g();
    }
}
