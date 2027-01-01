package defpackage;

import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class v61 {
    public final ta0 a;
    public final cha b;
    public final int c;
    public final int d;
    public final long e;
    public int f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4355h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4356i;
    public int j;
    public int k;
    public long l;
    public long[] m;
    public int[] n;

    public v61(int i2, ta0 ta0Var, cha chaVar) {
        int i3 = ta0Var.d;
        this.a = ta0Var;
        int iA = ta0Var.a();
        boolean z = true;
        if (iA != 1 && iA != 2) {
            z = false;
        }
        bxb.h(z);
        int i4 = (((i2 % 10) + 48) << 8) | ((i2 / 10) + 48);
        this.c = (iA == 2 ? 1667497984 : 1651965952) | i4;
        long j = ((long) ta0Var.b) * 1000000;
        long j2 = ta0Var.c;
        int i5 = jya.a;
        this.e = jya.W(i3, j, j2, RoundingMode.DOWN);
        this.b = chaVar;
        this.d = iA == 2 ? i4 | 1650720768 : -1;
        this.l = -1L;
        this.m = new long[512];
        this.n = new int[512];
        this.f = i3;
    }

    public final q99 a(int i2) {
        return new q99((this.e / ((long) this.f)) * ((long) this.n[i2]), this.m[i2]);
    }

    public final k99 b(long j) {
        if (this.k == 0) {
            q99 q99Var = new q99(0L, this.l);
            return new k99(q99Var, q99Var);
        }
        int i2 = (int) (j / (this.e / ((long) this.f)));
        int iD = jya.d(this.n, i2, true, true);
        if (this.n[iD] == i2) {
            q99 q99VarA = a(iD);
            return new k99(q99VarA, q99VarA);
        }
        q99 q99VarA2 = a(iD);
        int i3 = iD + 1;
        return i3 < this.m.length ? new k99(q99VarA2, a(i3)) : new k99(q99VarA2, q99VarA2);
    }
}
