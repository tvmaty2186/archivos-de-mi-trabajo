package defpackage;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class y84 {
    public ByteBuffer b;
    public x84 c;
    public final byte[] a = new byte[256];
    public int d = 0;

    public final boolean a() {
        return this.c.b != 0;
    }

    public final x84 b() {
        byte[] bArr;
        if (this.b == null) {
            j2b.h("You must call setData() before parseHeader()");
            return null;
        }
        if (a()) {
            return this.c;
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < 6; i2++) {
            sb.append((char) c());
        }
        boolean zStartsWith = sb.toString().startsWith("GIF");
        x84 x84Var = this.c;
        if (zStartsWith) {
            x84Var.f = this.b.getShort();
            this.c.g = this.b.getShort();
            int iC = c();
            x84 x84Var2 = this.c;
            x84Var2.f4548h = (iC & 128) != 0;
            x84Var2.f4549i = (int) Math.pow(2.0d, (iC & 7) + 1);
            this.c.j = c();
            x84 x84Var3 = this.c;
            c();
            x84Var3.getClass();
            if (this.c.f4548h && !a()) {
                x84 x84Var4 = this.c;
                x84Var4.a = e(x84Var4.f4549i);
                x84 x84Var5 = this.c;
                x84Var5.k = x84Var5.a[x84Var5.j];
            }
        } else {
            x84Var.b = 1;
        }
        if (!a()) {
            boolean z = false;
            while (!z && !a() && this.c.c <= Integer.MAX_VALUE) {
                int iC2 = c();
                if (iC2 == 33) {
                    int iC3 = c();
                    if (iC3 == 1) {
                        f();
                    } else if (iC3 == 249) {
                        this.c.d = new t84();
                        c();
                        int iC4 = c();
                        t84 t84Var = this.c.d;
                        int i3 = (iC4 & 28) >> 2;
                        t84Var.g = i3;
                        if (i3 == 0) {
                            t84Var.g = 1;
                        }
                        t84Var.f = (iC4 & 1) != 0;
                        short s = this.b.getShort();
                        if (s < 2) {
                            s = 10;
                        }
                        t84 t84Var2 = this.c.d;
                        t84Var2.f4182i = s * 10;
                        t84Var2.f4181h = c();
                        c();
                    } else if (iC3 == 254) {
                        f();
                    } else if (iC3 != 255) {
                        f();
                    } else {
                        d();
                        StringBuilder sb2 = new StringBuilder();
                        int i4 = 0;
                        while (true) {
                            bArr = this.a;
                            if (i4 >= 11) {
                                break;
                            }
                            sb2.append((char) bArr[i4]);
                            i4++;
                        }
                        if (sb2.toString().equals("NETSCAPE2.0")) {
                            do {
                                d();
                                if (bArr[0] == 1) {
                                    byte b = bArr[1];
                                    byte b2 = bArr[2];
                                    this.c.getClass();
                                }
                                if (this.d <= 0) {
                                    break;
                                }
                            } while (!a());
                        } else {
                            f();
                        }
                    }
                } else if (iC2 == 44) {
                    x84 x84Var6 = this.c;
                    if (x84Var6.d == null) {
                        x84Var6.d = new t84();
                    }
                    x84Var6.d.a = this.b.getShort();
                    this.c.d.b = this.b.getShort();
                    this.c.d.c = this.b.getShort();
                    this.c.d.d = this.b.getShort();
                    int iC5 = c();
                    boolean z2 = (iC5 & 128) != 0;
                    int iPow = (int) Math.pow(2.0d, (iC5 & 7) + 1);
                    t84 t84Var3 = this.c.d;
                    t84Var3.e = (iC5 & 64) != 0;
                    if (z2) {
                        t84Var3.k = e(iPow);
                    } else {
                        t84Var3.k = null;
                    }
                    this.c.d.j = this.b.position();
                    c();
                    f();
                    if (!a()) {
                        x84 x84Var7 = this.c;
                        x84Var7.c++;
                        x84Var7.e.add(x84Var7.d);
                    }
                } else if (iC2 != 59) {
                    this.c.b = 1;
                } else {
                    z = true;
                }
            }
            x84 x84Var8 = this.c;
            if (x84Var8.c < 0) {
                x84Var8.b = 1;
            }
        }
        return this.c;
    }

    public final int c() {
        try {
            return this.b.get() & 255;
        } catch (Exception unused) {
            this.c.b = 1;
            return 0;
        }
    }

    public final void d() {
        int iC = c();
        this.d = iC;
        if (iC <= 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            try {
                int i3 = this.d;
                if (i2 >= i3) {
                    return;
                }
                int i4 = i3 - i2;
                this.b.get(this.a, i2, i4);
                i2 += i4;
            } catch (Exception unused) {
                this.c.b = 1;
                return;
            }
        }
    }

    public final int[] e(int i2) {
        byte[] bArr = new byte[i2 * 3];
        int[] iArr = null;
        try {
            this.b.get(bArr);
            iArr = new int[256];
            int i3 = 0;
            int i4 = 0;
            while (i3 < i2) {
                int i5 = bArr[i4] & 255;
                int i6 = i4 + 2;
                int i7 = bArr[i4 + 1] & 255;
                i4 += 3;
                int i8 = i3 + 1;
                iArr[i3] = (i7 << 8) | (i5 << 16) | (-16777216) | (bArr[i6] & 255);
                i3 = i8;
            }
            return iArr;
        } catch (BufferUnderflowException unused) {
            this.c.b = 1;
            return iArr;
        }
    }

    public final void f() {
        int iC;
        do {
            iC = c();
            this.b.position(Math.min(this.b.position() + iC, this.b.limit()));
        } while (iC > 0);
    }
}
