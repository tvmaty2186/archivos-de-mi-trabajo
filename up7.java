package defpackage;

import com.facebook.g0;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class up7 implements hla {
    public final s53 a;
    public final b31 b = new b31(new byte[10], 10, 3, (byte) 0);
    public int c = 0;
    public int d;
    public tda e;
    public boolean f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4306h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4307i;
    public int j;
    public boolean k;
    public long l;

    public up7(s53 s53Var) {
        this.a = s53Var;
    }

    @Override // defpackage.hla
    public final void a(int i2, hl7 hl7Var) {
        int i3;
        int i4;
        int i5;
        jna.i(this.e);
        int i6 = i2 & 1;
        s53 s53Var = this.a;
        int i7 = 2;
        int i8 = 0;
        if (i6 != 0) {
            int i9 = this.c;
            if (i9 != 0 && i9 != 1) {
                if (i9 == 2) {
                    hw6.u0();
                } else if (i9 != 3) {
                    g0.e();
                    return;
                } else {
                    if (this.j != -1) {
                        hw6.u0();
                    }
                    s53Var.packetFinished();
                }
            }
            this.c = 1;
            this.d = 0;
        }
        int i10 = i2;
        while (hl7Var.a() > 0) {
            int i11 = this.c;
            if (i11 != 0) {
                b31 b31Var = this.b;
                if (i11 != 1) {
                    if (i11 == i7) {
                        if (b(hl7Var, b31Var.d, Math.min(10, this.f4307i)) && b(hl7Var, null, this.f4307i)) {
                            b31Var.q(i8);
                            this.l = C.TIME_UNSET;
                            if (this.f) {
                                b31Var.t(4);
                                long jI = ((long) b31Var.i(3)) << 30;
                                b31Var.t(1);
                                long jI2 = ((long) (b31Var.i(15) << 15)) | jI;
                                b31Var.t(1);
                                long jI3 = jI2 | ((long) b31Var.i(15));
                                b31Var.t(1);
                                if (!this.f4306h && this.g) {
                                    b31Var.t(4);
                                    long jI4 = ((long) b31Var.i(3)) << 30;
                                    b31Var.t(1);
                                    long jI5 = jI4 | ((long) (b31Var.i(15) << 15));
                                    b31Var.t(1);
                                    long jI6 = jI5 | ((long) b31Var.i(15));
                                    b31Var.t(1);
                                    this.e.b(jI6);
                                    this.f4306h = true;
                                }
                                this.l = this.e.b(jI3);
                            }
                            i10 |= this.k ? 4 : 0;
                            s53Var.b(i10, this.l);
                            this.c = 3;
                            this.d = 0;
                            i8 = 0;
                            i7 = 2;
                        }
                    } else {
                        if (i11 != 3) {
                            g0.e();
                            return;
                        }
                        int iA = hl7Var.a();
                        int i12 = this.j;
                        int i13 = i12 == -1 ? i8 : iA - i12;
                        if (i13 > 0) {
                            iA -= i13;
                            hl7Var.z(hl7Var.b + iA);
                        }
                        s53Var.a(hl7Var);
                        int i14 = this.j;
                        if (i14 != -1) {
                            int i15 = i14 - iA;
                            this.j = i15;
                            if (i15 == 0) {
                                s53Var.packetFinished();
                                this.c = 1;
                                this.d = i8;
                            }
                        }
                    }
                    i3 = i7;
                    i4 = i8;
                } else {
                    i4 = i8;
                    if (b(hl7Var, b31Var.d, 9)) {
                        b31Var.q(i4);
                        if (b31Var.i(24) != 1) {
                            hw6.u0();
                            this.j = -1;
                            i5 = 0;
                            i3 = 2;
                        } else {
                            b31Var.t(8);
                            int i16 = b31Var.i(16);
                            b31Var.t(5);
                            this.k = b31Var.h();
                            i3 = 2;
                            b31Var.t(2);
                            this.f = b31Var.h();
                            this.g = b31Var.h();
                            b31Var.t(6);
                            int i17 = b31Var.i(8);
                            this.f4307i = i17;
                            if (i16 == 0) {
                                this.j = -1;
                            } else {
                                int i18 = (i16 - 3) - i17;
                                this.j = i18;
                                if (i18 < 0) {
                                    hw6.u0();
                                    this.j = -1;
                                }
                            }
                            i5 = 2;
                        }
                        this.c = i5;
                        i4 = 0;
                        this.d = 0;
                    } else {
                        i3 = 2;
                    }
                }
            } else {
                i3 = i7;
                i4 = i8;
                hl7Var.B(hl7Var.a());
            }
            i8 = i4;
            i7 = i3;
        }
    }

    public final boolean b(hl7 hl7Var, byte[] bArr, int i2) {
        int iMin = Math.min(hl7Var.a(), i2 - this.d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            hl7Var.B(iMin);
        } else {
            hl7Var.c(bArr, this.d, iMin);
        }
        int i3 = this.d + iMin;
        this.d = i3;
        return i3 == i2;
    }

    @Override // defpackage.hla
    public final void j(tda tdaVar, gi3 gi3Var, fla flaVar) {
        this.e = tdaVar;
        this.a.c(gi3Var, flaVar);
    }

    @Override // defpackage.hla
    public final void seek() {
        this.c = 0;
        this.d = 0;
        this.f4306h = false;
        this.a.seek();
    }
}
