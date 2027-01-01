package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ea2 {
    public final String a;
    public int b;
    public long c;
    public final xe6 d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ ga2 g;

    public ea2(ga2 ga2Var, String str, int i2, xe6 xe6Var) {
        this.g = ga2Var;
        this.a = str;
        this.b = i2;
        this.c = xe6Var == null ? -1L : xe6Var.d;
        if (xe6Var == null || !xe6Var.b()) {
            return;
        }
        this.d = xe6Var;
    }

    public final boolean a(ak akVar) {
        xe6 xe6Var = akVar.d;
        lda ldaVar = akVar.b;
        if (xe6Var == null) {
            return this.b != akVar.c;
        }
        long j = this.c;
        if (j == -1) {
            return false;
        }
        if (xe6Var.d > j) {
            return true;
        }
        xe6 xe6Var2 = this.d;
        if (xe6Var2 == null) {
            return false;
        }
        int i2 = xe6Var2.b;
        int iB = ldaVar.b(xe6Var.a);
        int iB2 = ldaVar.b(xe6Var2.a);
        if (xe6Var.d < xe6Var2.d || iB < iB2) {
            return false;
        }
        if (iB > iB2) {
            return true;
        }
        if (!xe6Var.b()) {
            int i3 = xe6Var.e;
            return i3 == -1 || i3 > i2;
        }
        int i4 = xe6Var.b;
        int i5 = xe6Var.c;
        if (i4 <= i2) {
            return i4 == i2 && i5 > xe6Var2.c;
        }
        return true;
    }

    public final boolean b(lda ldaVar, lda ldaVar2) {
        xe6 xe6Var;
        int i2 = this.b;
        if (i2 < ldaVar.o()) {
            ga2 ga2Var = this.g;
            ida idaVar = ga2Var.a;
            ldaVar.n(i2, idaVar);
            int i3 = idaVar.m;
            while (true) {
                if (i3 > idaVar.n) {
                    i2 = -1;
                    break;
                }
                int iB = ldaVar2.b(ldaVar.l(i3));
                if (iB != -1) {
                    i2 = ldaVar2.f(iB, ga2Var.b, false).c;
                    break;
                }
                i3++;
            }
        } else if (i2 >= ldaVar2.o()) {
            i2 = -1;
            break;
        }
        this.b = i2;
        return i2 != -1 && ((xe6Var = this.d) == null || ldaVar2.b(xe6Var.a) != -1);
    }
}
