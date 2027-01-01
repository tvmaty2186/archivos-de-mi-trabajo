package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ba9 {
    public final byte[] a;
    public int b;
    public int c;
    public boolean d;
    public final boolean e;
    public ba9 f;
    public ba9 g;

    public ba9(byte[] bArr, int i2, int i3, boolean z, boolean z2) {
        bArr.getClass();
        this.a = bArr;
        this.b = i2;
        this.c = i3;
        this.d = z;
        this.e = z2;
    }

    public final ba9 a() {
        ba9 ba9Var = this.f;
        if (ba9Var == this) {
            ba9Var = null;
        }
        ba9 ba9Var2 = this.g;
        ba9Var2.getClass();
        ba9Var2.f = this.f;
        ba9 ba9Var3 = this.f;
        ba9Var3.getClass();
        ba9Var3.g = this.g;
        this.f = null;
        this.g = null;
        return ba9Var;
    }

    public final void b(ba9 ba9Var) {
        ba9Var.getClass();
        ba9Var.g = this;
        ba9Var.f = this.f;
        ba9 ba9Var2 = this.f;
        ba9Var2.getClass();
        ba9Var2.g = ba9Var;
        this.f = ba9Var;
    }

    public final ba9 c() {
        this.d = true;
        return new ba9(this.a, this.b, this.c, true, false);
    }

    public final void d(ba9 ba9Var, int i2) {
        ba9Var.getClass();
        byte[] bArr = ba9Var.a;
        if (!ba9Var.e) {
            j2b.h("only owner can write");
            return;
        }
        int i3 = ba9Var.c;
        int i4 = i3 + i2;
        if (i4 > 8192) {
            if (ba9Var.d) {
                gx8.c();
                return;
            }
            int i5 = ba9Var.b;
            if (i4 - i5 > 8192) {
                gx8.c();
                return;
            } else {
                lz.e(0, i5, i3, bArr, bArr);
                ba9Var.c -= ba9Var.b;
                ba9Var.b = 0;
            }
        }
        int i6 = ba9Var.c;
        int i7 = this.b;
        lz.e(i6, i7, i7 + i2, this.a, bArr);
        ba9Var.c += i2;
        this.b += i2;
    }

    public ba9() {
        this.a = new byte[8192];
        this.e = true;
        this.d = false;
    }
}
