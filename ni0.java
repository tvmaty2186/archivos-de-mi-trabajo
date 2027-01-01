package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ni0 implements wu5 {
    public final wu5 a;
    public int b = 0;
    public int c = -1;
    public int d = -1;
    public Object e = null;

    public ni0(wu5 wu5Var) {
        this.a = wu5Var;
    }

    public final void a() {
        int i2 = this.b;
        if (i2 == 0) {
            return;
        }
        wu5 wu5Var = this.a;
        if (i2 == 1) {
            wu5Var.p(this.c, this.d);
        } else if (i2 == 2) {
            wu5Var.r(this.c, this.d);
        } else if (i2 == 3) {
            wu5Var.k(this.c, this.d, this.e);
        }
        this.e = null;
        this.b = 0;
    }

    @Override // defpackage.wu5
    public final void k(int i2, int i3, Object obj) {
        int i4;
        int i5;
        int i6;
        if (this.b == 3 && i2 <= (i5 = this.d + (i4 = this.c)) && (i6 = i2 + i3) >= i4 && this.e == obj) {
            this.c = Math.min(i2, i4);
            this.d = Math.max(i5, i6) - this.c;
            return;
        }
        a();
        this.c = i2;
        this.d = i3;
        this.e = obj;
        this.b = 3;
    }

    @Override // defpackage.wu5
    public final void p(int i2, int i3) {
        int i4;
        if (this.b == 1 && i2 >= (i4 = this.c)) {
            int i5 = this.d;
            if (i2 <= i4 + i5) {
                this.d = i5 + i3;
                this.c = Math.min(i2, i4);
                return;
            }
        }
        a();
        this.c = i2;
        this.d = i3;
        this.b = 1;
    }

    @Override // defpackage.wu5
    public final void r(int i2, int i3) {
        int i4;
        if (this.b == 2 && (i4 = this.c) >= i2 && i4 <= i2 + i3) {
            this.d += i3;
            this.c = i2;
        } else {
            a();
            this.c = i2;
            this.d = i3;
            this.b = 2;
        }
    }

    @Override // defpackage.wu5
    public final void t(int i2, int i3) {
        a();
        this.a.t(i2, i3);
    }
}
