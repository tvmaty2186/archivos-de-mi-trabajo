package defpackage;

import io.bidmachine.media3.common.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class os8 {
    public boolean a;
    public boolean b;
    public int c;
    public int d;
    public Object e;
    public Object f;

    public static void b(tg0 tg0Var) {
        int i2 = tg0Var.f4197h;
        if (i2 == 2) {
            bxb.m(i2 == 2);
            tg0Var.f4197h = 1;
            tg0Var.r();
        }
    }

    public static boolean h(tg0 tg0Var) {
        return tg0Var.f4197h != 0;
    }

    public static void m(tg0 tg0Var, long j) {
        tg0Var.n = true;
        if (tg0Var instanceof taa) {
            taa taaVar = (taa) tg0Var;
            bxb.m(taaVar.n);
            taaVar.J = j;
        }
    }

    public void a(tg0 tg0Var, m92 m92Var) {
        bxb.m(((tg0) this.e) == tg0Var || ((tg0) this.f) == tg0Var);
        if (h(tg0Var)) {
            if (tg0Var == ((tg0) m92Var.f)) {
                m92Var.g = null;
                m92Var.f = null;
                m92Var.b = true;
            }
            b(tg0Var);
            bxb.m(tg0Var.f4197h == 1);
            tg0Var.c.j();
            tg0Var.f4197h = 0;
            tg0Var.f4198i = null;
            tg0Var.j = null;
            tg0Var.n = false;
            tg0Var.l();
        }
    }

    public int c() {
        boolean zH = h((tg0) this.e);
        tg0 tg0Var = (tg0) this.f;
        return (zH ? 1 : 0) + ((tg0Var == null || !h(tg0Var)) ? 0 : 1);
    }

    public tg0 d(le6 le6Var) {
        w49 w49Var;
        if (le6Var != null && (w49Var = le6Var.c[this.c]) != null) {
            tg0 tg0Var = (tg0) this.e;
            if (tg0Var.f4198i == w49Var) {
                return tg0Var;
            }
            tg0 tg0Var2 = (tg0) this.f;
            if (tg0Var2 != null && tg0Var2.f4198i == w49Var) {
                return tg0Var2;
            }
        }
        return null;
    }

    public boolean e(le6 le6Var, tg0 tg0Var) {
        int i2 = this.c;
        if (tg0Var == null) {
            return true;
        }
        w49 w49Var = le6Var.c[i2];
        w49 w49Var2 = tg0Var.f4198i;
        if (w49Var2 == null) {
            return true;
        }
        if (w49Var2 == w49Var) {
            if (w49Var == null || tg0Var.h()) {
                return true;
            }
            le6 le6Var2 = le6Var.m;
            if (le6Var.g.g && le6Var2 != null && le6Var2.e && ((tg0Var instanceof taa) || (tg0Var instanceof dk6) || tg0Var.m >= le6Var2.e())) {
                return true;
            }
        }
        le6 le6Var3 = le6Var.m;
        return le6Var3 != null && le6Var3.c[i2] == tg0Var.f4198i;
    }

    public boolean f() {
        int i2 = this.d;
        return i2 == 2 || i2 == 4 || i2 == 3;
    }

    public boolean g() {
        int i2 = this.d;
        if (i2 == 0 || i2 == 2 || i2 == 4) {
            return h((tg0) this.e);
        }
        tg0 tg0Var = (tg0) this.f;
        tg0Var.getClass();
        return tg0Var.f4197h != 0;
    }

    public boolean i(int i2) {
        int i3 = this.c;
        int i4 = this.d;
        return ((i4 == 2 || i4 == 4) && i2 == i3) || (i4 == 3 && i2 != i3);
    }

    public void j(boolean z) {
        if (z) {
            if (this.a) {
                tg0 tg0Var = (tg0) this.e;
                bxb.m(tg0Var.f4197h == 0);
                tg0Var.c.j();
                tg0Var.p();
                this.a = false;
                return;
            }
            return;
        }
        if (this.b) {
            tg0 tg0Var2 = (tg0) this.f;
            tg0Var2.getClass();
            bxb.m(tg0Var2.f4197h == 0);
            tg0Var2.c.j();
            tg0Var2.p();
            this.b = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int k(tg0 tg0Var, le6 le6Var, rha rhaVar, m92 m92Var) {
        int i2;
        tg0 tg0Var2 = (tg0) this.e;
        int i3 = this.c;
        if (tg0Var == null || tg0Var.f4197h == 0 || (tg0Var == tg0Var2 && ((i2 = this.d) == 2 || i2 == 4))) {
            return 1;
        }
        if (tg0Var == ((tg0) this.f) && this.d == 3) {
            return 1;
        }
        Object[] objArr = tg0Var.f4198i != le6Var.c[i3];
        boolean zL = rhaVar.l(i3);
        if (!zL || objArr != false) {
            if (!tg0Var.n) {
                fg3 fg3Var = ((fg3[]) rhaVar.e)[i3];
                int length = fg3Var != null ? fg3Var.length() : 0;
                b[] bVarArr = new b[length];
                for (int i4 = 0; i4 < length; i4++) {
                    fg3Var.getClass();
                    bVarArr[i4] = fg3Var.getFormat(i4);
                }
                w49 w49Var = le6Var.c[i3];
                w49Var.getClass();
                tg0Var.v(bVarArr, w49Var, le6Var.e(), le6Var.p, le6Var.g.a);
                return 3;
            }
            if (!tg0Var.i()) {
                return 0;
            }
            a(tg0Var, m92Var);
            if (!zL || f()) {
                j(tg0Var == tg0Var2);
                return 1;
            }
        }
        return 1;
    }

    public void l() {
        if (!h((tg0) this.e)) {
            j(true);
        }
        tg0 tg0Var = (tg0) this.f;
        if (tg0Var == null || tg0Var.f4197h != 0) {
            return;
        }
        j(false);
    }

    public void n() {
        int i2;
        tg0 tg0Var = (tg0) this.e;
        int i3 = tg0Var.f4197h;
        if (i3 == 1 && this.d != 4) {
            bxb.m(i3 == 1);
            tg0Var.f4197h = 2;
            tg0Var.q();
            return;
        }
        tg0 tg0Var2 = (tg0) this.f;
        if (tg0Var2 == null || (i2 = tg0Var2.f4197h) != 1 || this.d == 3) {
            return;
        }
        bxb.m(i2 == 1);
        tg0Var2.f4197h = 2;
        tg0Var2.q();
    }
}
