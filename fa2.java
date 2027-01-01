package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class fa2 {
    public final String a;
    public int b;
    public long c;
    public final ye6 d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ ha2 g;

    public fa2(ha2 ha2Var, String str, int i2, ye6 ye6Var) {
        this.g = ha2Var;
        this.a = str;
        this.b = i2;
        this.c = ye6Var == null ? -1L : ye6Var.d;
        if (ye6Var == null || !ye6Var.a()) {
            return;
        }
        this.d = ye6Var;
    }

    public final boolean a(bk bkVar) {
        ye6 ye6Var = bkVar.d;
        kda kdaVar = bkVar.b;
        if (ye6Var == null) {
            return this.b != bkVar.c;
        }
        long j = this.c;
        if (j == -1) {
            return false;
        }
        if (ye6Var.d > j) {
            return true;
        }
        ye6 ye6Var2 = this.d;
        if (ye6Var2 == null) {
            return false;
        }
        int i2 = ye6Var2.b;
        int iB = kdaVar.b(ye6Var.a);
        int iB2 = kdaVar.b(ye6Var2.a);
        if (ye6Var.d < ye6Var2.d || iB < iB2) {
            return false;
        }
        if (iB > iB2) {
            return true;
        }
        if (!ye6Var.a()) {
            int i3 = ye6Var.e;
            return i3 == -1 || i3 > i2;
        }
        int i4 = ye6Var.b;
        int i5 = ye6Var.c;
        if (i4 <= i2) {
            return i4 == i2 && i5 > ye6Var2.c;
        }
        return true;
    }

    public final boolean b(kda kdaVar, kda kdaVar2) {
        ye6 ye6Var;
        int i2 = this.b;
        if (i2 < kdaVar.o()) {
            ha2 ha2Var = this.g;
            jda jdaVar = ha2Var.a;
            kdaVar.n(i2, jdaVar);
            int i3 = jdaVar.n;
            while (true) {
                if (i3 > jdaVar.o) {
                    i2 = -1;
                    break;
                }
                int iB = kdaVar2.b(kdaVar.l(i3));
                if (iB != -1) {
                    i2 = kdaVar2.f(iB, ha2Var.b, false).c;
                    break;
                }
                i3++;
            }
        } else if (i2 >= kdaVar2.o()) {
            i2 = -1;
            break;
        }
        this.b = i2;
        return i2 != -1 && ((ye6Var = this.d) == null || kdaVar2.b(ye6Var.a) != -1);
    }
}
