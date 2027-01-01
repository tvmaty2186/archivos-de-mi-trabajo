package defpackage;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.c2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class vb2 extends zb2 implements Comparable {
    public final int e;
    public final boolean f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f4368h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4369i;
    public final int j;
    public final int k;
    public final int l;
    public final boolean m;

    /* JADX WARN: Multi-variable type inference failed */
    public vb2(int i2, vga vgaVar, int i3, qb2 qb2Var, int i4, String str) {
        int iB;
        super(i2, vgaVar, i3);
        int i5 = 0;
        this.f = dc2.d(i4, false);
        int i6 = this.d.d;
        int i7 = qb2Var.u;
        ImmutableList immutableList = qb2Var.s;
        int i8 = i6 & (~i7);
        this.g = (i8 & 1) != 0;
        this.f4368h = (i8 & 2) != 0;
        ImmutableList immutableListOf = immutableList.isEmpty() ? ImmutableList.of("") : immutableList;
        int i9 = 0;
        while (true) {
            if (i9 >= immutableListOf.size()) {
                iB = 0;
                i9 = Integer.MAX_VALUE;
                break;
            } else {
                iB = dc2.b(this.d, (String) immutableListOf.get(i9), qb2Var.v);
                if (iB > 0) {
                    break;
                } else {
                    i9++;
                }
            }
        }
        this.f4369i = i9;
        this.j = iB;
        int i10 = this.d.e;
        int i11 = qb2Var.t;
        int iBitCount = (i10 == 0 || i10 != i11) ? Integer.bitCount(i10 & i11) : Integer.MAX_VALUE;
        this.k = iBitCount;
        this.m = (this.d.e & 1088) != 0;
        int iB2 = dc2.b(this.d, str, dc2.f(str) == null);
        this.l = iB2;
        boolean z = iB > 0 || (immutableList.isEmpty() && iBitCount > 0) || this.g || (this.f4368h && iB2 > 0);
        if (dc2.d(i4, qb2Var.K) && z) {
            i5 = 1;
        }
        this.e = i5;
    }

    @Override // defpackage.zb2
    public final int a() {
        return this.e;
    }

    @Override // defpackage.zb2
    public final /* bridge */ /* synthetic */ boolean b(zb2 zb2Var) {
        return false;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final int compareTo(vb2 vb2Var) {
        ri1 ri1VarD = ri1.a.e(this.f, vb2Var.f).d(Integer.valueOf(this.f4369i), Integer.valueOf(vb2Var.f4369i), c2.natural().reverse());
        int i2 = vb2Var.j;
        int i3 = this.j;
        ri1 ri1VarA = ri1VarD.a(i3, i2);
        int i4 = vb2Var.k;
        int i5 = this.k;
        ri1 ri1VarA2 = ri1VarA.a(i5, i4).e(this.g, vb2Var.g).d(Boolean.valueOf(this.f4368h), Boolean.valueOf(vb2Var.f4368h), i3 == 0 ? c2.natural() : c2.natural().reverse()).a(this.l, vb2Var.l);
        if (i5 == 0) {
            ri1VarA2 = ri1VarA2.f(this.m, vb2Var.m);
        }
        return ri1VarA2.g();
    }
}
