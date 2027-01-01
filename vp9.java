package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class vp9 {
    public final int a;
    public final int b;
    public final float c;
    public final float d;
    public final float e;
    public final int f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4402h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final short[] f4403i;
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

    public vp9(int i2, int i3, float f, float f2, int i4) {
        this.a = i2;
        this.b = i3;
        this.c = f;
        this.d = f2;
        this.e = i2 / i4;
        this.f = i2 / 400;
        int i5 = i2 / 65;
        this.g = i5;
        int i6 = i5 * 2;
        this.f4402h = i6;
        this.f4403i = new short[i6];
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
        int i4 = this.f4402h / i3;
        int i5 = this.b;
        int i6 = i3 * i5;
        int i7 = i2 * i5;
        for (int i8 = 0; i8 < i4; i8++) {
            int i9 = 0;
            for (int i10 = 0; i10 < i6; i10++) {
                i9 += sArr[(i8 * i6) + i7 + i10];
            }
            this.f4403i[i8] = (short) (i9 / i6);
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
        float f2;
        float f3;
        double d;
        int iD;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9 = this.m;
        float f4 = this.c;
        float f5 = this.d;
        float f6 = f4 / f5;
        float f7 = this.e * f5;
        double d2 = f6;
        int i10 = this.a;
        int i11 = 1;
        int i12 = this.b;
        if (d2 > 1.00001d || d2 < 0.99999d) {
            int i13 = this.k;
            int i14 = this.f4402h;
            if (i13 >= i14) {
                int i15 = 0;
                while (true) {
                    int i16 = this.r;
                    if (i16 > 0) {
                        int iMin = Math.min(i14, i16);
                        a(this.j, i15, iMin);
                        this.r -= iMin;
                        i15 += iMin;
                        f2 = f6;
                        f3 = f7;
                        d = d2;
                        f = 1.0f;
                    } else {
                        short[] sArr = this.j;
                        int i17 = i10 > 4000 ? i10 / 4000 : i11;
                        f = 1.0f;
                        int i18 = this.g;
                        int i19 = this.f;
                        if (i12 == i11 && i17 == i11) {
                            iD = d(sArr, i15, i19, i18);
                            f2 = f6;
                            f3 = f7;
                            d = d2;
                        } else {
                            b(sArr, i15, i17);
                            f2 = f6;
                            f3 = f7;
                            short[] sArr2 = this.f4403i;
                            d = d2;
                            int iD2 = d(sArr2, 0, i19 / i17, i18 / i17);
                            if (i17 != 1) {
                                int i20 = iD2 * i17;
                                int i21 = i17 * 4;
                                int i22 = i20 - i21;
                                int i23 = i20 + i21;
                                if (i22 >= i19) {
                                    i19 = i22;
                                }
                                if (i23 <= i18) {
                                    i18 = i23;
                                }
                                if (i12 == 1) {
                                    iD = d(sArr, i15, i19, i18);
                                } else {
                                    b(sArr, i15, 1);
                                    iD = d(sArr2, 0, i19, i18);
                                }
                            } else {
                                iD = iD2;
                            }
                        }
                        int i24 = this.u;
                        int i25 = this.v;
                        if (i24 == 0 || (i2 = this.s) == 0 || i25 > i24 * 3 || i24 * 2 <= this.t * 3) {
                            i2 = iD;
                        }
                        this.t = i24;
                        this.s = iD;
                        short[] sArr3 = this.j;
                        if (d > 1.0d) {
                            if (f2 >= 2.0f) {
                                i4 = (int) (i2 / (f2 - 1.0f));
                            } else {
                                this.r = (int) (((2.0f - f2) * i2) / (f2 - 1.0f));
                                i4 = i2;
                            }
                            short[] sArrC = c(this.l, this.m, i4);
                            this.l = sArrC;
                            int i26 = i15 + i2;
                            int i27 = i15;
                            int i28 = i4;
                            e(i28, this.b, sArrC, this.m, sArr3, i27, sArr3, i26);
                            this.m += i28;
                            i15 = i2 + i28 + i27;
                        } else {
                            int i29 = i15;
                            if (f2 < 0.5f) {
                                i3 = (int) ((i2 * f2) / (1.0f - f2));
                            } else {
                                this.r = (int) ((((2.0f * f2) - 1.0f) * i2) / (1.0f - f2));
                                i3 = i2;
                            }
                            int i30 = i2 + i3;
                            short[] sArrC2 = c(this.l, this.m, i30);
                            this.l = sArrC2;
                            System.arraycopy(sArr3, i29 * i12, sArrC2, this.m * i12, i2 * i12);
                            e(i3, this.b, this.l, this.m + i2, sArr3, i29 + i2, sArr3, i29);
                            this.m += i30;
                            i15 = i29 + i3;
                        }
                    }
                    if (i15 + i14 > i13) {
                        break;
                    }
                    i11 = 1;
                    f6 = f2;
                    f7 = f3;
                    d2 = d;
                }
                int i31 = this.k - i15;
                short[] sArr4 = this.j;
                System.arraycopy(sArr4, i15 * i12, sArr4, 0, i31 * i12);
                this.k = i31;
            }
            if (f3 != f || this.m == i9) {
            }
            int i32 = (int) (i10 / f3);
            while (true) {
                if (i32 <= 16384 && i10 <= 16384) {
                    break;
                }
                i32 /= 2;
                i10 /= 2;
            }
            int i33 = this.m - i9;
            short[] sArrC3 = c(this.n, this.o, i33);
            this.n = sArrC3;
            System.arraycopy(this.l, i9 * i12, sArrC3, this.o * i12, i33 * i12);
            this.m = i9;
            this.o += i33;
            int i34 = 0;
            while (true) {
                i5 = this.o;
                i6 = i5 - 1;
                if (i34 >= i6) {
                    break;
                }
                while (true) {
                    i7 = this.p + 1;
                    int i35 = i7 * i32;
                    i8 = this.q;
                    if (i35 <= i8 * i10) {
                        break;
                    }
                    this.l = c(this.l, this.m, 1);
                    for (int i36 = 0; i36 < i12; i36++) {
                        short[] sArr5 = this.l;
                        int i37 = (this.m * i12) + i36;
                        short[] sArr6 = this.n;
                        int i38 = (i34 * i12) + i36;
                        short s = sArr6[i38];
                        short s2 = sArr6[i38 + i12];
                        int i39 = this.q * i10;
                        int i40 = this.p;
                        int i41 = i40 * i32;
                        int i42 = (i40 + 1) * i32;
                        int i43 = i42 - i39;
                        int i44 = i42 - i41;
                        sArr5[i37] = (short) ((((i44 - i43) * s2) + (s * i43)) / i44);
                    }
                    this.q++;
                    this.m++;
                }
                this.p = i7;
                if (i7 == i10) {
                    this.p = 0;
                    jna.h(i8 == i32);
                    this.q = 0;
                }
                i34++;
            }
            if (i6 == 0) {
                return;
            }
            short[] sArr7 = this.n;
            System.arraycopy(sArr7, i6 * i12, sArr7, 0, (i5 - i6) * i12);
            this.o -= i6;
            return;
        }
        a(this.j, 0, this.k);
        this.k = 0;
        f3 = f7;
        f = 1.0f;
        if (f3 != f) {
        }
    }
}
