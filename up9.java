package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class up9 {
    public final int a;
    public final int b;
    public final float c;
    public final float d;
    public final float e;
    public final int f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4308h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final short[] f4309i;
    public short[] j;
    public int k;
    public short[] l;
    public int m;
    public short[] n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;
    public double w;

    public up9(int i2, int i3, float f, float f2, int i4) {
        this.a = i2;
        this.b = i3;
        this.c = f;
        this.d = f2;
        this.e = i2 / i4;
        this.f = i2 / 400;
        int i5 = i2 / 65;
        this.g = i5;
        int i6 = i5 * 2;
        this.f4308h = i6;
        this.f4309i = new short[i6];
        this.j = new short[i6 * i3];
        this.l = new short[i6 * i3];
        this.n = new short[i6 * i3];
    }

    public static void e(int i2, int i3, short[] sArr, int i4, short[] sArr2, int i5, short[] sArr3, int i6) {
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = (i4 * i3) + i7;
            int i9 = (i6 * i3) + i7;
            int i10 = (i5 * i3) + i7;
            for (int i11 = 0; i11 < i2; i11++) {
                sArr[i8] = (short) (((sArr3[i9] * i11) + ((i2 - i11) * sArr2[i10])) / i2);
                i8 += i3;
                i10 += i3;
                i9 += i3;
            }
        }
    }

    public final void a(short[] sArr, int i2, int i3) {
        short[] sArrC = c(this.l, this.m, i3);
        this.l = sArrC;
        int i4 = this.b;
        System.arraycopy(sArr, i2 * i4, sArrC, this.m * i4, i4 * i3);
        this.m += i3;
    }

    public final void b(short[] sArr, int i2, int i3) {
        int i4 = this.f4308h / i3;
        int i5 = this.b;
        int i6 = i3 * i5;
        int i7 = i2 * i5;
        for (int i8 = 0; i8 < i4; i8++) {
            int i9 = 0;
            for (int i10 = 0; i10 < i6; i10++) {
                i9 += sArr[(i8 * i6) + i7 + i10];
            }
            this.f4309i[i8] = (short) (i9 / i6);
        }
    }

    public final short[] c(short[] sArr, int i2, int i3) {
        int length = sArr.length;
        int i4 = this.b;
        int i5 = length / i4;
        return i2 + i3 <= i5 ? sArr : Arrays.copyOf(sArr, (((i5 * 3) / 2) + i3) * i4);
    }

    public final int d(short[] sArr, int i2, int i3, int i4) {
        int i5 = i2 * this.b;
        int i6 = 255;
        int i7 = 1;
        int i8 = 0;
        int i9 = 0;
        while (i3 <= i4) {
            int iAbs = 0;
            for (int i10 = 0; i10 < i3; i10++) {
                iAbs += Math.abs(sArr[i5 + i10] - sArr[(i5 + i3) + i10]);
            }
            if (iAbs * i8 < i7 * i3) {
                i8 = i3;
                i7 = iAbs;
            }
            if (iAbs * i6 > i9 * i3) {
                i6 = i3;
                i9 = iAbs;
            }
            i3++;
        }
        this.u = i7 / i8;
        this.v = i9 / i6;
        return i8;
    }

    public final void f() {
        float f;
        double d;
        int iD;
        int i2;
        int i3;
        int iRound;
        int i4;
        int i5;
        int i6;
        long j;
        long j2;
        int i7 = this.m;
        float f2 = this.c;
        float f3 = this.d;
        double d2 = f2 / f3;
        float f4 = this.e * f3;
        int i8 = this.a;
        int i9 = 1;
        int i10 = this.b;
        int i11 = 0;
        if (d2 > 1.0000100135803223d || d2 < 0.9999899864196777d) {
            int i12 = this.k;
            int i13 = this.f4308h;
            if (i12 >= i13) {
                int i14 = 0;
                while (true) {
                    int i15 = this.r;
                    if (i15 > 0) {
                        int iMin = Math.min(i13, i15);
                        a(this.j, i14, iMin);
                        this.r -= iMin;
                        i14 += iMin;
                        f = f4;
                        d = d2;
                        i13 = i13;
                    } else {
                        short[] sArr = this.j;
                        int i16 = i8 > 4000 ? i8 / 4000 : i9;
                        int i17 = this.g;
                        int i18 = this.f;
                        if (i10 == i9 && i16 == i9) {
                            iD = d(sArr, i14, i18, i17);
                            f = f4;
                            d = d2;
                        } else {
                            b(sArr, i14, i16);
                            f = f4;
                            d = d2;
                            short[] sArr2 = this.f4309i;
                            int iD2 = d(sArr2, i11, i18 / i16, i17 / i16);
                            if (i16 != 1) {
                                int i19 = iD2 * i16;
                                int i20 = i16 * 4;
                                int i21 = i19 - i20;
                                int i22 = i19 + i20;
                                if (i21 >= i18) {
                                    i18 = i21;
                                }
                                if (i22 <= i17) {
                                    i17 = i22;
                                }
                                if (i10 == 1) {
                                    iD = d(sArr, i14, i18, i17);
                                } else {
                                    b(sArr, i14, 1);
                                    iD = d(sArr2, i11, i18, i17);
                                }
                            } else {
                                iD = iD2;
                            }
                        }
                        int i23 = this.u;
                        int i24 = this.v;
                        if (i23 == 0 || (i2 = this.s) == 0 || i24 > i23 * 3 || i23 * 2 <= this.t * 3) {
                            i2 = iD;
                        }
                        this.t = i23;
                        this.s = iD;
                        short[] sArr3 = this.j;
                        double d3 = this.w;
                        if (d > 1.0d) {
                            if (d >= 2.0d) {
                                double d4 = (((double) i2) / (d - 1.0d)) + d3;
                                iRound = (int) Math.round(d4);
                                this.w = d4 - ((double) iRound);
                            } else {
                                double d5 = (((2.0d - d) * ((double) i2)) / (d - 1.0d)) + d3;
                                int iRound2 = (int) Math.round(d5);
                                this.r = iRound2;
                                this.w = d5 - ((double) iRound2);
                                iRound = i2;
                            }
                            short[] sArrC = c(this.l, this.m, iRound);
                            this.l = sArrC;
                            int i25 = i14 + i2;
                            int i26 = i14;
                            int i27 = iRound;
                            e(i27, this.b, sArrC, this.m, sArr3, i26, sArr3, i25);
                            this.m += i27;
                            i14 = i2 + i27 + i26;
                        } else {
                            i13 = i13;
                            int i28 = i14;
                            if (d < 0.5d) {
                                double d6 = ((((double) i2) * d) / (1.0d - d)) + d3;
                                int iRound3 = (int) Math.round(d6);
                                this.w = d6 - ((double) iRound3);
                                i3 = iRound3;
                            } else {
                                double d7 = ((((2.0d * d) - 1.0d) * ((double) i2)) / (1.0d - d)) + d3;
                                int iRound4 = (int) Math.round(d7);
                                this.r = iRound4;
                                this.w = d7 - ((double) iRound4);
                                i3 = i2;
                            }
                            int i29 = i2 + i3;
                            short[] sArrC2 = c(this.l, this.m, i29);
                            this.l = sArrC2;
                            System.arraycopy(sArr3, i28 * i10, sArrC2, this.m * i10, i2 * i10);
                            e(i3, this.b, this.l, this.m + i2, sArr3, i28 + i2, sArr3, i28);
                            this.m += i29;
                            i14 = i28 + i3;
                        }
                    }
                    if (i14 + i13 > i12) {
                        break;
                    }
                    i11 = 0;
                    i13 = i13;
                    i9 = 1;
                    f4 = f;
                    d2 = d;
                }
                int i30 = this.k - i14;
                short[] sArr4 = this.j;
                System.arraycopy(sArr4, i14 * i10, sArr4, 0, i30 * i10);
                this.k = i30;
            }
            if (f != 1.0f || this.m == i7) {
            }
            long j3 = (long) (i8 / f);
            long j4 = i8;
            while (j3 != 0 && j4 != 0 && j3 % 2 == 0 && j4 % 2 == 0) {
                j3 /= 2;
                j4 /= 2;
            }
            int i31 = this.m - i7;
            short[] sArrC3 = c(this.n, this.o, i31);
            this.n = sArrC3;
            System.arraycopy(this.l, i7 * i10, sArrC3, this.o * i10, i31 * i10);
            this.m = i7;
            this.o += i31;
            int i32 = 0;
            while (true) {
                i4 = this.o;
                i5 = i4 - 1;
                if (i32 >= i5) {
                    break;
                }
                while (true) {
                    i6 = this.p + 1;
                    j = i6;
                    long j5 = j * j3;
                    j2 = this.q;
                    if (j5 <= j2 * j4) {
                        break;
                    }
                    this.l = c(this.l, this.m, 1);
                    int i33 = 0;
                    while (i33 < i10) {
                        short[] sArr5 = this.l;
                        int i34 = (this.m * i10) + i33;
                        short[] sArr6 = this.n;
                        int i35 = (i32 * i10) + i33;
                        short s = sArr6[i35];
                        short s2 = sArr6[i35 + i10];
                        long j6 = ((long) this.q) * j4;
                        int i36 = this.p;
                        long j7 = j3;
                        int i37 = i32;
                        long j8 = ((long) (i36 + 1)) * j7;
                        long j9 = j8 - j6;
                        long j10 = j8 - (((long) i36) * j7);
                        sArr5[i34] = (short) ((((j10 - j9) * ((long) s2)) + (((long) s) * j9)) / j10);
                        i33++;
                        i32 = i37;
                        j3 = j7;
                    }
                    this.q++;
                    this.m++;
                    i32 = i32;
                    j3 = j3;
                }
                long j11 = j3;
                int i38 = i32;
                this.p = i6;
                if (j == j4) {
                    this.p = 0;
                    bxb.m(j2 == j11);
                    this.q = 0;
                }
                i32 = i38 + 1;
                j3 = j11;
            }
            if (i5 == 0) {
                return;
            }
            short[] sArr7 = this.n;
            System.arraycopy(sArr7, i5 * i10, sArr7, 0, (i4 - i5) * i10);
            this.o -= i5;
            return;
        }
        a(this.j, 0, this.k);
        this.k = 0;
        f = f4;
        if (f != 1.0f) {
        }
    }
}
