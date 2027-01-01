package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class p98 {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final z64 f3864h;

    public p98(z64 z64Var) {
        z64Var.getClass();
        this.f3864h = z64Var;
        this.c = 0;
        this.b = 0;
        this.d = 0;
        this.f = 0;
        this.e = 0;
        this.a = 0;
    }

    public final boolean a(b38 b38Var) throws Throwable {
        int i2;
        int i3 = this.e;
        while (this.a != 6 && (i2 = b38Var.read()) != -1) {
            try {
                int i4 = this.c;
                this.c = i4 + 1;
                if (this.g) {
                    this.a = 6;
                    this.g = false;
                    return false;
                }
                int i5 = this.a;
                if (i5 != 0) {
                    if (i5 != 1) {
                        if (i5 != 2) {
                            if (i5 != 3) {
                                if (i5 == 4) {
                                    this.a = 5;
                                } else if (i5 != 5) {
                                    gf8.n(false);
                                } else {
                                    int i6 = ((this.b << 8) + i2) - 2;
                                    hw6.q0(b38Var, i6);
                                    this.c += i6;
                                    this.a = 2;
                                }
                            } else if (i2 == 255) {
                                this.a = 3;
                            } else if (i2 == 0) {
                                this.a = 2;
                            } else if (i2 == 217) {
                                this.g = true;
                                int i7 = i4 - 1;
                                int i8 = this.d;
                                if (i8 > 0) {
                                    this.f = i7;
                                }
                                this.d = i8 + 1;
                                this.e = i8;
                                this.a = 2;
                            } else {
                                if (i2 == 218) {
                                    int i9 = i4 - 1;
                                    int i10 = this.d;
                                    if (i10 > 0) {
                                        this.f = i9;
                                    }
                                    this.d = i10 + 1;
                                    this.e = i10;
                                }
                                if (i2 == 1 || ((i2 >= 208 && i2 <= 215) || i2 == 217 || i2 == 216)) {
                                    this.a = 2;
                                } else {
                                    this.a = 4;
                                }
                            }
                        } else if (i2 == 255) {
                            this.a = 3;
                        }
                    } else if (i2 == 216) {
                        this.a = 2;
                    } else {
                        this.a = 6;
                    }
                } else if (i2 == 255) {
                    this.a = 1;
                } else {
                    this.a = 6;
                }
                this.b = i2;
            } catch (IOException e) {
                c94.y(e);
                throw null;
            }
        }
        return (this.a == 6 || this.e == i3) ? false : true;
    }

    public final boolean b(o83 o83Var) {
        if (this.a == 6 || o83Var.k() <= this.c) {
            return false;
        }
        InputStream inputStreamH = o83Var.h();
        inputStreamH.getClass();
        z64 z64Var = this.f3864h;
        b38 b38Var = new b38(inputStreamH, (byte[]) z64Var.get(16384), z64Var);
        try {
            try {
                hw6.q0(b38Var, this.c);
                boolean zA = a(b38Var);
                eb1.b(b38Var);
                return zA;
            } catch (IOException e) {
                c94.y(e);
                throw null;
            }
        } catch (Throwable th) {
            eb1.b(b38Var);
            throw th;
        }
    }
}
