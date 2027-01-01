package defpackage;

import com.facebook.g0;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class tp7 implements gla {
    public final r53 a;
    public final b31 b = new b31(new byte[10], 10, 2, (byte) 0);
    public int c = 0;
    public int d;
    public sda e;
    public boolean f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4221h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4222i;
    public int j;
    public boolean k;
    public long l;

    public tp7(r53 r53Var) {
        this.a = r53Var;
    }

    @Override // defpackage.gla
    public final void a(int i2, gl7 gl7Var) {
        bxb.n(this.e);
        int i3 = i2 & 1;
        int i4 = -1;
        int i5 = 2;
        r53 r53Var = this.a;
        if (i3 != 0) {
            int i6 = this.c;
            if (i6 != 0 && i6 != 1) {
                if (i6 == 2) {
                    te6.J0("Unexpected start indicator reading extended header");
                } else {
                    if (i6 != 3) {
                        g0.e();
                        return;
                    }
                    if (this.j != -1) {
                        te6.J0("Unexpected start indicator: expected " + this.j + " more bytes");
                    }
                    r53Var.k(gl7Var.c == 0);
                }
            }
            this.c = 1;
            this.d = 0;
        }
        int i7 = i2;
        while (gl7Var.a() > 0) {
            int i8 = this.c;
            if (i8 != 0) {
                b31 b31Var = this.b;
                if (i8 != 1) {
                    if (i8 == i5) {
                        if (b(gl7Var, b31Var.d, Math.min(10, this.f4222i)) && b(gl7Var, null, this.f4222i)) {
                            b31Var.q(0);
                            this.l = C.TIME_UNSET;
                            if (this.f) {
                                b31Var.t(4);
                                long jI = ((long) b31Var.i(3)) << 30;
                                b31Var.t(1);
                                long jI2 = ((long) (b31Var.i(15) << 15)) | jI;
                                b31Var.t(1);
                                long jI3 = jI2 | ((long) b31Var.i(15));
                                b31Var.t(1);
                                if (!this.f4221h && this.g) {
                                    b31Var.t(4);
                                    long jI4 = ((long) b31Var.i(3)) << 30;
                                    b31Var.t(1);
                                    long jI5 = jI4 | ((long) (b31Var.i(15) << 15));
                                    b31Var.t(1);
                                    long jI6 = jI5 | ((long) b31Var.i(15));
                                    b31Var.t(1);
                                    this.e.b(jI6);
                                    this.f4221h = true;
                                }
                                this.l = this.e.b(jI3);
                            }
                            i7 |= this.k ? 4 : 0;
                            r53Var.b(i7, this.l);
                            this.c = 3;
                            this.d = 0;
                        }
                    } else {
                        if (i8 != 3) {
                            g0.e();
                            return;
                        }
                        int iA = gl7Var.a();
                        int i9 = this.j;
                        int i10 = i9 == i4 ? 0 : iA - i9;
                        if (i10 > 0) {
                            iA -= i10;
                            gl7Var.E(gl7Var.b + iA);
                        }
                        r53Var.i(gl7Var);
                        int i11 = this.j;
                        if (i11 != i4) {
                            int i12 = i11 - iA;
                            this.j = i12;
                            if (i12 == 0) {
                                r53Var.k(false);
                                this.c = 1;
                                this.d = 0;
                            }
                        }
                    }
                } else if (b(gl7Var, b31Var.d, 9)) {
                    this.c = c() ? 2 : 0;
                    this.d = 0;
                }
            } else {
                gl7Var.G(gl7Var.a());
            }
            i4 = -1;
            i5 = 2;
        }
    }

    public final boolean b(gl7 gl7Var, byte[] bArr, int i2) {
        int iMin = Math.min(gl7Var.a(), i2 - this.d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            gl7Var.G(iMin);
        } else {
            gl7Var.e(bArr, this.d, iMin);
        }
        int i3 = this.d + iMin;
        this.d = i3;
        return i3 == i2;
    }

    public final boolean c() {
        b31 b31Var = this.b;
        b31Var.q(0);
        int i2 = b31Var.i(24);
        if (i2 != 1) {
            ij6.t(i2, "Unexpected start code prefix: ");
            this.j = -1;
            return false;
        }
        b31Var.t(8);
        int i3 = b31Var.i(16);
        b31Var.t(5);
        this.k = b31Var.h();
        b31Var.t(2);
        this.f = b31Var.h();
        this.g = b31Var.h();
        b31Var.t(6);
        int i4 = b31Var.i(8);
        this.f4222i = i4;
        if (i3 == 0) {
            this.j = -1;
            return true;
        }
        int i5 = (i3 - 3) - i4;
        this.j = i5;
        if (i5 < 0) {
            te6.J0("Found negative packet payload size: " + this.j);
            this.j = -1;
        }
        return true;
    }

    @Override // defpackage.gla
    public final void k(sda sdaVar, fi3 fi3Var, fla flaVar) {
        this.e = sdaVar;
        this.a.j(fi3Var, flaVar);
    }

    @Override // defpackage.gla
    public final void seek() {
        this.c = 0;
        this.d = 0;
        this.f4221h = false;
        this.a.seek();
    }
}
