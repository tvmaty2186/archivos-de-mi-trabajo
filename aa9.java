package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class aa9 {
    public final byte[] a;
    public int b;
    public int c;
    public uq8 d;
    public boolean e;
    public aa9 f;
    public aa9 g;

    public aa9() {
        this.a = new byte[8192];
        this.e = true;
        this.d = null;
    }

    public final int a() {
        return this.a.length - this.c;
    }

    public final int b() {
        return this.c - this.b;
    }

    public final byte c(int i2) {
        return this.a[this.b + i2];
    }

    public final aa9 d() {
        aa9 aa9Var = this.f;
        aa9 aa9Var2 = this.g;
        if (aa9Var2 != null) {
            aa9Var2.getClass();
            aa9Var2.f = this.f;
        }
        aa9 aa9Var3 = this.f;
        if (aa9Var3 != null) {
            aa9Var3.getClass();
            aa9Var3.g = this.g;
        }
        this.f = null;
        this.g = null;
        return aa9Var;
    }

    public final void e(aa9 aa9Var) {
        aa9Var.getClass();
        aa9Var.g = this;
        aa9Var.f = this.f;
        aa9 aa9Var2 = this.f;
        if (aa9Var2 != null) {
            aa9Var2.g = aa9Var;
        }
        this.f = aa9Var;
    }

    public final aa9 f() {
        uq8 uq8Var = this.d;
        if (uq8Var == null) {
            aa9 aa9Var = ka9.a;
            uq8Var = new uq8();
            this.d = uq8Var;
        }
        int i2 = this.b;
        int i3 = this.c;
        uq8.a.incrementAndGet(uq8Var);
        Unit unit = Unit.a;
        return new aa9(this.a, i2, i3, uq8Var);
    }

    public final void g(aa9 aa9Var, int i2) {
        aa9Var.getClass();
        byte[] bArr = aa9Var.a;
        if (!aa9Var.e) {
            j2b.h("only owner can write");
            return;
        }
        if (aa9Var.c + i2 > 8192) {
            uq8 uq8Var = aa9Var.d;
            if (uq8Var != null ? uq8Var.a() : false) {
                gx8.c();
                return;
            }
            int i3 = aa9Var.c;
            int i4 = aa9Var.b;
            if ((i3 + i2) - i4 > 8192) {
                gx8.c();
                return;
            } else {
                lz.e(0, i4, i3, bArr, bArr);
                aa9Var.c -= aa9Var.b;
                aa9Var.b = 0;
            }
        }
        int i5 = aa9Var.c;
        int i6 = this.b;
        lz.e(i5, i6, i6 + i2, this.a, bArr);
        aa9Var.c += i2;
        this.b += i2;
    }

    public aa9(byte[] bArr, int i2, int i3, uq8 uq8Var) {
        this.a = bArr;
        this.b = i2;
        this.c = i3;
        this.d = uq8Var;
        this.e = false;
    }
}
