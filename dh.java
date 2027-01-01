package defpackage;

import com.facebook.g0;
import com.google.android.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class dh implements s53 {
    public static final byte[] v = {73, 68, 51};
    public final boolean a;
    public final String d;
    public String e;
    public dha f;
    public dha g;
    public boolean k;
    public boolean l;
    public int o;
    public boolean p;
    public int r;
    public dha t;
    public long u;
    public final b31 b = new b31(new byte[7], 7, 3, (byte) 0);
    public final hl7 c = new hl7(Arrays.copyOf(v, 10));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2622h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2623i = 0;
    public int j = 256;
    public int m = -1;
    public int n = -1;
    public long q = C.TIME_UNSET;
    public long s = C.TIME_UNSET;

    public dh(boolean z, String str) {
        this.a = z;
        this.d = str;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x01d1  */
    @Override // defpackage.s53
    public final void a(hl7 hl7Var) throws ParserException {
        byte b;
        int i2;
        int i3;
        char c;
        int i4;
        char c2;
        int i5;
        int i6;
        int i7;
        this.f.getClass();
        int i8 = iya.a;
        while (hl7Var.a() > 0) {
            int i9 = this.f2622h;
            byte b2 = -1;
            hl7 hl7Var2 = this.c;
            int i10 = 3;
            b31 b31Var = this.b;
            int i11 = 4;
            int i12 = 1;
            int i13 = 0;
            if (i9 == 0) {
                byte[] bArr = hl7Var.a;
                int i14 = hl7Var.b;
                int i15 = hl7Var.c;
                while (true) {
                    if (i14 < i15) {
                        int i16 = i14 + 1;
                        int i17 = i10;
                        byte b3 = bArr[i14];
                        int i18 = b3 & 255;
                        if (this.j == 512 && ((65280 | (((byte) i18) & 255)) & 65526) == 65520) {
                            if (!this.l) {
                                int i19 = i14 - 1;
                                hl7Var.A(i14);
                                byte[] bArr2 = b31Var.d;
                                if (hl7Var.a() < i12) {
                                    b = -1;
                                } else {
                                    hl7Var.c(bArr2, i13, i12);
                                    b31Var.q(i11);
                                    int i20 = b31Var.i(i12);
                                    int i21 = this.m;
                                    if (i21 == -1 || i20 == i21) {
                                        if (this.n != -1) {
                                            byte[] bArr3 = b31Var.d;
                                            if (hl7Var.a() >= i12) {
                                                hl7Var.c(bArr3, i13, i12);
                                                b31Var.q(2);
                                                i5 = 4;
                                                if (b31Var.i(4) != this.n) {
                                                    b = -1;
                                                } else {
                                                    hl7Var.A(i16);
                                                }
                                            }
                                        } else {
                                            i5 = 4;
                                        }
                                        byte[] bArr4 = b31Var.d;
                                        if (hl7Var.a() >= i5) {
                                            hl7Var.c(bArr4, i13, i5);
                                            b31Var.q(14);
                                            int i22 = b31Var.i(13);
                                            if (i22 < 7) {
                                                b = -1;
                                            } else {
                                                byte[] bArr5 = hl7Var.a;
                                                int i23 = hl7Var.c;
                                                int i24 = i19 + i22;
                                                if (i24 < i23) {
                                                    byte b4 = bArr5[i24];
                                                    b = -1;
                                                    if (b4 == -1) {
                                                        int i25 = i24 + 1;
                                                        if (i25 != i23) {
                                                            byte b5 = bArr5[i25];
                                                            if (((65280 | (b5 & 255)) & 65526) == 65520 && ((b5 & 8) >> 3) == i20) {
                                                            }
                                                        }
                                                    } else if (b4 == 73 && ((i6 = i24 + 1) == i23 || (bArr5[i6] == 68 && ((i7 = i24 + 2) == i23 || bArr5[i7] == 51)))) {
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        b = -1;
                                    }
                                }
                                i2 = 1;
                            }
                            this.o = (b3 & 8) >> 3;
                            this.k = (b3 & 1) == 0;
                            if (this.l) {
                                this.f2622h = i17;
                                this.f2623i = 0;
                            } else {
                                this.f2622h = 1;
                                this.f2623i = 0;
                            }
                            hl7Var.A(i16);
                        } else {
                            b = b2;
                            i2 = i12;
                        }
                        int i26 = this.j;
                        int i27 = i18 | i26;
                        if (i27 == 329) {
                            i3 = 3;
                            c = 256;
                            i4 = 0;
                            c2 = 2;
                            this.j = 768;
                        } else if (i27 == 511) {
                            i3 = 3;
                            c = 256;
                            i4 = 0;
                            c2 = 2;
                            this.j = 512;
                        } else if (i27 == 836) {
                            i3 = 3;
                            c = 256;
                            i4 = 0;
                            c2 = 2;
                            this.j = 1024;
                        } else if (i27 != 1075) {
                            c = 256;
                            if (i26 != 256) {
                                this.j = 256;
                                i3 = 3;
                                i4 = 0;
                                c2 = 2;
                            } else {
                                i3 = 3;
                                i4 = 0;
                                c2 = 2;
                            }
                            i12 = i2;
                            b2 = b;
                            i11 = 4;
                            i13 = i4;
                            i10 = i3;
                        } else {
                            this.f2622h = 2;
                            this.f2623i = 3;
                            this.r = 0;
                            hl7Var2.A(0);
                            hl7Var.A(i16);
                        }
                        i14 = i16;
                        i12 = i2;
                        b2 = b;
                        i11 = 4;
                        i13 = i4;
                        i10 = i3;
                    } else {
                        hl7Var.A(i14);
                    }
                }
            } else if (i9 != 1) {
                if (i9 == 2) {
                    byte[] bArr6 = hl7Var2.a;
                    int iMin = Math.min(hl7Var.a(), 10 - this.f2623i);
                    hl7Var.c(bArr6, this.f2623i, iMin);
                    int i28 = this.f2623i + iMin;
                    this.f2623i = i28;
                    if (i28 == 10) {
                        this.g.d(10, hl7Var2);
                        hl7Var2.A(6);
                        dha dhaVar = this.g;
                        int iP = hl7Var2.p() + 10;
                        this.f2622h = 4;
                        this.f2623i = 10;
                        this.t = dhaVar;
                        this.u = 0L;
                        this.r = iP;
                    }
                } else if (i9 == 3) {
                    int i29 = this.k ? 7 : 5;
                    byte[] bArr7 = b31Var.d;
                    int iMin2 = Math.min(hl7Var.a(), i29 - this.f2623i);
                    hl7Var.c(bArr7, this.f2623i, iMin2);
                    int i30 = this.f2623i + iMin2;
                    this.f2623i = i30;
                    if (i30 == i29) {
                        b31Var.q(0);
                        if (this.p) {
                            b31Var.t(10);
                        } else {
                            int i31 = b31Var.i(2) + 1;
                            if (i31 != 2) {
                                hw6.u0();
                                i31 = 2;
                            }
                            b31Var.t(5);
                            int i32 = b31Var.i(3);
                            int i33 = this.n;
                            byte[] bArr8 = {(byte) (((i31 << 3) & 248) | ((i33 >> 1) & 7)), (byte) (((i32 << 3) & 120) | ((i33 << 7) & 128))};
                            x xVarO = tv.O(new b31(bArr8, 2, 3, (byte) 0), false);
                            nx3 nx3Var = new nx3();
                            nx3Var.a = this.e;
                            nx3Var.k = MimeTypes.AUDIO_AAC;
                            nx3Var.f3762h = xVarO.c;
                            nx3Var.x = xVarO.b;
                            nx3Var.y = xVarO.a;
                            nx3Var.m = Collections.singletonList(bArr8);
                            nx3Var.c = this.d;
                            ox3 ox3Var = new ox3(nx3Var);
                            this.q = 1024000000 / ((long) ox3Var.z);
                            this.f.b(ox3Var);
                            this.p = true;
                        }
                        b31Var.t(4);
                        int i34 = b31Var.i(13);
                        int i35 = i34 - 7;
                        if (this.k) {
                            i35 = i34 - 9;
                        }
                        dha dhaVar2 = this.f;
                        long j = this.q;
                        this.f2622h = 4;
                        this.f2623i = 0;
                        this.t = dhaVar2;
                        this.u = j;
                        this.r = i35;
                    }
                } else {
                    if (i9 != 4) {
                        g0.e();
                        return;
                    }
                    int iMin3 = Math.min(hl7Var.a(), this.r - this.f2623i);
                    this.t.d(iMin3, hl7Var);
                    int i36 = this.f2623i + iMin3;
                    this.f2623i = i36;
                    int i37 = this.r;
                    if (i36 == i37) {
                        long j2 = this.s;
                        if (j2 != C.TIME_UNSET) {
                            this.t.c(j2, 1, i37, 0, null);
                            this.s += this.u;
                        }
                        this.f2622h = 0;
                        this.f2623i = 0;
                        this.j = 256;
                    }
                }
            } else if (hl7Var.a() != 0) {
                b31Var.d[0] = hl7Var.a[hl7Var.b];
                b31Var.q(2);
                int i38 = b31Var.i(4);
                int i39 = this.n;
                if (i39 == -1 || i38 == i39) {
                    if (!this.l) {
                        this.l = true;
                        this.m = this.o;
                        this.n = i38;
                    }
                    this.f2622h = 3;
                    this.f2623i = 0;
                } else {
                    this.l = false;
                    this.f2622h = 0;
                    this.f2623i = 0;
                    this.j = 256;
                }
            }
        }
    }

    @Override // defpackage.s53
    public final void b(int i2, long j) {
        if (j != C.TIME_UNSET) {
            this.s = j;
        }
    }

    @Override // defpackage.s53
    public final void c(gi3 gi3Var, fla flaVar) {
        flaVar.d();
        flaVar.e();
        this.e = (String) flaVar.f;
        flaVar.e();
        dha dhaVarMo564track = gi3Var.mo564track(flaVar.e, 1);
        this.f = dhaVarMo564track;
        this.t = dhaVarMo564track;
        if (!this.a) {
            this.g = new a33();
            return;
        }
        flaVar.d();
        flaVar.e();
        dha dhaVarMo564track2 = gi3Var.mo564track(flaVar.e, 5);
        this.g = dhaVarMo564track2;
        nx3 nx3Var = new nx3();
        flaVar.e();
        nx3Var.a = (String) flaVar.f;
        nx3Var.k = MimeTypes.APPLICATION_ID3;
        dhaVarMo564track2.b(new ox3(nx3Var));
    }

    @Override // defpackage.s53
    public final void seek() {
        this.s = C.TIME_UNSET;
        this.l = false;
        this.f2622h = 0;
        this.f2623i = 0;
        this.j = 256;
    }

    @Override // defpackage.s53
    public final void packetFinished() {
    }
}
