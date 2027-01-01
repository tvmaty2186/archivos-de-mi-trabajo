package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.common.b;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class jd4 implements r53, s53 {
    public final /* synthetic */ int a;
    public String b;
    public boolean c;
    public final boolean[] d;
    public long e;
    public long f;
    public final Object g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f3394h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f3395i;
    public final Object j;
    public final Object k;
    public final Object l;
    public final Object m;
    public final Object n;
    public final Object o;

    public jd4(rl7 rl7Var) {
        this.a = 0;
        this.g = rl7Var;
        this.d = new boolean[3];
        this.j = new eu6(32, 0);
        this.k = new eu6(33, 0);
        this.l = new eu6(34, 0);
        this.m = new eu6(39, 0);
        this.n = new eu6(40, 0);
        this.f = C.TIME_UNSET;
        this.o = new gl7();
    }

    /* JADX WARN: Code duplicated, block: B:174:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:177:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:179:0x03da  */
    /* JADX WARN: Code duplicated, block: B:182:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:187:0x041e  */
    /* JADX WARN: Code duplicated, block: B:212:0x046f  */
    /* JADX WARN: Code duplicated, block: B:219:0x047b  */
    /* JADX WARN: Code duplicated, block: B:222:0x0482  */
    /* JADX WARN: Code duplicated, block: B:223:0x0492  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f0  */
    @Override // defpackage.s53
    public void a(hl7 hl7Var) {
        byte[] bArr;
        hl7 hl7Var2;
        dha[] dhaVarArr;
        long j;
        eu6 eu6Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        eu6 eu6Var2;
        eu6 eu6Var3 = (eu6) this.m;
        eu6 eu6Var4 = (eu6) this.n;
        eu6 eu6Var5 = (eu6) this.j;
        eu6 eu6Var6 = (eu6) this.k;
        eu6 eu6Var7 = (eu6) this.l;
        jna.i((dha) this.f3394h);
        int i2 = iya.a;
        while (hl7Var.a() > 0) {
            int i3 = hl7Var.b;
            int i4 = hl7Var.c;
            byte[] bArr2 = hl7Var.a;
            this.e += (long) hl7Var.a();
            ((dha) this.f3394h).d(hl7Var.a(), hl7Var);
            while (i3 < i4) {
                int iR = jna.r(bArr2, i3, i4, this.d);
                if (iR == i4) {
                    e(i3, i4, bArr2);
                    return;
                }
                int i5 = iR + 3;
                int i6 = (bArr2[i5] & 126) >> 1;
                int i7 = iR - i3;
                if (i7 > 0) {
                    e(i3, iR, bArr2);
                }
                int i8 = i4 - iR;
                long j2 = this.e - ((long) i8);
                int i9 = i7 < 0 ? -i7 : 0;
                long j3 = this.f;
                dha[] dhaVarArr2 = ((na9) this.g).c;
                hl7 hl7Var3 = (hl7) this.o;
                id4 id4Var = (id4) this.f3395i;
                int i10 = i4;
                boolean z5 = this.c;
                if (id4Var.f3011i && id4Var.f) {
                    id4Var.l = id4Var.b;
                    id4Var.f3011i = false;
                } else {
                    if (id4Var.g || id4Var.f) {
                        if (z5 && id4Var.f3010h) {
                            bArr = bArr2;
                            long j4 = id4Var.a;
                            int i11 = i8 + ((int) (j2 - j4));
                            long j5 = id4Var.k;
                            if (j5 != C.TIME_UNSET) {
                                ((dha) id4Var.m).c(j5, id4Var.l ? 1 : 0, (int) (j4 - id4Var.j), i11, null);
                            }
                        } else {
                            bArr = bArr2;
                        }
                        id4Var.j = id4Var.a;
                        id4Var.k = id4Var.d;
                        id4Var.l = id4Var.b;
                        id4Var.f3010h = true;
                    }
                    if (this.c) {
                        hl7Var3 = hl7Var3;
                        eu6Var5 = eu6Var5;
                        eu6Var6 = eu6Var6;
                        eu6Var7 = eu6Var7;
                        j3 = j3;
                    } else {
                        eu6Var5.b(i9);
                        eu6Var6.b(i9);
                        eu6Var7.b(i9);
                        if (!eu6Var5.d && eu6Var6.d && eu6Var7.d) {
                            dha dhaVar = (dha) this.f3394h;
                            String str = this.b;
                            int i12 = eu6Var5.f;
                            byte[] bArr3 = new byte[eu6Var6.f + i12 + eu6Var7.f];
                            System.arraycopy((byte[]) eu6Var5.e, 0, bArr3, 0, i12);
                            System.arraycopy((byte[]) eu6Var6.e, 0, bArr3, eu6Var5.f, eu6Var6.f);
                            System.arraycopy((byte[]) eu6Var7.e, 0, bArr3, eu6Var5.f + eu6Var6.f, eu6Var7.f);
                            b31 b31Var = new b31(0, eu6Var6.f, 5, (byte[]) eu6Var6.e);
                            b31Var.t(44);
                            int i13 = b31Var.i(3);
                            b31Var.s();
                            int i14 = b31Var.i(2);
                            boolean zH = b31Var.h();
                            int i15 = b31Var.i(5);
                            int i16 = 0;
                            for (int i17 = 0; i17 < 32; i17++) {
                                if (b31Var.h()) {
                                    i16 |= 1 << i17;
                                }
                            }
                            int[] iArr = new int[6];
                            for (int i18 = 0; i18 < 6; i18++) {
                                iArr[i18] = b31Var.i(8);
                            }
                            int i19 = b31Var.i(8);
                            int i20 = 0;
                            for (int i21 = 0; i21 < i13; i21++) {
                                if (b31Var.h()) {
                                    i20 += 89;
                                }
                                if (b31Var.h()) {
                                    i20 += 8;
                                }
                            }
                            b31Var.t(i20);
                            if (i13 > 0) {
                                b31Var.t((8 - i13) * 2);
                            }
                            b31Var.m();
                            int iM = b31Var.m();
                            if (iM == 3) {
                                b31Var.s();
                            }
                            int iM2 = b31Var.m();
                            int iM3 = b31Var.m();
                            if (b31Var.h()) {
                                int iM4 = b31Var.m();
                                int iM5 = b31Var.m();
                                int iM6 = b31Var.m();
                                int iM7 = b31Var.m();
                                int i22 = (iM == 1 || iM == 2) ? 2 : 1;
                                int i23 = iM == 1 ? 2 : 1;
                                iM2 = do3.a(iM4, iM5, i22, iM2);
                                iM3 = do3.a(iM6, iM7, i23, iM3);
                            }
                            b31Var.m();
                            b31Var.m();
                            int iM8 = b31Var.m();
                            for (int i24 = b31Var.h() ? 0 : i13; i24 <= i13; i24++) {
                                b31Var.m();
                                b31Var.m();
                                b31Var.m();
                            }
                            b31Var.m();
                            b31Var.m();
                            b31Var.m();
                            b31Var.m();
                            b31Var.m();
                            b31Var.m();
                            if (b31Var.h() && b31Var.h()) {
                                int i25 = 0;
                                while (i25 < 4) {
                                    for (int i26 = 0; i26 < 6; i26 += i25 == 3 ? 3 : 1) {
                                        if (b31Var.h()) {
                                            int iMin = Math.min(64, 1 << ((i25 << 1) + 4));
                                            if (i25 > 1) {
                                                b31Var.n();
                                            }
                                            for (int i27 = 0; i27 < iMin; i27++) {
                                                b31Var.n();
                                            }
                                        } else {
                                            b31Var.m();
                                        }
                                    }
                                    i25++;
                                }
                            }
                            b31Var.t(2);
                            if (b31Var.h()) {
                                b31Var.t(8);
                                b31Var.m();
                                b31Var.m();
                                b31Var.s();
                            }
                            int iM9 = b31Var.m();
                            boolean zH2 = false;
                            int i28 = 0;
                            for (int i29 = 0; i29 < iM9; i29++) {
                                if (i29 != 0) {
                                    zH2 = b31Var.h();
                                }
                                if (zH2) {
                                    b31Var.s();
                                    b31Var.m();
                                    for (int i30 = 0; i30 <= i28; i30++) {
                                        if (b31Var.h()) {
                                            b31Var.s();
                                        }
                                    }
                                } else {
                                    int iM10 = b31Var.m();
                                    int iM11 = b31Var.m();
                                    int i31 = iM10 + iM11;
                                    for (int i32 = 0; i32 < iM10; i32++) {
                                        b31Var.m();
                                        b31Var.s();
                                    }
                                    for (int i33 = 0; i33 < iM11; i33++) {
                                        b31Var.m();
                                        b31Var.s();
                                    }
                                    i28 = i31;
                                }
                            }
                            if (b31Var.h()) {
                                for (int i34 = 0; i34 < b31Var.m(); i34++) {
                                    b31Var.t(iM8 + 5);
                                }
                            }
                            b31Var.t(2);
                            float f = 1.0f;
                            if (b31Var.h()) {
                                if (b31Var.h()) {
                                    int i35 = b31Var.i(8);
                                    if (i35 == 255) {
                                        int i36 = b31Var.i(16);
                                        int i37 = b31Var.i(16);
                                        if (i36 != 0 && i37 != 0) {
                                            f = i36 / i37;
                                        }
                                    } else {
                                        float[] fArr = jna.c;
                                        if (i35 < 17) {
                                            f = fArr[i35];
                                        } else {
                                            hw6.u0();
                                        }
                                    }
                                }
                                if (b31Var.h()) {
                                    b31Var.s();
                                }
                                if (b31Var.h()) {
                                    b31Var.t(4);
                                    if (b31Var.h()) {
                                        b31Var.t(24);
                                    }
                                }
                                if (b31Var.h()) {
                                    b31Var.m();
                                    b31Var.m();
                                }
                                b31Var.s();
                                if (b31Var.h()) {
                                    iM3 *= 2;
                                }
                            }
                            String strQ = te6.Q(i14, zH, i15, i16, iArr, i19);
                            nx3 nx3Var = new nx3();
                            nx3Var.a = str;
                            nx3Var.k = "video/hevc";
                            nx3Var.f3762h = strQ;
                            nx3Var.p = iM2;
                            nx3Var.q = iM3;
                            nx3Var.t = f;
                            nx3Var.m = Collections.singletonList(bArr3);
                            dhaVar.b(new ox3(nx3Var));
                            this.c = true;
                        } else {
                            hl7Var3 = hl7Var3;
                            eu6Var5 = eu6Var5;
                            eu6Var6 = eu6Var6;
                            eu6Var7 = eu6Var7;
                            j3 = j3;
                        }
                    }
                    if (eu6Var3.b(i9)) {
                        hl7Var2 = hl7Var3;
                        hl7Var2.y((byte[]) eu6Var3.e, jna.f0((byte[]) eu6Var3.e, eu6Var3.f));
                        hl7Var2.B(5);
                        dhaVarArr = dhaVarArr2;
                        j = j3;
                        e94.o(j, hl7Var2, dhaVarArr);
                    } else {
                        hl7Var2 = hl7Var3;
                        dhaVarArr = dhaVarArr2;
                        j = j3;
                    }
                    eu6Var = eu6Var4;
                    if (eu6Var.b(i9)) {
                        hl7Var2.y((byte[]) eu6Var.e, jna.f0((byte[]) eu6Var.e, eu6Var.f));
                        hl7Var2.B(5);
                        e94.o(j, hl7Var2, dhaVarArr);
                    }
                    long j6 = this.f;
                    id4 id4Var2 = (id4) this.f3395i;
                    boolean z6 = this.c;
                    id4Var2.f = false;
                    id4Var2.g = false;
                    id4Var2.d = j6;
                    id4Var2.c = 0;
                    id4Var2.a = j2;
                    if (i6 >= 32 || i6 == 40) {
                        z = true;
                        z2 = false;
                    } else {
                        if (!id4Var2.f3010h || id4Var2.f3011i) {
                            z2 = false;
                        } else {
                            if (z6) {
                                long j7 = id4Var2.k;
                                if (j7 != C.TIME_UNSET) {
                                    ((dha) id4Var2.m).c(j7, id4Var2.l ? 1 : 0, (int) (j2 - id4Var2.j), i8, null);
                                }
                            }
                            z2 = false;
                            id4Var2.f3010h = false;
                        }
                        if ((32 > i6 || i6 > 35) && i6 != 39) {
                            z = true;
                        } else {
                            z = true;
                            id4Var2.g = !id4Var2.f3011i;
                            id4Var2.f3011i = true;
                        }
                    }
                    if (i6 >= 16 || i6 > 21) {
                        z3 = z2;
                    } else {
                        z3 = z;
                    }
                    id4Var2.b = z3;
                    if (!z3 || i6 <= 9) {
                        z4 = z;
                    } else {
                        z4 = z2;
                    }
                    id4Var2.e = z4;
                    if (this.c) {
                        eu6Var2 = eu6Var7;
                        eu6Var6 = eu6Var6;
                        eu6Var5 = eu6Var5;
                    } else {
                        eu6Var5 = eu6Var5;
                        eu6Var5.e(i6);
                        eu6Var6 = eu6Var6;
                        eu6Var6.e(i6);
                        eu6Var2 = eu6Var7;
                        eu6Var2.e(i6);
                    }
                    eu6Var3.e(i6);
                    eu6Var.e(i6);
                    eu6Var4 = eu6Var;
                    i3 = i5;
                    i4 = i10;
                    bArr2 = bArr;
                    eu6Var7 = eu6Var2;
                }
                bArr = bArr2;
                if (this.c) {
                    eu6Var5.b(i9);
                    eu6Var6.b(i9);
                    eu6Var7.b(i9);
                    if (!eu6Var5.d) {
                        hl7Var3 = hl7Var3;
                        eu6Var5 = eu6Var5;
                        eu6Var6 = eu6Var6;
                        eu6Var7 = eu6Var7;
                        j3 = j3;
                    } else {
                        hl7Var3 = hl7Var3;
                        eu6Var5 = eu6Var5;
                        eu6Var6 = eu6Var6;
                        eu6Var7 = eu6Var7;
                        j3 = j3;
                    }
                } else {
                    hl7Var3 = hl7Var3;
                    eu6Var5 = eu6Var5;
                    eu6Var6 = eu6Var6;
                    eu6Var7 = eu6Var7;
                    j3 = j3;
                }
                if (eu6Var3.b(i9)) {
                    hl7Var2 = hl7Var3;
                    hl7Var2.y((byte[]) eu6Var3.e, jna.f0((byte[]) eu6Var3.e, eu6Var3.f));
                    hl7Var2.B(5);
                    dhaVarArr = dhaVarArr2;
                    j = j3;
                    e94.o(j, hl7Var2, dhaVarArr);
                } else {
                    hl7Var2 = hl7Var3;
                    dhaVarArr = dhaVarArr2;
                    j = j3;
                }
                eu6Var = eu6Var4;
                if (eu6Var.b(i9)) {
                    hl7Var2.y((byte[]) eu6Var.e, jna.f0((byte[]) eu6Var.e, eu6Var.f));
                    hl7Var2.B(5);
                    e94.o(j, hl7Var2, dhaVarArr);
                }
                long j8 = this.f;
                id4 id4Var3 = (id4) this.f3395i;
                boolean z7 = this.c;
                id4Var3.f = false;
                id4Var3.g = false;
                id4Var3.d = j8;
                id4Var3.c = 0;
                id4Var3.a = j2;
                if (i6 >= 32) {
                    z = true;
                    z2 = false;
                } else {
                    z = true;
                    z2 = false;
                }
                if (i6 >= 16) {
                    z3 = z2;
                } else {
                    z3 = z2;
                }
                id4Var3.b = z3;
                if (z3) {
                    z4 = z;
                } else {
                    z4 = z;
                }
                id4Var3.e = z4;
                if (this.c) {
                    eu6Var5 = eu6Var5;
                    eu6Var5.e(i6);
                    eu6Var6 = eu6Var6;
                    eu6Var6.e(i6);
                    eu6Var2 = eu6Var7;
                    eu6Var2.e(i6);
                } else {
                    eu6Var2 = eu6Var7;
                    eu6Var6 = eu6Var6;
                    eu6Var5 = eu6Var5;
                }
                eu6Var3.e(i6);
                eu6Var.e(i6);
                eu6Var4 = eu6Var;
                i3 = i5;
                i4 = i10;
                bArr2 = bArr;
                eu6Var7 = eu6Var2;
            }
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
        this.b = (String) flaVar.f;
        flaVar.e();
        dha dhaVarMo564track = gi3Var.mo564track(flaVar.e, 2);
        this.f3394h = dhaVarMo564track;
        this.f3395i = new id4(dhaVarMo564track);
        ((na9) this.g).b(gi3Var, flaVar);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x015a  */
    public void d(int i2, int i3, long j, long j2) {
        eu6 eu6Var = (eu6) this.l;
        eu6 eu6Var2 = (eu6) this.k;
        eu6 eu6Var3 = (eu6) this.j;
        eu6 eu6Var4 = (eu6) this.n;
        eu6 eu6Var5 = (eu6) this.m;
        cy0 cy0Var = (cy0) ((rl7) this.g).d;
        gl7 gl7Var = (gl7) this.o;
        id4 id4Var = (id4) this.f3395i;
        boolean z = this.c;
        if (id4Var.f3011i && id4Var.f) {
            id4Var.l = id4Var.b;
            id4Var.f3011i = false;
        } else if (id4Var.g || id4Var.f) {
            if (z && id4Var.f3010h) {
                id4Var.a(i2 + ((int) (j - id4Var.a)));
            }
            id4Var.j = id4Var.a;
            id4Var.k = id4Var.d;
            id4Var.l = id4Var.b;
            id4Var.f3010h = true;
        }
        if (!this.c) {
            eu6Var3.b(i3);
            eu6Var2.b(i3);
            eu6Var.b(i3);
            if (eu6Var3.d && eu6Var2.d && eu6Var.d) {
                String str = this.b;
                int i4 = eu6Var3.f;
                byte[] bArr = new byte[eu6Var2.f + i4 + eu6Var.f];
                System.arraycopy((byte[]) eu6Var3.e, 0, bArr, 0, i4);
                System.arraycopy((byte[]) eu6Var2.e, 0, bArr, eu6Var3.f, eu6Var2.f);
                System.arraycopy((byte[]) eu6Var.e, 0, bArr, eu6Var3.f + eu6Var2.f, eu6Var.f);
                ju6 ju6VarI = ofa.I((byte[]) eu6Var2.e, 3, eu6Var2.f, null);
                gu6 gu6Var = ju6VarI.b;
                String strA = gu6Var != null ? wb1.a(gu6Var.a, gu6Var.b, gu6Var.c, gu6Var.d, gu6Var.e, gu6Var.f) : null;
                mx3 mx3Var = new mx3();
                mx3Var.a = str;
                mx3Var.l = rk6.p("video/mp2t");
                mx3Var.m = rk6.p("video/hevc");
                mx3Var.j = strA;
                mx3Var.t = ju6VarI.e;
                mx3Var.u = ju6VarI.f;
                mx3Var.A = new pd1(ju6VarI.f3429i, ju6VarI.j, ju6VarI.k, ju6VarI.c + 8, ju6VarI.d + 8, null);
                mx3Var.x = ju6VarI.g;
                mx3Var.o = ju6VarI.f3428h;
                mx3Var.B = ju6VarI.a + 1;
                mx3Var.p = Collections.singletonList(bArr);
                b bVar = new b(mx3Var);
                ((cha) this.f3394h).d(bVar);
                int i5 = bVar.p;
                xz8.t(i5 != -1);
                cy0Var.getClass();
                bxb.m(i5 >= 0);
                cy0Var.a = i5;
                cy0Var.c(i5);
                this.c = true;
            }
        }
        if (eu6Var5.b(i3)) {
            gl7Var.D((byte[]) eu6Var5.e, ofa.f0((byte[]) eu6Var5.e, eu6Var5.f));
            gl7Var.G(5);
            cy0Var.a(j2, gl7Var);
        }
        if (eu6Var4.b(i3)) {
            gl7Var.D((byte[]) eu6Var4.e, ofa.f0((byte[]) eu6Var4.e, eu6Var4.f));
            gl7Var.G(5);
            cy0Var.a(j2, gl7Var);
        }
    }

    public final void e(int i2, int i3, byte[] bArr) {
        int i4 = this.a;
        Object obj = this.n;
        Object obj2 = this.m;
        Object obj3 = this.l;
        Object obj4 = this.k;
        Object obj5 = this.j;
        switch (i4) {
            case 0:
                id4 id4Var = (id4) this.f3395i;
                if (id4Var.e) {
                    int i5 = id4Var.c;
                    int i6 = (i2 + 2) - i5;
                    if (i6 < i3) {
                        id4Var.f = (bArr[i6] & 128) != 0;
                        id4Var.e = false;
                    } else {
                        id4Var.c = (i3 - i2) + i5;
                    }
                }
                if (!this.c) {
                    ((eu6) obj5).a(bArr, i2, i3);
                    ((eu6) obj4).a(bArr, i2, i3);
                    ((eu6) obj3).a(bArr, i2, i3);
                }
                ((eu6) obj2).a(bArr, i2, i3);
                ((eu6) obj).a(bArr, i2, i3);
                break;
            default:
                id4 id4Var2 = (id4) this.f3395i;
                if (id4Var2.e) {
                    int i7 = id4Var2.c;
                    int i8 = (i2 + 2) - i7;
                    if (i8 < i3) {
                        id4Var2.f = (bArr[i8] & 128) != 0;
                        id4Var2.e = false;
                    } else {
                        id4Var2.c = (i3 - i2) + i7;
                    }
                }
                if (!this.c) {
                    ((eu6) obj5).a(bArr, i2, i3);
                    ((eu6) obj4).a(bArr, i2, i3);
                    ((eu6) obj3).a(bArr, i2, i3);
                }
                ((eu6) obj2).a(bArr, i2, i3);
                ((eu6) obj).a(bArr, i2, i3);
                break;
        }
    }

    public void f(long j, int i2, int i3, long j2) {
        id4 id4Var = (id4) this.f3395i;
        boolean z = this.c;
        id4Var.f = false;
        id4Var.g = false;
        id4Var.d = j2;
        id4Var.c = 0;
        id4Var.a = j;
        if (i3 >= 32 && i3 != 40) {
            if (id4Var.f3010h && !id4Var.f3011i) {
                if (z) {
                    id4Var.a(i2);
                }
                id4Var.f3010h = false;
            }
            if ((32 <= i3 && i3 <= 35) || i3 == 39) {
                id4Var.g = !id4Var.f3011i;
                id4Var.f3011i = true;
            }
        }
        boolean z2 = i3 >= 16 && i3 <= 21;
        id4Var.b = z2;
        id4Var.e = z2 || i3 <= 9;
        if (!this.c) {
            ((eu6) this.j).e(i3);
            ((eu6) this.k).e(i3);
            ((eu6) this.l).e(i3);
        }
        ((eu6) this.m).e(i3);
        ((eu6) this.n).e(i3);
    }

    @Override // defpackage.r53
    public void i(gl7 gl7Var) {
        int i2;
        jd4 jd4Var = this;
        bxb.n((cha) jd4Var.f3394h);
        int i3 = jya.a;
        while (gl7Var.a() > 0) {
            int i4 = gl7Var.b;
            int i5 = gl7Var.c;
            byte[] bArr = gl7Var.a;
            jd4Var.e += (long) gl7Var.a();
            ((cha) jd4Var.f3394h).a(gl7Var, gl7Var.a(), 0);
            while (i4 < i5) {
                int iL = ofa.l(bArr, i4, i5, jd4Var.d);
                if (iL == i5) {
                    jd4Var.e(i4, i5, bArr);
                    return;
                }
                int i6 = (bArr[iL + 3] & 126) >> 1;
                if (iL <= 0 || bArr[iL - 1] != 0) {
                    i2 = 3;
                } else {
                    iL--;
                    i2 = 4;
                }
                int i7 = iL;
                int i8 = i2;
                int i9 = i7 - i4;
                if (i9 > 0) {
                    jd4Var.e(i4, i7, bArr);
                }
                int i10 = i5 - i7;
                long j = jd4Var.e - ((long) i10);
                jd4Var.d(i10, i9 < 0 ? -i9 : 0, j, jd4Var.f);
                jd4Var.f(j, i10, i6, jd4Var.f);
                i4 = i7 + i8;
                jd4Var = this;
            }
            jd4Var = this;
        }
    }

    @Override // defpackage.r53
    public void j(fi3 fi3Var, fla flaVar) {
        flaVar.d();
        flaVar.e();
        this.b = (String) flaVar.f;
        flaVar.e();
        cha chaVarTrack = fi3Var.track(flaVar.e, 2);
        this.f3394h = chaVarTrack;
        this.f3395i = new id4(chaVarTrack);
        ((rl7) this.g).V(fi3Var, flaVar);
    }

    @Override // defpackage.r53
    public void k(boolean z) {
        bxb.n((cha) this.f3394h);
        int i2 = jya.a;
        if (z) {
            ((cy0) ((rl7) this.g).d).c(0);
            d(0, 0, this.e, this.f);
            f(this.e, 0, 48, this.f);
        }
    }

    @Override // defpackage.r53, defpackage.s53
    public final void seek() {
        int i2 = this.a;
        Object obj = this.n;
        Object obj2 = this.m;
        Object obj3 = this.l;
        Object obj4 = this.k;
        Object obj5 = this.j;
        boolean[] zArr = this.d;
        switch (i2) {
            case 0:
                this.e = 0L;
                this.f = C.TIME_UNSET;
                ofa.c(zArr);
                ((eu6) obj5).d();
                ((eu6) obj4).d();
                ((eu6) obj3).d();
                ((eu6) obj2).d();
                ((eu6) obj).d();
                ((cy0) ((rl7) this.g).d).c(0);
                id4 id4Var = (id4) this.f3395i;
                if (id4Var != null) {
                    id4Var.e = false;
                    id4Var.f = false;
                    id4Var.g = false;
                    id4Var.f3010h = false;
                    id4Var.f3011i = false;
                }
                break;
            default:
                this.e = 0L;
                this.f = C.TIME_UNSET;
                jna.m(zArr);
                ((eu6) obj5).d();
                ((eu6) obj4).d();
                ((eu6) obj3).d();
                ((eu6) obj2).d();
                ((eu6) obj).d();
                id4 id4Var2 = (id4) this.f3395i;
                if (id4Var2 != null) {
                    id4Var2.e = false;
                    id4Var2.f = false;
                    id4Var2.g = false;
                    id4Var2.f3010h = false;
                    id4Var2.f3011i = false;
                }
                break;
        }
    }

    @Override // defpackage.s53
    public void packetFinished() {
    }

    public jd4(na9 na9Var) {
        this.a = 1;
        this.g = na9Var;
        this.d = new boolean[3];
        this.j = new eu6(32, 1);
        this.k = new eu6(33, 1);
        this.l = new eu6(34, 1);
        this.m = new eu6(39, 1);
        this.n = new eu6(40, 1);
        this.f = C.TIME_UNSET;
        this.o = new hl7();
    }
}
