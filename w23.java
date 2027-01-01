package defpackage;

import com.facebook.g0;
import com.google.common.primitives.a;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.b;
import java.math.RoundingMode;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class w23 implements r53 {
    public final gl7 a;
    public final String c;
    public final int d;
    public String f;
    public cha g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4440i;
    public int j;
    public long k;
    public b l;
    public int m;
    public int n;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4439h = 0;
    public long q = C.TIME_UNSET;
    public final AtomicInteger b = new AtomicInteger();
    public int o = -1;
    public int p = -1;
    public final String e = "video/mp2t";

    public w23(String str, int i2, int i3) {
        this.a = new gl7(new byte[i3]);
        this.c = str;
        this.d = i2;
    }

    public final boolean a(gl7 gl7Var, byte[] bArr, int i2) {
        int iMin = Math.min(gl7Var.a(), i2 - this.f4440i);
        gl7Var.e(bArr, this.f4440i, iMin);
        int i3 = this.f4440i + iMin;
        this.f4440i = i3;
        return i3 == i2;
    }

    @Override // defpackage.r53, defpackage.s53
    public final void b(int i2, long j) {
        this.q = j;
    }

    public final void c(x xVar) {
        int i2 = xVar.a;
        String str = xVar.c;
        int i3 = xVar.b;
        if (i2 == -2147483647 || i3 == -1) {
            return;
        }
        b bVar = this.l;
        if (bVar != null && i3 == bVar.D && i2 == bVar.E && str.equals(bVar.n)) {
            return;
        }
        b bVar2 = this.l;
        mx3 mx3Var = bVar2 == null ? new mx3() : bVar2.a();
        mx3Var.a = this.f;
        mx3Var.l = rk6.p(this.e);
        mx3Var.m = rk6.p(str);
        mx3Var.C = i3;
        mx3Var.D = i2;
        mx3Var.d = this.c;
        mx3Var.f = this.d;
        b bVar3 = new b(mx3Var);
        this.l = bVar3;
        this.g.d(bVar3);
    }

    /* JADX WARN: Code duplicated, block: B:178:0x047e  */
    /* JADX WARN: Code duplicated, block: B:181:0x0486  */
    /* JADX WARN: Code duplicated, block: B:183:0x0489 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:184:0x048b  */
    /* JADX WARN: Code duplicated, block: B:187:0x049b  */
    /* JADX WARN: Code duplicated, block: B:189:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:190:0x04b8  */
    @Override // defpackage.r53
    public final void i(gl7 gl7Var) throws ParserException {
        int i2;
        int i3;
        byte b;
        boolean z;
        int i4;
        int i5;
        byte b2;
        int i6;
        byte b3;
        int i7;
        byte b4;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        long jW;
        int i14;
        long jW2;
        int i15;
        int i16;
        int i17;
        int i18;
        bxb.n(this.g);
        while (gl7Var.a() > 0) {
            int i19 = this.f4439h;
            int i20 = 8;
            gl7 gl7Var2 = this.a;
            switch (i19) {
                case 0:
                    while (gl7Var.a() > 0) {
                        int i21 = this.j << 8;
                        this.j = i21;
                        int iT = i21 | gl7Var.t();
                        this.j = iT;
                        if (iT == 2147385345 || iT == -25230976 || iT == 536864768 || iT == -14745368) {
                            i2 = 1;
                        } else if (iT == 1683496997 || iT == 622876772) {
                            i2 = 2;
                        } else if (iT == 1078008818 || iT == -233094848) {
                            i2 = 3;
                        } else {
                            i2 = (iT == 1908687592 || iT == -398277519) ? 4 : 0;
                        }
                        this.n = i2;
                        if (i2 != 0) {
                            byte[] bArr = gl7Var2.a;
                            bArr[0] = (byte) ((iT >> 24) & 255);
                            bArr[1] = (byte) ((iT >> 16) & 255);
                            bArr[2] = (byte) ((iT >> 8) & 255);
                            bArr[3] = (byte) (iT & 255);
                            this.f4440i = 4;
                            this.j = 0;
                            if (i2 != 3 && i2 != 4) {
                                if (i2 != 1) {
                                    this.f4439h = 2;
                                    break;
                                } else {
                                    this.f4439h = 1;
                                    break;
                                }
                            }
                            this.f4439h = 4;
                            break;
                        }
                    }
                    break;
                case 1:
                    if (a(gl7Var, gl7Var2.a, 18)) {
                        byte[] bArr2 = gl7Var2.a;
                        if (this.l == null) {
                            String str = this.f;
                            b31 b31VarU = yzb.u(bArr2);
                            b31VarU.t(60);
                            int i22 = yzb.b[b31VarU.i(6)];
                            int i23 = yzb.c[b31VarU.i(4)];
                            int i24 = b31VarU.i(5);
                            int i25 = i24 >= 29 ? -1 : (yzb.d[i24] * 1000) / 2;
                            b31VarU.t(10);
                            int i26 = i22 + (b31VarU.i(2) > 0 ? 1 : 0);
                            mx3 mx3Var = new mx3();
                            mx3Var.a = str;
                            mx3Var.l = rk6.p(this.e);
                            mx3Var.m = rk6.p(MimeTypes.AUDIO_DTS);
                            mx3Var.f3678h = i25;
                            mx3Var.C = i26;
                            mx3Var.D = i23;
                            mx3Var.q = null;
                            mx3Var.d = this.c;
                            mx3Var.f = this.d;
                            b bVar = new b(mx3Var);
                            this.l = bVar;
                            this.g.d(bVar);
                        }
                        byte b5 = bArr2[0];
                        if (b5 != -2) {
                            if (b5 == -1) {
                                i7 = ((bArr2[7] & 3) << 12) | ((bArr2[6] & 255) << 4);
                                b4 = bArr2[9];
                            } else if (b5 != 31) {
                                i3 = ((bArr2[5] & 3) << 12) | ((bArr2[6] & 255) << 4);
                                b = bArr2[7];
                            } else {
                                i7 = ((bArr2[6] & 3) << 12) | ((bArr2[7] & 255) << 4);
                                b4 = bArr2[8];
                            }
                            i4 = (i7 | ((b4 & 60) >> 2)) + 1;
                            z = true;
                            if (z) {
                                i4 = (i4 * 16) / 14;
                            }
                            this.m = i4;
                            if (b5 != -2) {
                                if (b5 != -1) {
                                    i5 = (bArr2[4] & 7) << 4;
                                    b3 = bArr2[7];
                                } else if (b5 != 31) {
                                    i5 = (bArr2[4] & 1) << 6;
                                    b2 = bArr2[5];
                                } else {
                                    i5 = (bArr2[5] & 7) << 4;
                                    b3 = bArr2[6];
                                }
                                i6 = b3 & 60;
                                this.k = a.b(jya.U(this.l.E, (((i6 >> 2) | i5) + 1) * 32));
                                gl7Var2.F(0);
                                this.g.a(gl7Var2, 18, 0);
                                this.f4439h = 6;
                            } else {
                                i5 = (bArr2[5] & 1) << 6;
                                b2 = bArr2[4];
                            }
                            i6 = b2 & 252;
                            this.k = a.b(jya.U(this.l.E, (((i6 >> 2) | i5) + 1) * 32));
                            gl7Var2.F(0);
                            this.g.a(gl7Var2, 18, 0);
                            this.f4439h = 6;
                        } else {
                            i3 = ((bArr2[4] & 3) << 12) | ((bArr2[7] & 255) << 4);
                            b = bArr2[6];
                        }
                        i4 = (i3 | ((b & 240) >> 4)) + 1;
                        z = false;
                        if (z) {
                            i4 = (i4 * 16) / 14;
                        }
                        this.m = i4;
                        if (b5 != -2) {
                            if (b5 != -1) {
                                i5 = (bArr2[4] & 7) << 4;
                                b3 = bArr2[7];
                            } else if (b5 != 31) {
                                i5 = (bArr2[4] & 1) << 6;
                                b2 = bArr2[5];
                            } else {
                                i5 = (bArr2[5] & 7) << 4;
                                b3 = bArr2[6];
                            }
                            i6 = b3 & 60;
                            this.k = a.b(jya.U(this.l.E, (((i6 >> 2) | i5) + 1) * 32));
                            gl7Var2.F(0);
                            this.g.a(gl7Var2, 18, 0);
                            this.f4439h = 6;
                        } else {
                            i5 = (bArr2[5] & 1) << 6;
                            b2 = bArr2[4];
                        }
                        i6 = b2 & 252;
                        this.k = a.b(jya.U(this.l.E, (((i6 >> 2) | i5) + 1) * 32));
                        gl7Var2.F(0);
                        this.g.a(gl7Var2, 18, 0);
                        this.f4439h = 6;
                        break;
                    }
                    break;
                case 2:
                    if (a(gl7Var, gl7Var2.a, 7)) {
                        b31 b31VarU2 = yzb.u(gl7Var2.a);
                        b31VarU2.t(42);
                        this.o = b31VarU2.i(b31VarU2.h() ? 12 : 8) + 1;
                        this.f4439h = 3;
                    }
                    break;
                case 3:
                    if (a(gl7Var, gl7Var2.a, this.o)) {
                        b31 b31VarU3 = yzb.u(gl7Var2.a);
                        b31VarU3.t(40);
                        int i27 = b31VarU3.i(2);
                        if (b31VarU3.h()) {
                            i8 = 20;
                            i9 = 12;
                        } else {
                            i8 = 16;
                            i9 = 8;
                        }
                        b31VarU3.t(i9);
                        int i28 = b31VarU3.i(i8) + 1;
                        boolean zH = b31VarU3.h();
                        if (zH) {
                            i10 = b31VarU3.i(2);
                            i11 = (b31VarU3.i(3) + 1) * 512;
                            if (b31VarU3.h()) {
                                b31VarU3.t(36);
                            }
                            int i29 = b31VarU3.i(3) + 1;
                            int i30 = b31VarU3.i(3) + 1;
                            if (i29 != 1 || i30 != 1) {
                                throw ParserException.createForUnsupportedContainerFeature("Multiple audio presentations or assets not supported");
                            }
                            int i31 = i27 + 1;
                            int i32 = b31VarU3.i(i31);
                            int i33 = 0;
                            while (i33 < i31) {
                                if (((i32 >> i33) & 1) == 1) {
                                    b31VarU3.t(i20);
                                }
                                i33++;
                                i20 = 8;
                            }
                            if (b31VarU3.h()) {
                                b31VarU3.t(2);
                                int i34 = (b31VarU3.i(2) + 1) << 2;
                                int i35 = b31VarU3.i(2) + 1;
                                for (int i36 = 0; i36 < i35; i36++) {
                                    b31VarU3.t(i34);
                                }
                            }
                        } else {
                            i10 = -1;
                            i11 = 0;
                        }
                        b31VarU3.t(i8);
                        b31VarU3.t(12);
                        if (zH) {
                            if (b31VarU3.h()) {
                                b31VarU3.t(4);
                            }
                            if (b31VarU3.h()) {
                                b31VarU3.t(24);
                            }
                            if (b31VarU3.h()) {
                                b31VarU3.u(b31VarU3.i(10) + 1);
                            }
                            b31VarU3.t(5);
                            i13 = yzb.e[b31VarU3.i(4)];
                            i12 = b31VarU3.i(8) + 1;
                        } else {
                            i12 = -1;
                            i13 = -2147483647;
                        }
                        if (zH) {
                            if (i10 == 0) {
                                i14 = 32000;
                            } else if (i10 == 1) {
                                i14 = 44100;
                            } else {
                                if (i10 != 2) {
                                    throw ParserException.createForMalformedContainer("Unsupported reference clock code in DTS HD header: " + i10, null);
                                }
                                i14 = 48000;
                            }
                            int i37 = jya.a;
                            jW = jya.W(i11, 1000000L, i14, RoundingMode.DOWN);
                        } else {
                            jW = -9223372036854775807L;
                        }
                        c(new x(MimeTypes.AUDIO_DTS_EXPRESS, i12, i13, i28, jW));
                        this.m = i28;
                        this.k = jW == C.TIME_UNSET ? 0L : jW;
                        gl7Var2.F(0);
                        this.g.a(gl7Var2, this.o, 0);
                        this.f4439h = 6;
                    } else {
                        continue;
                    }
                    break;
                case 4:
                    if (a(gl7Var, gl7Var2.a, 6)) {
                        b31 b31VarU4 = yzb.u(gl7Var2.a);
                        b31VarU4.t(32);
                        int iC = yzb.C(b31VarU4, yzb.j) + 1;
                        this.p = iC;
                        int i38 = this.f4440i;
                        if (i38 > iC) {
                            int i39 = i38 - iC;
                            this.f4440i = i38 - i39;
                            gl7Var.F(gl7Var.b - i39);
                        }
                        this.f4439h = 5;
                    }
                    break;
                case 5:
                    if (a(gl7Var, gl7Var2.a, this.p)) {
                        byte[] bArr3 = gl7Var2.a;
                        b31 b31VarU5 = yzb.u(bArr3);
                        int i40 = b31VarU5.i(32) == 1078008818 ? 1 : 0;
                        int iC2 = yzb.C(b31VarU5, yzb.f);
                        int i41 = iC2 + 1;
                        if (i40 == 0) {
                            jW2 = -9223372036854775807L;
                            i15 = -2147483647;
                        } else {
                            if (!b31VarU5.h()) {
                                throw ParserException.createForUnsupportedContainerFeature("Only supports full channel mask-based audio presentation");
                            }
                            int i42 = iC2 - 1;
                            int i43 = ((bArr3[i42] << 8) & 65535) | (bArr3[iC2] & 255);
                            int i44 = jya.a;
                            int i45 = 65535;
                            for (int i46 = 0; i46 < i42; i46++) {
                                byte b6 = bArr3[i46];
                                int i47 = (((i45 >> 12) & 255) ^ ((b6 & 255) >> 4)) & 255;
                                int i48 = (i45 << 4) & 65535;
                                int[] iArr = jya.l;
                                int i49 = (iArr[i47] ^ i48) & 65535;
                                i45 = (((i49 << 4) & 65535) ^ iArr[((b6 & 15) ^ ((i49 >> 12) & 255)) & 255]) & 65535;
                            }
                            if (i43 != i45) {
                                throw ParserException.createForMalformedContainer("CRC check failed", null);
                            }
                            int i50 = b31VarU5.i(2);
                            if (i50 != 0) {
                                if (i50 == 1) {
                                    i17 = 480;
                                } else {
                                    if (i50 != 2) {
                                        throw ParserException.createForMalformedContainer("Unsupported base duration index in DTS UHD header: " + i50, null);
                                    }
                                    i17 = 384;
                                }
                                i16 = 3;
                            } else {
                                i16 = 3;
                                i17 = 512;
                            }
                            int i51 = (b31VarU5.i(i16) + 1) * i17;
                            int i52 = b31VarU5.i(2);
                            if (i52 == 0) {
                                i18 = 32000;
                            } else if (i52 == 1) {
                                i18 = 44100;
                            } else {
                                if (i52 != 2) {
                                    throw ParserException.createForMalformedContainer("Unsupported clock rate index in DTS UHD header: " + i52, null);
                                }
                                i18 = 48000;
                            }
                            if (b31VarU5.h()) {
                                b31VarU5.t(36);
                            }
                            int i53 = i18 * (1 << b31VarU5.i(2));
                            jW2 = jya.W(i51, 1000000L, i18, RoundingMode.DOWN);
                            i15 = i53;
                        }
                        int iC3 = 0;
                        for (int i54 = 0; i54 < i40; i54++) {
                            iC3 += yzb.C(b31VarU5, yzb.g);
                        }
                        AtomicInteger atomicInteger = this.b;
                        if (i40 != 0) {
                            atomicInteger.set(yzb.C(b31VarU5, yzb.f4676h));
                        }
                        int iC4 = iC3 + (atomicInteger.get() != 0 ? yzb.C(b31VarU5, yzb.f4677i) : 0) + i41;
                        x xVar = new x("audio/vnd.dts.uhd;profile=p2", 2, i15, iC4, jW2);
                        if (this.n == 3) {
                            c(xVar);
                        }
                        this.m = iC4;
                        this.k = jW2 == C.TIME_UNSET ? 0L : jW2;
                        gl7Var2.F(0);
                        this.g.a(gl7Var2, this.p, 0);
                        this.f4439h = 6;
                    } else {
                        continue;
                    }
                    break;
                case 6:
                    int iMin = Math.min(gl7Var.a(), this.m - this.f4440i);
                    this.g.a(gl7Var, iMin, 0);
                    int i55 = this.f4440i + iMin;
                    this.f4440i = i55;
                    if (i55 == this.m) {
                        bxb.m(this.q != C.TIME_UNSET);
                        this.g.c(this.q, this.n == 4 ? 0 : 1, this.m, 0, null);
                        this.q += this.k;
                        this.f4439h = 0;
                    }
                    break;
                default:
                    g0.e();
                    return;
            }
        }
    }

    @Override // defpackage.r53
    public final void j(fi3 fi3Var, fla flaVar) {
        flaVar.d();
        flaVar.e();
        this.f = (String) flaVar.f;
        flaVar.e();
        this.g = fi3Var.track(flaVar.e, 1);
    }

    @Override // defpackage.r53, defpackage.s53
    public final void seek() {
        this.f4439h = 0;
        this.f4440i = 0;
        this.j = 0;
        this.q = C.TIME_UNSET;
        this.b.set(0);
    }

    @Override // defpackage.r53
    public final void k(boolean z) {
    }
}
