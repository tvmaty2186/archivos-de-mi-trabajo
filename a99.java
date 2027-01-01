package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a99 implements gla {
    public final y89 a;
    public final gl7 b = new gl7(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public a99(y89 y89Var) {
        this.a = y89Var;
    }

    @Override // defpackage.gla
    public final void a(int i2, gl7 gl7Var) {
        int iT;
        boolean z = (i2 & 1) != 0;
        if (z) {
            iT = gl7Var.b + gl7Var.t();
        } else {
            iT = -1;
        }
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            gl7Var.F(iT);
            this.d = 0;
        }
        while (gl7Var.a() > 0) {
            int i3 = this.d;
            gl7 gl7Var2 = this.b;
            if (i3 < 3) {
                if (i3 == 0) {
                    int iT2 = gl7Var.t();
                    gl7Var.F(gl7Var.b - 1);
                    if (iT2 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int iMin = Math.min(gl7Var.a(), 3 - this.d);
                gl7Var.e(gl7Var2.a, this.d, iMin);
                int i4 = this.d + iMin;
                this.d = i4;
                if (i4 == 3) {
                    gl7Var2.F(0);
                    gl7Var2.E(3);
                    gl7Var2.G(1);
                    int iT3 = gl7Var2.t();
                    int iT4 = gl7Var2.t();
                    this.e = (iT3 & 128) != 0;
                    int i5 = (((iT3 & 15) << 8) | iT4) + 3;
                    this.c = i5;
                    byte[] bArr = gl7Var2.a;
                    if (bArr.length < i5) {
                        gl7Var2.b(Math.min(4098, Math.max(i5, bArr.length * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(gl7Var.a(), this.c - this.d);
                gl7Var.e(gl7Var2.a, this.d, iMin2);
                int i6 = this.d + iMin2;
                this.d = i6;
                int i7 = this.c;
                if (i6 != i7) {
                    continue;
                } else {
                    if (!this.e) {
                        gl7Var2.E(i7);
                    } else {
                        if (jya.n(0, i7, -1, gl7Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        gl7Var2.E(this.c - 4);
                    }
                    gl7Var2.F(0);
                    this.a.i(gl7Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override // defpackage.gla
    public final void k(sda sdaVar, fi3 fi3Var, fla flaVar) {
        this.a.k(sdaVar, fi3Var, flaVar);
        this.f = true;
    }

    @Override // defpackage.gla
    public final void seek() {
        this.f = true;
    }
}
