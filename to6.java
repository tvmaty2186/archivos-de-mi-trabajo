package defpackage;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.facebook.g0;
import com.google.android.flexbox.FlexItem;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class to6 implements r53 {
    public String e;
    public cha f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4220i;
    public int k;
    public int l;
    public int n;
    public int o;
    public int s;
    public boolean u;
    public int d = 0;
    public final gl7 a = new gl7(new byte[15], 2);
    public final b31 b = new b31(2);
    public final gl7 c = new gl7();
    public final uo6 p = new uo6();
    public int q = -2147483647;
    public int r = -1;
    public long t = -1;
    public boolean j = true;
    public boolean m = true;
    public double g = -9.223372036854776E18d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f4219h = -9.223372036854776E18d;

    @Override // defpackage.r53, defpackage.s53
    public final void b(int i2, long j) {
        this.k = i2;
        if (!this.j && (this.o != 0 || !this.m)) {
            this.f4220i = true;
        }
        if (j != C.TIME_UNSET) {
            if (this.f4220i) {
                this.f4219h = j;
            } else {
                this.g = j;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:155:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:157:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:159:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:162:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:189:0x03b9  */
    /* JADX WARN: Instruction removed from duplicated block: B:155:0x02c1, please report this as an issue */
    @Override // defpackage.r53
    public final void i(gl7 gl7Var) throws ParserException {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        char c;
        int i7;
        int i8;
        double d;
        byte[] bArr;
        long j;
        long j2;
        ImmutableList immutableListOf;
        int i9;
        long j3;
        boolean z;
        int i10;
        bxb.n(this.f);
        while (gl7Var.a() > 0) {
            int i11 = this.d;
            int i12 = 8;
            int i13 = 3;
            int i14 = 1;
            if (i11 != 0) {
                gl7 gl7Var2 = this.c;
                uo6 uo6Var = this.p;
                if (i11 == 1) {
                    int iA = gl7Var.a();
                    gl7 gl7Var3 = this.a;
                    int iMin = Math.min(iA, gl7Var3.a());
                    gl7Var.e(gl7Var3.a, gl7Var3.b, iMin);
                    gl7Var3.G(iMin);
                    if (gl7Var3.a() == 0) {
                        int i15 = gl7Var3.c;
                        byte[] bArr2 = gl7Var3.a;
                        b31 b31Var = this.b;
                        b31Var.p(bArr2, i15);
                        b31Var.f();
                        int iJ = jr0.J(b31Var, 3, 8, 8);
                        uo6Var.a = iJ;
                        if (iJ != -1) {
                            bxb.h(Math.max(Math.max(2, 8), 32) <= 63);
                            mq5.m(mq5.m(3L, 255L), 4294967296L);
                            if (b31Var.b() < 2) {
                                j3 = -1;
                            } else {
                                long jK = b31Var.k(2);
                                if (jK == 3) {
                                    if (b31Var.b() >= 8) {
                                        long jK2 = b31Var.k(8);
                                        jK += jK2;
                                        if (jK2 == 255) {
                                            if (b31Var.b() >= 32) {
                                                jK = b31Var.k(32) + jK;
                                            }
                                        }
                                    }
                                    j3 = -1;
                                }
                                j3 = jK;
                            }
                            uo6Var.b = j3;
                            if (j3 == -1) {
                                z = false;
                            } else {
                                if (j3 > 16) {
                                    throw ParserException.createForUnsupportedContainerFeature("Contains sub-stream with an invalid packet label " + uo6Var.b);
                                }
                                if (j3 == 0) {
                                    int i16 = uo6Var.a;
                                    if (i16 == 1) {
                                        throw ParserException.createForMalformedContainer("Mpegh3daConfig packet with invalid packet label 0", null);
                                    }
                                    if (i16 == 2) {
                                        throw ParserException.createForMalformedContainer("Mpegh3daFrame packet with invalid packet label 0", null);
                                    }
                                    if (i16 == 17) {
                                        throw ParserException.createForMalformedContainer("AudioTruncation packet with invalid packet label 0", null);
                                    }
                                }
                                int iJ2 = jr0.J(b31Var, 11, 24, 24);
                                uo6Var.c = iJ2;
                                if (iJ2 != -1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                            }
                        } else {
                            z = false;
                        }
                        if (z) {
                            i10 = 0;
                            this.n = 0;
                            this.o = uo6Var.c + i15 + this.o;
                        } else {
                            i10 = 0;
                        }
                        if (z) {
                            gl7Var3.F(i10);
                            this.f.a(gl7Var3, gl7Var3.c, i10);
                            gl7Var3.C(2);
                            gl7Var2.C(uo6Var.c);
                            this.m = true;
                            this.d = 2;
                        } else {
                            int i17 = gl7Var3.c;
                            if (i17 < 15) {
                                gl7Var3.E(i17 + 1);
                                this.m = false;
                            }
                        }
                    } else {
                        this.m = false;
                    }
                } else {
                    if (i11 != 2) {
                        g0.e();
                        return;
                    }
                    int i18 = uo6Var.a;
                    if (i18 == 1 || i18 == 17) {
                        int i19 = gl7Var.b;
                        int iMin2 = Math.min(gl7Var.a(), gl7Var2.a());
                        gl7Var.e(gl7Var2.a, gl7Var2.b, iMin2);
                        gl7Var2.G(iMin2);
                        gl7Var.F(i19);
                    }
                    int iMin3 = Math.min(gl7Var.a(), uo6Var.c - this.n);
                    this.f.a(gl7Var, iMin3, 0);
                    int i20 = this.n + iMin3;
                    this.n = i20;
                    if (i20 != uo6Var.c) {
                        continue;
                    } else {
                        int i21 = uo6Var.a;
                        if (i21 == 1) {
                            byte[] bArr3 = gl7Var2.a;
                            b31 b31Var2 = new b31(bArr3, bArr3.length, 2, (byte) 0);
                            int i22 = b31Var2.i(8);
                            int i23 = b31Var2.i(5);
                            if (i23 != 31) {
                                switch (i23) {
                                    case 0:
                                        i5 = 96000;
                                        break;
                                    case 1:
                                        i5 = 88200;
                                        break;
                                    case 2:
                                        i5 = 64000;
                                        break;
                                    case 3:
                                        i5 = 48000;
                                        break;
                                    case 4:
                                        i5 = 44100;
                                        break;
                                    case 5:
                                        i5 = 32000;
                                        break;
                                    case 6:
                                        i5 = 24000;
                                        break;
                                    case 7:
                                        i5 = 22050;
                                        break;
                                    case 8:
                                        i5 = 16000;
                                        break;
                                    case 9:
                                        i5 = 12000;
                                        break;
                                    case 10:
                                        i5 = 11025;
                                        break;
                                    case 11:
                                        i5 = 8000;
                                        break;
                                    case 12:
                                        i5 = 7350;
                                        break;
                                    case 13:
                                    case 14:
                                    default:
                                        throw ParserException.createForUnsupportedContainerFeature("Unsupported sampling rate index " + i23);
                                    case 15:
                                        i5 = 57600;
                                        break;
                                    case 16:
                                        i5 = 51200;
                                        break;
                                    case 17:
                                        i5 = 40000;
                                        break;
                                    case 18:
                                        i5 = 38400;
                                        break;
                                    case 19:
                                        i5 = 34150;
                                        break;
                                    case 20:
                                        i5 = 28800;
                                        break;
                                    case 21:
                                        i5 = 25600;
                                        break;
                                    case 22:
                                        i5 = 20000;
                                        break;
                                    case 23:
                                        i5 = 19200;
                                        break;
                                    case 24:
                                        i5 = 17075;
                                        break;
                                    case 25:
                                        i5 = 14400;
                                        break;
                                    case 26:
                                        i5 = 12800;
                                        break;
                                    case 27:
                                        i5 = 9600;
                                        break;
                                }
                            } else {
                                i5 = b31Var2.i(24);
                            }
                            int i24 = b31Var2.i(3);
                            if (i24 == 0) {
                                i6 = 768;
                            } else if (i24 == 1) {
                                i6 = 1024;
                            } else if (i24 == 2 || i24 == 3) {
                                i6 = VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
                            } else {
                                if (i24 != 4) {
                                    throw ParserException.createForUnsupportedContainerFeature("Unsupported coreSbrFrameLengthIndex " + i24);
                                }
                                i6 = 4096;
                            }
                            int i25 = i6;
                            if (i24 == 0 || i24 == 1) {
                                c = 0;
                            } else if (i24 == 2) {
                                c = 2;
                            } else if (i24 == 3) {
                                c = 3;
                            } else {
                                if (i24 != 4) {
                                    throw ParserException.createForUnsupportedContainerFeature("Unsupported coreSbrFrameLengthIndex " + i24);
                                }
                                c = 1;
                            }
                            b31Var2.t(2);
                            jr0.Q(b31Var2);
                            int i26 = b31Var2.i(5);
                            int i27 = 0;
                            int iJ3 = 0;
                            while (true) {
                                i7 = i14;
                                i8 = 16;
                                if (i27 >= i26 + 1) {
                                    break;
                                }
                                int i28 = b31Var2.i(3);
                                iJ3 = jr0.J(b31Var2, 5, 8, 16) + 1 + iJ3;
                                if ((i28 == 0 || i28 == 2) && b31Var2.h()) {
                                    jr0.Q(b31Var2);
                                }
                                i27++;
                                i14 = i7;
                            }
                            int iJ4 = jr0.J(b31Var2, 4, 8, 16) + 1;
                            b31Var2.s();
                            int i29 = 0;
                            while (true) {
                                d = 2.0d;
                                if (i29 >= iJ4) {
                                    break;
                                }
                                int i30 = b31Var2.i(2);
                                if (i30 == 0) {
                                    b31Var2.t(i13);
                                    if (b31Var2.h()) {
                                        b31Var2.t(13);
                                    }
                                    if (c > 0) {
                                        jr0.P(b31Var2);
                                    }
                                } else if (i30 == i7) {
                                    b31Var2.t(i13);
                                    boolean zH = b31Var2.h();
                                    if (zH) {
                                        b31Var2.t(13);
                                    }
                                    if (zH) {
                                        b31Var2.s();
                                    }
                                    if (c > 0) {
                                        jr0.P(b31Var2);
                                        i9 = b31Var2.i(2);
                                    } else {
                                        i9 = 0;
                                    }
                                    if (i9 > 0) {
                                        b31Var2.t(6);
                                        int i31 = b31Var2.i(2);
                                        b31Var2.t(4);
                                        if (b31Var2.h()) {
                                            b31Var2.t(5);
                                        }
                                        if (i9 == 2 || i9 == i13) {
                                            b31Var2.t(6);
                                        }
                                        if (i31 == 2) {
                                            b31Var2.s();
                                        }
                                    }
                                    int iFloor = ((int) Math.floor(Math.log(iJ3 - 1) / Math.log(2.0d))) + 1;
                                    int i32 = b31Var2.i(2);
                                    if (i32 > 0 && b31Var2.h()) {
                                        b31Var2.t(iFloor);
                                    }
                                    if (b31Var2.h()) {
                                        b31Var2.t(iFloor);
                                    }
                                    if (c == 0 && i32 == 0) {
                                        b31Var2.s();
                                    }
                                } else if (i30 == i13) {
                                    jr0.J(b31Var2, 4, i12, i8);
                                    int iJ5 = jr0.J(b31Var2, 4, i12, i8);
                                    if (b31Var2.h()) {
                                        jr0.J(b31Var2, i12, i8, 0);
                                    }
                                    b31Var2.s();
                                    if (iJ5 > 0) {
                                        b31Var2.t(iJ5 * 8);
                                    }
                                }
                                i29++;
                                i12 = 8;
                                i13 = 3;
                                i8 = 16;
                                i7 = 1;
                            }
                            if (b31Var2.h()) {
                                int i33 = 8;
                                int iJ6 = jr0.J(b31Var2, 2, 4, 8) + 1;
                                int i34 = 0;
                                bArr = null;
                                while (i34 < iJ6) {
                                    int iJ7 = jr0.J(b31Var2, 4, i33, 16);
                                    int iJ8 = jr0.J(b31Var2, 4, i33, 16);
                                    if (iJ7 == 7) {
                                        int i35 = b31Var2.i(4) + 1;
                                        b31Var2.t(4);
                                        byte[] bArr4 = new byte[i35];
                                        for (int i36 = 0; i36 < i35; i36++) {
                                            bArr4[i36] = (byte) b31Var2.i(i33);
                                        }
                                        bArr = bArr4;
                                    } else {
                                        b31Var2.t(iJ8 * i33);
                                    }
                                    i34++;
                                    i33 = 8;
                                }
                            } else {
                                bArr = null;
                            }
                            switch (i5) {
                                case 14700:
                                case 16000:
                                    d = 3.0d;
                                    this.q = (int) (((double) i5) * d);
                                    this.r = (int) (((double) i25) * d);
                                    j = this.t;
                                    j2 = uo6Var.b;
                                    if (j != j2) {
                                        this.t = j2;
                                        String strConcat = i22 != -1 ? "mhm1".concat(String.format(".%02X", Integer.valueOf(i22))) : "mhm1";
                                        if (bArr != null || bArr.length <= 0) {
                                            immutableListOf = null;
                                        } else {
                                            immutableListOf = ImmutableList.of(jya.c, bArr);
                                        }
                                        mx3 mx3Var = new mx3();
                                        mx3Var.a = this.e;
                                        mx3Var.l = rk6.p("video/mp2t");
                                        mx3Var.m = rk6.p("audio/mhm1");
                                        mx3Var.D = this.q;
                                        mx3Var.j = strConcat;
                                        mx3Var.p = immutableListOf;
                                        this.f.d(new b(mx3Var));
                                    }
                                    i3 = 1;
                                    this.u = true;
                                    break;
                                case 22050:
                                case 24000:
                                    this.q = (int) (((double) i5) * d);
                                    this.r = (int) (((double) i25) * d);
                                    j = this.t;
                                    j2 = uo6Var.b;
                                    if (j != j2) {
                                        this.t = j2;
                                        if (i22 != -1) {
                                        }
                                        if (bArr != null) {
                                            immutableListOf = null;
                                        } else {
                                            immutableListOf = null;
                                        }
                                        mx3 mx3Var2 = new mx3();
                                        mx3Var2.a = this.e;
                                        mx3Var2.l = rk6.p("video/mp2t");
                                        mx3Var2.m = rk6.p("audio/mhm1");
                                        mx3Var2.D = this.q;
                                        mx3Var2.j = strConcat;
                                        mx3Var2.p = immutableListOf;
                                        this.f.d(new b(mx3Var2));
                                    }
                                    i3 = 1;
                                    this.u = true;
                                    break;
                                case 29400:
                                case 32000:
                                case 58800:
                                case 64000:
                                    d = 1.5d;
                                    this.q = (int) (((double) i5) * d);
                                    this.r = (int) (((double) i25) * d);
                                    j = this.t;
                                    j2 = uo6Var.b;
                                    if (j != j2) {
                                        this.t = j2;
                                        if (i22 != -1) {
                                        }
                                        if (bArr != null) {
                                            immutableListOf = null;
                                        } else {
                                            immutableListOf = null;
                                        }
                                        mx3 mx3Var3 = new mx3();
                                        mx3Var3.a = this.e;
                                        mx3Var3.l = rk6.p("video/mp2t");
                                        mx3Var3.m = rk6.p("audio/mhm1");
                                        mx3Var3.D = this.q;
                                        mx3Var3.j = strConcat;
                                        mx3Var3.p = immutableListOf;
                                        this.f.d(new b(mx3Var3));
                                    }
                                    i3 = 1;
                                    this.u = true;
                                    break;
                                case 44100:
                                case 48000:
                                case 88200:
                                case 96000:
                                    d = 1.0d;
                                    this.q = (int) (((double) i5) * d);
                                    this.r = (int) (((double) i25) * d);
                                    j = this.t;
                                    j2 = uo6Var.b;
                                    if (j != j2) {
                                        this.t = j2;
                                        if (i22 != -1) {
                                        }
                                        if (bArr != null) {
                                            immutableListOf = null;
                                        } else {
                                            immutableListOf = null;
                                        }
                                        mx3 mx3Var4 = new mx3();
                                        mx3Var4.a = this.e;
                                        mx3Var4.l = rk6.p("video/mp2t");
                                        mx3Var4.m = rk6.p("audio/mhm1");
                                        mx3Var4.D = this.q;
                                        mx3Var4.j = strConcat;
                                        mx3Var4.p = immutableListOf;
                                        this.f.d(new b(mx3Var4));
                                    }
                                    i3 = 1;
                                    this.u = true;
                                    break;
                                default:
                                    throw ParserException.createForUnsupportedContainerFeature("Unsupported sampling rate " + i5);
                            }
                        } else {
                            if (i21 == 17) {
                                byte[] bArr5 = gl7Var2.a;
                                b31 b31Var3 = new b31(bArr5, bArr5.length, 2, (byte) 0);
                                if (b31Var3.h()) {
                                    b31Var3.t(2);
                                    i4 = b31Var3.i(13);
                                } else {
                                    i4 = 0;
                                }
                                this.s = i4;
                            } else if (i21 == 2) {
                                if (this.u) {
                                    this.j = false;
                                    i2 = 1;
                                } else {
                                    i2 = 0;
                                }
                                double d2 = (((double) (this.r - this.s)) * 1000000.0d) / ((double) this.q);
                                long jRound = Math.round(this.g);
                                if (this.f4220i) {
                                    this.f4220i = false;
                                    this.g = this.f4219h;
                                } else {
                                    this.g += d2;
                                }
                                this.f.c(jRound, i2, this.o, 0, null);
                                this.u = false;
                                this.s = 0;
                                this.o = 0;
                            }
                            i3 = 1;
                        }
                        this.d = i3;
                    }
                }
            } else {
                int i37 = this.k;
                if ((i37 & 2) == 0) {
                    gl7Var.F(gl7Var.c);
                } else {
                    if ((i37 & 4) == 0) {
                        while (true) {
                            if (gl7Var.a() > 0) {
                                int i38 = this.l << 8;
                                this.l = i38;
                                int iT = i38 | gl7Var.t();
                                this.l = iT;
                                if ((iT & FlexItem.MAX_SIZE) == 12583333) {
                                    gl7Var.F(gl7Var.b - 3);
                                    this.l = 0;
                                }
                            }
                        }
                    }
                    this.d = 1;
                }
            }
        }
    }

    @Override // defpackage.r53
    public final void j(fi3 fi3Var, fla flaVar) {
        flaVar.d();
        flaVar.e();
        this.e = (String) flaVar.f;
        flaVar.e();
        this.f = fi3Var.track(flaVar.e, 1);
    }

    @Override // defpackage.r53, defpackage.s53
    public final void seek() {
        this.d = 0;
        this.l = 0;
        this.a.C(2);
        this.n = 0;
        this.o = 0;
        this.q = -2147483647;
        this.r = -1;
        this.s = 0;
        this.t = -1L;
        this.u = false;
        this.f4220i = false;
        this.m = true;
        this.j = true;
        this.g = -9.223372036854776E18d;
        this.f4219h = -9.223372036854776E18d;
    }

    @Override // defpackage.r53
    public final void k(boolean z) {
    }
}
