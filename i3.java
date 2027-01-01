package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.bidmachine.media3.common.b;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class i3 implements r53 {
    public final /* synthetic */ int a;
    public final b31 b;
    public final gl7 c;
    public final String d;
    public final int e;
    public final String f;
    public String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public cha f2987h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2988i;
    public int j;
    public boolean k;
    public long l;
    public b m;
    public int n;
    public long o;

    public i3(String str, int i2, String str2, int i3) {
        this.a = i3;
        switch (i3) {
            case 1:
                b31 b31Var = new b31(new byte[16], 16, 2, (byte) 0);
                this.b = b31Var;
                this.c = new gl7(b31Var.d);
                this.f2988i = 0;
                this.j = 0;
                this.k = false;
                this.o = C.TIME_UNSET;
                this.d = str;
                this.e = i2;
                this.f = str2;
                break;
            default:
                b31 b31Var2 = new b31(new byte[128], 128, 2, (byte) 0);
                this.b = b31Var2;
                this.c = new gl7(b31Var2.d);
                this.f2988i = 0;
                this.o = C.TIME_UNSET;
                this.d = str;
                this.e = i2;
                this.f = str2;
                break;
        }
    }

    @Override // defpackage.r53, defpackage.s53
    public final void b(int i2, long j) {
        switch (this.a) {
            case 0:
                this.o = j;
                break;
            default:
                this.o = j;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:183:0x0369  */
    /* JADX WARN: Code duplicated, block: B:186:0x0377  */
    /* JADX WARN: Code duplicated, block: B:188:0x037f  */
    /* JADX WARN: Code duplicated, block: B:195:0x0395 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:196:0x0397  */
    /* JADX WARN: Code duplicated, block: B:197:0x039c  */
    /* JADX WARN: Code duplicated, block: B:199:0x039f  */
    /* JADX WARN: Code duplicated, block: B:201:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:202:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:204:0x03b1  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.r53
    public final void i(gl7 gl7Var) {
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        long j;
        gl7Var = gl7Var;
        int i21 = this.a;
        int i22 = this.e;
        String str2 = this.d;
        String str3 = this.f;
        b31 b31Var = this.b;
        long j2 = C.TIME_UNSET;
        int i23 = 0;
        int i24 = 1;
        int i25 = 2;
        gl7 gl7Var2 = this.c;
        int i26 = 16;
        switch (i21) {
            case 0:
                bxb.n(this.f2987h);
                while (gl7Var.a() > 0) {
                    int i27 = this.f2988i;
                    if (i27 == 0) {
                        while (true) {
                            if (gl7Var.a() <= 0) {
                                i23 = 0;
                                i24 = 1;
                                i25 = 2;
                                break;
                            } else if (this.k) {
                                int iT = gl7Var.t();
                                if (iT == 119) {
                                    this.k = false;
                                    i24 = 1;
                                    this.f2988i = 1;
                                    byte[] bArr = gl7Var2.a;
                                    bArr[0] = 11;
                                    bArr[1] = 119;
                                    this.j = 2;
                                    i25 = 2;
                                    i23 = 0;
                                    break;
                                }
                                this.k = iT == 11;
                            } else {
                                this.k = gl7Var.t() == 11;
                            }
                        }
                    } else if (i27 == i24) {
                        byte[] bArr2 = gl7Var2.a;
                        int iMin = Math.min(gl7Var.a(), 128 - this.j);
                        gl7Var.e(bArr2, this.j, iMin);
                        int i28 = this.j + iMin;
                        this.j = i28;
                        if (i28 == 128) {
                            b31Var.q(i23);
                            int[] iArr = jr0.d;
                            int[] iArr2 = jr0.b;
                            int iG = b31Var.g();
                            b31Var.t(40);
                            int i29 = b31Var.i(5) > 10 ? i24 : 0;
                            b31Var.q(iG);
                            if (i29 != 0) {
                                b31Var.t(i26);
                                int i30 = b31Var.i(i25);
                                if (i30 == 0) {
                                    i8 = 0;
                                } else if (i30 != i24) {
                                    i8 = i30 != i25 ? -1 : i25;
                                } else {
                                    i8 = i24;
                                }
                                b31Var.t(3);
                                i6 = (b31Var.i(11) + i24) * i25;
                                int i31 = b31Var.i(i25);
                                if (i31 == 3) {
                                    i7 = jr0.c[b31Var.i(i25)];
                                    i9 = 3;
                                    i10 = 6;
                                } else {
                                    int i32 = b31Var.i(i25);
                                    int i33 = jr0.a[i32];
                                    i7 = iArr2[i31];
                                    i9 = i32;
                                    i10 = i33;
                                }
                                i5 = i10 * 256;
                                int i34 = (i6 * i7) / (i10 * 32);
                                int i35 = b31Var.i(3);
                                boolean zH = b31Var.h();
                                int i36 = iArr[i35] + (zH ? 1 : 0);
                                b31Var.t(10);
                                if (b31Var.h()) {
                                    b31Var.t(8);
                                }
                                if (i35 == 0) {
                                    b31Var.t(5);
                                    if (b31Var.h()) {
                                        b31Var.t(8);
                                    }
                                }
                                if (i8 == 1 && b31Var.h()) {
                                    b31Var.t(16);
                                }
                                if (b31Var.h()) {
                                    if (i35 > 2) {
                                        b31Var.t(2);
                                    }
                                    if ((i35 & 1) == 0 || i35 <= 2) {
                                        i16 = 6;
                                    } else {
                                        i16 = 6;
                                        b31Var.t(6);
                                    }
                                    if ((i35 & 4) != 0) {
                                        b31Var.t(i16);
                                    }
                                    if (zH && b31Var.h()) {
                                        b31Var.t(5);
                                    }
                                    if (i8 == 0) {
                                        if (b31Var.h()) {
                                            i17 = 6;
                                            b31Var.t(6);
                                        } else {
                                            i17 = 6;
                                        }
                                        if (i35 == 0 && b31Var.h()) {
                                            b31Var.t(i17);
                                        }
                                        if (b31Var.h()) {
                                            b31Var.t(i17);
                                        }
                                        i11 = i36;
                                        int i37 = b31Var.i(2);
                                        if (i37 == 1) {
                                            b31Var.t(5);
                                        } else if (i37 == 2) {
                                            b31Var.t(12);
                                        } else {
                                            if (i37 == 3) {
                                                int i38 = b31Var.i(5);
                                                if (b31Var.h()) {
                                                    b31Var.t(5);
                                                    if (b31Var.h()) {
                                                        i19 = 4;
                                                        b31Var.t(4);
                                                    } else {
                                                        i19 = 4;
                                                    }
                                                    if (b31Var.h()) {
                                                        b31Var.t(i19);
                                                    }
                                                    if (b31Var.h()) {
                                                        b31Var.t(i19);
                                                    }
                                                    if (b31Var.h()) {
                                                        b31Var.t(i19);
                                                    }
                                                    if (b31Var.h()) {
                                                        b31Var.t(i19);
                                                    }
                                                    if (b31Var.h()) {
                                                        b31Var.t(i19);
                                                    }
                                                    if (b31Var.h()) {
                                                        b31Var.t(i19);
                                                    }
                                                    if (b31Var.h()) {
                                                        if (b31Var.h()) {
                                                            b31Var.t(i19);
                                                        }
                                                        if (b31Var.h()) {
                                                            b31Var.t(i19);
                                                        }
                                                    }
                                                }
                                                if (b31Var.h()) {
                                                    b31Var.t(5);
                                                    if (b31Var.h()) {
                                                        b31Var.t(7);
                                                        if (b31Var.h()) {
                                                            b31Var.t(8);
                                                            i18 = 2;
                                                        } else {
                                                            i18 = 2;
                                                        }
                                                    } else {
                                                        i18 = 2;
                                                    }
                                                } else {
                                                    i18 = 2;
                                                }
                                                b31Var.t((i38 + i18) * 8);
                                                b31Var.c();
                                            }
                                            if (i35 < i18) {
                                                if (b31Var.h()) {
                                                    b31Var.t(14);
                                                }
                                                if (i35 == 0 && b31Var.h()) {
                                                    b31Var.t(14);
                                                }
                                            }
                                            i12 = i9;
                                            if (b31Var.h()) {
                                                if (i12 == 0) {
                                                    b31Var.t(5);
                                                } else {
                                                    for (i20 = 0; i20 < i10; i20++) {
                                                        if (b31Var.h()) {
                                                            b31Var.t(5);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        i18 = 2;
                                        if (i35 < i18) {
                                            if (b31Var.h()) {
                                                b31Var.t(14);
                                            }
                                            if (i35 == 0) {
                                                b31Var.t(14);
                                            }
                                        }
                                        i12 = i9;
                                        if (b31Var.h()) {
                                            if (i12 == 0) {
                                                b31Var.t(5);
                                            } else {
                                                while (i20 < i10) {
                                                    if (b31Var.h()) {
                                                        b31Var.t(5);
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        i11 = i36;
                                        i12 = i9;
                                    }
                                } else {
                                    i11 = i36;
                                    i12 = i9;
                                }
                                if (b31Var.h()) {
                                    b31Var.t(5);
                                    if (i35 == 2) {
                                        b31Var.t(4);
                                    }
                                    if (i35 >= 6) {
                                        b31Var.t(2);
                                    }
                                    if (b31Var.h()) {
                                        i15 = 8;
                                        b31Var.t(8);
                                    } else {
                                        i15 = 8;
                                    }
                                    if (i35 == 0 && b31Var.h()) {
                                        b31Var.t(i15);
                                    }
                                    i13 = 3;
                                    if (i31 < 3) {
                                        b31Var.s();
                                    }
                                } else {
                                    i13 = 3;
                                }
                                if (i8 == 0 && i12 != i13) {
                                    b31Var.s();
                                }
                                if (i8 == 2 && (i12 == i13 || b31Var.h())) {
                                    i14 = 6;
                                    b31Var.t(6);
                                } else {
                                    i14 = 6;
                                }
                                str = (b31Var.h() && b31Var.i(i14) == 1 && b31Var.i(8) == 1) ? MimeTypes.AUDIO_E_AC3_JOC : MimeTypes.AUDIO_E_AC3;
                                i2 = i34;
                                i4 = i11;
                            } else {
                                b31Var.t(32);
                                int i39 = b31Var.i(2);
                                String str4 = i39 == 3 ? null : MimeTypes.AUDIO_AC3;
                                int i40 = b31Var.i(6);
                                i2 = jr0.e[i40 / 2] * 1000;
                                int iL = jr0.l(i39, i40);
                                b31Var.t(8);
                                int i41 = b31Var.i(3);
                                if ((i41 & 1) == 0 || i41 == 1) {
                                    i3 = 2;
                                } else {
                                    i3 = 2;
                                    b31Var.t(2);
                                }
                                if ((i41 & 4) != 0) {
                                    b31Var.t(i3);
                                }
                                if (i41 == i3) {
                                    b31Var.t(i3);
                                }
                                int i42 = i39 < 3 ? iArr2[i39] : -1;
                                i4 = iArr[i41] + (b31Var.h() ? 1 : 0);
                                i5 = 1536;
                                str = str4;
                                i6 = iL;
                                i7 = i42;
                            }
                            b bVar = this.m;
                            if (bVar == null || i4 != bVar.D || i7 != bVar.E || !Objects.equals(str, bVar.n)) {
                                mx3 mx3Var = new mx3();
                                mx3Var.a = this.g;
                                mx3Var.l = rk6.p(str3);
                                mx3Var.m = rk6.p(str);
                                mx3Var.C = i4;
                                mx3Var.D = i7;
                                mx3Var.d = str2;
                                mx3Var.f = i22;
                                mx3Var.f3679i = i2;
                                if (MimeTypes.AUDIO_AC3.equals(str)) {
                                    mx3Var.f3678h = i2;
                                }
                                b bVar2 = new b(mx3Var);
                                this.m = bVar2;
                                this.f2987h.d(bVar2);
                            }
                            this.n = i6;
                            this.l = (((long) i5) * 1000000) / ((long) this.m.E);
                            gl7Var2.F(0);
                            this.f2987h.a(gl7Var2, 128, 0);
                            this.f2988i = 2;
                            i25 = 2;
                            i23 = 0;
                            i24 = 1;
                        } else {
                            gl7Var = gl7Var;
                        }
                    } else if (i27 == i25) {
                        int iMin2 = Math.min(gl7Var.a(), this.n - this.j);
                        this.f2987h.a(gl7Var, iMin2, i23);
                        int i43 = this.j + iMin2;
                        this.j = i43;
                        if (i43 == this.n) {
                            bxb.m(this.o != C.TIME_UNSET ? i24 : i23);
                            this.f2987h.c(this.o, 1, this.n, 0, null);
                            this.o += this.l;
                            this.f2988i = i23;
                        }
                    }
                    i26 = 16;
                }
                break;
            default:
                bxb.n(this.f2987h);
                while (gl7Var.a() > 0) {
                    int i44 = this.f2988i;
                    if (i44 == 0) {
                        j = j2;
                        while (gl7Var.a() > 0) {
                            if (this.k) {
                                int iT2 = gl7Var.t();
                                this.k = iT2 == 172;
                                if (iT2 == 64 || iT2 == 65) {
                                    Object[] objArr = iT2 == 65;
                                    this.f2988i = 1;
                                    byte[] bArr3 = gl7Var2.a;
                                    bArr3[0] = -84;
                                    bArr3[1] = (byte) (objArr == true ? 65 : 64);
                                    this.j = 2;
                                    break;
                                }
                            } else {
                                this.k = gl7Var.t() == 172;
                            }
                        }
                    } else if (i44 == 1) {
                        j = j2;
                        byte[] bArr4 = gl7Var2.a;
                        int iMin3 = Math.min(gl7Var.a(), 16 - this.j);
                        gl7Var.e(bArr4, this.j, iMin3);
                        int i45 = this.j + iMin3;
                        this.j = i45;
                        if (i45 == 16) {
                            b31Var.q(0);
                            n3 n3VarJ = ju1.J(b31Var);
                            int i46 = n3VarJ.b;
                            b bVar3 = this.m;
                            if (bVar3 == null || 2 != bVar3.D || i46 != bVar3.E || !"audio/ac4".equals(bVar3.n)) {
                                mx3 mx3Var2 = new mx3();
                                mx3Var2.a = this.g;
                                mx3Var2.l = rk6.p(str3);
                                mx3Var2.m = rk6.p("audio/ac4");
                                mx3Var2.C = 2;
                                mx3Var2.D = i46;
                                mx3Var2.d = str2;
                                mx3Var2.f = i22;
                                b bVar4 = new b(mx3Var2);
                                this.m = bVar4;
                                this.f2987h.d(bVar4);
                            }
                            this.n = n3VarJ.c;
                            this.l = (((long) n3VarJ.d) * 1000000) / ((long) this.m.E);
                            gl7Var2.F(0);
                            this.f2987h.a(gl7Var2, 16, 0);
                            this.f2988i = 2;
                        }
                    } else if (i44 == 2) {
                        int iMin4 = Math.min(gl7Var.a(), this.n - this.j);
                        this.f2987h.a(gl7Var, iMin4, 0);
                        int i47 = this.j + iMin4;
                        this.j = i47;
                        if (i47 == this.n) {
                            bxb.m(this.o != j2);
                            j = j2;
                            this.f2987h.c(this.o, 1, this.n, 0, null);
                            this.o += this.l;
                            this.f2988i = 0;
                        }
                    }
                    j2 = j;
                }
                break;
        }
    }

    @Override // defpackage.r53
    public final void j(fi3 fi3Var, fla flaVar) {
        switch (this.a) {
            case 0:
                flaVar.d();
                flaVar.e();
                this.g = (String) flaVar.f;
                flaVar.e();
                this.f2987h = fi3Var.track(flaVar.e, 1);
                break;
            default:
                flaVar.d();
                flaVar.e();
                this.g = (String) flaVar.f;
                flaVar.e();
                this.f2987h = fi3Var.track(flaVar.e, 1);
                break;
        }
    }

    @Override // defpackage.r53
    public final void k(boolean z) {
        int i2 = this.a;
    }

    @Override // defpackage.r53, defpackage.s53
    public final void seek() {
        switch (this.a) {
            case 0:
                this.f2988i = 0;
                this.j = 0;
                this.k = false;
                this.o = C.TIME_UNSET;
                break;
            default:
                this.f2988i = 0;
                this.j = 0;
                this.k = false;
                this.o = C.TIME_UNSET;
                break;
        }
    }

    private final void a(boolean z) {
    }

    private final void c(boolean z) {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i3(String str) {
        this(null, 0, str, 0);
        this.a = 0;
    }
}
