package defpackage;

import com.facebook.g0;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class dd4 implements r53, s53 {
    public static final float[] m = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public static final float[] n = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final /* synthetic */ int a;
    public final boolean[] b;
    public long c;
    public String d;
    public boolean e;
    public long f;
    public final Object g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f2616h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f2617i;
    public final Object j;
    public Object k;
    public Object l;

    public dd4(na9 na9Var) {
        this.a = 1;
        this.g = na9Var;
        this.b = new boolean[4];
        bd4 bd4Var = new bd4(1);
        bd4Var.f = new byte[128];
        this.f2617i = bd4Var;
        this.f = C.TIME_UNSET;
        this.j = new eu6(178, 1);
        this.f2616h = new hl7();
    }

    /* JADX WARN: Code duplicated, block: B:107:0x029c  */
    /* JADX WARN: Code duplicated, block: B:110:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:116:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:119:0x02be  */
    /* JADX WARN: Code duplicated, block: B:120:0x02c0  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.s53
    public void a(hl7 hl7Var) {
        hl7 hl7Var2;
        int i2;
        int i3;
        hl7 hl7Var3;
        long j;
        cd4 cd4Var;
        boolean z;
        boolean z2;
        int i4;
        int i5;
        hl7Var = hl7Var;
        hl7 hl7Var4 = (hl7) this.f2616h;
        bd4 bd4Var = (bd4) this.f2617i;
        eu6 eu6Var = (eu6) this.j;
        jna.i((cd4) this.k);
        jna.i((dha) this.l);
        int i6 = hl7Var.b;
        int i7 = hl7Var.c;
        byte[] bArr = hl7Var.a;
        this.c += (long) hl7Var.a();
        ((dha) this.l).d(hl7Var.a(), hl7Var);
        while (true) {
            int iR = jna.r(bArr, i6, i7, this.b);
            if (iR == i7) {
                if (!this.e) {
                    bd4Var.a(bArr, i6, i7);
                }
                ((cd4) this.k).a(bArr, i6, i7);
                if (eu6Var != null) {
                    eu6Var.a(bArr, i6, i7);
                    return;
                }
                return;
            }
            int i8 = iR + 3;
            byte b = hl7Var.a[i8];
            int i9 = b & 255;
            int i10 = iR - i6;
            if (this.e) {
                hl7Var2 = hl7Var4;
                i2 = i7;
                i3 = i8;
            } else {
                if (i10 > 0) {
                    bd4Var.a(bArr, i6, iR);
                }
                int i11 = i10 < 0 ? -i10 : 0;
                int i12 = bd4Var.c;
                if (i12 != 0) {
                    i2 = i7;
                    if (i12 == 1) {
                        hl7Var2 = hl7Var4;
                        i3 = i8;
                        i5 = 0;
                        if (i9 != 181) {
                            hw6.u0();
                            bd4Var.b = false;
                            bd4Var.d = 0;
                            bd4Var.c = 0;
                        } else {
                            bd4Var.c = 2;
                        }
                    } else if (i12 == 2) {
                        hl7Var2 = hl7Var4;
                        i3 = i8;
                        i5 = 0;
                        if (i9 > 31) {
                            hw6.u0();
                            bd4Var.b = false;
                            bd4Var.d = 0;
                            bd4Var.c = 0;
                        } else {
                            bd4Var.c = 3;
                        }
                    } else if (i12 == 3) {
                        hl7Var2 = hl7Var4;
                        i3 = i8;
                        if ((b & 240) != 32) {
                            hw6.u0();
                            i5 = 0;
                            bd4Var.b = false;
                            bd4Var.d = 0;
                            bd4Var.c = 0;
                        } else {
                            i5 = 0;
                            bd4Var.e = bd4Var.d;
                            bd4Var.c = 4;
                        }
                    } else {
                        if (i12 != 4) {
                            g0.e();
                            return;
                        }
                        if (i9 == 179 || i9 == 181) {
                            bd4Var.d -= i11;
                            bd4Var.b = false;
                            dha dhaVar = (dha) this.l;
                            int i13 = bd4Var.e;
                            String str = this.d;
                            str.getClass();
                            byte[] bArrCopyOf = Arrays.copyOf((byte[]) bd4Var.f, bd4Var.d);
                            i3 = i8;
                            hl7Var2 = hl7Var4;
                            b31 b31Var = new b31(bArrCopyOf, bArrCopyOf.length, 3, (byte) 0);
                            b31Var.u(i13);
                            b31Var.u(4);
                            b31Var.s();
                            b31Var.t(8);
                            if (b31Var.h()) {
                                b31Var.t(4);
                                b31Var.t(3);
                            }
                            int i14 = b31Var.i(4);
                            float f = 1.0f;
                            if (i14 == 15) {
                                int i15 = b31Var.i(8);
                                int i16 = b31Var.i(8);
                                if (i16 == 0) {
                                    hw6.u0();
                                } else {
                                    f = i15 / i16;
                                }
                            } else if (i14 < 7) {
                                f = n[i14];
                            } else {
                                hw6.u0();
                            }
                            if (b31Var.h()) {
                                b31Var.t(2);
                                b31Var.t(1);
                                if (b31Var.h()) {
                                    b31Var.t(15);
                                    b31Var.s();
                                    b31Var.t(15);
                                    b31Var.s();
                                    b31Var.t(15);
                                    b31Var.s();
                                    b31Var.t(3);
                                    b31Var.t(11);
                                    b31Var.s();
                                    b31Var.t(15);
                                    b31Var.s();
                                }
                            }
                            if (b31Var.i(2) != 0) {
                                hw6.u0();
                            }
                            b31Var.s();
                            int i17 = b31Var.i(16);
                            b31Var.s();
                            if (b31Var.h()) {
                                if (i17 == 0) {
                                    hw6.u0();
                                } else {
                                    int i18 = 0;
                                    for (int i19 = i17 - 1; i19 > 0; i19 >>= 1) {
                                        i18++;
                                    }
                                    b31Var.t(i18);
                                }
                            }
                            b31Var.s();
                            int i20 = b31Var.i(13);
                            b31Var.s();
                            int i21 = b31Var.i(13);
                            b31Var.s();
                            b31Var.s();
                            nx3 nx3Var = new nx3();
                            nx3Var.a = str;
                            nx3Var.k = MimeTypes.VIDEO_MP4V;
                            nx3Var.p = i20;
                            nx3Var.q = i21;
                            nx3Var.t = f;
                            nx3Var.m = Collections.singletonList(bArrCopyOf);
                            dhaVar.b(new ox3(nx3Var));
                            this.e = true;
                        } else {
                            hl7Var2 = hl7Var4;
                            i3 = i8;
                            i5 = 0;
                        }
                    }
                } else {
                    hl7Var2 = hl7Var4;
                    i2 = i7;
                    i3 = i8;
                    i5 = 0;
                    if (i9 == 176) {
                        bd4Var.c = 1;
                        bd4Var.b = true;
                    }
                }
                bd4Var.a(bd4.f334h, i5, 3);
            }
            ((cd4) this.k).a(bArr, i6, iR);
            if (eu6Var != null) {
                if (i10 > 0) {
                    eu6Var.a(bArr, i6, iR);
                    i4 = 0;
                } else {
                    i4 = -i10;
                }
                if (eu6Var.b(i4)) {
                    int iF0 = jna.f0((byte[]) eu6Var.e, eu6Var.f);
                    int i22 = iya.a;
                    hl7Var3 = hl7Var2;
                    hl7Var3.y((byte[]) eu6Var.e, iF0);
                    ((na9) this.g).a(this.f, hl7Var3);
                } else {
                    hl7Var3 = hl7Var2;
                }
                if (i9 == 178) {
                    hl7Var = hl7Var;
                    if (hl7Var.a[iR + 2] == 1) {
                        eu6Var.e(i9);
                    }
                }
                int i23 = i2 - iR;
                j = this.c - ((long) i23);
                cd4Var = (cd4) this.k;
                boolean z3 = this.e;
                if (cd4Var.e != 182 && z3 && cd4Var.b) {
                    long j2 = cd4Var.f426h;
                    if (j2 != C.TIME_UNSET) {
                        ((dha) cd4Var.f427i).c(j2, cd4Var.d ? 1 : 0, (int) (j - cd4Var.g), i23, null);
                    }
                }
                if (cd4Var.e != 179) {
                    cd4Var.g = j;
                }
                cd4 cd4Var2 = (cd4) this.k;
                long j3 = this.f;
                cd4Var2.e = i9;
                cd4Var2.d = false;
                if (i9 != 182 || i9 == 179) {
                    z = true;
                } else {
                    z = false;
                }
                cd4Var2.b = z;
                if (i9 == 182) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                cd4Var2.c = z2;
                cd4Var2.f = 0;
                cd4Var2.f426h = j3;
                hl7Var4 = hl7Var3;
                bArr = bArr;
                i7 = i2;
                i6 = i3;
            } else {
                hl7Var3 = hl7Var2;
            }
            int i24 = i2 - iR;
            j = this.c - ((long) i24);
            cd4Var = (cd4) this.k;
            boolean z4 = this.e;
            if (cd4Var.e != 182) {
            }
            if (cd4Var.e != 179) {
                cd4Var.g = j;
            }
            cd4 cd4Var3 = (cd4) this.k;
            long j4 = this.f;
            cd4Var3.e = i9;
            cd4Var3.d = false;
            if (i9 != 182) {
                z = true;
            } else {
                z = true;
            }
            cd4Var3.b = z;
            if (i9 == 182) {
                z2 = true;
            } else {
                z2 = false;
            }
            cd4Var3.c = z2;
            cd4Var3.f = 0;
            cd4Var3.f426h = j4;
            hl7Var4 = hl7Var3;
            bArr = bArr;
            i7 = i2;
            i6 = i3;
        }
    }

    @Override // defpackage.r53, defpackage.s53
    public final void b(int i2, long j) {
        switch (this.a) {
            case 0:
                this.f = j;
                break;
            default:
                if (j != C.TIME_UNSET) {
                    this.f = j;
                }
                break;
        }
    }

    @Override // defpackage.s53
    public void c(gi3 gi3Var, fla flaVar) {
        flaVar.d();
        flaVar.e();
        this.d = (String) flaVar.f;
        flaVar.e();
        dha dhaVarMo564track = gi3Var.mo564track(flaVar.e, 2);
        this.l = dhaVarMo564track;
        this.k = new cd4(dhaVarMo564track, 1);
        ((na9) this.g).b(gi3Var, flaVar);
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0296  */
    /* JADX WARN: Code duplicated, block: B:111:0x029c  */
    /* JADX WARN: Code duplicated, block: B:116:0x029d A[SYNTHETIC] */
    @Override // defpackage.r53
    public void i(gl7 gl7Var) {
        gl7 gl7Var2;
        int i2;
        int i3;
        gl7 gl7Var3;
        boolean z;
        boolean z2;
        int i4;
        int i5;
        float f;
        gl7Var = gl7Var;
        gl7 gl7Var4 = (gl7) this.f2616h;
        bd4 bd4Var = (bd4) this.f2617i;
        eu6 eu6Var = (eu6) this.j;
        bxb.n((cd4) this.k);
        bxb.n((cha) this.l);
        int i6 = gl7Var.b;
        int i7 = gl7Var.c;
        byte[] bArr = gl7Var.a;
        this.c += (long) gl7Var.a();
        ((cha) this.l).a(gl7Var, gl7Var.a(), 0);
        while (true) {
            int iL = ofa.l(bArr, i6, i7, this.b);
            if (iL == i7) {
                if (!this.e) {
                    bd4Var.a(bArr, i6, i7);
                }
                ((cd4) this.k).a(bArr, i6, i7);
                if (eu6Var != null) {
                    eu6Var.a(bArr, i6, i7);
                    return;
                }
                return;
            }
            int i8 = iL + 3;
            byte b = gl7Var.a[i8];
            int i9 = b & 255;
            int i10 = iL - i6;
            if (this.e) {
                gl7Var2 = gl7Var4;
                i2 = i7;
                i3 = i8;
            } else {
                if (i10 > 0) {
                    bd4Var.a(bArr, i6, iL);
                }
                int i11 = i10 < 0 ? -i10 : 0;
                int i12 = bd4Var.c;
                if (i12 == 0) {
                    gl7Var2 = gl7Var4;
                    i2 = i7;
                    i3 = i8;
                    i5 = 0;
                    if (i9 == 176) {
                        bd4Var.c = 1;
                        bd4Var.b = true;
                    }
                } else if (i12 == 1) {
                    gl7Var2 = gl7Var4;
                    i2 = i7;
                    i3 = i8;
                    i5 = 0;
                    if (i9 != 181) {
                        te6.J0("Unexpected start code value");
                        bd4Var.b = false;
                        bd4Var.d = 0;
                        bd4Var.c = 0;
                    } else {
                        bd4Var.c = 2;
                    }
                } else if (i12 != 2) {
                    i2 = i7;
                    if (i12 == 3) {
                        gl7Var2 = gl7Var4;
                        i3 = i8;
                        if ((b & 240) != 32) {
                            te6.J0("Unexpected start code value");
                            i5 = 0;
                            bd4Var.b = false;
                            bd4Var.d = 0;
                            bd4Var.c = 0;
                        } else {
                            i5 = 0;
                            bd4Var.e = bd4Var.d;
                            bd4Var.c = 4;
                        }
                    } else {
                        if (i12 != 4) {
                            g0.e();
                            return;
                        }
                        if (i9 == 179 || i9 == 181) {
                            bd4Var.d -= i11;
                            bd4Var.b = false;
                            cha chaVar = (cha) this.l;
                            int i13 = bd4Var.e;
                            String str = this.d;
                            str.getClass();
                            byte[] bArrCopyOf = Arrays.copyOf((byte[]) bd4Var.f, bd4Var.d);
                            i3 = i8;
                            gl7Var2 = gl7Var4;
                            b31 b31Var = new b31(bArrCopyOf, bArrCopyOf.length, 2, (byte) 0);
                            b31Var.u(i13);
                            b31Var.u(4);
                            b31Var.s();
                            b31Var.t(8);
                            if (b31Var.h()) {
                                b31Var.t(4);
                                b31Var.t(3);
                            }
                            int i14 = b31Var.i(4);
                            if (i14 == 15) {
                                int i15 = b31Var.i(8);
                                int i16 = b31Var.i(8);
                                if (i16 == 0) {
                                    te6.J0("Invalid aspect ratio");
                                    f = 1.0f;
                                } else {
                                    f = i15 / i16;
                                }
                            } else if (i14 < 7) {
                                f = m[i14];
                            } else {
                                te6.J0("Invalid aspect ratio");
                                f = 1.0f;
                            }
                            if (b31Var.h()) {
                                b31Var.t(2);
                                b31Var.t(1);
                                if (b31Var.h()) {
                                    b31Var.t(15);
                                    b31Var.s();
                                    b31Var.t(15);
                                    b31Var.s();
                                    b31Var.t(15);
                                    b31Var.s();
                                    b31Var.t(3);
                                    b31Var.t(11);
                                    b31Var.s();
                                    b31Var.t(15);
                                    b31Var.s();
                                }
                            }
                            if (b31Var.i(2) != 0) {
                                te6.J0("Unhandled video object layer shape");
                            }
                            b31Var.s();
                            int i17 = b31Var.i(16);
                            b31Var.s();
                            if (b31Var.h()) {
                                if (i17 == 0) {
                                    te6.J0("Invalid vop_increment_time_resolution");
                                } else {
                                    int i18 = 0;
                                    for (int i19 = i17 - 1; i19 > 0; i19 >>= 1) {
                                        i18++;
                                    }
                                    b31Var.t(i18);
                                }
                            }
                            b31Var.s();
                            int i20 = b31Var.i(13);
                            b31Var.s();
                            int i21 = b31Var.i(13);
                            b31Var.s();
                            b31Var.s();
                            mx3 mx3Var = new mx3();
                            mx3Var.a = str;
                            mx3Var.l = rk6.p("video/mp2t");
                            mx3Var.m = rk6.p(MimeTypes.VIDEO_MP4V);
                            mx3Var.t = i20;
                            mx3Var.u = i21;
                            mx3Var.x = f;
                            mx3Var.p = Collections.singletonList(bArrCopyOf);
                            dv9.t(mx3Var, chaVar);
                            this.e = true;
                        } else {
                            gl7Var2 = gl7Var4;
                            i3 = i8;
                            i5 = 0;
                        }
                    }
                } else {
                    gl7Var2 = gl7Var4;
                    i2 = i7;
                    i3 = i8;
                    i5 = 0;
                    if (i9 > 31) {
                        te6.J0("Unexpected start code value");
                        bd4Var.b = false;
                        bd4Var.d = 0;
                        bd4Var.c = 0;
                    } else {
                        bd4Var.c = 3;
                    }
                }
                bd4Var.a(bd4.g, i5, 3);
            }
            ((cd4) this.k).a(bArr, i6, iL);
            if (eu6Var != null) {
                if (i10 > 0) {
                    eu6Var.a(bArr, i6, iL);
                    i4 = 0;
                } else {
                    i4 = -i10;
                }
                if (eu6Var.b(i4)) {
                    int iF0 = ofa.f0((byte[]) eu6Var.e, eu6Var.f);
                    int i22 = jya.a;
                    gl7Var3 = gl7Var2;
                    gl7Var3.D((byte[]) eu6Var.e, iF0);
                    ((ee6) this.g).o(this.f, gl7Var3);
                } else {
                    gl7Var3 = gl7Var2;
                }
                if (i9 == 178) {
                    gl7Var = gl7Var;
                    z = true;
                    if (gl7Var.a[iL + 2] == 1) {
                        eu6Var.e(i9);
                    }
                }
                int i23 = i2 - iL;
                ((cd4) this.k).b(i23, this.c - ((long) i23), this.e);
                cd4 cd4Var = (cd4) this.k;
                long j = this.f;
                cd4Var.e = i9;
                cd4Var.d = false;
                if (i9 != 182 || i9 == 179) {
                    z2 = z;
                } else {
                    z2 = false;
                }
                cd4Var.b = z2;
                if (i9 == 182) {
                    z = false;
                }
                cd4Var.c = z;
                cd4Var.f = 0;
                cd4Var.f426h = j;
                gl7Var4 = gl7Var3;
                i7 = i2;
                i6 = i3;
            } else {
                gl7Var3 = gl7Var2;
            }
            z = true;
            int i24 = i2 - iL;
            ((cd4) this.k).b(i24, this.c - ((long) i24), this.e);
            cd4 cd4Var2 = (cd4) this.k;
            long j2 = this.f;
            cd4Var2.e = i9;
            cd4Var2.d = false;
            if (i9 != 182) {
                z2 = z;
            } else {
                z2 = z;
            }
            cd4Var2.b = z2;
            if (i9 == 182) {
                z = false;
            }
            cd4Var2.c = z;
            cd4Var2.f = 0;
            cd4Var2.f426h = j2;
            gl7Var4 = gl7Var3;
            i7 = i2;
            i6 = i3;
        }
    }

    @Override // defpackage.r53
    public void j(fi3 fi3Var, fla flaVar) {
        flaVar.d();
        flaVar.e();
        this.d = (String) flaVar.f;
        flaVar.e();
        cha chaVarTrack = fi3Var.track(flaVar.e, 2);
        this.l = chaVarTrack;
        this.k = new cd4(chaVarTrack, 0);
        ((ee6) this.g).p(fi3Var, flaVar);
    }

    @Override // defpackage.r53
    public void k(boolean z) {
        bxb.n((cd4) this.k);
        if (z) {
            ((cd4) this.k).b(0, this.c, this.e);
            cd4 cd4Var = (cd4) this.k;
            cd4Var.b = false;
            cd4Var.c = false;
            cd4Var.d = false;
            cd4Var.e = -1;
        }
    }

    @Override // defpackage.r53, defpackage.s53
    public final void seek() {
        int i2 = this.a;
        Object obj = this.j;
        Object obj2 = this.f2617i;
        boolean[] zArr = this.b;
        switch (i2) {
            case 0:
                ofa.c(zArr);
                bd4 bd4Var = (bd4) obj2;
                bd4Var.b = false;
                bd4Var.d = 0;
                bd4Var.c = 0;
                cd4 cd4Var = (cd4) this.k;
                if (cd4Var != null) {
                    cd4Var.b = false;
                    cd4Var.c = false;
                    cd4Var.d = false;
                    cd4Var.e = -1;
                }
                eu6 eu6Var = (eu6) obj;
                if (eu6Var != null) {
                    eu6Var.d();
                }
                this.c = 0L;
                this.f = C.TIME_UNSET;
                break;
            default:
                jna.m(zArr);
                bd4 bd4Var2 = (bd4) obj2;
                bd4Var2.b = false;
                bd4Var2.d = 0;
                bd4Var2.c = 0;
                cd4 cd4Var2 = (cd4) this.k;
                if (cd4Var2 != null) {
                    cd4Var2.b = false;
                    cd4Var2.c = false;
                    cd4Var2.d = false;
                    cd4Var2.e = -1;
                }
                eu6 eu6Var2 = (eu6) obj;
                if (eu6Var2 != null) {
                    eu6Var2.d();
                }
                this.c = 0L;
                this.f = C.TIME_UNSET;
                break;
        }
    }

    @Override // defpackage.s53
    public void packetFinished() {
    }

    public dd4(ee6 ee6Var) {
        this.a = 0;
        this.g = ee6Var;
        this.b = new boolean[4];
        bd4 bd4Var = new bd4(0);
        bd4Var.f = new byte[128];
        this.f2617i = bd4Var;
        this.f = C.TIME_UNSET;
        this.j = new eu6(178, 0);
        this.f2616h = new gl7();
    }
}
